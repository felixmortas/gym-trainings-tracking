package p053da;

import com.amazon.a.a.o.b.f;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f27523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27524b;

    protected h(Object[] objArr) {
        this.f27523a = objArr;
    }

    private static int d(Object obj, Object obj2, Comparator comparator) {
        if (obj == null) {
            return obj2 == null ? 0 : -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return comparator.compare(obj, obj2);
    }

    private static Object[] i(Object[] objArr, Comparator comparator) {
        Object obj = null;
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11 += 2) {
            Object obj2 = objArr[i11];
            Object obj3 = objArr[i11 + 1];
            if (obj2 != null) {
                if (obj != null && comparator.compare(obj2, obj) == 0) {
                    i10 -= 2;
                }
                if (obj3 == null) {
                    obj = null;
                } else {
                    int i12 = i10 + 1;
                    objArr[i10] = obj2;
                    i10 += 2;
                    objArr[i12] = obj3;
                    obj = obj2;
                }
            }
        }
        if (objArr.length == i10) {
            return objArr;
        }
        Object[] objArr2 = new Object[i10];
        System.arraycopy(objArr, 0, objArr2, 0, i10);
        return objArr2;
    }

    private static void j(Object[] objArr, int i10, int i11, int i12, Object[] objArr2, Comparator comparator) {
        int i13 = i10;
        int i14 = i11;
        while (i10 < i12) {
            if (i13 >= i11 - 1 || (i14 < i12 - 1 && d(objArr[i13], objArr[i14], comparator) > 0)) {
                objArr2[i10] = objArr[i14];
                objArr2[i10 + 1] = objArr[i14 + 1];
                i14 += 2;
            } else {
                objArr2[i10] = objArr[i13];
                objArr2[i10 + 1] = objArr[i13 + 1];
                i13 += 2;
            }
            i10 += 2;
        }
    }

    private static void k(Object[] objArr, Comparator comparator) {
        Object[] objArr2 = new Object[objArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        m(objArr2, 0, objArr.length, objArr, comparator);
    }

    private static Object[] l(Object[] objArr, Comparator comparator) {
        o.a(objArr.length % 2 == 0, "You must provide an even number of key/value pair arguments.");
        if (objArr.length == 0) {
            return objArr;
        }
        k(objArr, comparator);
        return i(objArr, comparator);
    }

    private static void m(Object[] objArr, int i10, int i11, Object[] objArr2, Comparator comparator) {
        if (i11 - i10 <= 2) {
            return;
        }
        int i12 = ((i11 + i10) / 4) * 2;
        m(objArr2, i10, i12, objArr, comparator);
        m(objArr2, i12, i11, objArr, comparator);
        j(objArr, i10, i12, i11, objArr2, comparator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return Arrays.equals(this.f27523a, ((h) obj).f27523a);
        }
        return false;
    }

    public final void forEach(BiConsumer biConsumer) {
        if (biConsumer == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f27523a;
            if (i10 >= objArr.length) {
                return;
            }
            biConsumer.accept(objArr[i10], objArr[i10 + 1]);
            i10 += 2;
        }
    }

    protected final List h() {
        return Arrays.asList(this.f27523a);
    }

    public int hashCode() {
        int i10 = this.f27524b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f27523a) ^ 1000003;
        this.f27524b = iHashCode;
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f27523a.length == 0;
    }

    public final int size() {
        return this.f27523a.length / 2;
    }

    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("{");
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f27523a;
            if (i10 >= objArr.length) {
                break;
            }
            Object obj = objArr[i10 + 1];
            if (obj instanceof String) {
                string = '\"' + ((String) obj) + '\"';
            } else {
                string = obj.toString();
            }
            sb2.append(this.f27523a[i10]);
            sb2.append(f.f17905b);
            sb2.append(string);
            sb2.append(", ");
            i10 += 2;
        }
        if (sb2.length() > 1) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("}");
        return sb2.toString();
    }

    protected h(Object[] objArr, Comparator comparator) {
        this(l(objArr, comparator));
    }
}
