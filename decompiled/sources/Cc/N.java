package Cc;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class N implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f1380b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f1381c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0717h f1382a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ N d(a aVar, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(file, z10);
        }

        public static /* synthetic */ N e(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.b(str, z10);
        }

        public static /* synthetic */ N f(a aVar, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.c(path, z10);
        }

        public final N a(File file, boolean z10) {
            kotlin.jvm.internal.q.g(file, "<this>");
            String string = file.toString();
            kotlin.jvm.internal.q.f(string, "toString(...)");
            return b(string, z10);
        }

        public final N b(String str, boolean z10) {
            kotlin.jvm.internal.q.g(str, "<this>");
            return Dc.d.k(str, z10);
        }

        public final N c(Path path, boolean z10) {
            kotlin.jvm.internal.q.g(path, "<this>");
            return b(path.toString(), z10);
        }

        private a() {
        }
    }

    static {
        String separator = File.separator;
        kotlin.jvm.internal.q.f(separator, "separator");
        f1381c = separator;
    }

    public N(C0717h bytes) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        this.f1382a = bytes;
    }

    public static /* synthetic */ N p(N n10, N n11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return n10.m(n11, z10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(N other) {
        kotlin.jvm.internal.q.g(other, "other");
        return b().compareTo(other.b());
    }

    public final C0717h b() {
        return this.f1382a;
    }

    public final N c() {
        int iO = Dc.d.o(this);
        if (iO == -1) {
            return null;
        }
        return new N(b().J(0, iO));
    }

    public final List e() {
        ArrayList arrayList = new ArrayList();
        int iO = Dc.d.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < b().H() && b().i(iO) == 92) {
            iO++;
        }
        int iH = b().H();
        int i10 = iO;
        while (iO < iH) {
            if (b().i(iO) == 47 || b().i(iO) == 92) {
                arrayList.add(b().J(i10, iO));
                i10 = iO + 1;
            }
            iO++;
        }
        if (i10 < b().H()) {
            arrayList.add(b().J(i10, b().H()));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof N) && kotlin.jvm.internal.q.b(((N) obj).b(), b());
    }

    public final boolean f() {
        return Dc.d.o(this) != -1;
    }

    public final String g() {
        return h().N();
    }

    public final C0717h h() {
        int iL = Dc.d.l(this);
        if (iL != -1) {
            return C0717h.K(b(), iL + 1, 0, 2, null);
        }
        return (s() == null || b().H() != 2) ? b() : C0717h.f1453e;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public final N i() {
        return f1380b.b(toString(), true);
    }

    public final N k() {
        if (kotlin.jvm.internal.q.b(b(), Dc.d.f1631d) || kotlin.jvm.internal.q.b(b(), Dc.d.f1628a) || kotlin.jvm.internal.q.b(b(), Dc.d.f1629b) || Dc.d.n(this)) {
            return null;
        }
        int iL = Dc.d.l(this);
        if (iL == 2 && s() != null) {
            if (b().H() == 3) {
                return null;
            }
            return new N(C0717h.K(b(), 0, 3, 1, null));
        }
        if (iL == 1 && b().I(Dc.d.f1629b)) {
            return null;
        }
        if (iL != -1 || s() == null) {
            if (iL == -1) {
                return new N(Dc.d.f1631d);
            }
            return iL == 0 ? new N(C0717h.K(b(), 0, 1, 1, null)) : new N(C0717h.K(b(), 0, iL, 1, null));
        }
        if (b().H() == 2) {
            return null;
        }
        return new N(C0717h.K(b(), 0, 2, 1, null));
    }

    public final N l(N other) {
        kotlin.jvm.internal.q.g(other, "other");
        if (!kotlin.jvm.internal.q.b(c(), other.c())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List listE = e();
        List listE2 = other.e();
        int iMin = Math.min(listE.size(), listE2.size());
        int i10 = 0;
        while (i10 < iMin && kotlin.jvm.internal.q.b(listE.get(i10), listE2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && b().H() == other.b().H()) {
            return a.e(f1380b, ".", false, 1, null);
        }
        if (listE2.subList(i10, listE2.size()).indexOf(Dc.d.f1632e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (kotlin.jvm.internal.q.b(other.b(), Dc.d.f1631d)) {
            return this;
        }
        C0714e c0714e = new C0714e();
        C0717h c0717hM = Dc.d.m(other);
        if (c0717hM == null && (c0717hM = Dc.d.m(this)) == null) {
            c0717hM = Dc.d.s(f1381c);
        }
        int size = listE2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c0714e.H(Dc.d.f1632e);
            c0714e.H(c0717hM);
        }
        int size2 = listE.size();
        while (i10 < size2) {
            c0714e.H((C0717h) listE.get(i10));
            c0714e.H(c0717hM);
            i10++;
        }
        return Dc.d.q(c0714e, false);
    }

    public final N m(N child, boolean z10) {
        kotlin.jvm.internal.q.g(child, "child");
        return Dc.d.j(this, child, z10);
    }

    public final N n(String child) {
        kotlin.jvm.internal.q.g(child, "child");
        return Dc.d.j(this, Dc.d.q(new C0714e().N(child), false), false);
    }

    public final File q() {
        return new File(toString());
    }

    public final Path r() {
        Path path = Paths.get(toString(), new String[0]);
        kotlin.jvm.internal.q.f(path, "get(...)");
        return path;
    }

    public final Character s() {
        if (C0717h.s(b(), Dc.d.f1628a, 0, 2, null) != -1 || b().H() < 2 || b().i(1) != 58) {
            return null;
        }
        char cI = (char) b().i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public String toString() {
        return b().N();
    }
}
