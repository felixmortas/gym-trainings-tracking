package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class W2 extends J1 implements InterfaceC1642g2 {
    private static final W2 zzb;

    static {
        W2 w10 = new W2();
        zzb = w10;
        J1.z(W2.class, w10);
    }

    private W2() {
    }

    public static W2 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        V2 v10 = null;
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new W2();
        }
        if (i11 == 4) {
            return new U2(v10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
