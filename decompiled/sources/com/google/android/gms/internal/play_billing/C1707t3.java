package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1707t3 extends J1 implements InterfaceC1642g2 {
    private static final C1707t3 zzb;
    private int zzd;
    private O1 zze = J1.u();
    private String zzf = "";
    private boolean zzg;

    static {
        C1707t3 c1707t3 = new C1707t3();
        zzb = c1707t3;
        J1.z(C1707t3.class, c1707t3);
    }

    private C1707t3() {
    }

    static /* synthetic */ void C(C1707t3 c1707t3, boolean z10) {
        c1707t3.zzd |= 2;
        c1707t3.zzg = z10;
    }

    public static C1707t3 E() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C1697r3.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1707t3();
        }
        AbstractC1702s3 abstractC1702s3 = null;
        if (i11 == 4) {
            return new C1683o3(abstractC1702s3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
