package com.ultraport;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(8, 9, 11);
    private final int panel = Color.rgb(19, 20, 22);
    private final int red = Color.rgb(132, 20, 25);
    private final int gold = Color.rgb(190, 158, 99);
    private final int ivory = Color.rgb(226, 221, 207);
    private LinearLayout root, menu, hero, details;
    private int selected = 0;

    private GradientDrawable gradient(int top, int bottom, int radius) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{top, bottom});
        d.setCornerRadius(radius);
        d.setStroke(1, Color.rgb(65, 55, 47));
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        if (bold) t.setTypeface(Typeface.create("sans-serif-condensed", Typeface.BOLD));
        else t.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    private void space(LinearLayout parent, int height) {
        parent.addView(new View(this), lp(1, height));
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        buildShell();
        showPage(0);
    }

    private void buildShell() {
        root = column();
        root.setPadding(26, 15, 26, 13);
        root.setBackground(gradient(Color.rgb(25, 22, 20), bg, 0));

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = label("RESIDENT EVIL", 17, ivory, true);
        TextView number = label("  4", 25, gold, true);
        header.addView(logo);
        header.addView(number);
        View spacer = new View(this);
        header.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1));
        TextView edition = label("RE4 OFFICIAL  •  FAN PROJECT", 10, gold, true);
        header.addView(edition);
        root.addView(header, lp(-1, 38));

        View line = new View(this);
        line.setBackgroundColor(Color.rgb(91, 69, 48));
        root.addView(line, lp(-1, 1));

        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.HORIZONTAL);
        body.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(-1, 0, 1);
        bodyParams.topMargin = 12;
        bodyParams.bottomMargin = 10;
        root.addView(body, bodyParams);

        menu = column();
        menu.setPadding(0, 8, 14, 8);
        body.addView(menu, new LinearLayout.LayoutParams(0, -1, 0.85f));

        hero = column();
        hero.setGravity(Gravity.BOTTOM);
        hero.setPadding(24, 20, 24, 20);
        hero.setBackground(gradient(Color.rgb(65, 37, 31), Color.rgb(14, 13, 14), 4));
        LinearLayout.LayoutParams heroParams = new LinearLayout.LayoutParams(0, -1, 2.15f);
        heroParams.leftMargin = 8;
        body.addView(hero, heroParams);

        LinearLayout footer = new LinearLayout(this);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        TextView left = label("UMA NOITE. UMA MISSÃO. SOBREVIVA.", 9, Color.GRAY, true);
        footer.addView(left);
        View push = new View(this);
        footer.addView(push, new LinearLayout.LayoutParams(0, 1, 1));
        footer.addView(label("INTERFACE DEMONSTRATIVA  •  v0.2", 9, Color.GRAY, false));
        root.addView(footer, lp(-1, 20));
        setContentView(root);
    }

    private void addMenuItem(String title, int index) {
        TextView item = label(title, 14, index == selected ? ivory : Color.rgb(145, 139, 128), true);
        item.setPadding(15, 0, 8, 0);
        item.setBackground(index == selected
                ? gradient(Color.rgb(105, 27, 29), red, 3)
                : gradient(Color.rgb(27, 26, 25), Color.rgb(14, 14, 15), 3));
        LinearLayout.LayoutParams p = lp(-1, 43);
        p.bottomMargin = 7;
        menu.addView(item, p);
        item.setOnClickListener(v -> showPage(index));
    }

    private void showPage(int page) {
        selected = page;
        menu.removeAllViews();
        String[] names = {"CONTINUAR", "NOVA JORNADA", "CAPÍTULOS", "EXTRAS", "CONFIGURAÇÕES"};
        for (int i = 0; i < names.length; i++) addMenuItem(names[i], i);

        hero.removeAllViews();
        if (page == 0) {
            hero.addView(label("CAPÍTULO 01", 10, gold, true));
            space(hero, 5);
            hero.addView(label("MISIÓN\nEN EL PUEBLO", 29, ivory, true));
            space(hero, 7);
            hero.addView(label("Seis anos após o incidente de Raccoon City,\nLeon S. Kennedy recebe uma nova missão.", 12,
                    Color.rgb(202, 195, 180), false));
            space(hero, 18);
            addAction("  INICIAR  ", () -> showInfo("DEMONSTRAÇÃO", "A tela de campanha será implementada na próxima etapa."));
        } else if (page == 1) {
            hero.addView(label("NOVA JORNADA", 10, gold, true));
            space(hero, 8);
            hero.addView(label("UMA NOVA\nMISSÃO", 30, ivory, true));
            space(hero, 8);
            hero.addView(label("Comece uma experiência de menu inspirada no survival horror.", 12, Color.LTGRAY, false));
            space(hero, 18);
            addAction("  COMEÇAR  ", () -> showInfo("NOVA JORNADA", "A campanha ainda não está conectada ao jogo original."));
        } else if (page == 2) {
            hero.addView(label("SELEÇÃO DE CAPÍTULO", 10, gold, true));
            space(hero, 10);
            hero.addView(label("01  •  O VILAREJO", 18, ivory, true));
            hero.addView(label("02  •  O LAGO\n03  •  O CASTELO\n04  •  A ILHA", 13, Color.LTGRAY, false));
            space(hero, 15);
            hero.addView(label("Capítulos ilustrativos — conteúdo jogável não incluído.", 10, Color.GRAY, false));
        } else if (page == 3) {
            hero.addView(label("CONTEÚDO EXTRA", 10, gold, true));
            space(hero, 10);
            hero.addView(label("GALERIA\nARQUIVOS\nTRILHA SONORA", 21, ivory, true));
            space(hero, 12);
            hero.addView(label("Área reservada para extras e materiais originais do projeto.", 11, Color.LTGRAY, false));
        } else {
            hero.addView(label("CONFIGURAÇÕES", 10, gold, true));
            space(hero, 10);
            hero.addView(label("TELA  •  ÁUDIO  •  IDIOMA", 20, ivory, true));
            space(hero, 10);
            hero.addView(label("Orientação: paisagem\nTema: escuro cinematográfico\nVersão: interface demonstrativa", 12, Color.LTGRAY, false));
            space(hero, 12);
            addAction("  SOBRE O PROJETO  ", () -> showInfo("RE4 OFFICIAL", "Projeto de fã, não oficial e não afiliado à Capcom. Esta versão é somente uma interface."));
        }
        space(hero, 10);
        TextView foot = label("LEON S. KENNEDY     /     RESIDENT EVIL 4", 9, gold, true);
        hero.addView(foot);
    }

    private void addAction(String title, Runnable action) {
        TextView b = label(title, 13, ivory, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(18, 12, 18, 12);
        b.setBackground(gradient(red, Color.rgb(65, 14, 18), 3));
        LinearLayout.LayoutParams p = lp(-2, 44);
        p.topMargin = 3;
        hero.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    private void showInfo(String title, String message) {
        new android.app.AlertDialog.Builder(this)
                .setTitle(title).setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
