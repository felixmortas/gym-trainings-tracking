package G6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f3158g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f3159h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3160i;

    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f3161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f3162d;

        a(List list, Matrix matrix) {
            this.f3161c = list;
            this.f3162d = matrix;
        }

        @Override // G6.m.g
        public void b(Matrix matrix, F6.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f3161c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(this.f3162d, aVar, i10, canvas);
            }
        }
    }

    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f3164c;

        public b(d dVar) {
            this.f3164c = dVar;
        }

        @Override // G6.m.g
        public void b(Matrix matrix, F6.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f3164c.k(), this.f3164c.o(), this.f3164c.l(), this.f3164c.j()), i10, this.f3164c.m(), this.f3164c.n());
        }
    }

    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f3165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f3166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f3167e;

        public c(e eVar, float f10, float f11) {
            this.f3165c = eVar;
            this.f3166d = f10;
            this.f3167e = f11;
        }

        @Override // G6.m.g
        public void b(Matrix matrix, F6.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f3165c.f3176c - this.f3167e, this.f3165c.f3175b - this.f3166d), 0.0f);
            this.f3179a.set(matrix);
            this.f3179a.preTranslate(this.f3166d, this.f3167e);
            this.f3179a.preRotate(c());
            aVar.b(canvas, this.f3179a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f3165c.f3176c - this.f3167e) / (this.f3165c.f3175b - this.f3166d)));
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f3168h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3172e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3173f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3174g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f3172e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f3169b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f3171d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f3173f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f3174g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f3170c;
        }

        private void p(float f10) {
            this.f3172e = f10;
        }

        private void q(float f10) {
            this.f3169b = f10;
        }

        private void r(float f10) {
            this.f3171d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f3173f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f3174g = f10;
        }

        private void u(float f10) {
            this.f3170c = f10;
        }

        @Override // G6.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3177a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f3168h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f3175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f3176c;

        @Override // G6.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3177a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f3175b, this.f3176c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f3177a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f3178b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f3179a = new Matrix();

        g() {
        }

        public final void a(F6.a aVar, int i10, Canvas canvas) {
            b(f3178b, aVar, i10, canvas);
        }

        public abstract void b(Matrix matrix, F6.a aVar, int i10, Canvas canvas);
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f3159h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f3159h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f3156e;
    }

    private float h() {
        return this.f3157f;
    }

    private void p(float f10) {
        this.f3156e = f10;
    }

    private void q(float f10) {
        this.f3157f = f10;
    }

    private void r(float f10) {
        this.f3154c = f10;
    }

    private void s(float f10) {
        this.f3155d = f10;
    }

    private void t(float f10) {
        this.f3152a = f10;
    }

    private void u(float f10) {
        this.f3153b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f3158g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f3158g.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) this.f3158g.get(i10)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f3160i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f3159h), new Matrix(matrix));
    }

    float i() {
        return this.f3154c;
    }

    float j() {
        return this.f3155d;
    }

    float k() {
        return this.f3152a;
    }

    float l() {
        return this.f3153b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f3175b = f10;
        eVar.f3176c = f11;
        this.f3158g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f3158g.clear();
        this.f3159h.clear();
        this.f3160i = false;
    }
}
