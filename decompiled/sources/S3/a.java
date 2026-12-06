package S3;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.C1387f;
import com.facebook.drawee.drawable.InterfaceC1384c;
import com.facebook.drawee.drawable.g;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import java.util.Iterator;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements U3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f6915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f6917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f6918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1387f f6919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f6920f;

    a(b bVar) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f6915a = colorDrawable;
        if (p221q4.b.d()) {
            p221q4.b.a("GenericDraweeHierarchy()");
        }
        this.f6916b = bVar.p();
        this.f6917c = bVar.s();
        g gVar = new g(colorDrawable);
        this.f6920f = gVar;
        int i10 = 1;
        int size = bVar.j() != null ? bVar.j().size() : 1;
        int i11 = (size == 0 ? 1 : size) + (bVar.m() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i11 + 6];
        drawableArr[0] = i(bVar.e(), null);
        drawableArr[1] = i(bVar.k(), bVar.l());
        drawableArr[2] = h(gVar, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = i(bVar.n(), bVar.o());
        drawableArr[4] = i(bVar.q(), bVar.r());
        drawableArr[5] = i(bVar.h(), bVar.i());
        if (i11 > 0) {
            if (bVar.j() != null) {
                Iterator it = bVar.j().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    drawableArr[i10 + 6] = i((Drawable) it.next(), null);
                    i10++;
                }
            }
            if (bVar.m() != null) {
                drawableArr[i10 + 6] = i(bVar.m(), null);
            }
        }
        C1387f c1387f = new C1387f(drawableArr, false, 2);
        this.f6919e = c1387f;
        c1387f.r(bVar.g());
        d dVar = new d(f.e(c1387f, this.f6917c));
        this.f6918d = dVar;
        dVar.mutate();
        t();
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    private Drawable h(Drawable drawable, q qVar, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return f.g(drawable, qVar, pointF);
    }

    private Drawable i(Drawable drawable, q qVar) {
        return f.f(f.d(drawable, this.f6917c, this.f6916b), qVar);
    }

    private void j(int i10) {
        if (i10 >= 0) {
            this.f6919e.j(i10);
        }
    }

    private void k() {
        l(1);
        l(2);
        l(3);
        l(4);
        l(5);
    }

    private void l(int i10) {
        if (i10 >= 0) {
            this.f6919e.k(i10);
        }
    }

    private InterfaceC1384c o(int i10) {
        InterfaceC1384c interfaceC1384cC = this.f6919e.c(i10);
        interfaceC1384cC.getDrawable();
        return interfaceC1384cC.getDrawable() instanceof o ? (o) interfaceC1384cC.getDrawable() : interfaceC1384cC;
    }

    private o q(int i10) {
        InterfaceC1384c interfaceC1384cO = o(i10);
        return interfaceC1384cO instanceof o ? (o) interfaceC1384cO : f.k(interfaceC1384cO, q.f19517a);
    }

    private boolean r(int i10) {
        return o(i10) instanceof o;
    }

    private void s() {
        this.f6920f.setDrawable(this.f6915a);
    }

    private void t() {
        C1387f c1387f = this.f6919e;
        if (c1387f != null) {
            c1387f.f();
            this.f6919e.i();
            k();
            j(1);
            this.f6919e.l();
            this.f6919e.h();
        }
    }

    private void v(int i10, Drawable drawable) {
        if (drawable == null) {
            this.f6919e.e(i10, null);
        } else {
            o(i10).setDrawable(f.d(drawable, this.f6917c, this.f6916b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y(float f10) {
        Drawable drawableB = this.f6919e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f10 >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            l(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            j(3);
        }
        drawableB.setLevel(Math.round(f10 * 10000.0f));
    }

    public void A(e eVar) {
        this.f6917c = eVar;
        f.j(this.f6918d, eVar);
        for (int i10 = 0; i10 < this.f6919e.d(); i10++) {
            f.i(o(i10), this.f6917c, this.f6916b);
        }
    }

    @Override // U3.b
    public Rect a() {
        return this.f6918d.getBounds();
    }

    @Override // U3.c
    public void b(Throwable th) {
        this.f6919e.f();
        k();
        if (this.f6919e.b(4) != null) {
            j(4);
        } else {
            j(1);
        }
        this.f6919e.h();
    }

    @Override // U3.c
    public void c(Throwable th) {
        this.f6919e.f();
        k();
        if (this.f6919e.b(5) != null) {
            j(5);
        } else {
            j(1);
        }
        this.f6919e.h();
    }

    @Override // U3.c
    public void d(float f10, boolean z10) {
        if (this.f6919e.b(3) == null) {
            return;
        }
        this.f6919e.f();
        y(f10);
        if (z10) {
            this.f6919e.l();
        }
        this.f6919e.h();
    }

    @Override // U3.b
    public Drawable e() {
        return this.f6918d;
    }

    @Override // U3.c
    public void f(Drawable drawable, float f10, boolean z10) {
        Drawable drawableD = f.d(drawable, this.f6917c, this.f6916b);
        drawableD.mutate();
        this.f6920f.setDrawable(drawableD);
        this.f6919e.f();
        k();
        j(2);
        y(f10);
        if (z10) {
            this.f6919e.l();
        }
        this.f6919e.h();
    }

    @Override // U3.c
    public void g(Drawable drawable) {
        this.f6918d.i(drawable);
    }

    public PointF m() {
        if (r(2)) {
            return q(2).k();
        }
        return null;
    }

    public q n() {
        if (r(2)) {
            return q(2).l();
        }
        return null;
    }

    public e p() {
        return this.f6917c;
    }

    @Override // U3.c
    public void reset() {
        s();
        t();
    }

    public void u(q qVar) {
        k.g(qVar);
        q(2).n(qVar);
    }

    public void w(int i10) {
        this.f6919e.r(i10);
    }

    public void x(Drawable drawable, q qVar) {
        v(1, drawable);
        q(1).n(qVar);
    }

    public void z(Drawable drawable) {
        v(3, drawable);
    }
}
