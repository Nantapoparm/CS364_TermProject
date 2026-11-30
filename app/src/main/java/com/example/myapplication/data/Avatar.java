package com.example.myapplication.data;

import android.graphics.Bitmap;

import androidx.annotation.NonNull;

public final class Avatar {
    private final long id;
    private final long createdAt;
    private final Bitmap cutOut;

    Avatar(long id, long createdAt, @NonNull Bitmap cutOut) {
        this.id = id;
        this.createdAt = createdAt;
        this.cutOut = cutOut;
    }

    public long getId() {
        return id;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    @NonNull
    public Bitmap getCutOut() {
        return cutOut;
    }
}
