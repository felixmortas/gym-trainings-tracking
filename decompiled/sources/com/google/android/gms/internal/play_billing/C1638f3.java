package com.google.android.gms.internal.play_billing;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1638f3 extends J1 implements InterfaceC1642g2 {
    private static final C1638f3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        C1638f3 c1638f3 = new C1638f3();
        zzb = c1638f3;
        J1.z(C1638f3.class, c1638f3);
    }

    private C1638f3() {
    }

    static /* synthetic */ void C(C1638f3 c1638f3, int i10) {
        c1638f3.zzd |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        c1638f3.zzl = i10;
    }

    static /* synthetic */ void D(C1638f3 c1638f3, int i10) {
        c1638f3.zzd |= 256;
        c1638f3.zzm = i10;
    }

    static /* synthetic */ void E(C1638f3 c1638f3, int i10) {
        c1638f3.zzd |= 8;
        c1638f3.zzh = i10;
    }

    static /* synthetic */ void F(C1638f3 c1638f3, long j10) {
        c1638f3.zzd |= 16;
        c1638f3.zzi = j10;
    }

    static /* synthetic */ void G(C1638f3 c1638f3, long j10) {
        c1638f3.zzd |= 32;
        c1638f3.zzj = j10;
    }

    static /* synthetic */ void H(C1638f3 c1638f3, long j10) {
        c1638f3.zzd |= 512;
        c1638f3.zzn = 772604006L;
    }

    static /* synthetic */ void I(C1638f3 c1638f3, String str) {
        str.getClass();
        c1638f3.zzd |= 4;
        c1638f3.zzg = str;
    }

    static /* synthetic */ void J(C1638f3 c1638f3, boolean z10) {
        c1638f3.zzd |= 64;
        c1638f3.zzk = z10;
    }

    static /* synthetic */ void K(C1638f3 c1638f3, String str) {
        str.getClass();
        c1638f3.zzd |= 1;
        c1638f3.zze = str;
    }

    static /* synthetic */ void L(C1638f3 c1638f3, String str) {
        c1638f3.zzd |= 2;
        c1638f3.zzf = str;
    }

    public static C1628d3 M() {
        return (C1628d3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.J1
    protected final Object j(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return J1.w(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new C1638f3();
        }
        AbstractC1633e3 abstractC1633e3 = null;
        if (i11 == 4) {
            return new C1628d3(abstractC1633e3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
