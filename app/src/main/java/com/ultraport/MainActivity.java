package com.ultraport;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    int bg = Color.rgb(12,12,15);
    int panel = Color.rgb(27,25,27);
    int red = Color.rgb(155,25,32);
    int gold = Color.rgb(190,157,93);
    int white = Color.WHITE;
    LinearLayout root, content;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    TextView button(String s) {
        TextView t = text(s, 15, white, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(18,16,18,16);
        t.setBackground(shape(red, 16));
        return t;
    }

    void addCard(String title, String subtitle) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(1);
        card.setPadding(18,16,18,16);
        card.setBackground(shape(panel, 18));
        TextView a = text(title,18,gold,true);
        TextView b = text(subtitle,13,white,false);
        card.addView(a);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,0,0,12);
        card.addView(b);
        content.addView(card,p);
    }

    void home() {
        content.removeAllViews();
        addCard("RESIDENT EVIL 4","REMAKE • ANDROID EDITION");
        TextView hero = text("LEON S. KENNEDY\n\nA missão começa aqui.",25,white,true);
        hero.setGravity(Gravity.CENTER);
        hero.setPadding(12,45,12,45);
        hero.setBackground(shape(Color.rgb(48,18,22),20));
        content.addView(hero);
        Space gap = new Space(this);
        content.addView(gap,new LinearLayout.LayoutParams(1,18));
        TextView launch = button("ABRIR BIBLIOTECA");
        content.addView(launch);
        launch.setOnClickListener(v -> games());
        addCard("STATUS DO SISTEMA","RE4 Official iniciado • Interface carregada");
        addCard("DESEMPENHO","Monitoramento e perfis serão implementados nas próximas versões.");
    }

    void games() {
        content.removeAllViews();
        addCard("BIBLIOTECA","Seus jogos");
        addCard("RESIDENT EVIL 4 REMAKE","Jogo principal • Arquivos ainda não configurados");
        addCard("EXECUÇÃO","O suporte para executar jogos de PC ainda será desenvolvido.");
    }

    void settings() {
        content.removeAllViews();
        addCard("CONFIGURAÇÕES","Personalize sua experiência");
        addCard("PERFIL GRÁFICO","Economia • Equilibrado • Desempenho");
        addCard("RESOLUÇÃO","Configuração visual disponível futuramente");
        addCard("MONITORAMENTO","FPS • RAM • Temperatura");
        addCard("AVISO","Os ajustes desta versão são apenas interface. Ainda não alteram o desempenho de jogos.");
    }

    void nav(String name, Runnable action) {
        TextView b = text(name,12,white,true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(8,17,8,17);
        b.setBackground(shape(Color.rgb(35,30,32),12));
        b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0,-2,1);
        p.setMargins(3,0,3,0);
        root.addView(b,p);
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(16,18,16,12);
        root.setBackgroundColor(bg);

        TextView header = text("RE4 OFFICIAL",25,gold,true);
        root.addView(header);
        TextView edition = text("RESIDENT EVIL 4 REMAKE",11,white,true);
        root.addView(edition);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(1);
        content.setPadding(0,20,0,20);
        scroll.addView(content);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(0);
        root.addView(bottom);
        nav("INÍCIO", () -> home());
        nav("JOGOS", () -> games());
        nav("AJUSTES", () -> settings());

        setContentView(root);
        home();
    }
}
