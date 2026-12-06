package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1653i3 extends J1 implements InterfaceC1642g2 {
    private static final C1653i3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C1653i3 c1653i3 = new C1653i3();
        zzb = c1653i3;
        J1.z(C1653i3.class, c1653i3);
    }

    private C1653i3() {
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C1653i3();
        }
        AbstractC1648h3 abstractC1648h3 = null;
        if (i11 == 4) {
            return new C1643g3(abstractC1648h3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
