package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class J2 extends J1 implements InterfaceC1642g2 {
    private static final J2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private T2 zzh;
    private int zzi;

    static {
        J2 j10 = new J2();
        zzb = j10;
        J1.z(J2.class, j10);
    }

    private J2() {
    }

    public static J2 C(byte[] bArr, C1731z1 c1731z1) {
        return (J2) J1.s(zzb, bArr, c1731z1);
    }

    static /* synthetic */ void E(J2 j10, Y2 y10) {
        j10.zzi = y10.a();
        j10.zzd |= 4;
    }

    static /* synthetic */ void F(J2 j10, T2 t10) {
        t10.getClass();
        j10.zzh = t10;
        j10.zzd |= 2;
    }

    static /* synthetic */ void G(J2 j10, C1673m3 c1673m3) {
        c1673m3.getClass();
        j10.zzf = c1673m3;
        j10.zze = 4;
    }

    static /* synthetic */ void H(J2 j10, C1707t3 c1707t3) {
        c1707t3.getClass();
        j10.zzf = c1707t3;
        j10.zze = 7;
    }

    static /* synthetic */ void I(J2 j10, J3 j11) {
        j11.getClass();
        j10.zzf = j11;
        j10.zze = 6;
    }

    static /* synthetic */ void J(J2 j10, int i10) {
        j10.zzg = i10 - 1;
        j10.zzd |= 1;
    }

    public static H2 K() {
        return (H2) zzb.o();
    }

    public final C1707t3 D() {
        return this.zze == 7 ? (C1707t3) this.zzf : C1707t3.E();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", K2.f21460a, "zzh", C1673m3.class, "zzi", X2.f21660a, J3.class, C1707t3.class});
        }
        if (i11 == 3) {
            return new J2();
        }
        I2 i12 = null;
        if (i11 == 4) {
            return new H2(i12);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
