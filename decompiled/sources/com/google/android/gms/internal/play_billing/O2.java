package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class O2 extends J1 implements InterfaceC1642g2 {
    private static final O2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        O2 o10 = new O2();
        zzb = o10;
        J1.z(O2.class, o10);
    }

    private O2() {
    }

    static /* synthetic */ void D(O2 o10, Y2 y10) {
        o10.zzh = y10.a();
        o10.zzd |= 2;
    }

    static /* synthetic */ void E(O2 o10, C1673m3 c1673m3) {
        c1673m3.getClass();
        o10.zzf = c1673m3;
        o10.zze = 2;
    }

    static /* synthetic */ void F(O2 o10, C1707t3 c1707t3) {
        c1707t3.getClass();
        o10.zzf = c1707t3;
        o10.zze = 4;
    }

    static /* synthetic */ void G(O2 o10, J3 j10) {
        j10.getClass();
        o10.zzf = j10;
        o10.zze = 3;
    }

    static /* synthetic */ void H(O2 o10, int i10) {
        o10.zzg = i10 - 1;
        o10.zzd |= 1;
    }

    public static L2 I() {
        return (L2) zzb.o();
    }

    public final C1707t3 C() {
        return this.zze == 4 ? (C1707t3) this.zzf : C1707t3.E();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", K2.f21460a, C1673m3.class, J3.class, C1707t3.class, "zzh", X2.f21660a});
        }
        if (i11 == 3) {
            return new O2();
        }
        N2 n10 = null;
        if (i11 == 4) {
            return new L2(n10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
