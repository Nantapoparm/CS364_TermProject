package com.example.myapplication.ui;

import android.content.Context;
import android.graphics.Typeface;

import androidx.core.content.res.ResourcesCompat;

import com.example.myapplication.R;

public final class PixelFont {
    private PixelFont() {
    }

    public static Typeface get(Context context, boolean isBold) {
        Typeface family = ResourcesCompat.getFont(context, R.font.pixel_font);
        return Typeface.create(family, isBold ? Typeface.BOLD : Typeface.NORMAL);
    }
}
