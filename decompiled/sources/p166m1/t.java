package p166m1;

import S0.O;
import p191o0.AbstractC2240a;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.a f32177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f32179e;

    public t(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        AbstractC2240a.a((bArr2 == null) ^ (i10 == 0));
        this.f32175a = z10;
        this.f32176b = str;
        this.f32178d = i10;
        this.f32179e = bArr2;
        this.f32177c = new O.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                q.h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
