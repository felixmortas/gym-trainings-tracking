package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1673m3 extends J1 implements InterfaceC1642g2 {
    private static final C1673m3 zzb;
    private int zzd;
    private int zze;

    static {
        C1673m3 c1673m3 = new C1673m3();
        zzb = c1673m3;
        J1.z(C1673m3.class, c1673m3);
    }

    private C1673m3() {
    }

    static /* synthetic */ void C(C1673m3 c1673m3, int i10) {
        c1673m3.zze = i10 - 1;
        c1673m3.zzd |= 1;
    }

    public static C1658j3 D() {
        return (C1658j3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C1663k3.f21736a});
        }
        if (i11 == 3) {
            return new C1673m3();
        }
        AbstractC1668l3 abstractC1668l3 = null;
        if (i11 == 4) {
            return new C1658j3(abstractC1668l3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
