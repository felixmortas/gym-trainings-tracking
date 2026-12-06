package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1584p0 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1584p0 f21319b = new C1575m0(E0.f21108d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f21320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C1581o0 f21321d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21322a = 0;

    static {
        int i10 = AbstractC1545c0.f21205a;
        f21321d = new C1581o0(null);
        f21320c = new C1557g0();
    }

    AbstractC1584p0() {
    }

    static int l(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static AbstractC1584p0 n(byte[] bArr, int i10, int i11) {
        l(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C1575m0(bArr2);
    }

    public static AbstractC1584p0 p(String str) {
        return new C1575m0(str.getBytes(E0.f21106b));
    }

    public abstract byte b(int i10);

    abstract byte c(int i10);

    public abstract int e();

    public abstract boolean equals(Object obj);

    protected abstract int f(int i10, int i11, int i12);

    public abstract AbstractC1584p0 g(int i10, int i11);

    protected abstract String h(Charset charset);

    public final int hashCode() {
        int iF = this.f21322a;
        if (iF == 0) {
            int iE = e();
            iF = f(iE, 0, iE);
            if (iF == 0) {
                iF = 1;
            }
            this.f21322a = iF;
        }
        return iF;
    }

    public abstract boolean i();

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1554f0(this);
    }

    protected final int m() {
        return this.f21322a;
    }

    public final String q(Charset charset) {
        return e() == 0 ? "" : h(charset);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(e()), e() <= 50 ? AbstractC1576m1.a(this) : AbstractC1576m1.a(g(0, 47)).concat("..."));
    }
}
