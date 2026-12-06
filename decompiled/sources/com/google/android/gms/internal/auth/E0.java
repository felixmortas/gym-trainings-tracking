package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f21105a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f21106b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f21107c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f21108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f21109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC1595t0 f21110f;

    static {
        byte[] bArr = new byte[0];
        f21108d = bArr;
        f21109e = ByteBuffer.wrap(bArr);
        int i10 = AbstractC1595t0.f21345a;
        C1589r0 c1589r0 = new C1589r0(bArr, 0, 0, false, null);
        try {
            c1589r0.c(0);
            f21110f = c1589r0;
        } catch (G0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iD = d(length, bArr, 0, length);
        if (iD == 0) {
            return 1;
        }
        return iD;
    }

    public static int c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    static int d(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    static Object g(Object obj, Object obj2) {
        return ((Y0) obj).l().a0((Y0) obj2).d();
    }

    public static String h(byte[] bArr) {
        return new String(bArr, f21106b);
    }

    public static boolean i(byte[] bArr) {
        return D1.c(bArr);
    }
}
