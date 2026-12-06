package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class T2 extends J1 implements InterfaceC1642g2 {
    private static final T2 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        T2 t10 = new T2();
        zzb = t10;
        J1.z(T2.class, t10);
    }

    private T2() {
    }

    static /* synthetic */ void C(T2 t10, String str) {
        t10.zzd |= 8;
        t10.zzh = str;
    }

    static /* synthetic */ void D(T2 t10, String str) {
        str.getClass();
        t10.zzd |= 2;
        t10.zzf = str;
    }

    static /* synthetic */ void E(T2 t10, int i10) {
        t10.zzd |= 16;
        t10.zzi = i10;
    }

    static /* synthetic */ void F(T2 t10, R2 r10) {
        t10.zzg = r10.a();
        t10.zzd |= 4;
    }

    static /* synthetic */ void G(T2 t10, int i10) {
        t10.zzd |= 1;
        t10.zze = i10;
    }

    public static P2 H() {
        return (P2) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", Q2.f21494a, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new T2();
        }
        S2 s10 = null;
        if (i11 == 4) {
            return new P2(s10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
