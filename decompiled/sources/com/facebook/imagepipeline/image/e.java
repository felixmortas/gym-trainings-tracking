package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public interface e extends c {
    static e R(Bitmap bitmap, p337z3.g gVar, m mVar, int i10) {
        return y(bitmap, gVar, mVar, i10, 0);
    }

    static e n1(p337z3.a aVar, m mVar, int i10, int i11) {
        return b.f0() ? new b(aVar, mVar, i10, i11) : new g(aVar, mVar, i10, i11);
    }

    static e y(Bitmap bitmap, p337z3.g gVar, m mVar, int i10, int i11) {
        return b.f0() ? new b(bitmap, gVar, mVar, i10, i11) : new g(bitmap, gVar, mVar, i10, i11);
    }

    int H0();

    int p0();
}
