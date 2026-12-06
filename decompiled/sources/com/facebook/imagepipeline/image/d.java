package com.facebook.imagepipeline.image;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface d extends Closeable, j, p337z3.d, V3.a {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getHeight();

    j getImageInfo();

    m getQualityInfo();

    int getSizeInBytes();

    int getWidth();

    boolean isClosed();

    boolean isStateful();
}
