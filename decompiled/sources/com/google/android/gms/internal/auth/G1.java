package com.google.android.gms.internal.auth;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class G1 extends B0 implements Z0 {
    private static final G1 zzb;
    private D0 zzd = B0.e();

    static {
        G1 g10 = new G1();
        zzb = g10;
        B0.h(G1.class, g10);
    }

    private G1() {
    }

    public static G1 m(byte[] bArr) {
        return (G1) B0.c(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.auth.B0
    protected final Object i(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return B0.g(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
        }
        if (i11 == 3) {
            return new G1();
        }
        E1 e10 = null;
        if (i11 == 4) {
            return new F1(e10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final List n() {
        return this.zzd;
    }
}
