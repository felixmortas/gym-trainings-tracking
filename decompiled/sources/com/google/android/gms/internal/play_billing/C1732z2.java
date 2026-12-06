package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1732z2 extends B2 {
    C1732z2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final double a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f21373a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final float b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f21373a.getInt(obj, j10));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.C2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.play_billing.C2.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.C2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z10' boolean)' in method call: com.google.android.gms.internal.play_billing.C2.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.play_billing.B2
    public final void c(Object obj, long j10, boolean z10) {
        if (C2.f21386h) {
            C2.n(obj, j10, z10);
        } else {
            C2.o(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final void d(Object obj, long j10, byte b10) {
        if (C2.f21386h) {
            C2.d(obj, j10, b10);
        } else {
            C2.e(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final void e(Object obj, long j10, double d10) {
        this.f21373a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final void f(Object obj, long j10, float f10) {
        this.f21373a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    public final boolean g(Object obj, long j10) {
        return C2.f21386h ? C2.y(obj, j10) : C2.z(obj, j10);
    }
}
