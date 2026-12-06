package Dc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.N;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0717h f1628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0717h f1629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0717h f1630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0717h f1631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C0717h f1632e;

    static {
        C0717h.a aVar = C0717h.f1452d;
        f1628a = aVar.d("/");
        f1629b = aVar.d("\\");
        f1630c = aVar.d("/\\");
        f1631d = aVar.d(".");
        f1632e = aVar.d("..");
    }

    public static final N j(N n10, N child, boolean z10) {
        q.g(n10, "<this>");
        q.g(child, "child");
        if (child.f() || child.s() != null) {
            return child;
        }
        C0717h c0717hM = m(n10);
        if (c0717hM == null && (c0717hM = m(child)) == null) {
            c0717hM = s(N.f1381c);
        }
        C0714e c0714e = new C0714e();
        c0714e.H(n10.b());
        if (c0714e.W0() > 0) {
            c0714e.H(c0717hM);
        }
        c0714e.H(child.b());
        return q(c0714e, z10);
    }

    public static final N k(String str, boolean z10) {
        q.g(str, "<this>");
        return q(new C0714e().N(str), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(N n10) {
        int iY = C0717h.y(n10.b(), f1628a, 0, 2, null);
        return iY != -1 ? iY : C0717h.y(n10.b(), f1629b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0717h m(N n10) {
        C0717h c0717hB = n10.b();
        C0717h c0717h = f1628a;
        if (C0717h.s(c0717hB, c0717h, 0, 2, null) != -1) {
            return c0717h;
        }
        C0717h c0717hB2 = n10.b();
        C0717h c0717h2 = f1629b;
        if (C0717h.s(c0717hB2, c0717h2, 0, 2, null) != -1) {
            return c0717h2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(N n10) {
        return n10.b().h(f1632e) && (n10.b().H() == 2 || n10.b().B(n10.b().H() + (-3), f1628a, 0, 1) || n10.b().B(n10.b().H() + (-3), f1629b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(N n10) {
        if (n10.b().H() == 0) {
            return -1;
        }
        if (n10.b().i(0) == 47) {
            return 1;
        }
        if (n10.b().i(0) == 92) {
            if (n10.b().H() <= 2 || n10.b().i(1) != 92) {
                return 1;
            }
            int iQ = n10.b().q(f1629b, 2);
            return iQ == -1 ? n10.b().H() : iQ;
        }
        if (n10.b().H() > 2 && n10.b().i(1) == 58 && n10.b().i(2) == 92) {
            char cI = (char) n10.b().i(0);
            if ('a' <= cI && cI < '{') {
                return 3;
            }
            if ('A' <= cI && cI < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(C0714e c0714e, C0717h c0717h) {
        if (!q.b(c0717h, f1629b) || c0714e.W0() < 2 || c0714e.X(1L) != 58) {
            return false;
        }
        char cX = (char) c0714e.X(0L);
        if ('a' > cX || cX >= '{') {
            return 'A' <= cX && cX < '[';
        }
        return true;
    }

    public static final N q(C0714e c0714e, boolean z10) throws EOFException {
        C0717h c0717h;
        C0717h c0717hV0;
        q.g(c0714e, "<this>");
        C0714e c0714e2 = new C0714e();
        C0717h c0717hR = null;
        int i10 = 0;
        while (true) {
            if (!c0714e.j0(0L, f1628a)) {
                c0717h = f1629b;
                if (!c0714e.j0(0L, c0717h)) {
                    break;
                }
            }
            byte b10 = c0714e.readByte();
            if (c0717hR == null) {
                c0717hR = r(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && q.b(c0717hR, c0717h);
        if (z11) {
            q.d(c0717hR);
            c0714e2.H(c0717hR);
            c0714e2.H(c0717hR);
        } else if (i10 > 0) {
            q.d(c0717hR);
            c0714e2.H(c0717hR);
        } else {
            long jD1 = c0714e.d1(f1630c);
            if (c0717hR == null) {
                c0717hR = jD1 == -1 ? s(N.f1381c) : r(c0714e.X(jD1));
            }
            if (p(c0714e, c0717hR)) {
                if (jD1 == 2) {
                    c0714e2.J0(c0714e, 3L);
                } else {
                    c0714e2.J0(c0714e, 2L);
                }
            }
        }
        boolean z12 = c0714e2.W0() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c0714e.F0()) {
            long jD2 = c0714e.d1(f1630c);
            if (jD2 == -1) {
                c0717hV0 = c0714e.U0();
            } else {
                c0717hV0 = c0714e.v0(jD2);
                c0714e.readByte();
            }
            C0717h c0717h2 = f1632e;
            if (q.b(c0717hV0, c0717h2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || q.b(AbstractC2399p.m0(arrayList), c0717h2)))) {
                        arrayList.add(c0717hV0);
                    } else if (!z11 || arrayList.size() != 1) {
                        AbstractC2399p.H(arrayList);
                    }
                }
            } else if (!q.b(c0717hV0, f1631d) && !q.b(c0717hV0, C0717h.f1453e)) {
                arrayList.add(c0717hV0);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c0714e2.H(c0717hR);
            }
            c0714e2.H((C0717h) arrayList.get(i11));
        }
        if (c0714e2.W0() == 0) {
            c0714e2.H(f1631d);
        }
        return new N(c0714e2.U0());
    }

    private static final C0717h r(byte b10) {
        if (b10 == 47) {
            return f1628a;
        }
        if (b10 == 92) {
            return f1629b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0717h s(String str) {
        if (q.b(str, "/")) {
            return f1628a;
        }
        if (q.b(str, "\\")) {
            return f1629b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
