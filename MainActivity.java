package com.flaw.fpsbooster;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Display;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import java.util.Locale;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends Activity {
    private final int BG=Color.rgb(7,13,24), PANEL=Color.rgb(15,27,45), BLUE=Color.rgb(39,200,255);
    private TextView status;
    public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll=new ScrollView(this); LinearLayout page=new LinearLayout(this); page.setOrientation(1); page.setPadding(dp(20),dp(24),dp(20),dp(28)); page.setBackgroundColor(BG); scroll.addView(page);
        page.addView(txt("FLAW",34,BLUE,true)); page.addView(txt("FPS BOOSTER PRO",20,Color.WHITE,true));
        TextView sub=txt("ALL ANDROID • NO ROOT",12,BLUE,true); sub.setPadding(0,dp(4),0,dp(18)); page.addView(sub);
        status=txt(deviceSummary(),14,Color.WHITE,false); card(page,status);
        TextView heading=txt("DISPLAY REFRESH RATE",15,BLUE,true); heading.setPadding(0,dp(18),0,dp(8)); page.addView(heading); card(page,txt(getDisplayModes(),14,Color.WHITE,false));
        Button settings=btn("BUKA PENGATURAN LAYAR"); settings.setOnClickListener(v->{try{startActivity(new Intent(Settings.ACTION_DISPLAY_SETTINGS));}catch(Exception e){startActivity(new Intent(Settings.ACTION_SETTINGS));}}); page.addView(settings);
        TextView games=txt("GAME",15,BLUE,true); games.setPadding(0,dp(20),0,dp(8)); page.addView(games);
        Button ff=btn("BUKA FREE FIRE"); ff.setOnClickListener(v->launch("com.dts.freefireth")); page.addView(ff);
        Button ffm=btn("BUKA FREE FIRE MAX"); ffm.setOnClickListener(v->launch("com.dts.freefiremax")); page.addView(ffm);
        Button check=btn("CEK ULANG PERANGKAT"); check.setOnClickListener(v->status.setText(deviceSummary())); page.addView(check);
        TextView note=txt("PENTING: Aplikasi ini tidak mengubah file Free Fire, tidak melewati whitelist FPS, dan tidak memaksa 120/144 FPS. Angka refresh rate layar bukan jaminan FPS di dalam game. FPS bergantung pada dukungan game, layar, chipset, driver, dan sistem Android.",12,Color.rgb(190,205,222),false); note.setPadding(0,dp(18),0,0); page.addView(note); setContentView(scroll);
    }
    private String deviceSummary(){Display d=getWindowManager().getDefaultDisplay(); return "PERANGKAT: "+android.os.Build.MANUFACTURER+" "+android.os.Build.MODEL+"\nANDROID: "+android.os.Build.VERSION.RELEASE+"\nREFRESH RATE AKTIF: "+String.format(Locale.US,"%.0f Hz",d.getRefreshRate());}
    private String getDisplayModes(){if(android.os.Build.VERSION.SDK_INT<23)return "Mode layar tidak tersedia."; Display d=getWindowManager().getDefaultDisplay(); Set<String> seen=new HashSet<>(); StringBuilder s=new StringBuilder("Mode layar yang dilaporkan perangkat:\n"); for(Display.Mode m:d.getSupportedModes()){String line=String.format(Locale.US,"• %dx%d @ %.0f Hz",m.getPhysicalWidth(),m.getPhysicalHeight(),m.getRefreshRate()); if(seen.add(line))s.append(line).append('\n');} return s.append("\nMode layar tinggi tidak otomatis berarti game menyediakan FPS yang sama.").toString();}
    private void launch(String pkg){Intent i=getPackageManager().getLaunchIntentForPackage(pkg); if(i!=null)startActivity(i); else status.setText("Game belum terdeteksi. Instal dari toko aplikasi resmi.");}
    private void card(LinearLayout p,TextView t){LinearLayout box=new LinearLayout(this);box.setPadding(dp(16),dp(14),dp(16),dp(14));GradientDrawable bg=new GradientDrawable();bg.setColor(PANEL);bg.setCornerRadius(dp(14));bg.setStroke(dp(1),Color.rgb(25,105,145));box.setBackground(bg);box.addView(t);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=dp(8);p.addView(box,lp);}
    private TextView txt(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);t.setLineSpacing(dp(3),1f);return t;}
    private Button btn(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setTextSize(13);b.setAllCaps(false);GradientDrawable bg=new GradientDrawable();bg.setColor(Color.rgb(10,75,110));bg.setCornerRadius(dp(12));bg.setStroke(dp(1),BLUE);b.setBackground(bg);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(52));lp.topMargin=dp(7);b.setLayoutParams(lp);return b;}
    private int dp(int x){return (int)(x*getResources().getDisplayMetrics().density+0.5f);}
}
