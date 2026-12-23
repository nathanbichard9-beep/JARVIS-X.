package com.nathvyrx.jarvisx;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 54, 28, 32);
        root.setBackgroundColor(Color.rgb(4, 9, 20));

        TextView title = new TextView(this);
        title.setText("J.A.R.V.I.S  X");
        title.setTextColor(Color.rgb(105, 210, 255));
        title.setTextSize(27);
        title.setLetterSpacing(0.18f);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 60));

        TextView subtitle = new TextView(this);
        subtitle.setText("PERSONAL ASSISTANT  •  LOCAL FIRST");
        subtitle.setTextColor(Color.rgb(112, 137, 165));
        subtitle.setTextSize(10);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        View reactor = new ReactorView(this);
        LinearLayout.LayoutParams reactorParams =
                new LinearLayout.LayoutParams(280, 280);
        reactorParams.topMargin = 36;
        reactorParams.bottomMargin = 30;
        root.addView(reactor, reactorParams);

        status = new TextView(this);
        status.setText("SYSTÈME EN ATTENTE");
        status.setTextColor(Color.rgb(110, 205, 240));
        status.setTextSize(13);
        status.setGravity(Gravity.CENTER);
        root.addView(status);

        Button start = new Button(this);
        start.setText("INITIALISER JARVIS");
        start.setTextColor(Color.WHITE);
        start.setAllCaps(false);
        start.setOnClickListener(v ->
                status.setText("INTERFACE PRÊTE  •  MODULES À CONFIGURER"));
        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 58);
        buttonParams.topMargin = 28;
        root.addView(start, buttonParams);

        TextView footer = new TextView(this);
        footer.setText("VOICE: NEUTRAL  |  LANGUAGE: FR");
        footer.setTextColor(Color.rgb(75, 100, 130));
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 48);
        footerParams.topMargin = 18;
        root.addView(footer, footerParams);

        setContentView(root);
    }

    private static class ReactorView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        ReactorView(android.content.Context context) {
            super(context);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            float radius = Math.min(getWidth(), getHeight()) * 0.31f;

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2f);
            paint.setColor(Color.rgb(25, 115, 175));
            canvas.drawCircle(cx, cy, radius * 1.55f, paint);
            paint.setStrokeWidth(1f);
            paint.setColor(Color.rgb(30, 65, 110));
            canvas.drawCircle(cx, cy, radius * 1.82f, paint);

            paint.setStyle(Paint.Style.FILL);
            paint.setShader(new RadialGradient(
                    cx - radius * 0.25f, cy - radius * 0.3f,
                    radius * 1.5f,
                    new int[] {
                            Color.rgb(100, 220, 255),
                            Color.rgb(15, 105, 180),
                            Color.rgb(3, 18, 45)
                    },
                    null, Shader.TileMode.CLAMP));
            canvas.drawCircle(cx, cy, radius, paint);
            paint.setShader(null);

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2f);
            paint.setColor(Color.rgb(90, 205, 255));
            canvas.drawCircle(cx, cy, radius * 0.72f, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.WHITE);
            canvas.drawCircle(cx, cy, 3f, paint);
        }
    }
}
