package com.example.myapplication;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;

public class Chart extends View  {
    public double a;
    public double b;
    public double c;
    public double d;

    public Chart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int w = canvas.getWidth();
        Paint paint = new Paint();
        paint.setColor(Color.BLACK);
        paint.setStrokeWidth(5);
        paint.setTextSize(60);
        canvas.drawLine(20, w / 2, w - 20, w / 2, paint);
        canvas.drawLine(w / 2, 22, (w / 2) - 20, 40, paint);
        canvas.drawLine(w / 2, 22, (w / 2) + 20, 40, paint);
        canvas.drawText("x", w - 60, (w / 2) - 40, paint);
        canvas.drawLine(w / 2, 20, w / 2, w - 20, paint);
        canvas.drawLine(w - 22, w / 2, w - 40, (w / 2) - 20, paint);
        canvas.drawLine(w - 22, w / 2, w - 40, (w / 2) + 20, paint);
        canvas.drawText("y", (w / 2) + 45, 75, paint);
        float incrementableDelta = (float)Math.sqrt(Math.abs(d));
        if (incrementableDelta == 0) incrementableDelta = (float)(b * b);
        incrementableDelta += 5;
        float increment = (w / incrementableDelta) / 2;
        float countOfIncrements = (w - 80) / increment;
        paint.setStrokeWidth(3);
        for (float i = w / 2; i <= w - 40; i += increment) {
            canvas.drawLine(i, (w / 2) - 10, i, (w / 2) + 10, paint);
            canvas.drawLine((w / 2) - 10, i, (w / 2) + 10, i, paint);
        }
        for (float i = w / 2; i >= 40; i -= increment) {
            canvas.drawLine(i, (w / 2) - 10, i, (w / 2) + 10, paint);
            canvas.drawLine((w / 2) - 10, i, (w / 2) + 10, i, paint);
        }
        float x, y, prevX = 0, prevY = 0;
        paint.setColor(Color.BLUE);
        paint.setStrokeWidth(6);
        for (float i = -(countOfIncrements / 2); i <= (countOfIncrements / 2); i += 0.05) {
            x = (i * increment) + w / 2;
            y = ((-(float)(a * i * i + b * i + c) * increment)) + w / 2;
            if (prevX != 0) {
                canvas.drawLine(prevX, prevY, x, y, paint);
            }
            prevX = x;
            prevY = y;
            canvas.drawPoint(x, y, paint);
        }
    }
}
