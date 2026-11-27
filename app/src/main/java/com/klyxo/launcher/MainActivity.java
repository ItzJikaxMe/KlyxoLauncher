package com.klyxo.launcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(12, 12, 18);
    private final int panel = Color.rgb(22, 21, 31);
    private final int panel2 = Color.rgb(29, 27, 41);
    private final int purple = Color.rgb(133, 48, 239);
    private final int muted = Color.rgb(164, 160, 184);
    private SharedPreferences prefs;
    private LinearLayout content;
    private String currentPage = "Home";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("klyxo_settings", MODE_PRIVATE);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        setContentView(buildShell());
        showPage("Home");
    }

    private View buildShell() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setBackgroundColor(bg);

        LinearLayout sidebar = new LinearLayout(this);
        sidebar.setOrientation(LinearLayout.VERTICAL);
        sidebar.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        sidebar.setPadding(dp(7), dp(10), dp(7), dp(8));
        sidebar.setBackgroundColor(Color.rgb(15, 14, 21));
        root.addView(sidebar, new LinearLayout.LayoutParams(dp(72), -1));

        TextView logo = text("K", 28, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(round(purple, 18, 0));
        sidebar.addView(logo, new LinearLayout.LayoutParams(dp(52), dp(52)));

        addNav(sidebar, "⌂", "Home");
        addNav(sidebar, "▤", "Versions");
        addNav(sidebar, "♧", "Mods");
        addNav(sidebar, "▦", "Modpacks");
        addNav(sidebar, "☼", "Shaders");
        addNav(sidebar, "♟", "Skins");
        addNav(sidebar, "⌘", "Controls");
        addNav(sidebar, "⚙", "Settings");

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        root.addView(main, new LinearLayout.LayoutParams(0, -1, 1));

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.setPadding(dp(16), dp(7), dp(16), dp(7));
        top.setBackgroundColor(Color.rgb(15, 14, 22));
        main.addView(top, new LinearLayout.LayoutParams(-1, dp(58)));
        TextView brand = text("KLYXO", 18, Color.WHITE, true);
        top.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        TextView device = text("ANDROID  •  JAVA EDITION", 11, muted, true);
        top.addView(device);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        main.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(14), dp(12), dp(14), dp(24));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));
        return root;
    }

    private void addNav(LinearLayout parent, String icon, String label) {
        TextView item = text(icon + "\\n" + label, 13, muted, true);
        item.setGravity(Gravity.CENTER);
        item.setBackground(round(Color.TRANSPARENT, 15, 0));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(57));
        lp.topMargin = dp(5);
        parent.addView(item, lp);
        item.setOnClickListener(v -> showPage(label));
    }

    private void showPage(String page) {
        currentPage = page;
        content.removeAllViews();
        if ("Home".equals(page)) showHome();
        else if ("Settings".equals(page)) showSettings();
        else if ("Controls".equals(page)) showControls();
        else showLibraryPage(page);
    }

    private void showHome() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        content.addView(row, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout preview = cardColumn();
        row.addView(preview, new LinearLayout.LayoutParams(0, -1, 1));
        TextView heading = text("Welcome to Klyxo Launcher", 19, Color.WHITE, true);
        preview.addView(heading);
        TextView sub = text("Minecraft: Java Edition on Android", 13, muted, false);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(-1, -2);
        subLp.topMargin = dp(5);
        preview.addView(sub, subLp);
        TextView player = text("✦", 88, purple, true);
        player.setGravity(Gravity.CENTER);
        preview.addView(player, new LinearLayout.LayoutParams(-1, 0, 1));
        TextView playerName = text(prefs.getString("player_name", "Offline Player"), 13, Color.WHITE, true);
        playerName.setGravity(Gravity.CENTER);
        preview.addView(playerName);

        LinearLayout actions = cardColumn();
        LinearLayout.LayoutParams actionLp = new LinearLayout.LayoutParams(dp(230), -1);
        actionLp.leftMargin = dp(10);
        row.addView(actions, actionLp);
        TextView quick = text("QUICK ACTIONS", 12, muted, true);
        quick.setGravity(Gravity.CENTER);
        actions.addView(quick, new LinearLayout.LayoutParams(-1, dp(38)));
        Button launch = button("▶   LAUNCH");
        actions.addView(launch, new LinearLayout.LayoutParams(-1, dp(58)));
        launch.setOnClickListener(v -> toast("Game runtime is not connected yet."));
        Button version = button("Select version  ▾");
        LinearLayout.LayoutParams vLp = new LinearLayout.LayoutParams(-1, dp(48));
        vLp.topMargin = dp(10);
        actions.addView(version, vLp);
        version.setOnClickListener(v -> showPage("Versions"));
        Button settings = button("Launcher settings");
        LinearLayout.LayoutParams sLp = new LinearLayout.LayoutParams(-1, dp(48));
        sLp.topMargin = dp(8);
        actions.addView(settings, sLp);
        settings.setOnClickListener(v -> showPage("Settings"));
    }

    private void showSettings() {
        addPageHeader("Settings", "Launcher preferences inspired by MojoLauncher.");
        addSection("VIDEO & RENDERING");
        addChoice("Renderer", "renderer", new String[]{"Holy GL4ES", "LTW", "Freedreno (Mesa)", "Zink"}, "Holy GL4ES");
        addSwitch("Ignore display notch", "Use the full display area when supported.", "ignoreNotch", false);
        addSlider("Resolution scale", "resolutionRatio", 25, 100, 75, "%");
        addSwitch("Sustained performance", "Request a sustained performance mode from Android.", "sustainedPerformance", false);
        addSwitch("Use alternate surface", "Use an alternate Android rendering surface.", "alternate_surface", false);
        addSwitch("Force VSync", "Synchronize frame presentation where supported.", "force_vsync", false);
        addSwitch("Use ANGLE", "Try the ANGLE graphics translation layer.", "use_angle", false);
        addSwitch("Prefer system Vulkan driver", "Prefer the system Vulkan driver when available.", "zinkPreferSystemDriver", false);

        addSection("JAVA & MEMORY");
        addChoice("Java runtime", "javaRuntime", new String[]{"Auto detect", "Java 8", "Java 17", "Java 21"}, "Auto detect");
        addSlider("Memory allocation", "allocation", 512, 8192, 2048, " MB");
        addTextSetting("Java arguments", "javaArgs", "Extra JVM arguments (advanced)");
        addSwitch("Java sandbox", "Keep Java security restrictions enabled.", "java_sandbox", true);

        addSection("TOUCH CONTROLS & INPUT");
        addButtonSetting("Customize touch controls", "Edit the on-screen button layout.", "Controls");
        addSwitch("Disable touch gestures", "Disable launcher touch gesture shortcuts.", "disableGestures", false);
        addSwitch("Disable double-tap hand swap", "Disable the double-tap swap-hand gesture.", "disableDoubleTap", false);
        addSlider("Button size", "buttonscale", 50, 150, 100, "%");
        addSlider("Button transparency", "buttonTransparency", 0, 100, 100, "%");
        addSlider("Virtual mouse size", "mousescale", 50, 200, 100, "%");
        addSlider("Virtual mouse speed", "mousespeed", 25, 300, 100, "%");
        addSwitch("Start virtual mouse automatically", "Enable the virtual mouse when the game opens.", "mouse_start", false);
        addSwitch("Enable gyroscope", "Use device motion as an input option.", "enableGyro", false);
        addSlider("Gyroscope sensitivity", "gyroSensitivity", 25, 300, 100, "%");
        addSwitch("Gyroscope smoothing", "Smooth motion input.", "gyroSmoothing", true);
        addSwitch("Invert gyro X axis", "Reverse horizontal gyro direction.", "gyroInvertX", false);
        addSwitch("Invert gyro Y axis", "Reverse vertical gyro direction.", "gyroInvertY", false);

        addSection("DOWNLOADS & GENERAL");
        addSwitch("Verify game files", "Check downloaded game files before launch.", "checkGameFiles", true);
        addSwitch("Fast startup checks", "Skip nonessential startup checks when possible.", "fastStartupCheck", true);
        addChoice("Download source", "downloadSource", new String[]{"Default", "Official Mojang", "Mirror"}, "Default");
        addSwitch("Verify download manifest", "Verify downloaded files against manifest hashes.", "verifyManifest", true);
        addSwitch("Show memory warning", "Warn before launching with low available memory.", "showMemoryWarning", true);
        addSwitch("Disable server blocklist", "Advanced option; only change if you understand the risk.", "disableServerBlocklist", false);
        addSwitch("Force English", "Use English strings regardless of Android language.", "force_english", false);

        addSection("EXPERIMENTAL");
        addSwitch("Dump shaders", "Write shader debug output when supported.", "dump_shaders", false);
        addSwitch("Prefer big CPU cores", "Experimental CPU affinity hint.", "bigCoreAffinity", false);
        addSwitch("Freedreno system memory", "Experimental Freedreno memory mode.", "freedrenoSysmem", false);
        addSwitch("Force OpenSL audio", "Use the OpenSL audio backend when supported.", "alsoftForceOpenSL", false);
        addSwitch("UBWC workaround", "Experimental compatibility workaround for some GPUs.", "ubwcWorkaround", false);
    }

    private void showControls() {
        addPageHeader("Touch controls", "Customize input options for playing Java Edition on Android.");
        addSection("ON-SCREEN CONTROLS");
        addButtonSetting("Edit control layout", "Open the layout editor (coming next).", null);
        addSlider("Button size", "buttonscale", 50, 150, 100, "%");
        addSlider("Button transparency", "buttonTransparency", 0, 100, 100, "%");
        addSwitch("Disable gestures", "Turn off touch gesture shortcuts.", "disableGestures", false);
        addSwitch("Enable gyroscope", "Use motion input where supported.", "enableGyro", false);
        addSection("MOUSE & GAMEPAD");
        addSlider("Mouse size", "mousescale", 50, 200, 100, "%");
        addSlider("Mouse speed", "mousespeed", 25, 300, 100, "%");
        addButtonSetting("Gamepad mapping", "Controller mapping interface will be added with input support.", null);
    }

    private void showLibraryPage(String page) {
        addPageHeader(page, pageDescription(page));
        LinearLayout card = cardColumn();
        content.addView(card, new LinearLayout.LayoutParams(-1, -2));
        TextView title = text(page + " manager", 17, Color.WHITE, true);
        card.addView(title);
        TextView note = text(pageMessage(page), 13, muted, false);
        LinearLayout.LayoutParams noteLp = new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(8);
        card.addView(note, noteLp);
        Button action = button(pageAction(page));
        LinearLayout.LayoutParams actionLp = new LinearLayout.LayoutParams(-1, dp(48));
        actionLp.topMargin = dp(14);
        card.addView(action, actionLp);
        action.setOnClickListener(v -> toast("This manager will be connected to the launcher engine next."));
    }

    private String pageDescription(String page) {
        if ("Versions".equals(page)) return "Choose and manage Minecraft versions.";
        if ("Mods".equals(page)) return "Manage mods for the selected game instance.";
        if ("Modpacks".equals(page)) return "Import and manage Modrinth and CurseForge packs.";
        if ("Shaders".equals(page)) return "Manage shader packs for compatible versions.";
        return "View and import Minecraft skins.";
    }
    private String pageMessage(String page) {
        if ("Versions".equals(page)) return "The version list, snapshots, release filters and loader installer need the Minecraft metadata and download engine.";
        if ("Mods".equals(page)) return "Mods will be listed by the selected instance and checked against its Minecraft and loader versions.";
        if ("Modpacks".equals(page)) return "Import support is planned for .mrpack and CurseForge .zip archives.";
        if ("Shaders".equals(page)) return "Shader packs will be stored per game instance and require a compatible renderer and mod setup.";
        return "Import a PNG skin and choose the player model type. Account skin sync will require Microsoft sign-in.";
    }
    private String pageAction(String page) {
        if ("Versions".equals(page)) return "Refresh version list";
        if ("Mods".equals(page)) return "Add mod";
        if ("Modpacks".equals(page)) return "Import modpack";
        if ("Shaders".equals(page)) return "Import shader pack";
        return "Import skin";
    }

    private void addPageHeader(String title, String subtitle) {
        TextView h = text(title, 22, Color.WHITE, true);
        content.addView(h);
        TextView s = text(subtitle, 12, muted, false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(4);
        lp.bottomMargin = dp(12);
        content.addView(s, lp);
    }

    private void addSection(String title) {
        TextView label = text(title, 11, purple, true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(13);
        lp.bottomMargin = dp(6);
        content.addView(label, lp);
    }

    private void addSwitch(String title, String summary, String key, boolean def) {
        LinearLayout row = settingRow(title, summary);
        Switch toggle = new Switch(this);
        toggle.setButtonTintList(null);
        toggle.setChecked(prefs.getBoolean(key, def));
        row.addView(toggle);
        toggle.setOnCheckedChangeListener((b, checked) -> prefs.edit().putBoolean(key, checked).apply());
    }

    private void addSlider(String title, String key, int min, int max, int def, String suffix) {
        LinearLayout row = settingRow(title, "");
        int value = prefs.getInt(key, def);
        TextView valueText = text(value + suffix, 12, Color.WHITE, true);
        row.addView(valueText);
        SeekBar seek = new SeekBar(this);
        seek.setMax(max - min);
        seek.setProgress(Math.max(0, Math.min(max - min, value - min)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(30));
        lp.topMargin = dp(4);
        row.addView(seek, lp);
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                int v = min + progress;
                valueText.setText(v + suffix);
                if (fromUser) prefs.edit().putInt(key, v).apply();
            }
            public void onStartTrackingTouch(SeekBar bar) {}
            public void onStopTrackingTouch(SeekBar bar) {}
        });
    }

    private void addChoice(String title, String key, String[] options, String def) {
        LinearLayout row = settingRow(title, "");
        TextView selected = text(prefs.getString(key, def) + "  ▾", 12, Color.WHITE, true);
        row.addView(selected);
        row.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(options, (dialog, which) -> {
                    prefs.edit().putString(key, options[which]).apply();
                    selected.setText(options[which] + "  ▾");
                }).show());
    }

    private void addTextSetting(String title, String key, String hint) {
        LinearLayout row = settingRow(title, hint);
        TextView value = text(prefs.getString(key, "").isEmpty() ? "Not set  ›" : "Configured  ›", 12, Color.WHITE, true);
        row.addView(value);
        row.setOnClickListener(v -> {
            android.widget.EditText input = new android.widget.EditText(this);
            input.setSingleLine(true);
            input.setText(prefs.getString(key, ""));
            new AlertDialog.Builder(this).setTitle(title).setView(input)
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Save", (d, w) -> {
                        prefs.edit().putString(key, input.getText().toString()).apply();
                        value.setText(input.getText().length() == 0 ? "Not set  ›" : "Configured  ›");
                    }).show();
        });
    }

    private void addButtonSetting(String title, String summary, String destination) {
        LinearLayout row = settingRow(title, summary);
        TextView arrow = text("›", 24, purple, true);
        row.addView(arrow);
        row.setOnClickListener(v -> {
            if (destination != null) showPage(destination);
            else toast("This tool will be connected in a later build.");
        });
    }

    private LinearLayout settingRow(String title, String summary) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(12), dp(9), dp(12), dp(9));
        row.setBackground(round(panel, 13, Color.rgb(43, 39, 58)));
        LinearLayout.LayoutParams outer = new LinearLayout.LayoutParams(-1, -2);
        outer.bottomMargin = dp(5);
        content.addView(row, outer);
        LinearLayout labels = new LinearLayout(this);
        labels.setOrientation(LinearLayout.VERTICAL);
        labels.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
        row.addView(labels);
        labels.addView(text(title, 13, Color.WHITE, true));
        if (summary != null && !summary.isEmpty()) {
            TextView sub = text(summary, 10, muted, false);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
            lp.topMargin = dp(3);
            labels.addView(sub, lp);
        }
        return row;
    }

    private LinearLayout cardColumn() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(16), dp(18), dp(16));
        box.setBackground(round(panel, 20, Color.rgb(45, 37, 65)));
        return box;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setBackground(round(purple, 24, 0));
        return b;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private GradientDrawable round(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
