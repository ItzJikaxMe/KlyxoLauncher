package com.klyxo.launcher;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(12, 12, 18);
    private final int panel = Color.rgb(22, 21, 31);
    private final int purple = Color.rgb(133, 48, 239);
    private final int muted = Color.rgb(164, 160, 184);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        setContentView(buildScreen());
    }

    private View buildScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setBackgroundColor(bg);

        LinearLayout sidebar = new LinearLayout(this);
        sidebar.setOrientation(LinearLayout.VERTICAL);
        sidebar.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        sidebar.setPadding(dp(8), dp(12), dp(8), dp(8));
        sidebar.setBackgroundColor(Color.rgb(15, 14, 21));
        root.addView(sidebar, new LinearLayout.LayoutParams(dp(76), -1));

        TextView logo = text("K", 30, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(round(purple, 20, 0));
        sidebar.addView(logo, new LinearLayout.LayoutParams(dp(54), dp(54)));
        addNav(sidebar, "⌂", "Home", true);
        addNav(sidebar, "▤", "Versions", false);
        addNav(sidebar, "♧", "Mods", false);
        addNav(sidebar, "✚", "Add-ons", false);
        addNav(sidebar, "▦", "Packs", false);
        addNav(sidebar, "☼", "Shaders", false);
        addNav(sidebar, "♟", "Skins", false);
        addNav(sidebar, "⚙", "Settings", false);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        root.addView(main, new LinearLayout.LayoutParams(0, -1, 1));

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.setPadding(dp(18), dp(8), dp(18), dp(8));
        top.setBackgroundColor(Color.rgb(15, 14, 22));
        main.addView(top, new LinearLayout.LayoutParams(-1, dp(66)));
        top.addView(chip("◆  1.21.11"), weight());
        top.addView(chip("▣  Background"), weight());
        top.addView(chip("♟  Import skin"), weight());
        top.addView(chip("⚙"), new LinearLayout.LayoutParams(dp(54), dp(42)));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.HORIZONTAL);
        content.setGravity(Gravity.CENTER_VERTICAL);
        content.setPadding(dp(22), dp(18), dp(22), dp(18));
        content.setBackground(round(Color.rgb(19, 18, 29), 22, Color.rgb(45, 37, 65)));
        LinearLayout.LayoutParams contentLp = new LinearLayout.LayoutParams(-1, 0, 1);
        contentLp.setMargins(dp(8), dp(8), dp(8), dp(8));
        main.addView(content, contentLp);

        LinearLayout preview = new LinearLayout(this);
        preview.setOrientation(LinearLayout.VERTICAL);
        preview.setGravity(Gravity.CENTER);
        content.addView(preview, new LinearLayout.LayoutParams(0, -1, 1));

        TextView customize = text("Customize\nyour skin", 18, Color.WHITE, true);
        customize.setGravity(Gravity.TOP | Gravity.LEFT);
        preview.addView(customize, new LinearLayout.LayoutParams(-1, dp(62)));

        TextView welcome = text("Welcome to Klyxo Launcher", 16, Color.WHITE, true);
        welcome.setGravity(Gravity.CENTER);
        welcome.setPadding(dp(16), dp(8), dp(16), dp(8));
        welcome.setBackground(round(Color.rgb(23, 20, 35), 28, purple));
        preview.addView(welcome, new LinearLayout.LayoutParams(-2, dp(44)));

        TextView avatar = text("🧍🏻", 90, Color.WHITE, true);
        avatar.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams avatarLp = new LinearLayout.LayoutParams(-1, 0, 1);
        avatarLp.topMargin = dp(10);
        preview.addView(avatar, avatarLp);

        TextView player = text("NOTYPA", 14, Color.WHITE, true);
        player.setGravity(Gravity.CENTER);
        player.setBackground(round(panel, 24, Color.rgb(55, 42, 83)));
        preview.addView(player, new LinearLayout.LayoutParams(dp(132), dp(38)));

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.VERTICAL);
        actions.setGravity(Gravity.CENTER);
        content.addView(actions, new LinearLayout.LayoutParams(dp(210), -1));

        TextView quick = text("QUICK ACTIONS", 14, muted, true);
        quick.setGravity(Gravity.CENTER);
        actions.addView(quick, new LinearLayout.LayoutParams(-1, dp(42)));

        TextView launch = text("▶   LAUNCH   ›", 21, Color.WHITE, true);
        launch.setGravity(Gravity.CENTER);
        launch.setBackground(round(purple, 28, 0));
        actions.addView(launch, new LinearLayout.LayoutParams(-1, dp(66)));
        launch.setOnClickListener(v -> Toast.makeText(this, "Game launch will be connected next", Toast.LENGTH_SHORT).show());

        TextView version = text("◇   Select Version   ▾", 14, Color.WHITE, false);
        version.setGravity(Gravity.CENTER);
        version.setBackground(round(panel, 26, Color.rgb(55, 48, 70)));
        LinearLayout.LayoutParams versionLp = new LinearLayout.LayoutParams(-1, dp(54));
        versionLp.topMargin = dp(12);
        actions.addView(version, versionLp);
        version.setOnClickListener(v -> Toast.makeText(this, "Version selector will be added next", Toast.LENGTH_SHORT).show());

        return root;
    }

    private void addNav(LinearLayout parent, String icon, String label, boolean selected) {
        TextView item = text(icon + "\n" + label, 15, selected ? Color.WHITE : muted, selected);
        item.setGravity(Gravity.CENTER);
        item.setBackground(round(selected ? Color.rgb(87, 31, 157) : Color.TRANSPARENT, 17,
                selected ? purple : 0));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(64));
        lp.topMargin = dp(7);
        parent.addView(item, lp);
        item.setOnClickListener(v -> Toast.makeText(this, label, Toast.LENGTH_SHORT).show());
    }

    private TextView chip(String label) {
        TextView t = text(label, 14, Color.WHITE, false);
        t.setGravity(Gravity.CENTER);
        t.setBackground(round(panel, 24, Color.rgb(43, 39, 58)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(44), 1);
        lp.setMargins(dp(4), 0, dp(4), 0);
        return t;
    }

    private LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(44), 1);
        lp.setMargins(dp(4), 0, dp(4), 0);
        return lp;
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
}
