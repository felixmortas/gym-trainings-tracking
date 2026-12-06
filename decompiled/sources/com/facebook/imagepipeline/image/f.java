package com.facebook.imagepipeline.image;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends a {
    private static final String TAG = "CloseableImage";

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        p298w3.a.K(TAG, "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
