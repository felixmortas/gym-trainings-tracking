package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class C3 extends J1 implements InterfaceC1642g2 {
    private static final C3 zzb;
    private int zzd;
    private T2 zze;
    private long zzf;

    static {
        C3 c10 = new C3();
        zzb = c10;
        J1.z(C3.class, c10);
    }

    private C3() {
    }

    static /* synthetic */ void C(C3 c10, T2 t10) {
        t10.getClass();
        c10.zze = t10;
        c10.zzd |= 1;
    }

    static /* synthetic */ void D(C3 c10, long j10) {
        c10.zzd |= 2;
        c10.zzf = j10;
    }

    public static A3 E() {
        return (A3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C3();
        }
        B3 b10 = null;
        if (i11 == 4) {
            return new A3(b10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
