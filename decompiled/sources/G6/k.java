package G6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final G6.c f3109m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f3110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f3111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f3112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f3113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    G6.c f3114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    G6.c f3115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    G6.c f3116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    G6.c f3117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f3118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f3119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f3120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f3121l;

    public interface c {
        G6.c a(G6.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new G6.a(i12));
    }

    private static b d(Context context, int i10, int i11, G6.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(p210p6.j.f34524x4);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(p210p6.j.f34532y4, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(p210p6.j.f34131B4, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(p210p6.j.f34139C4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(p210p6.j.f34123A4, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(p210p6.j.f34540z4, i12);
            G6.c cVarM = m(typedArrayObtainStyledAttributes, p210p6.j.f34147D4, cVar);
            G6.c cVarM2 = m(typedArrayObtainStyledAttributes, p210p6.j.f34171G4, cVarM);
            G6.c cVarM3 = m(typedArrayObtainStyledAttributes, p210p6.j.f34179H4, cVarM);
            G6.c cVarM4 = m(typedArrayObtainStyledAttributes, p210p6.j.f34163F4, cVarM);
            return new b().z(i13, cVarM2).E(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, p210p6.j.f34155E4, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new G6.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, G6.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p210p6.j.f34531y3, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34539z3, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34122A3, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static G6.c m(TypedArray typedArray, int i10, G6.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new G6.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public f h() {
        return this.f3120k;
    }

    public d i() {
        return this.f3113d;
    }

    public G6.c j() {
        return this.f3117h;
    }

    public d k() {
        return this.f3112c;
    }

    public G6.c l() {
        return this.f3116g;
    }

    public f n() {
        return this.f3121l;
    }

    public f o() {
        return this.f3119j;
    }

    public f p() {
        return this.f3118i;
    }

    public d q() {
        return this.f3110a;
    }

    public G6.c r() {
        return this.f3114e;
    }

    public d s() {
        return this.f3111b;
    }

    public G6.c t() {
        return this.f3115f;
    }

    public boolean u(RectF rectF) {
        boolean z10 = this.f3121l.getClass().equals(f.class) && this.f3119j.getClass().equals(f.class) && this.f3118i.getClass().equals(f.class) && this.f3120k.getClass().equals(f.class);
        float fA = this.f3114e.a(rectF);
        return z10 && ((this.f3115f.a(rectF) > fA ? 1 : (this.f3115f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f3117h.a(rectF) > fA ? 1 : (this.f3117h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f3116g.a(rectF) > fA ? 1 : (this.f3116g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f3111b instanceof j) && (this.f3110a instanceof j) && (this.f3112c instanceof j) && (this.f3113d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(G6.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().C(cVar.a(r())).H(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f3110a = bVar.f3122a;
        this.f3111b = bVar.f3123b;
        this.f3112c = bVar.f3124c;
        this.f3113d = bVar.f3125d;
        this.f3114e = bVar.f3126e;
        this.f3115f = bVar.f3127f;
        this.f3116g = bVar.f3128g;
        this.f3117h = bVar.f3129h;
        this.f3118i = bVar.f3130i;
        this.f3119j = bVar.f3131j;
        this.f3120k = bVar.f3132k;
        this.f3121l = bVar.f3133l;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f3122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f3123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f3124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f3125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private G6.c f3126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private G6.c f3127f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private G6.c f3128g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private G6.c f3129h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f3130i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f3131j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f3132k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f3133l;

        public b() {
            this.f3122a = h.b();
            this.f3123b = h.b();
            this.f3124c = h.b();
            this.f3125d = h.b();
            this.f3126e = new G6.a(0.0f);
            this.f3127f = new G6.a(0.0f);
            this.f3128g = new G6.a(0.0f);
            this.f3129h = new G6.a(0.0f);
            this.f3130i = h.c();
            this.f3131j = h.c();
            this.f3132k = h.c();
            this.f3133l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f3108a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f3056a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.f3122a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                B(fN);
            }
            return this;
        }

        public b B(float f10) {
            this.f3126e = new G6.a(f10);
            return this;
        }

        public b C(G6.c cVar) {
            this.f3126e = cVar;
            return this;
        }

        public b D(int i10, float f10) {
            return F(h.a(i10)).G(f10);
        }

        public b E(int i10, G6.c cVar) {
            return F(h.a(i10)).H(cVar);
        }

        public b F(d dVar) {
            this.f3123b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                G(fN);
            }
            return this;
        }

        public b G(float f10) {
            this.f3127f = new G6.a(f10);
            return this;
        }

        public b H(G6.c cVar) {
            this.f3127f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return B(f10).G(f10).w(f10).s(f10);
        }

        public b p(G6.c cVar) {
            return C(cVar).H(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, G6.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f3125d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f10) {
            this.f3129h = new G6.a(f10);
            return this;
        }

        public b t(G6.c cVar) {
            this.f3129h = cVar;
            return this;
        }

        public b u(int i10, G6.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f3124c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f10) {
            this.f3128g = new G6.a(f10);
            return this;
        }

        public b x(G6.c cVar) {
            this.f3128g = cVar;
            return this;
        }

        public b y(int i10, float f10) {
            return A(h.a(i10)).B(f10);
        }

        public b z(int i10, G6.c cVar) {
            return A(h.a(i10)).C(cVar);
        }

        public b(k kVar) {
            this.f3122a = h.b();
            this.f3123b = h.b();
            this.f3124c = h.b();
            this.f3125d = h.b();
            this.f3126e = new G6.a(0.0f);
            this.f3127f = new G6.a(0.0f);
            this.f3128g = new G6.a(0.0f);
            this.f3129h = new G6.a(0.0f);
            this.f3130i = h.c();
            this.f3131j = h.c();
            this.f3132k = h.c();
            this.f3133l = h.c();
            this.f3122a = kVar.f3110a;
            this.f3123b = kVar.f3111b;
            this.f3124c = kVar.f3112c;
            this.f3125d = kVar.f3113d;
            this.f3126e = kVar.f3114e;
            this.f3127f = kVar.f3115f;
            this.f3128g = kVar.f3116g;
            this.f3129h = kVar.f3117h;
            this.f3130i = kVar.f3118i;
            this.f3131j = kVar.f3119j;
            this.f3132k = kVar.f3120k;
            this.f3133l = kVar.f3121l;
        }
    }

    public k() {
        this.f3110a = h.b();
        this.f3111b = h.b();
        this.f3112c = h.b();
        this.f3113d = h.b();
        this.f3114e = new G6.a(0.0f);
        this.f3115f = new G6.a(0.0f);
        this.f3116g = new G6.a(0.0f);
        this.f3117h = new G6.a(0.0f);
        this.f3118i = h.c();
        this.f3119j = h.c();
        this.f3120k = h.c();
        this.f3121l = h.c();
    }
}
