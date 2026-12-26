package com.salman.prankmalfunction;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

/** Clearly disclosed visual-only demonstration; no Android system controls are intercepted. */
public class MainActivity extends Activity {
    private static final long DURATION_MS = 120000L;
    private static final String PARENT_PIN = "2468";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long startedAt;
    private TextView percentText, statusText, timeText;
    private ProgressRing ring;

    private final Runnable ticker = new Runnable() {
        @Override public void run() {
            long elapsed = Math.max(0L, System.currentTimeMillis() - startedAt);
            long left = Math.max(0L, DURATION_MS - elapsed);
            int progress = (int)Math.min(100L, elapsed * 100L / DURATION_MS);
            if (progress > 92 && left > 0) progress = 92 + (int)((elapsed / 1700L) % 7L);
            percentText.setText(progress + "%");
            ring.setProgress(progress);
            ring.invalidate();
            timeText.setText(String.format(Locale.getDefault(),
                "Demo ends automatically in %02d:%02d", left / 60000L, (left / 1000L) % 60L));
            statusText.setText(statusFor(elapsed));
            if (left == 0L) showCompletion(); else handler.postDelayed(this, 350L);
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        showUpdateDemo();
    }

    private String statusFor(long elapsed) {
        if (elapsed < 18000L) return "Preparing the demonstration…";
        if (elapsed < 42000L) return "Checking simulated update package…";
        if (elapsed < 72000L) return "Verifying demonstration files…";
        if (elapsed < 98000L) return "Applying visual effects…";
        return "Finishing the demonstration…";
    }

    private int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, float size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        return t;
    }

    private void showUpdateDemo() {
        startedAt = System.currentTimeMillis();
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(24), dp(22), dp(24), dp(18));
        root.setBackgroundColor(Color.rgb(18, 20, 24));

        TextView brand = text("ANDROID UPDATE EXPERIENCE  •  DEMO", 11, 0xFFB8C7D9);
        brand.setGravity(Gravity.CENTER);
        brand.setLetterSpacing(0.08f);
        root.addView(brand, new LinearLayout.LayoutParams(-1, dp(32)));

        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(1, 0, 0.45f));
        ring = new ProgressRing();
        root.addView(ring, new LinearLayout.LayoutParams(dp(154), dp(154)));

        percentText = text("0%", 31, Color.WHITE);
        percentText.setGravity(Gravity.CENTER);
        percentText.setPadding(0, dp(20), 0, dp(8));
        root.addView(percentText);

        TextView title = text("Installing system update", 20, Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(8), 0, dp(8));
        root.addView(title);

        statusText = text("Preparing the demonstration…", 14, 0xFFB8C0CC);
        statusText.setGravity(Gravity.CENTER);
        root.addView(statusText);

        TextView detail = text("Your phone will remain usable. This is a visual-only demo.", 12, 0xFF9AA4B2);
        detail.setGravity(Gravity.CENTER);
        detail.setPadding(0, dp(18), 0, dp(10));
        root.addView(detail);

        View flexible = new View(this);
        root.addView(flexible, new LinearLayout.LayoutParams(1, 0, 0.55f));

        timeText = text("", 12, 0xFFB8C7D9);
        timeText.setGravity(Gravity.CENTER);
        timeText.setPadding(0, dp(8), 0, dp(12));
        root.addView(timeText);

        TextView disclosure = text("SIMULATION • NOT A REAL ANDROID UPDATE", 11, 0xFFFFD27A);
        disclosure.setGravity(Gravity.CENTER);
        disclosure.setPadding(dp(6), dp(8), dp(6), dp(8));
        disclosure.setBackgroundColor(0xFF34302A);
        root.addView(disclosure, new LinearLayout.LayoutParams(-1, -2));

        Button exit = new Button(this);
        exit.setText("PARENT EXIT");
        exit.setOnClickListener(v -> askForPin());
        LinearLayout.LayoutParams exitParams = new LinearLayout.LayoutParams(-1, -2);
        exitParams.topMargin = dp(10);
        root.addView(exit, exitParams);

        setContentView(root);
        handler.removeCallbacks(ticker);
        ticker.run();
    }

    private void showCompletion() {
        handler.removeCallbacks(ticker);
        new AlertDialog.Builder(this)
            .setTitle("Demo complete")
            .setMessage("The visual update demonstration has finished. No system update was installed and no phone data or settings were changed.")
            .setCancelable(false)
            .setPositiveButton("Done", (d, w) -> finish())
            .show();
    }

    private void askForPin() {
        EditText input = new EditText(this);
        input.setHint("Parent PIN");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        new AlertDialog.Builder(this)
            .setTitle("Parent-controlled exit")
            .setMessage("Enter the parent PIN to end the demonstration.")
            .setView(input)
            .setNegativeButton("Cancel", (d, w) -> d.dismiss())
            .setPositiveButton("Exit", (d, w) -> {
                if (PARENT_PIN.equals(input.getText().toString())) finish();
                else new AlertDialog.Builder(this)
                    .setMessage("Incorrect PIN. The demo will still end automatically.")
                    .setPositiveButton("OK", null).show();
            }).show();
    }

    @Override protected void onDestroy() {
        handler.removeCallbacks(ticker);
        super.onDestroy();
    }

    private class ProgressRing extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private int progress;
        ProgressRing() { super(MainActivity.this); }
        void setProgress(int value) { progress = Math.max(0, Math.min(100, value)); }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float stroke = dp(7), pad = stroke + dp(4);
            float size = Math.min(getWidth(), getHeight());
            float left = (getWidth() - size) / 2f + pad;
            float top = (getHeight() - size) / 2f + pad;
            float right = (getWidth() + size) / 2f - pad;
            float bottom = (getHeight() + size) / 2f - pad;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(stroke);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setColor(0xFF39424E);
            canvas.drawArc(left, top, right, bottom, -90, 360, false, paint);
            paint.setColor(0xFF8AB4F8);
            canvas.drawArc(left, top, right, bottom, -90, 360f * progress / 100f, false, paint);
            paint.setStyle(Paint.Style.FILL);
        }
    }
}