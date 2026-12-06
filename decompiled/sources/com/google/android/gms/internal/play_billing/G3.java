package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class G3 extends J1 implements InterfaceC1642g2 {
    private static final G3 zzb;
    private int zzd;
    private int zze;

    static {
        G3 g10 = new G3();
        zzb = g10;
        J1.z(G3.class, g10);
    }

    private G3() {
    }

    public static G3 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", E3.f21443a});
        }
        if (i11 == 3) {
            return new G3();
        }
        F3 f10 = null;
        if (i11 == 4) {
            return new D3(f10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
