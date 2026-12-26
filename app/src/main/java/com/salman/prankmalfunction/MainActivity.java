package com.salman.prankmalfunction;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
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
import java.util.Random;

/** A harmless, clearly labelled visual-only malfunction simulation. */
public class MainActivity extends Activity {
    private static final int DURATION_MS = 120_000;
    // Change this value before building if you want a different parent exit PIN.
    private static final String PARENT_PIN = "2468";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private long endAt;
    private TextView timer;
    private GlitchView effect;
    private final Runnable ticker = new Runnable() {
        @Override public void run() {
            long left = Math.max(0, endAt - System.currentTimeMillis());
            if (timer != null) timer.setText(String.format(Locale.getDefault(), "AUTO-EXIT IN  %02d:%02d", left / 60000, (left / 1000) % 60));
            if (left == 0) finish(); else handler.postDelayed(this, 250);
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        showSimulation();
    }

    private void showSimulation() {
        endAt = System.currentTimeMillis() + DURATION_MS;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(22, 24, 22, 20);
        root.setBackgroundColor(Color.rgb(12, 15, 23));

        TextView label = new TextView(this);
        label.setText("⚠  PRANK SIMULATION — NOT A REAL FAULT");
        label.setTextColor(Color.WHITE);
        label.setTextSize(14);
        label.setGravity(Gravity.CENTER);
        label.setPadding(8, 12, 8, 12);
        label.setBackgroundColor(Color.rgb(25, 105, 72));
        root.addView(label, new LinearLayout.LayoutParams(-1, -2));

        TextView heading = new TextView(this);
        heading.setText("DISPLAY DIAGNOSTIC");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(23);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(0, 26, 0, 8);
        root.addView(heading);

        TextView sub = new TextView(this);
        sub.setText("Visual glitch effect • Your phone is safe");
        sub.setTextColor(Color.LTGRAY);
        sub.setTextSize(13);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        effect = new GlitchView();
        LinearLayout.LayoutParams effectParams = new LinearLayout.LayoutParams(-1, 0, 1f);
        effectParams.setMargins(0, 18, 0, 18);
        root.addView(effect, effectParams);

        timer = new TextView(this);
        timer.setTextColor(Color.WHITE);
        timer.setTextSize(16);
        timer.setGravity(Gravity.CENTER);
        timer.setPadding(0, 8, 0, 14);
        root.addView(timer);

        Button exit = new Button(this);
        exit.setText("PARENT EXIT");
        exit.setOnClickListener(v -> askForPin());
        root.addView(exit, new LinearLayout.LayoutParams(-1, -2));

        TextView note = new TextView(this);
        note.setText("This app only draws temporary graphics. It does not change your screen, settings, data, or touch functionality.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(11);
        note.setGravity(Gravity.CENTER);
        note.setPadding(4, 12, 4, 0);
        root.addView(note);
        setContentView(root);
        handler.removeCallbacks(ticker);
        ticker.run();
    }

    private void askForPin() {
        EditText input = new EditText(this);
        input.setHint("Parent PIN");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        new AlertDialog.Builder(this)
            .setTitle("Parent-controlled exit")
            .setMessage("Enter the parent PIN to end the simulation.")
            .setView(input)
            .setNegativeButton("Cancel", (d, w) -> d.dismiss())
            .setPositiveButton("Exit", (d, w) -> {
                if (PARENT_PIN.equals(input.getText().toString())) finish();
                else new AlertDialog.Builder(this).setMessage("Incorrect PIN. The simulation will still end automatically.").setPositiveButton("OK", null).show();
            }).show();
    }

    @Override protected void onDestroy() { handler.removeCallbacks(ticker); super.onDestroy(); }

    private class GlitchView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Random random = new Random();
        private final Handler animator = new Handler(Looper.getMainLooper());
        private final Runnable redraw = new Runnable() { @Override public void run() { invalidate(); animator.postDelayed(this, 180); } };
        GlitchView() { super(MainActivity.this); setLayerType(View.LAYER_TYPE_SOFTWARE, null); animator.post(redraw); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            int w = getWidth(), h = getHeight();
            c.drawColor(Color.rgb(5, 8, 14));
            paint.setColor(Color.rgb(35, 43, 58)); paint.setStyle(Paint.Style.STROKE); paint.setStrokeWidth(1);
            for (int y = 0; y < h; y += 7) c.drawLine(0, y, w, y, paint);
            paint.setStyle(Paint.Style.FILL);
            for (int i = 0; i < 8; i++) {
                int y = random.nextInt(Math.max(1, h));
                int bh = 2 + random.nextInt(22);
                int color = new int[]{0x6650D9D0, 0x66FF5263, 0x665C78FF, 0x55FFFFFF}[random.nextInt(4)];
                paint.setColor(color);
                c.drawRect(random.nextInt(Math.max(1, w / 3)), y, w, Math.min(h, y + bh), paint);
            }
            paint.setColor(Color.WHITE); paint.setTextAlign(Paint.Align.CENTER); paint.setTextSize(19);
            c.drawText("DISPLAY SIGNAL UNSTABLE", w / 2f, h / 2f - 12, paint);
            paint.setTextSize(12); paint.setColor(0xFFB7C3D8);
            c.drawText("SIMULATED VISUAL EFFECT", w / 2f, h / 2f + 18, paint);
            paint.setStyle(Paint.Style.STROKE); paint.setStrokeWidth(2); paint.setColor(0x99FFFFFF);
            Path p = new Path(); p.moveTo(w * .2f, h * .12f); p.lineTo(w * .48f, h * .35f); p.lineTo(w * .38f, h * .52f); p.lineTo(w * .72f, h * .82f); c.drawPath(p, paint);
            paint.setStyle(Paint.Style.FILL);
        }
        @Override protected void onDetachedFromWindow() { animator.removeCallbacks(redraw); super.onDetachedFromWindow(); }
    }
}
