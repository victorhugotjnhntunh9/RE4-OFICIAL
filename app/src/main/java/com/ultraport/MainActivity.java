package com.ultraport;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {
    private int page = 0;
    private boolean music = true, effects = true;
    private int selected = 0;
    private Screen screen;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        getWindow().getDecorView().setSystemUiVisibility(5894 | 1024 | 512);
        screen = new Screen();
        setContentView(screen);
    }

    private void info(String title, String msg) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(msg)
            .setPositiveButton("OK", null).show();
    }

    private void choose(int i) {
        selected = i;
        if (i == 0) info("JOGAR", "O jogo será iniciado pelo ambiente instalado no seu celular.");
        else if (i == 1) info("CARREGAR JOGO", "O carregamento será feito pelo próprio jogo (EXE).");
        else if (i == 2) { page = 1; screen.invalidate(); }
        else if (i == 3) info("CRÉDITOS", "Créditos do projeto serão adicionados aqui futuramente.");
        else new AlertDialog.Builder(this).setTitle("SAIR").setMessage("Deseja fechar o RE4 Official?")
            .setNegativeButton("CANCELAR", null).setPositiveButton("SAIR", (d,w) -> finish()).show();
    }

    private class Screen extends View {
        Paint p = new Paint(3);
        float sx, sy, scale, ox, oy;
        RectF[] hit = new RectF[8];
        String[] menu = {"JOGAR", "CARREGAR JOGO", "CONFIGURAÇÕES", "CRÉDITOS", "SAIR"};
        String[] tabs = {"ÁUDIO", "TELA", "IDIOMA"};
        Bitmap background;
        { try { background = BitmapFactory.decodeStream(getAssets().open("re4_background.webp")); } catch (Exception ignored) { background = null; } }
        Screen() { super(MainActivity.this); setLayerType(View.LAYER_TYPE_SOFTWARE, null); }
        void color(int c) { p.setColor(c); p.setShader(null); p.setStyle(Paint.Style.FILL); }
        void text(Canvas c,String s,float x,float y,float size,int col,boolean bold) {
            color(col); p.setTypeface(Typeface.create("sans-serif-condensed", bold?Typeface.BOLD:Typeface.NORMAL));
            p.setTextSize(size); c.drawText(s,x,y,p);
        }
        void round(Canvas c,float l,float t,float r,float b,float rad,int col) {
            color(col); c.drawRoundRect(l,t,r,b,rad,rad,p);
        }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();
            c.save();
            c.scale(w/960f,h/540f);
            drawBackdrop(c);
            if(page==0) drawHome(c); else drawSettings(c);
            c.restore();
        }
        void drawBackdrop(Canvas c) {
            if (background != null) {
                float scale = Math.max(960f / background.getWidth(), 540f / background.getHeight());
                float dw = background.getWidth() * scale, dh = background.getHeight() * scale;
                Rect src = new Rect(0, 0, background.getWidth(), background.getHeight());
                RectF dst = new RectF((960f-dw)/2f, (540f-dh)/2f, (960f+dw)/2f, (540f+dh)/2f);
                color(Color.WHITE);
                c.drawBitmap(background, src, dst, p);
            } else {
                p.setShader(new LinearGradient(0,0,960,540,new int[]{0xff080b10,0xff24201d,0xff090a0c},null,Shader.TileMode.CLAMP));
                c.drawRect(0,0,960,540,p); p.setShader(null);
            }
            p.setShader(new LinearGradient(0,0,500,0,0xc9000000,0x33000000,Shader.TileMode.CLAMP));
            c.drawRect(0,0,500,540,p); p.setShader(null);
            p.setShader(new LinearGradient(0,0,0,540,0x55000000,0x00000000,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
        }
        void drawHome(Canvas c) {
            // A arte enviada já contém logo, menu e painel do capítulo.
            // Mantemos a imagem intacta e criamos apenas áreas de toque invisíveis.
            float[] tops = {174f, 209f, 232f, 256f, 280f};
            for (int i=0; i<menu.length; i++) {
                hit[i] = new RectF(42f, tops[i], 390f, tops[i]+29f);
            }
        }
        void drawSettings(Canvas c) {
            p.setShader(new LinearGradient(0,0,960,0,0xf0000000,0x55000000,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
            text(c,"CONFIGURAÇÕES",42,72,30,0xffe7e2d8,true);
            text(c,"ÁUDIO",48,125,16,0xffc9a66e,true);
            String[] rows={"Música de fundo","Efeitos sonoros","Tela cheia","Idioma"};
            String[] vals={music?"ATIVADO":"DESATIVADO",effects?"ATIVADO":"DESATIVADO","ATIVADO","PORTUGUÊS"};
            for(int i=0;i<rows.length;i++) {
                float y=190+i*58; hit[i]=new RectF(42,y-30,600,y+15);
                if(selected==i) round(c,40,y-29,600,y+15,3,0x667b6960);
                text(c,rows[i],58,y,20,0xffe6e0d5,true);
                text(c,vals[i],420,y,18,0xffc9a66e,true);
                color(0xff48413a); c.drawRect(42,y+20,600,y+21,p);
            }
            text(c,"Use os itens para ajustar as opções disponíveis.",43,455,14,0xffaaa49a,false);
            hit[4]=new RectF(40,475,250,525);
            text(c,"‹  VOLTAR",48,507,17,0xffd4c5aa,true);
        }
        @Override public boolean onTouchEvent(android.view.MotionEvent e) {
            if(e.getAction()!=MotionEvent.ACTION_UP) return true;
            float x=e.getX()*960f/getWidth(), y=e.getY()*540f/getHeight();
            if(page==0) {
                for(int i=0;i<5;i++) if(hit[i]!=null&&hit[i].contains(x,y)){selected=i; invalidate(); choose(i); return true;}
            } else {
                if(hit[4]!=null&&hit[4].contains(x,y)){page=0;selected=1;invalidate();return true;}
                for(int i=0;i<4;i++) if(hit[i]!=null&&hit[i].contains(x,y)){selected=i;if(i==0)music=!music;if(i==1)effects=!effects;invalidate();return true;}
            }
            return true;
        }
    }
}