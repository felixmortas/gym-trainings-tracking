package Yb;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9905b = AtomicIntegerFieldUpdater.newUpdater(L.class, "_size");
    private volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private M[] f9906a;

    private final M[] f() {
        M[] mArr = this.f9906a;
        if (mArr == null) {
            M[] mArr2 = new M[4];
            this.f9906a = mArr2;
            return mArr2;
        }
        if (c() < mArr.length) {
            return mArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(mArr, c() * 2);
        kotlin.jvm.internal.q.f(objArrCopyOf, "copyOf(this, newSize)");
        M[] mArr3 = (M[]) objArrCopyOf;
        this.f9906a = mArr3;
        return mArr3;
    }

    private final void j(int i10) {
        f9905b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final void k(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= c()) {
                return;
            }
            M[] mArr = this.f9906a;
            kotlin.jvm.internal.q.d(mArr);
            int i13 = i11 + 2;
            if (i13 < c()) {
                M m10 = mArr[i13];
                kotlin.jvm.internal.q.d(m10);
                M m11 = mArr[i12];
                kotlin.jvm.internal.q.d(m11);
                if (((Comparable) m10).compareTo(m11) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            M m12 = mArr[i10];
            kotlin.jvm.internal.q.d(m12);
            M m13 = mArr[i13];
            kotlin.jvm.internal.q.d(m13);
            if (((Comparable) m12).compareTo(m13) <= 0) {
                return;
            }
            m(i10, i13);
            i10 = i13;
        }
    }

    private final void l(int i10) {
        while (i10 > 0) {
            M[] mArr = this.f9906a;
            kotlin.jvm.internal.q.d(mArr);
            int i11 = (i10 - 1) / 2;
            M m10 = mArr[i11];
            kotlin.jvm.internal.q.d(m10);
            M m11 = mArr[i10];
            kotlin.jvm.internal.q.d(m11);
            if (((Comparable) m10).compareTo(m11) <= 0) {
                return;
            }
            m(i10, i11);
            i10 = i11;
        }
    }

    private final void m(int i10, int i11) {
        M[] mArr = this.f9906a;
        kotlin.jvm.internal.q.d(mArr);
        M m10 = mArr[i11];
        kotlin.jvm.internal.q.d(m10);
        M m11 = mArr[i10];
        kotlin.jvm.internal.q.d(m11);
        mArr[i10] = m10;
        mArr[i11] = m11;
        m10.c(i10);
        m11.c(i11);
    }

    public final void a(M m10) {
        m10.e(this);
        M[] mArrF = f();
        int iC = c();
        j(iC + 1);
        mArrF[iC] = m10;
        m10.c(iC);
        l(iC);
    }

    public final M b() {
        M[] mArr = this.f9906a;
        if (mArr != null) {
            return mArr[0];
        }
        return null;
    }

    public final int c() {
        return f9905b.get(this);
    }

    public final boolean d() {
        return c() == 0;
    }

    public final M e() {
        M mB;
        synchronized (this) {
            mB = b();
        }
        return mB;
    }

    public final boolean g(M m10) {
        boolean z10;
        synchronized (this) {
            if (m10.b() == null) {
                z10 = false;
            } else {
                h(m10.f());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public final M h(int i10) {
        M[] mArr = this.f9906a;
        kotlin.jvm.internal.q.d(mArr);
        j(c() - 1);
        if (i10 < c()) {
            m(i10, c());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                M m10 = mArr[i10];
                kotlin.jvm.internal.q.d(m10);
                M m11 = mArr[i11];
                kotlin.jvm.internal.q.d(m11);
                if (((Comparable) m10).compareTo(m11) < 0) {
                    m(i10, i11);
                    l(i11);
                } else {
                    k(i10);
                }
            } else {
                k(i10);
            }
        }
        M m12 = mArr[c()];
        kotlin.jvm.internal.q.d(m12);
        m12.e(null);
        m12.c(-1);
        mArr[c()] = null;
        return m12;
    }

    public final M i() {
        M mH;
        synchronized (this) {
            mH = c() > 0 ? h(0) : null;
        }
        return mH;
    }
}
