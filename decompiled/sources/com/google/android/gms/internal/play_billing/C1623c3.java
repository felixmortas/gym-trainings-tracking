package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1623c3 extends J1 implements InterfaceC1642g2 {
    private static final C1623c3 zzb;
    private int zzd;
    private int zzf;
    private T2 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private N1 zzg = J1.t();
    private O1 zzh = J1.u();

    static {
        C1623c3 c1623c3 = new C1623c3();
        zzb = c1623c3;
        J1.z(C1623c3.class, c1623c3);
    }

    private C1623c3() {
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", C1613a3.f21680a, "zzg", X2.f21660a, "zzh", z3.class, "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C1623c3();
        }
        AbstractC1618b3 abstractC1618b3 = null;
        if (i11 == 4) {
            return new Z2(abstractC1618b3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
