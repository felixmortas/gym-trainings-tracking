package L3;

import W3.l;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.drawee.drawable.AbstractC1382a;
import com.facebook.drawee.drawable.InterfaceC1384c;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import com.facebook.imagepipeline.image.j;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p061e4.x;
import p285v3.i;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class e extends P3.a {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final Class f4491M = e.class;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p143k4.a f4492A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p285v3.f f4493B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final x f4494C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p194o3.d f4495D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n f4496E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f4497F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p285v3.f f4498G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private M3.a f4499H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Set f4500I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b f4501J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b[] f4502K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private com.facebook.imagepipeline.request.b f4503L;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Resources f4504z;

    public e(Resources resources, O3.a aVar, p143k4.a aVar2, Executor executor, x xVar, p285v3.f fVar) {
        super(aVar, executor, null, null);
        this.f4504z = resources;
        this.f4492A = new a(resources, aVar2);
        this.f4493B = fVar;
        this.f4494C = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o j0(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof o) {
            return (o) drawable;
        }
        if (drawable instanceof InterfaceC1384c) {
            return j0(((InterfaceC1384c) drawable).getDrawable());
        }
        if (drawable instanceof AbstractC1382a) {
            AbstractC1382a abstractC1382a = (AbstractC1382a) drawable;
            int iD = abstractC1382a.d();
            for (int i10 = 0; i10 < iD; i10++) {
                o oVarJ0 = j0(abstractC1382a.b(i10));
                if (oVarJ0 != null) {
                    return oVarJ0;
                }
            }
        }
        return null;
    }

    private void p0(n nVar) {
        this.f4496E = nVar;
        t0(null);
    }

    private Drawable s0(p285v3.f fVar, com.facebook.imagepipeline.image.d dVar) {
        Drawable drawableCreateDrawable;
        if (fVar == null) {
            return null;
        }
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            p143k4.a aVar = (p143k4.a) it.next();
            if (aVar.supportsImageType(dVar) && (drawableCreateDrawable = aVar.createDrawable(dVar)) != null) {
                return drawableCreateDrawable;
            }
        }
        return null;
    }

    private void t0(com.facebook.imagepipeline.image.d dVar) {
        if (this.f4497F) {
            if (q() == null) {
                Q3.a aVar = new Q3.a();
                i(new R3.a(aVar));
                Z(aVar);
            }
            if (q() instanceof Q3.a) {
                A0(dVar, (Q3.a) q());
            }
        }
    }

    protected void A0(com.facebook.imagepipeline.image.d dVar, Q3.a aVar) {
        o oVarJ0;
        aVar.j(u());
        U3.b bVarE = e();
        q qVarL = null;
        if (bVarE != null && (oVarJ0 = j0(bVarE.e())) != null) {
            qVarL = oVarJ0.l();
        }
        aVar.m(qVarL);
        String strL0 = l0();
        if (strL0 != null) {
            aVar.b("cc", strL0);
        }
        if (dVar == null) {
            aVar.i();
        } else {
            aVar.k(dVar.getWidth(), dVar.getHeight());
            aVar.l(dVar.getSizeInBytes());
        }
    }

    @Override // P3.a, U3.a
    public void b(U3.b bVar) {
        super.b(bVar);
        t0(null);
    }

    public synchronized void h0(p169m4.e eVar) {
        try {
            if (this.f4500I == null) {
                this.f4500I = new HashSet();
            }
            this.f4500I.add(eVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public Drawable k(p337z3.a aVar) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("PipelineDraweeController#createDrawable");
            }
            k.i(p337z3.a.b0(aVar));
            com.facebook.imagepipeline.image.d dVar = (com.facebook.imagepipeline.image.d) aVar.v();
            t0(dVar);
            Drawable drawableS0 = s0(this.f4498G, dVar);
            if (drawableS0 != null) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                return drawableS0;
            }
            Drawable drawableS1 = s0(this.f4493B, dVar);
            if (drawableS1 != null) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                return drawableS1;
            }
            Drawable drawableCreateDrawable = this.f4492A.createDrawable(dVar);
            if (drawableCreateDrawable != null) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                return drawableCreateDrawable;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + dVar);
        } catch (Throwable th) {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public p337z3.a m() {
        p194o3.d dVar;
        if (p221q4.b.d()) {
            p221q4.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            x xVar = this.f4494C;
            if (xVar != null && (dVar = this.f4495D) != null) {
                p337z3.a aVar = xVar.get(dVar);
                if (aVar == null || ((com.facebook.imagepipeline.image.d) aVar.v()).getQualityInfo().a()) {
                    return aVar;
                }
                aVar.close();
                return null;
            }
            return null;
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    protected String l0() {
        Object objN = n();
        if (objN == null) {
            return null;
        }
        return objN.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public int w(p337z3.a aVar) {
        if (aVar != null) {
            return aVar.M();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public j x(p337z3.a aVar) {
        k.i(p337z3.a.b0(aVar));
        return ((com.facebook.imagepipeline.image.d) aVar.v()).getImageInfo();
    }

    public synchronized p169m4.e o0() {
        Set set = this.f4500I;
        if (set == null) {
            return null;
        }
        return new p169m4.c(set);
    }

    public void q0(n nVar, String str, p194o3.d dVar, Object obj, p285v3.f fVar) {
        if (p221q4.b.d()) {
            p221q4.b.a("PipelineDraweeController#initialize");
        }
        super.C(str, obj);
        p0(nVar);
        this.f4495D = dVar;
        y0(fVar);
        t0(null);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    @Override // P3.a
    protected F3.c r() {
        if (p221q4.b.d()) {
            p221q4.b.a("PipelineDraweeController#getDataSource");
        }
        if (p298w3.a.w(2)) {
            p298w3.a.y(f4491M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        F3.c cVar = (F3.c) this.f4496E.get();
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
        return cVar;
    }

    protected synchronized void r0(W3.g gVar, P3.b bVar) {
        try {
            M3.a aVar = this.f4499H;
            if (aVar != null) {
                aVar.f();
            }
            if (gVar != null) {
                if (this.f4499H == null) {
                    this.f4499H = new M3.a(AwakeTimeSinceBootClock.get(), this);
                }
                this.f4499H.c(gVar);
                this.f4499H.g(true);
            }
            this.f4501J = (com.facebook.imagepipeline.request.b) bVar.l();
            this.f4502K = (com.facebook.imagepipeline.request.b[]) bVar.k();
            this.f4503L = (com.facebook.imagepipeline.request.b) bVar.m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // P3.a
    public String toString() {
        return i.b(this).b("super", super.toString()).b("dataSourceSupplier", this.f4496E).toString();
    }

    @Override // P3.a
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public Map J(j jVar) {
        if (jVar == null) {
            return null;
        }
        return jVar.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void L(String str, p337z3.a aVar) {
        super.L(str, aVar);
        synchronized (this) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void Q(p337z3.a aVar) {
        p337z3.a.o(aVar);
    }

    public synchronized void x0(p169m4.e eVar) {
        Set set = this.f4500I;
        if (set == null) {
            return;
        }
        set.remove(eVar);
    }

    @Override // P3.a
    protected Uri y() {
        return l.a(this.f4501J, this.f4503L, this.f4502K, com.facebook.imagepipeline.request.b.REQUEST_TO_URI_FN);
    }

    public void y0(p285v3.f fVar) {
        this.f4498G = fVar;
    }

    public void z0(boolean z10) {
        this.f4497F = z10;
    }

    @Override // P3.a
    protected void O(Drawable drawable) {
    }
}
