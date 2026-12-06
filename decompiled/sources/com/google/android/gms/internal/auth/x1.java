package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class x1 extends y1 {
    x1(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final double a(Object obj, long j10) {
        return Double.longBitsToDouble(j(obj, j10));
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final float b(Object obj, long j10) {
        return Float.intBitsToFloat(i(obj, j10));
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final void c(Object obj, long j10, boolean z10) {
        if (z1.f21369g) {
            z1.i(obj, j10, z10);
        } else {
            z1.j(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final void d(Object obj, long j10, double d10) {
        n(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final void e(Object obj, long j10, float f10) {
        m(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.auth.y1
    public final boolean f(Object obj, long j10) {
        return z1.f21369g ? z1.q(obj, j10) : z1.r(obj, j10);
    }
}
