package com.example.myapplication.ui;

import android.content.Context;
import android.graphics.Typeface;

import androidx.core.content.res.ResourcesCompat;

import com.example.myapplication.R;

/**
 * Loads @font/pixel_font for views styled in code. The resource has a Thai version in
 * res/font-th, so the font is read from the caller's context (which carries the current
 * app language) rather than cached once for the whole process.
 */
public final class PixelFont {
    private PixelFont() {
    }

    public static Typeface get(Context context, boolean isBold) {
        Typeface family = ResourcesCompat.getFont(context, R.font.pixel_font);
        return Typeface.create(family, isBold ? Typeface.BOLD : Typeface.NORMAL);
    }
}
