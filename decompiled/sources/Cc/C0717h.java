package Cc;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: Cc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0717h implements Serializable, Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f1452d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0717h f1453e = new C0717h(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f1454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f1455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f1456c;

    /* JADX INFO: renamed from: Cc.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C0717h g(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = AbstractC0711b.c();
            }
            return aVar.f(bArr, i10, i11);
        }

        public final C0717h a(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            byte[] bArrA = AbstractC0710a.a(str);
            if (bArrA != null) {
                return new C0717h(bArrA);
            }
            return null;
        }

        public final C0717h b(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((Dc.b.e(str.charAt(i11)) << 4) + Dc.b.e(str.charAt(i11 + 1)));
            }
            return new C0717h(bArr);
        }

        public final C0717h c(String str, Charset charset) {
            kotlin.jvm.internal.q.g(str, "<this>");
            kotlin.jvm.internal.q.g(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.q.f(bytes, "getBytes(...)");
            return new C0717h(bytes);
        }

        public final C0717h d(String str) {
            kotlin.jvm.internal.q.g(str, "<this>");
            C0717h c0717h = new C0717h(b0.a(str));
            c0717h.E(str);
            return c0717h;
        }

        public final C0717h e(byte... data) {
            kotlin.jvm.internal.q.g(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
            return new C0717h(bArrCopyOf);
        }

        public final C0717h f(byte[] bArr, int i10, int i11) {
            kotlin.jvm.internal.q.g(bArr, "<this>");
            int iF = AbstractC0711b.f(bArr, i11);
            AbstractC0711b.b(bArr.length, i10, iF);
            return new C0717h(AbstractC2392i.l(bArr, i10, iF + i10));
        }

        public final C0717h h(InputStream inputStream, int i10) throws IOException {
            kotlin.jvm.internal.q.g(inputStream, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i10).toString());
            }
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    throw new EOFException();
                }
                i11 += i12;
            }
            return new C0717h(bArr);
        }

        private a() {
        }
    }

    public C0717h(byte[] data) {
        kotlin.jvm.internal.q.g(data, "data");
        this.f1454a = data;
    }

    public static final C0717h A(byte... bArr) {
        return f1452d.e(bArr);
    }

    public static /* synthetic */ C0717h K(C0717h c0717h, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = AbstractC0711b.c();
        }
        return c0717h.J(i10, i11);
    }

    public static final C0717h e(String str) {
        return f1452d.a(str);
    }

    public static final C0717h g(String str) {
        return f1452d.d(str);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        C0717h c0717hH = f1452d.h(objectInputStream, objectInputStream.readInt());
        Field declaredField = C0717h.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, c0717hH.f1454a);
    }

    public static /* synthetic */ int s(C0717h c0717h, C0717h c0717h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c0717h.q(c0717h2, i10);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f1454a.length);
        objectOutputStream.write(this.f1454a);
    }

    public static /* synthetic */ int y(C0717h c0717h, C0717h c0717h2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = AbstractC0711b.c();
        }
        return c0717h.w(c0717h2, i10);
    }

    public boolean B(int i10, C0717h other, int i11, int i12) {
        kotlin.jvm.internal.q.g(other, "other");
        return other.C(i11, k(), i10, i12);
    }

    public boolean C(int i10, byte[] other, int i11, int i12) {
        kotlin.jvm.internal.q.g(other, "other");
        return i10 >= 0 && i10 <= k().length - i12 && i11 >= 0 && i11 <= other.length - i12 && AbstractC0711b.a(k(), i10, other, i11, i12);
    }

    public final void D(int i10) {
        this.f1455b = i10;
    }

    public final void E(String str) {
        this.f1456c = str;
    }

    public final C0717h F() {
        return f("SHA-1");
    }

    public final C0717h G() {
        return f("SHA-256");
    }

    public final int H() {
        return m();
    }

    public final boolean I(C0717h prefix) {
        kotlin.jvm.internal.q.g(prefix, "prefix");
        return B(0, prefix, 0, prefix.H());
    }

    public C0717h J(int i10, int i11) {
        int iE = AbstractC0711b.e(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iE <= k().length) {
            if (iE - i10 >= 0) {
                return (i10 == 0 && iE == k().length) ? this : new C0717h(AbstractC2392i.l(k(), i10, iE));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + k().length + ')').toString());
    }

    public C0717h L() {
        for (int i10 = 0; i10 < k().length; i10++) {
            byte b10 = k()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrK = k();
                byte[] bArrCopyOf = Arrays.copyOf(bArrK, bArrK.length);
                kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C0717h(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] M() {
        byte[] bArrK = k();
        byte[] bArrCopyOf = Arrays.copyOf(bArrK, bArrK.length);
        kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public String N() {
        String strN = n();
        if (strN != null) {
            return strN;
        }
        String strC = b0.c(t());
        E(strC);
        return strC;
    }

    public void O(C0714e buffer, int i10, int i11) {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        Dc.b.d(this, buffer, i10, i11);
    }

    public String a() {
        return AbstractC0710a.c(k(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0717h other) {
        kotlin.jvm.internal.q.g(other, "other");
        int iH = H();
        int iH2 = other.H();
        int iMin = Math.min(iH, iH2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = i(i10) & 255;
            int i12 = other.i(i10) & 255;
            if (i11 != i12) {
                return i11 < i12 ? -1 : 1;
            }
        }
        if (iH == iH2) {
            return 0;
        }
        return iH < iH2 ? -1 : 1;
    }

    public void c(int i10, byte[] target, int i11, int i12) {
        kotlin.jvm.internal.q.g(target, "target");
        AbstractC2392i.e(k(), target, i11, i10, i12 + i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0717h) {
            C0717h c0717h = (C0717h) obj;
            if (c0717h.H() == k().length && c0717h.C(0, k(), 0, k().length)) {
                return true;
            }
        }
        return false;
    }

    public C0717h f(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.q.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f1454a, 0, H());
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.q.d(bArrDigest);
        return new C0717h(bArrDigest);
    }

    public final boolean h(C0717h suffix) {
        kotlin.jvm.internal.q.g(suffix, "suffix");
        return B(H() - suffix.H(), suffix, 0, suffix.H());
    }

    public int hashCode() {
        int iL = l();
        if (iL != 0) {
            return iL;
        }
        int iHashCode = Arrays.hashCode(k());
        D(iHashCode);
        return iHashCode;
    }

    public final byte i(int i10) {
        return u(i10);
    }

    public final byte[] k() {
        return this.f1454a;
    }

    public final int l() {
        return this.f1455b;
    }

    public int m() {
        return k().length;
    }

    public final String n() {
        return this.f1456c;
    }

    public String p() {
        char[] cArr = new char[k().length * 2];
        int i10 = 0;
        for (byte b10 : k()) {
            int i11 = i10 + 1;
            cArr[i10] = Dc.b.f()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = Dc.b.f()[b10 & 15];
        }
        return Rb.m.p(cArr);
    }

    public final int q(C0717h other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        return r(other.t(), i10);
    }

    public int r(byte[] other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        int length = k().length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!AbstractC0711b.a(k(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] t() {
        return k();
    }

    public String toString() {
        if (k().length == 0) {
            return "[size=0]";
        }
        int iC = Dc.b.c(k(), 64);
        if (iC != -1) {
            String strN = N();
            String strSubstring = strN.substring(0, iC);
            kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
            String strE = Rb.m.E(Rb.m.E(Rb.m.E(strSubstring, "\\", "\\\\", false, 4, null), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strN.length()) {
                return "[text=" + strE + ']';
            }
            return "[size=" + k().length + " text=" + strE + "…]";
        }
        if (k().length <= 64) {
            return "[hex=" + p() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(k().length);
        sb2.append(" hex=");
        int iE = AbstractC0711b.e(this, 64);
        if (iE <= k().length) {
            if (iE < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb2.append((iE == k().length ? this : new C0717h(AbstractC2392i.l(k(), 0, iE))).p());
            sb2.append("…]");
            return sb2.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + k().length + ')').toString());
    }

    public byte u(int i10) {
        return k()[i10];
    }

    public final int w(C0717h other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        return x(other.t(), i10);
    }

    public int x(byte[] other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        for (int iMin = Math.min(AbstractC0711b.e(this, i10), k().length - other.length); -1 < iMin; iMin--) {
            if (AbstractC0711b.a(k(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public final C0717h z() {
        return f("MD5");
    }
}
