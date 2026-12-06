package p242s;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p255t.a;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public class l implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f35443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f35444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f35445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f35446d;

    public l() {
        this(0, 1, null);
    }

    public void a(int i10, Object obj) {
        int i11 = this.f35446d;
        if (i11 != 0 && i10 <= this.f35444b[i11 - 1]) {
            k(i10, obj);
            return;
        }
        if (this.f35443a && i11 >= this.f35444b.length) {
            m.d(this);
        }
        int i12 = this.f35446d;
        if (i12 >= this.f35444b.length) {
            int iE = a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f35444b, iE);
            q.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f35444b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f35445c, iE);
            q.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f35445c = objArrCopyOf;
        }
        this.f35444b[i12] = i10;
        this.f35445c[i12] = obj;
        this.f35446d = i12 + 1;
    }

    public void b() {
        int i10 = this.f35446d;
        Object[] objArr = this.f35445c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f35446d = 0;
        this.f35443a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public l clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        q.e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        l lVar = (l) objClone;
        lVar.f35444b = (int[]) this.f35444b.clone();
        lVar.f35445c = (Object[]) this.f35445c.clone();
        return lVar;
    }

    public boolean e(int i10) {
        return g(i10) >= 0;
    }

    public Object f(int i10) {
        return m.c(this, i10);
    }

    public int g(int i10) {
        if (this.f35443a) {
            m.d(this);
        }
        return a.a(this.f35444b, this.f35446d, i10);
    }

    public int h(Object obj) {
        if (this.f35443a) {
            m.d(this);
        }
        int i10 = this.f35446d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f35445c[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public int j(int i10) {
        if (this.f35443a) {
            m.d(this);
        }
        return this.f35444b[i10];
    }

    public void k(int i10, Object obj) {
        int iA = a.a(this.f35444b, this.f35446d, i10);
        if (iA >= 0) {
            this.f35445c[iA] = obj;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.f35446d && this.f35445c[i11] == m.f35447a) {
            this.f35444b[i11] = i10;
            this.f35445c[i11] = obj;
            return;
        }
        if (this.f35443a && this.f35446d >= this.f35444b.length) {
            m.d(this);
            i11 = ~a.a(this.f35444b, this.f35446d, i10);
        }
        int i12 = this.f35446d;
        if (i12 >= this.f35444b.length) {
            int iE = a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f35444b, iE);
            q.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f35444b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f35445c, iE);
            q.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f35445c = objArrCopyOf;
        }
        int i13 = this.f35446d;
        if (i13 - i11 != 0) {
            int[] iArr = this.f35444b;
            int i14 = i11 + 1;
            AbstractC2392i.f(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f35445c;
            AbstractC2392i.h(objArr, objArr, i14, i11, this.f35446d);
        }
        this.f35444b[i11] = i10;
        this.f35445c[i11] = obj;
        this.f35446d++;
    }

    public int l() {
        if (this.f35443a) {
            m.d(this);
        }
        return this.f35446d;
    }

    public Object m(int i10) {
        if (this.f35443a) {
            m.d(this);
        }
        return this.f35445c[i10];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f35446d * 28);
        sb2.append('{');
        int i10 = this.f35446d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(j(i11));
            sb2.append('=');
            Object objM = m(i11);
            if (objM != this) {
                sb2.append(objM);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        q.f(string, "buffer.toString()");
        return string;
    }

    public l(int i10) {
        if (i10 == 0) {
            this.f35444b = a.f35813a;
            this.f35445c = a.f35815c;
        } else {
            int iE = a.e(i10);
            this.f35444b = new int[iE];
            this.f35445c = new Object[iE];
        }
    }

    public /* synthetic */ l(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
