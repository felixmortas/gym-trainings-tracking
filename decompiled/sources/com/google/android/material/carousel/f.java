package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f22150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f22151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22153d;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f22154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f22155b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f22157d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f22158e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f22156c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f22159f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22160g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f22161h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22162i = -1;

        b(float f10, float f11) {
            this.f22154a = f10;
            this.f22155b = f11;
        }

        private static float j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        b a(float f10, float f11, float f12) {
            return d(f10, f11, f12, false, true);
        }

        b b(float f10, float f11, float f12) {
            return c(f10, f11, f12, false);
        }

        b c(float f10, float f11, float f12, boolean z10) {
            return d(f10, f11, f12, z10, false);
        }

        b d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f22155b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return e(f10, f11, f12, z10, z11, fAbs);
        }

        b e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        b f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f22162i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f22162i = this.f22156c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f22157d == null) {
                    this.f22157d = cVar;
                    this.f22159f = this.f22156c.size();
                }
                if (this.f22160g != -1 && this.f22156c.size() - this.f22160g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f22157d.f22166d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f22158e = cVar;
                this.f22160g = this.f22156c.size();
            } else {
                if (this.f22157d == null && cVar.f22166d < this.f22161h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f22158e != null && cVar.f22166d > this.f22161h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f22161h = cVar.f22166d;
            this.f22156c.add(cVar);
            return this;
        }

        b g(float f10, float f11, float f12, int i10) {
            return h(f10, f11, f12, i10, false);
        }

        b h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        f i() {
            if (this.f22157d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f22156c.size(); i10++) {
                c cVar = (c) this.f22156c.get(i10);
                arrayList.add(new c(j(this.f22157d.f22164b, this.f22154a, this.f22159f, i10), cVar.f22164b, cVar.f22165c, cVar.f22166d, cVar.f22167e, cVar.f22168f, cVar.f22169g, cVar.f22170h));
            }
            return new f(this.f22154a, arrayList, this.f22159f, this.f22160g);
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f22163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f22164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f22165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f22166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f22167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f22168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f22169g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f22170h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(p223q6.a.a(cVar.f22163a, cVar2.f22163a, f10), p223q6.a.a(cVar.f22164b, cVar2.f22164b, f10), p223q6.a.a(cVar.f22165c, cVar2.f22165c, f10), p223q6.a.a(cVar.f22166d, cVar2.f22166d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f22163a = f10;
            this.f22164b = f11;
            this.f22165c = f12;
            this.f22166d = f13;
            this.f22167e = z10;
            this.f22168f = f14;
            this.f22169g = f15;
            this.f22170h = f16;
        }
    }

    static f m(f fVar, f fVar2, float f10) {
        if (fVar.f() != fVar2.f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listG = fVar.g();
        List listG2 = fVar2.g();
        if (listG.size() != listG2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < fVar.g().size(); i10++) {
            arrayList.add(c.a((c) listG.get(i10), (c) listG2.get(i10), f10));
        }
        return new f(fVar.f(), arrayList, p223q6.a.c(fVar.b(), fVar2.b(), f10), p223q6.a.c(fVar.i(), fVar2.i(), f10));
    }

    static f n(f fVar, float f10) {
        b bVar = new b(fVar.f(), f10);
        float f11 = (f10 - fVar.j().f22164b) - (fVar.j().f22166d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            c cVar = (c) fVar.g().get(size);
            bVar.d((cVar.f22166d / 2.0f) + f11, cVar.f22165c, cVar.f22166d, size >= fVar.b() && size <= fVar.i(), cVar.f22167e);
            f11 += cVar.f22166d;
            size--;
        }
        return bVar.i();
    }

    c a() {
        return (c) this.f22151b.get(this.f22152c);
    }

    int b() {
        return this.f22152c;
    }

    c c() {
        return (c) this.f22151b.get(0);
    }

    c d() {
        for (int i10 = 0; i10 < this.f22151b.size(); i10++) {
            c cVar = (c) this.f22151b.get(i10);
            if (!cVar.f22167e) {
                return cVar;
            }
        }
        return null;
    }

    List e() {
        return this.f22151b.subList(this.f22152c, this.f22153d + 1);
    }

    float f() {
        return this.f22150a;
    }

    List g() {
        return this.f22151b;
    }

    c h() {
        return (c) this.f22151b.get(this.f22153d);
    }

    int i() {
        return this.f22153d;
    }

    c j() {
        List list = this.f22151b;
        return (c) list.get(list.size() - 1);
    }

    c k() {
        for (int size = this.f22151b.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f22151b.get(size);
            if (!cVar.f22167e) {
                return cVar;
            }
        }
        return null;
    }

    int l() {
        Iterator it = this.f22151b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f22167e) {
                i10++;
            }
        }
        return this.f22151b.size() - i10;
    }

    private f(float f10, List list, int i10, int i11) {
        this.f22150a = f10;
        this.f22151b = Collections.unmodifiableList(list);
        this.f22152c = i10;
        this.f22153d = i11;
    }
}
