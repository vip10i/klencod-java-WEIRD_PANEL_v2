package com.dotbhai.imagesender;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 14, 27);
    private final int card = Color.rgb(20, 29, 49);
    private final int accent = Color.rgb(70, 135, 255);
    private final int muted = Color.rgb(157, 174, 199);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(0);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(28));
        scroll.addView(root);

        TextView brand = text("◆  SMART CONTROL", 12, Color.rgb(107,166,255), true);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand, matchWrap());

        TextView title = text("لوحة التحكم الذكية", 27, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tp = matchWrap(); tp.topMargin = dp(12);
        root.addView(title, tp);

        TextView sub = text("واجهة عصرية لإدارة إعدادات التطبيق", 14, muted, false);
        sub.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = matchWrap(); sp.topMargin = dp(7); sp.bottomMargin = dp(22);
        root.addView(sub, sp);

        LinearLayout hero = panel(); hero.setPadding(dp(20),dp(20),dp(20),dp(20));
        TextView badge = text("●  التطبيق يعمل محلياً", 13, Color.rgb(105,225,174), true);
        hero.addView(badge, matchWrap());
        TextView heroTitle = text("تحكّم أوضح.\nتجربة أفضل.", 25, Color.WHITE, true);
        LinearLayout.LayoutParams hp = matchWrap(); hp.topMargin=dp(14);
        hero.addView(heroTitle,hp);
        TextView heroDesc = text("كل إعدادات الواجهة في مكان واحد، مع توضيح الصلاحيات قبل استخدامها.",14,muted,false);
        LinearLayout.LayoutParams hd = matchWrap(); hd.topMargin=dp(10);
        hero.addView(heroDesc,hd);
        root.addView(hero,matchWrap());

        TextView section = text("الأقسام الرئيسية",18,Color.WHITE,true);
        LinearLayout.LayoutParams secp=matchWrap(); secp.topMargin=dp(25); secp.bottomMargin=dp(12);
        root.addView(section,secp);

        root.addView(tile("⚙","الإعدادات العامة","إعدادات التطبيق والمظهر", "الإعدادات العامة"));
        root.addView(tile("🔐","الخصوصية والأمان","مراجعة الأذونات والبيانات", "الخصوصية والأمان"));
        root.addView(tile("ℹ","حول التطبيق","معلومات الإصدار والاستخدام", "حول التطبيق"));

        TextView footer = text("تصميم إصدار 2.0  •  واجهة تجريبية",11,muted,false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp=matchWrap(); fp.topMargin=dp(22);
        root.addView(footer,fp);
        setContentView(scroll);
    }

    private View tile(String icon,String heading,String desc,String dialogTitle){
        LinearLayout box=panel(); box.setOrientation(LinearLayout.HORIZONTAL);
        box.setGravity(Gravity.CENTER_VERTICAL); box.setPadding(dp(16),dp(16),dp(16),dp(16));
        LinearLayout.LayoutParams p=matchWrap(); p.topMargin=dp(10); box.setLayoutParams(p);
        TextView symbol=text(icon,22,Color.WHITE,true); symbol.setGravity(Gravity.CENTER);
        GradientDrawable bubble=new GradientDrawable(); bubble.setColor(Color.rgb(35,58,96)); bubble.setCornerRadius(dp(15));
        symbol.setBackground(bubble); box.addView(symbol,new LinearLayout.LayoutParams(dp(52),dp(52)));
        LinearLayout labels=new LinearLayout(this); labels.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1); lp.leftMargin=dp(14); box.addView(labels,lp);
        labels.addView(text(heading,16,Color.WHITE,true),matchWrap());
        TextView detail=text(desc,12,muted,false); LinearLayout.LayoutParams dp=matchWrap(); dp.topMargin=dp(5); labels.addView(detail,dp);
        TextView arrow=text("‹",27,muted,true); box.addView(arrow);
        box.setOnClickListener(v -> showInfo(dialogTitle));
        return box;
    }

    private void showInfo(String title){
        String message;
        if(title.contains("الخصوصية")) message="لا يطلب هذا الإصدار صلاحيات حساسة ولا يجمع جهات الاتصال أو الرسائل أو سجل المكالمات أو الموقع أو محتوى الشاشة.";
        else if(title.contains("الإعدادات")) message="هذه واجهة إعدادات تجريبية. يمكن إضافة إعدادات مرئية وآمنة لاحقاً حسب وظيفة التطبيق المطلوبة.";
        else message="لوحة التحكم الذكية\nالإصدار 2.0\nواجهة محلية تجريبية.";
        new AlertDialog.Builder(this).setTitle(title).setMessage(message).setPositiveButton("حسناً",(d,w)->d.dismiss()).show();
    }
    private LinearLayout panel(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); GradientDrawable d=new GradientDrawable(); d.setColor(card); d.setCornerRadius(dp(20)); l.setBackground(d); return l; }
    private TextView text(String s,int size,int color,boolean bold){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); t.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL); return t; }
    private LinearLayout.LayoutParams matchWrap(){return new LinearLayout.LayoutParams(-1,-2);}
    private int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
}