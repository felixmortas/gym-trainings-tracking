package p306wb;

import Ob.g;
import Rb.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2180b;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: wb.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2396m extends AbstractC2395l {

    /* JADX INFO: renamed from: wb.m$a */
    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f37514a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object[] objArr) {
            super(0);
            this.f37514a = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke() {
            return AbstractC2180b.a(this.f37514a);
        }
    }

    public static final Collection A(Object[] objArr, Collection destination) {
        q.g(objArr, "<this>");
        q.g(destination, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static Object B(Object[] objArr) {
        q.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object C(Object[] objArr) {
        q.g(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static g D(byte[] bArr) {
        q.g(bArr, "<this>");
        return new g(0, E(bArr));
    }

    public static final int E(byte[] bArr) {
        q.g(bArr, "<this>");
        return bArr.length - 1;
    }

    public static int F(int[] iArr) {
        q.g(iArr, "<this>");
        return iArr.length - 1;
    }

    public static int G(long[] jArr) {
        q.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static int H(Object[] objArr) {
        q.g(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Integer I(int[] iArr, int i10) {
        q.g(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static Object J(Object[] objArr, int i10) {
        q.g(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static final int K(byte[] bArr, byte b10) {
        q.g(bArr, "<this>");
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int L(int[] iArr, int i10) {
        q.g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int M(long[] jArr, long j10) {
        q.g(jArr, "<this>");
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static int N(Object[] objArr, Object obj) {
        q.g(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (q.b(obj, objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final int O(short[] sArr, short s10) {
        q.g(sArr, "<this>");
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final Appendable P(byte[] bArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        q.g(bArr, "<this>");
        q.g(buffer, "buffer");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                buffer.append((CharSequence) function1.invoke(Byte.valueOf(b10)));
            } else {
                buffer.append(String.valueOf((int) b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final Appendable Q(int[] iArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        q.g(iArr, "<this>");
        q.g(buffer, "buffer");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (int i12 : iArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                buffer.append((CharSequence) function1.invoke(Integer.valueOf(i12)));
            } else {
                buffer.append(String.valueOf(i12));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final Appendable R(Object[] objArr, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        q.g(objArr, "<this>");
        q.g(buffer, "buffer");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : objArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            m.a(buffer, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String S(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        q.g(bArr, "<this>");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        String string = ((StringBuilder) P(bArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final String T(int[] iArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        q.g(iArr, "<this>");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        String string = ((StringBuilder) Q(iArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final String U(Object[] objArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        q.g(objArr, "<this>");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        String string = ((StringBuilder) R(objArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String V(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return S(bArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static /* synthetic */ String W(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return T(iArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static /* synthetic */ String X(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return U(objArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static Object Y(Object[] objArr) {
        q.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[H(objArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Comparable Z(Comparable[] comparableArr) {
        q.g(comparableArr, "<this>");
        if (comparableArr.length == 0) {
            return null;
        }
        Comparable comparable = comparableArr[0];
        int iH = H(comparableArr);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                Comparable comparable2 = comparableArr[i10];
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return comparable;
    }

    public static void a0(Object[] objArr) {
        q.g(objArr, "<this>");
        int length = (objArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iH = H(objArr);
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            Object obj = objArr[i10];
            objArr[i10] = objArr[iH];
            objArr[iH] = obj;
            iH--;
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static char b0(char[] cArr) {
        q.g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object c0(Object[] objArr) {
        q.g(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final Collection d0(Object[] objArr, Collection destination) {
        q.g(objArr, "<this>");
        q.g(destination, "destination");
        for (Object obj : objArr) {
            destination.add(obj);
        }
        return destination;
    }

    public static HashSet e0(Object[] objArr) {
        q.g(objArr, "<this>");
        return (HashSet) d0(objArr, new HashSet(N.e(objArr.length)));
    }

    public static List f0(Object[] objArr) {
        q.g(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? g0(objArr) : AbstractC2400q.e(objArr[0]);
        }
        return r.k();
    }

    public static List g0(Object[] objArr) {
        q.g(objArr, "<this>");
        return new ArrayList(r.h(objArr));
    }

    public static final Set h0(Object[] objArr) {
        q.g(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) d0(objArr, new LinkedHashSet(N.e(objArr.length))) : V.d(objArr[0]);
        }
        return W.e();
    }

    public static Iterable i0(Object[] objArr) {
        q.g(objArr, "<this>");
        return new G(new a(objArr));
    }

    public static List j0(Object[] objArr, Object[] other) {
        q.g(objArr, "<this>");
        q.g(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(w.a(objArr[i10], other[i10]));
        }
        return arrayList;
    }

    public static boolean u(byte[] bArr, byte b10) {
        q.g(bArr, "<this>");
        return K(bArr, b10) >= 0;
    }

    public static boolean v(int[] iArr, int i10) {
        q.g(iArr, "<this>");
        return L(iArr, i10) >= 0;
    }

    public static boolean w(long[] jArr, long j10) {
        q.g(jArr, "<this>");
        return M(jArr, j10) >= 0;
    }

    public static boolean x(Object[] objArr, Object obj) {
        q.g(objArr, "<this>");
        return N(objArr, obj) >= 0;
    }

    public static boolean y(short[] sArr, short s10) {
        q.g(sArr, "<this>");
        return O(sArr, s10) >= 0;
    }

    public static List z(Object[] objArr) {
        q.g(objArr, "<this>");
        return (List) A(objArr, new ArrayList());
    }
}
