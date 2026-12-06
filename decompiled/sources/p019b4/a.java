package p019b4;

import E3.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f16831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f16832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f16833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f16834f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f16837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f16838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f16839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f16840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f16841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[][] f16842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f16843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f16844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f16845q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0299a f16830b = new C0299a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f16835g = f.a("GIF87a");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f16836h = f.a("GIF89a");

    /* JADX INFO: renamed from: b4.a$a, reason: collision with other inner class name */
    public static final class C0299a {
        public /* synthetic */ C0299a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c i(byte[] bArr, int i10) {
            if (!b.h(bArr, 0, i10)) {
                throw new IllegalStateException("Check failed.");
            }
            if (b.g(bArr, 0)) {
                return b.f16853g;
            }
            if (b.f(bArr, 0)) {
                return b.f16854h;
            }
            if (!b.c(bArr, 0, i10)) {
                return c.f16862d;
            }
            if (b.b(bArr, 0)) {
                return b.f16857k;
            }
            return b.d(bArr, 0) ? b.f16856j : b.f16855i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(byte[] bArr, int i10) {
            if (i10 < a.f16837i.length) {
                return false;
            }
            return f.c(bArr, a.f16837i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(byte[] bArr, int i10) {
            if (i10 >= a.f16845q) {
                return f.c(bArr, a.f16843o) || f.c(bArr, a.f16844p);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l(byte[] bArr, int i10) {
            if (i10 < 6) {
                return false;
            }
            return f.c(bArr, a.f16835g) || f.c(bArr, a.f16836h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(byte[] bArr, int i10) {
            if (i10 < 12 || bArr[3] < 8 || !f.b(bArr, a.f16841m, 4)) {
                return false;
            }
            for (byte[] bArr2 : a.f16842n) {
                if (f.b(bArr, bArr2, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean n(byte[] bArr, int i10) {
            if (i10 < a.f16839k.length) {
                return false;
            }
            return f.c(bArr, a.f16839k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean o(byte[] bArr, int i10) {
            return i10 >= a.f16831c.length && f.c(bArr, a.f16831c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p(byte[] bArr, int i10) {
            return i10 >= a.f16833e.length && f.c(bArr, a.f16833e);
        }

        private C0299a() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f16831c = bArr;
        f16832d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f16833e = bArr2;
        f16834f = bArr2.length;
        byte[] bArrA = f.a("BM");
        f16837i = bArrA;
        f16838j = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f16839k = bArr3;
        f16840l = bArr3.length;
        f16841m = f.a("ftyp");
        f16842n = new byte[][]{f.a("heic"), f.a("heix"), f.a("hevc"), f.a("hevx"), f.a("mif1"), f.a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f16843o = bArr4;
        f16844p = new byte[]{77, 77, 0, 42};
        f16845q = bArr4.length;
    }

    public a() {
        Object objZ = AbstractC2392i.Z(new Integer[]{21, 20, Integer.valueOf(f16832d), Integer.valueOf(f16834f), 6, Integer.valueOf(f16838j), Integer.valueOf(f16840l), 12});
        if (objZ == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f16846a = ((Number) objZ).intValue();
    }

    @Override // b4.c.b
    public c determineFormat(byte[] headerBytes, int i10) {
        q.g(headerBytes, "headerBytes");
        if (b.h(headerBytes, 0, i10)) {
            return f16830b.i(headerBytes, i10);
        }
        C0299a c0299a = f16830b;
        if (c0299a.o(headerBytes, i10)) {
            return b.f16848b;
        }
        if (c0299a.p(headerBytes, i10)) {
            return b.f16849c;
        }
        if (c0299a.l(headerBytes, i10)) {
            return b.f16850d;
        }
        if (c0299a.j(headerBytes, i10)) {
            return b.f16851e;
        }
        if (c0299a.n(headerBytes, i10)) {
            return b.f16852f;
        }
        if (c0299a.m(headerBytes, i10)) {
            return b.f16858l;
        }
        return c0299a.k(headerBytes, i10) ? b.f16859m : c.f16862d;
    }

    @Override // b4.c.b
    public int getHeaderSize() {
        return this.f16846a;
    }
}
