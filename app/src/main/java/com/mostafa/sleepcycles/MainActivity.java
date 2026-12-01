package com.mostafa.sleepcycles;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    TimePicker picker;
    TextView out;

    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Sleep Calculator", "حاسبة النوم"));
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        sv.addView(root);
        TextView title = new TextView(this);
        title.setText(t("Sleep Calculator", "حاسبة النوم"));
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView lbl = new TextView(this);
        lbl.setText(t("I want to wake up at:", "عايز أصحى الساعة:"));
        lbl.setPadding(0, dp(12), 0, 0);
        root.addView(lbl);
        picker = new TimePicker(this);
        picker.setIs24HourView(true);
        picker.setCurrentHour(7);
        picker.setCurrentMinute(0);
        root.addView(picker);
        Button bed = new Button(this);
        bed.setText(t("When should I sleep?", "أنام امتى؟"));
        bed.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { bedtimes(); }
        });
        root.addView(bed);
        Button now = new Button(this);
        now.setText(t("I sleep now: when to wake?", "هنام دلوقتي: أصحى امتى؟"));
        now.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { wakeTimes(); }
        });
        root.addView(now);
        out = new TextView(this);
        out.setTextSize(20);
        out.setPadding(0, dp(16), 0, 0);
        root.addView(out);
        TextView note = new TextView(this);
        note.setText(t("Rough estimate: 90-minute cycles plus 15 minutes to fall asleep. General information, not medical advice.", "تقدير تقريبي: دورات نوم 90 دقيقة مع 15 دقيقة لحد ما تنام. معلومة عامة مش نصيحة طبية."));
        note.setTextSize(13);
        note.setPadding(0, dp(16), 0, 0);
        root.addView(note);
        setContentView(sv);
    }

    String fmt(int total) {
        int m = ((total % 1440) + 1440) % 1440;
        return String.format(Locale.US, "%02d:%02d", m / 60, m % 60);
    }

    String hours(int cycles) {
        int mins = cycles * 90;
        return (mins / 60) + (mins % 2 == 0 && mins % 60 == 30 ? ".5" : "");
    }

    void bedtimes() {
        int wake = picker.getCurrentHour() * 60 + picker.getCurrentMinute();
        StringBuilder sb = new StringBuilder(t("Go to bed at:\n", "نام الساعة:\n"));
        for (int c = 6; c >= 3; c--) {
            sb.append(fmt(wake - c * 90 - 15)).append("   (").append(c).append(t(" cycles, ", " دورات، ")).append(hours(c)).append(t(" h)", " ساعة)")).append("\n");
        }
        out.setText(sb.toString());
    }

    void wakeTimes() {
        Calendar cal = Calendar.getInstance();
        int now = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE);
        StringBuilder sb = new StringBuilder(t("If you fall asleep now, wake at:\n", "لو نمت دلوقتي، اصحى الساعة:\n"));
        for (int c = 3; c <= 6; c++) {
            sb.append(fmt(now + 15 + c * 90)).append("   (").append(c).append(t(" cycles, ", " دورات، ")).append(hours(c)).append(t(" h)", " ساعة)")).append("\n");
        }
        out.setText(sb.toString());
    }
}
