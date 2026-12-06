package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f19971a = new v0();

    private v0() {
    }

    public static final int a(int i10) {
        return (int) (i10 * 1.3333334f);
    }

    public static final boolean b(int i10, int i11, p075f4.g gVar) {
        if (gVar == null) {
            return ((float) a(i10)) >= 2048.0f && a(i11) >= 2048;
        }
        return a(i10) >= gVar.f28060a && a(i11) >= gVar.f28061b;
    }

    public static final boolean c(com.facebook.imagepipeline.image.h hVar, p075f4.g gVar) {
        if (hVar == null) {
            return false;
        }
        int iH0 = hVar.H0();
        return (iH0 == 90 || iH0 == 270) ? b(hVar.getHeight(), hVar.getWidth(), gVar) : b(hVar.getWidth(), hVar.getHeight(), gVar);
    }
}
