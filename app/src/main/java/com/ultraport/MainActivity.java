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
        if (i == 0) info("JOGAR", "A integração com o GameHub será adicionada na próxima etapa. O jogo será iniciado pelo ambiente instalado no seu celular.");
        else if (i == 1) { page = 1; screen.invalidate(); }
        else if (i == 2) info("CRÉDITOS", "Créditos do projeto serão adicionados aqui futuramente.");
        else new AlertDialog.Builder(this).setTitle("SAIR").setMessage("Deseja fechar o RE4 Official?")
            .setNegativeButton("CANCELAR", null).setPositiveButton("SAIR", (d,w) -> finish()).show();
    }

    private class Screen extends View {
        Paint p = new Paint(3);
        float sx, sy, scale, ox, oy;
        RectF[] hit = new RectF[8];
        String[] menu = {"JOGAR", "CONFIGURAÇÕES", "CRÉDITOS", "SAIR"};
        String[] tabs = {"ÁUDIO", "TELA", "IDIOMA"};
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
            p.setShader(new LinearGradient(0,0,960,540,new int[]{0xff080b10,0xff24201d,0xff090a0c},null,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
            // distant cold light and warm atmosphere
            p.setShader(new RadialGradient(760,220,370,new int[]{0x665d4934,0x22231c18,0x00000000},null,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
            // subtle vertical wall / cinematic texture
            color(0x223f454a);
            for(int x=430;x<960;x+=74) c.drawRect(x,0,x+1,540,p);
            // Leon-inspired silhouette on the right, integrated into the background
            Path coat=new Path();
            coat.moveTo(555,540); coat.cubicTo(560,430,590,360,650,330);
            coat.cubicTo(700,300,810,300,880,355); coat.cubicTo(925,395,940,470,960,540); coat.close();
            p.setShader(new LinearGradient(610,320,910,540,new int[]{0xff24272a,0xff101316,0xff050608},null,Shader.TileMode.CLAMP));
            c.drawPath(coat,p); p.setShader(null);
            // neck and face profile
            color(0xffb18b70); c.drawRoundRect(720,245,790,365,28,28,p);
            Path face=new Path(); face.moveTo(700,95); face.cubicTo(730,50,820,60,844,125);
            face.cubicTo(860,170,840,230,805,270); face.cubicTo(785,295,750,280,730,250);
            face.cubicTo(700,215,685,150,700,95); face.close();
            p.setShader(new LinearGradient(700,90,850,280,new int[]{0xffd0ad8c,0xff9b725c,0xff60473d},null,Shader.TileMode.CLAMP));
            c.drawPath(face,p); p.setShader(null);
            // hair swept over forehead
            Path hair=new Path(); hair.moveTo(682,180); hair.cubicTo(665,70,730,25,805,48);
            hair.cubicTo(875,55,882,125,842,168); hair.cubicTo(825,135,800,117,774,110);
            hair.cubicTo(750,155,720,190,682,205); hair.close();
            p.setShader(new LinearGradient(680,45,850,205,new int[]{0xffb99a70,0xff4b4037,0xff17191c},null,Shader.TileMode.CLAMP));
            c.drawPath(hair,p); p.setShader(null);
            // jacket collar and shoulder seams
            Path collar=new Path(); collar.moveTo(675,300); collar.lineTo(735,275); collar.lineTo(785,350);
            collar.lineTo(745,420); collar.close(); color(0xff37383a); c.drawPath(collar,p);
            color(0xff55504a); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(3);
            c.drawLine(735,300,790,410,p); p.setStyle(Paint.Style.FILL);
            // vignette
            p.setShader(new LinearGradient(0,0,540,0,new int[]{0xf0000000,0x99000000,0x00000000},null,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
            p.setShader(new LinearGradient(0,0,0,540,0x66000000,0x00000000,Shader.TileMode.CLAMP));
            c.drawRect(0,0,960,540,p); p.setShader(null);
        }
        void drawHome(Canvas c) {
            // left translucent menu plate
            p.setShader(new LinearGradient(0,0,440,0,0xdd050608,0x55050608,Shader.TileMode.CLAMP));
            c.drawRect(0,0,470,540,p); p.setShader(null);
            text(c,"RESIDENT",44,105,43,0xffe7e4dc,true);
            text(c,"EVIL",213,105,43,0xffa92c2e,true);
            text(c,"4",310,105,48,0xffe7e4dc,true);
            text(c,"R E M A K E",48,130,12,0xffaaa59b,false);
            color(0xff8d2629); c.drawRect(45,151,354,153,p);
            for(int i=0;i<menu.length;i++) {
                float y=205+i*58;
                hit[i]=new RectF(38,y-30,420,y+15);
                if(i==selected) {
                    p.setShader(new LinearGradient(38,y-28,420,y+15,0x99d7d3cb,0x00ffffff,Shader.TileMode.CLAMP));
                    c.drawRoundRect(hit[i],2,2,p); p.setShader(null);
                    color(0xffb52b2d); c.drawRect(39,y-28,43,y+14,p);
                    text(c,menu[i],62,y,23,0xffffffff,true);
                } else text(c,menu[i],62,y,21,0xffc3c0b8,true);
            }
            text(c,"▲  ▼  SELECIONAR     ENTER  CONFIRMAR",45,492,11,0xffaaa69d,false);
            text(c,"RE4 OFFICIAL  •  FAN PROJECT",45,520,10,0xffa78d67,true);
            text(c,"RESIDENT EVIL 4",700,510,12,0x88ffffff,true);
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
                for(int i=0;i<4;i++) if(hit[i]!=null&&hit[i].contains(x,y)){selected=i; invalidate(); choose(i); return true;}
            } else {
                if(hit[4]!=null&&hit[4].contains(x,y)){page=0;selected=1;invalidate();return true;}
                for(int i=0;i<4;i++) if(hit[i]!=null&&hit[i].contains(x,y)){selected=i;if(i==0)music=!music;if(i==1)effects=!effects;invalidate();return true;}
            }
            return true;
        }
    }
}