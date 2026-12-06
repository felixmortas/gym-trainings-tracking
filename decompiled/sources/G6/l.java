package G6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f3134a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f3135b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f3136c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f3137d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f3138e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f3139f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f3140g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f3141h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f3142i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f3143j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f3144k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3145l = true;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f3146a = new l();
    }

    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f3147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f3148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f3149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f3150d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f3151e;

        c(k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f3150d = bVar;
            this.f3147a = kVar;
            this.f3151e = f10;
            this.f3149c = rectF;
            this.f3148b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f3134a[i10] = new m();
            this.f3135b[i10] = new Matrix();
            this.f3136c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(c cVar, int i10) {
        this.f3141h[0] = this.f3134a[i10].k();
        this.f3141h[1] = this.f3134a[i10].l();
        this.f3135b[i10].mapPoints(this.f3141h);
        if (i10 == 0) {
            Path path = cVar.f3148b;
            float[] fArr = this.f3141h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f3148b;
            float[] fArr2 = this.f3141h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f3134a[i10].d(this.f3135b[i10], cVar.f3148b);
        b bVar = cVar.f3150d;
        if (bVar != null) {
            bVar.b(this.f3134a[i10], this.f3135b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f3141h[0] = this.f3134a[i10].i();
        this.f3141h[1] = this.f3134a[i10].j();
        this.f3135b[i10].mapPoints(this.f3141h);
        this.f3142i[0] = this.f3134a[i11].k();
        this.f3142i[1] = this.f3134a[i11].l();
        this.f3135b[i11].mapPoints(this.f3142i);
        float[] fArr = this.f3141h;
        float f10 = fArr[0];
        float[] fArr2 = this.f3142i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f3149c, i10);
        this.f3140g.n(0.0f, 0.0f);
        f fVarJ = j(i10, cVar.f3147a);
        fVarJ.b(fMax, fI, cVar.f3151e, this.f3140g);
        this.f3143j.reset();
        this.f3140g.d(this.f3136c[i10], this.f3143j);
        if (this.f3145l && (fVarJ.a() || l(this.f3143j, i10) || l(this.f3143j, i11))) {
            Path path = this.f3143j;
            path.op(path, this.f3139f, Path.Op.DIFFERENCE);
            this.f3141h[0] = this.f3140g.k();
            this.f3141h[1] = this.f3140g.l();
            this.f3136c[i10].mapPoints(this.f3141h);
            Path path2 = this.f3138e;
            float[] fArr3 = this.f3141h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f3140g.d(this.f3136c[i10], this.f3138e);
        } else {
            this.f3140g.d(this.f3136c[i10], cVar.f3148b);
        }
        b bVar = cVar.f3150d;
        if (bVar != null) {
            bVar.a(this.f3140g, this.f3136c[i10], i10);
        }
    }

    private void f(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private G6.c g(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i10) {
        float[] fArr = this.f3141h;
        m mVar = this.f3134a[i10];
        fArr[0] = mVar.f3154c;
        fArr[1] = mVar.f3155d;
        this.f3135b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f3141h[0]) : Math.abs(rectF.centerY() - this.f3141h[1]);
    }

    private f j(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public static l k() {
        return a.f3146a;
    }

    private boolean l(Path path, int i10) {
        this.f3144k.reset();
        this.f3134a[i10].d(this.f3135b[i10], this.f3144k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f3144k.computeBounds(rectF, true);
        path.op(this.f3144k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void m(c cVar, int i10) {
        h(i10, cVar.f3147a).b(this.f3134a[i10], 90.0f, cVar.f3151e, cVar.f3149c, g(i10, cVar.f3147a));
        float fA = a(i10);
        this.f3135b[i10].reset();
        f(i10, cVar.f3149c, this.f3137d);
        Matrix matrix = this.f3135b[i10];
        PointF pointF = this.f3137d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f3135b[i10].preRotate(fA);
    }

    private void n(int i10) {
        this.f3141h[0] = this.f3134a[i10].i();
        this.f3141h[1] = this.f3134a[i10].j();
        this.f3135b[i10].mapPoints(this.f3141h);
        float fA = a(i10);
        this.f3136c[i10].reset();
        Matrix matrix = this.f3136c[i10];
        float[] fArr = this.f3141h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f3136c[i10].preRotate(fA);
    }

    public void d(k kVar, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f3138e.rewind();
        this.f3139f.rewind();
        this.f3139f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f3138e.close();
        if (this.f3138e.isEmpty()) {
            return;
        }
        path.op(this.f3138e, Path.Op.UNION);
    }

    public void e(k kVar, float f10, RectF rectF, Path path) {
        d(kVar, f10, rectF, null, path);
    }
}
