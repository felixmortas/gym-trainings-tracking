package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1697r3 extends J1 implements InterfaceC1642g2 {
    private static final C1697r3 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C1697r3 c1697r3 = new C1697r3();
        zzb = c1697r3;
        J1.z(C1697r3.class, c1697r3);
    }

    private C1697r3() {
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C1693q3.f21782a, "zzf"});
        }
        if (i11 == 3) {
            return new C1697r3();
        }
        AbstractC1702s3 abstractC1702s3 = null;
        if (i11 == 4) {
            return new C1688p3(abstractC1702s3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
