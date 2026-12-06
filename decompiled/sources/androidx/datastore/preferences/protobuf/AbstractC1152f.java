package androidx.datastore.preferences.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1152f implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1152f f13267b = new i(AbstractC1166u.f13489d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC0247f f13268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator f13269d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13270a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$a */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13271a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13272b;

        a() {
            this.f13272b = AbstractC1152f.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.g
        public byte c() {
            int i10 = this.f13271a;
            if (i10 >= this.f13272b) {
                throw new NoSuchElementException();
            }
            this.f13271a = i10 + 1;
            return AbstractC1152f.this.m(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13271a < this.f13272b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$b */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC1152f abstractC1152f, AbstractC1152f abstractC1152f2) {
            g it = abstractC1152f.iterator();
            g it2 = abstractC1152f2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC1152f.u(it.c())).compareTo(Integer.valueOf(AbstractC1152f.u(it2.c())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC1152f.size()).compareTo(Integer.valueOf(abstractC1152f2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$c */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$d */
    private static final class d implements InterfaceC0247f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.InterfaceC0247f
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$e */
    private static final class e extends i {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f13274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f13275g;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC1152f.f(i10, i10 + i11, bArr.length);
            this.f13274f = i10;
            this.f13275g = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.i
        protected int E() {
            return this.f13274f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.i, androidx.datastore.preferences.protobuf.AbstractC1152f
        public byte c(int i10) {
            AbstractC1152f.e(i10, size());
            return this.f13276e[this.f13274f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.i, androidx.datastore.preferences.protobuf.AbstractC1152f
        protected void l(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f13276e, E() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.i, androidx.datastore.preferences.protobuf.AbstractC1152f
        byte m(int i10) {
            return this.f13276e[this.f13274f + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.i, androidx.datastore.preferences.protobuf.AbstractC1152f
        public int size() {
            return this.f13275g;
        }

        Object writeReplace() {
            return AbstractC1152f.A(t());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$f, reason: collision with other inner class name */
    private interface InterfaceC0247f {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$g */
    public interface g extends Iterator {
        byte c();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$h */
    static abstract class h extends AbstractC1152f {
        private static final long serialVersionUID = 1;

        h() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$i */
    private static class i extends h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f13276e;

        i(byte[] bArr) {
            bArr.getClass();
            this.f13276e = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        final void C(AbstractC1151e abstractC1151e) {
            abstractC1151e.a(this.f13276e, E(), size());
        }

        final boolean D(AbstractC1152f abstractC1152f, int i10, int i11) {
            if (i11 > abstractC1152f.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > abstractC1152f.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + abstractC1152f.size());
            }
            if (!(abstractC1152f instanceof i)) {
                return abstractC1152f.s(i10, i12).equals(s(0, i11));
            }
            i iVar = (i) abstractC1152f;
            byte[] bArr = this.f13276e;
            byte[] bArr2 = iVar.f13276e;
            int iE = E() + i11;
            int iE2 = E();
            int iE3 = iVar.E() + i10;
            while (iE2 < iE) {
                if (bArr[iE2] != bArr2[iE3]) {
                    return false;
                }
                iE2++;
                iE3++;
            }
            return true;
        }

        protected int E() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        public byte c(int i10) {
            return this.f13276e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC1152f) || size() != ((AbstractC1152f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iR = r();
            int iR2 = iVar.r();
            if (iR == 0 || iR2 == 0 || iR == iR2) {
                return D(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        protected void l(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f13276e, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        byte m(int i10) {
            return this.f13276e[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        public final boolean n() {
            int iE = E();
            return k0.n(this.f13276e, iE, size() + iE);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        protected final int q(int i10, int i11, int i12) {
            return AbstractC1166u.h(i10, this.f13276e, E() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        public final AbstractC1152f s(int i10, int i11) {
            int iF = AbstractC1152f.f(i10, i11, size());
            return iF == 0 ? AbstractC1152f.f13267b : new e(this.f13276e, E() + i10, iF);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        public int size() {
            return this.f13276e.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f
        protected final String x(Charset charset) {
            return new String(this.f13276e, E(), size(), charset);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$j */
    private static final class j implements InterfaceC0247f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1152f.InterfaceC0247f
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f13268c = AbstractC1150d.c() ? new j(aVar) : new d(aVar);
        f13269d = new b();
    }

    AbstractC1152f() {
    }

    static AbstractC1152f A(byte[] bArr) {
        return new i(bArr);
    }

    static AbstractC1152f B(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    static void e(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    static int f(int i10, int i11, int i12) {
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

    public static AbstractC1152f g(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    public static AbstractC1152f h(byte[] bArr, int i10, int i11) {
        f(i10, i10 + i11, bArr.length);
        return new i(f13268c.a(bArr, i10, i11));
    }

    public static AbstractC1152f i(String str) {
        return new i(str.getBytes(AbstractC1166u.f13487b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u(byte b10) {
        return b10 & 255;
    }

    private String z() {
        if (size() <= 50) {
            return d0.a(this);
        }
        return d0.a(s(0, 47)) + "...";
    }

    abstract void C(AbstractC1151e abstractC1151e);

    public abstract byte c(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iQ = this.f13270a;
        if (iQ == 0) {
            int size = size();
            iQ = q(size, 0, size);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f13270a = iQ;
        }
        return iQ;
    }

    protected abstract void l(byte[] bArr, int i10, int i11, int i12);

    abstract byte m(int i10);

    public abstract boolean n();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    protected abstract int q(int i10, int i11, int i12);

    protected final int r() {
        return this.f13270a;
    }

    public abstract AbstractC1152f s(int i10, int i11);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return AbstractC1166u.f13489d;
        }
        byte[] bArr = new byte[size];
        l(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), z());
    }

    public final String w(Charset charset) {
        return size() == 0 ? "" : x(charset);
    }

    protected abstract String x(Charset charset);

    public final String y() {
        return w(AbstractC1166u.f13487b);
    }
}
