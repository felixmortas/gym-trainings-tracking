package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends J1 implements InterfaceC1642g2 {
    private static final S0 zzb;
    private O1 zzd = J1.u();

    static {
        S0 s10 = new S0();
        zzb = s10;
        J1.z(S0.class, s10);
    }

    private S0() {
    }

    public static R0 C() {
        return (R0) zzb.o();
    }

    static /* synthetic */ void E(S0 s10, Iterable iterable) {
        O1 o10 = s10.zzd;
        if (!o10.j()) {
            int size = o10.size();
            s10.zzd = o10.a(size + size);
        }
        AbstractC1611a1.h(iterable, s10.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", Q0.class});
        }
        if (i11 == 3) {
            return new S0();
        }
        T0 t10 = null;
        if (i11 == 4) {
            return new R0(t10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
