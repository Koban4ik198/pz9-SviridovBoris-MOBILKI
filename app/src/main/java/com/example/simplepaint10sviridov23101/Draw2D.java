package com.example.simplepaint10sviridov23101;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;

public class Draw2D extends View {
    private final Paint mPaint = new Paint();
    private final Rect mRect = new Rect();
    private Bitmap mBitmap;

    public Draw2D(Context context) {
        super(context);

        // изображение кота из ресурсов
        Resources res = this.getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.cat);


        int newWidth = 300;  // новая ширина
        int newHeight = 300;  // новая высота
        mBitmap = Bitmap.createScaledBitmap(mBitmap, newWidth, newHeight, true);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        // размеры
        int width = getWidth();
        int height = getHeight();

        //  фон белым цветом
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.WHITE);
        canvas.drawPaint(mPaint);

        //  солнце (желтый круг)
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 30, 30, 100, mPaint);

        //  зеленая лужайка (прямоугольник)
        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 200, width, height, mPaint);

        //  текст на лужайке
        mPaint.setColor(Color.BLUE);
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setAntiAlias(true);
        mPaint.setTextSize(50);
        canvas.drawText("Лужайка только для котов", 30, height - 40, mPaint);

        //  текст "Лучик солнца" под углом
        int x = width - 180;
        int y = 200;
        mPaint.setColor(Color.GRAY);
        mPaint.setTextSize(38);
        String beam = "Лучик солнца!";

        canvas.save();
        //  холст на -45 градусов
        canvas.rotate(-45, x + mRect.exactCenterX(), y + mRect.exactCenterY());
        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText(beam, x, y, mPaint);
        canvas.restore();

        //  изображение кота
        if (mBitmap != null) {
            canvas.drawBitmap(mBitmap, width - mBitmap.getWidth(),
                    height - mBitmap.getHeight() - 1, mPaint);
        }
    }
}