package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1681o1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1681o1 f21763b = new C1671m1(P1.f21490b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21764a = 0;

    static {
        int i10 = AbstractC1621c1.f21687a;
    }

    AbstractC1681o1() {
    }

    static int i(int i10, int i11, int i12) {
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

    public static AbstractC1681o1 m(byte[] bArr, int i10, int i11) {
        i(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C1671m1(bArr2);
    }

    public abstract byte b(int i10);

    abstract byte c(int i10);

    public abstract int e();

    public abstract boolean equals(Object obj);

    protected abstract int f(int i10, int i11, int i12);

    public abstract AbstractC1681o1 g(int i10, int i11);

    abstract void h(AbstractC1636f1 abstractC1636f1);

    public final int hashCode() {
        int iF = this.f21764a;
        if (iF == 0) {
            int iE = e();
            iF = f(iE, 0, iE);
            if (iF == 0) {
                iF = 1;
            }
            this.f21764a = iF;
        }
        return iF;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1646h1(this);
    }

    protected final int l() {
        return this.f21764a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(e()), e() <= 50 ? AbstractC1706t2.a(this) : AbstractC1706t2.a(g(0, 47)).concat("..."));
    }
}
