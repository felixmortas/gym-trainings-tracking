package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
class g extends b {
    protected g(p337z3.a aVar, m mVar, int i10, int i11) {
        super(aVar, mVar, i10, i11);
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        p298w3.a.K("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    protected g(Bitmap bitmap, p337z3.g gVar, m mVar, int i10, int i11) {
        super(bitmap, gVar, mVar, i10, i11);
    }
}
