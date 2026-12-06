package p242s;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p255t.a;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public class h implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f35426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f35427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f35428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f35429d;

    public h() {
        this(0, 1, null);
    }

    public void a() {
        int i10 = this.f35429d;
        Object[] objArr = this.f35428c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f35429d = 0;
        this.f35426a = false;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        q.e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        h hVar = (h) objClone;
        hVar.f35427b = (long[]) this.f35427b.clone();
        hVar.f35428c = (Object[]) this.f35428c.clone();
        return hVar;
    }

    public boolean c(long j10) {
        return f(j10) >= 0;
    }

    public Object e(long j10) {
        int iB = a.b(this.f35427b, this.f35429d, j10);
        if (iB < 0 || this.f35428c[iB] == i.f35430a) {
            return null;
        }
        return this.f35428c[iB];
    }

    public int f(long j10) {
        if (this.f35426a) {
            int i10 = this.f35429d;
            long[] jArr = this.f35427b;
            Object[] objArr = this.f35428c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != i.f35430a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f35426a = false;
            this.f35429d = i11;
        }
        return a.b(this.f35427b, this.f35429d, j10);
    }

    public long g(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f35429d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f35426a) {
            long[] jArr = this.f35427b;
            Object[] objArr = this.f35428c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != i.f35430a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f35426a = false;
            this.f35429d = i12;
        }
        return this.f35427b[i10];
    }

    public void h(long j10, Object obj) {
        int iB = a.b(this.f35427b, this.f35429d, j10);
        if (iB >= 0) {
            this.f35428c[iB] = obj;
            return;
        }
        int i10 = ~iB;
        if (i10 < this.f35429d && this.f35428c[i10] == i.f35430a) {
            this.f35427b[i10] = j10;
            this.f35428c[i10] = obj;
            return;
        }
        if (this.f35426a) {
            int i11 = this.f35429d;
            long[] jArr = this.f35427b;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f35428c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != i.f35430a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj2;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f35426a = false;
                this.f35429d = i12;
                i10 = ~a.b(this.f35427b, i12, j10);
            }
        }
        int i14 = this.f35429d;
        if (i14 >= this.f35427b.length) {
            int iF = a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f35427b, iF);
            q.f(jArrCopyOf, "copyOf(this, newSize)");
            this.f35427b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f35428c, iF);
            q.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f35428c = objArrCopyOf;
        }
        int i15 = this.f35429d;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f35427b;
            int i16 = i10 + 1;
            AbstractC2392i.g(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f35428c;
            AbstractC2392i.h(objArr2, objArr2, i16, i10, this.f35429d);
        }
        this.f35427b[i10] = j10;
        this.f35428c[i10] = obj;
        this.f35429d++;
    }

    public void j(long j10) {
        int iB = a.b(this.f35427b, this.f35429d, j10);
        if (iB < 0 || this.f35428c[iB] == i.f35430a) {
            return;
        }
        this.f35428c[iB] = i.f35430a;
        this.f35426a = true;
    }

    public void k(int i10) {
        if (this.f35428c[i10] != i.f35430a) {
            this.f35428c[i10] = i.f35430a;
            this.f35426a = true;
        }
    }

    public int l() {
        if (this.f35426a) {
            int i10 = this.f35429d;
            long[] jArr = this.f35427b;
            Object[] objArr = this.f35428c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != i.f35430a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f35426a = false;
            this.f35429d = i11;
        }
        return this.f35429d;
    }

    public Object m(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f35429d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (this.f35426a) {
            long[] jArr = this.f35427b;
            Object[] objArr = this.f35428c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != i.f35430a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f35426a = false;
            this.f35429d = i12;
        }
        return this.f35428c[i10];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f35429d * 28);
        sb2.append('{');
        int i10 = this.f35429d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(g(i11));
            sb2.append('=');
            Object objM = m(i11);
            if (objM != sb2) {
                sb2.append(objM);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        q.f(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public h(int i10) {
        if (i10 == 0) {
            this.f35427b = a.f35814b;
            this.f35428c = a.f35815c;
        } else {
            int iF = a.f(i10);
            this.f35427b = new long[iF];
            this.f35428c = new Object[iF];
        }
    }

    public /* synthetic */ h(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
