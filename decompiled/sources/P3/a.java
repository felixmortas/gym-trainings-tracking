package P3;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import java.util.Map;
import java.util.concurrent.Executor;
import p285v3.g;
import p285v3.i;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements U3.a, O3.a.InterfaceC0111a, T3.a.InterfaceC0164a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map f5669w = g.of("component_tag", "drawee");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map f5670x = g.of("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Class f5671y = a.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O3.a f5673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private O3.d f5675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T3.a f5676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected d f5677f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private U3.c f5679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f5680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f5681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f5682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5687p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f5688q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private F3.c f5689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f5690s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Drawable f5693v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O3.c f5672a = O3.c.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected W3.d f5678g = new W3.d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5691t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5692u = false;

    /* JADX INFO: renamed from: P3.a$a, reason: collision with other inner class name */
    class C0121a extends F3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5695b;

        C0121a(String str, boolean z10) {
            this.f5694a = str;
            this.f5695b = z10;
        }

        @Override // F3.b
        public void onFailureImpl(F3.c cVar) {
            a.this.K(this.f5694a, cVar, cVar.b(), true);
        }

        @Override // F3.b
        public void onNewResultImpl(F3.c cVar) {
            boolean zIsFinished = cVar.isFinished();
            boolean zE = cVar.e();
            float fD = cVar.d();
            Object result = cVar.getResult();
            if (result != null) {
                a.this.M(this.f5694a, cVar, result, fD, zIsFinished, this.f5695b, zE);
            } else if (zIsFinished) {
                a.this.K(this.f5694a, cVar, new NullPointerException(), true);
            }
        }

        @Override // F3.b, F3.e
        public void onProgressUpdate(F3.c cVar) {
            boolean zIsFinished = cVar.isFinished();
            a.this.N(this.f5694a, cVar, cVar.d(), zIsFinished);
        }
    }

    private static class b extends f {
        private b() {
        }

        public static b d(d dVar, d dVar2) {
            if (p221q4.b.d()) {
                p221q4.b.a("AbstractDraweeController#createInternal");
            }
            b bVar = new b();
            bVar.a(dVar);
            bVar.a(dVar2);
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            return bVar;
        }
    }

    public a(O3.a aVar, Executor executor, String str, Object obj) {
        this.f5673b = aVar;
        this.f5674c = executor;
        B(str, obj);
    }

    private U3.c A() {
        U3.c cVar = this.f5679h;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f5682k);
    }

    private synchronized void B(String str, Object obj) {
        O3.a aVar;
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("AbstractDraweeController#init");
            }
            this.f5672a.b(O3.c.a.ON_INIT_CONTROLLER);
            if (!this.f5691t && (aVar = this.f5673b) != null) {
                aVar.a(this);
            }
            this.f5683l = false;
            this.f5685n = false;
            P();
            this.f5687p = false;
            O3.d dVar = this.f5675d;
            if (dVar != null) {
                dVar.a();
            }
            T3.a aVar2 = this.f5676e;
            if (aVar2 != null) {
                aVar2.a();
                this.f5676e.f(this);
            }
            d dVar2 = this.f5677f;
            if (dVar2 instanceof b) {
                ((b) dVar2).b();
            } else {
                this.f5677f = null;
            }
            U3.c cVar = this.f5679h;
            if (cVar != null) {
                cVar.reset();
                this.f5679h.g(null);
                this.f5679h = null;
            }
            this.f5680i = null;
            if (p298w3.a.w(2)) {
                p298w3.a.A(f5671y, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f5681j, str);
            }
            this.f5681j = str;
            this.f5682k = obj;
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean D(String str, F3.c cVar) {
        if (cVar == null && this.f5689r == null) {
            return true;
        }
        return str.equals(this.f5681j) && cVar == this.f5689r && this.f5684m;
    }

    private void F(String str, Throwable th) {
        if (p298w3.a.w(2)) {
            p298w3.a.B(f5671y, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.f5681j, str, th);
        }
    }

    private void G(String str, Object obj) {
        if (p298w3.a.w(2)) {
            p298w3.a.C(f5671y, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.f5681j, str, v(obj), Integer.valueOf(w(obj)));
        }
    }

    private W3.b.a H(F3.c cVar, Object obj, Uri uri) {
        return I(cVar == null ? null : cVar.getExtras(), J(obj), uri);
    }

    private W3.b.a I(Map map, Map map2, Uri uri) {
        String str;
        PointF pointFM;
        U3.c cVar = this.f5679h;
        if (cVar instanceof S3.a) {
            S3.a aVar = (S3.a) cVar;
            String strValueOf = String.valueOf(aVar.n());
            pointFM = aVar.m();
            str = strValueOf;
        } else {
            str = null;
            pointFM = null;
        }
        return V3.b.a(f5669w, f5670x, map, null, s(), str, pointFM, map2, n(), E(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(String str, F3.c cVar, Throwable th, boolean z10) {
        Drawable drawable;
        if (p221q4.b.d()) {
            p221q4.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!D(str, cVar)) {
            F("ignore_old_datasource @ onFailure", th);
            cVar.close();
            if (p221q4.b.d()) {
                p221q4.b.b();
                return;
            }
            return;
        }
        this.f5672a.b(z10 ? O3.c.a.ON_DATASOURCE_FAILURE : O3.c.a.ON_DATASOURCE_FAILURE_INT);
        if (z10) {
            F("final_failed @ onFailure", th);
            this.f5689r = null;
            this.f5686o = true;
            U3.c cVar2 = this.f5679h;
            if (cVar2 != null) {
                if (this.f5687p && (drawable = this.f5693v) != null) {
                    cVar2.f(drawable, 1.0f, true);
                } else if (f0()) {
                    cVar2.b(th);
                } else {
                    cVar2.c(th);
                }
            }
            S(th, cVar);
        } else {
            F("intermediate_failed @ onFailure", th);
            T(th);
        }
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, F3.c cVar, Object obj, float f10, boolean z10, boolean z11, boolean z12) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!D(str, cVar)) {
                G("ignore_old_datasource @ onNewResult", obj);
                Q(obj);
                cVar.close();
                if (p221q4.b.d()) {
                    p221q4.b.b();
                    return;
                }
                return;
            }
            this.f5672a.b(z10 ? O3.c.a.ON_DATASOURCE_RESULT : O3.c.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableK = k(obj);
                Object obj2 = this.f5690s;
                Drawable drawable = this.f5693v;
                this.f5690s = obj;
                this.f5693v = drawableK;
                try {
                    if (z10) {
                        G("set_final_result @ onNewResult", obj);
                        this.f5689r = null;
                        A().f(drawableK, 1.0f, z11);
                        X(str, obj, cVar);
                    } else if (z12) {
                        G("set_temporary_result @ onNewResult", obj);
                        A().f(drawableK, 1.0f, z11);
                        X(str, obj, cVar);
                    } else {
                        G("set_intermediate_result @ onNewResult", obj);
                        A().f(drawableK, f10, z11);
                        U(str, obj);
                    }
                    if (drawable != null && drawable != drawableK) {
                        O(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        G("release_previous_result @ onNewResult", obj2);
                        Q(obj2);
                    }
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableK) {
                        O(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        G("release_previous_result @ onNewResult", obj2);
                        Q(obj2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                G("drawable_failed @ onNewResult", obj);
                Q(obj);
                K(str, cVar, e10, z10);
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            }
        } catch (Throwable th2) {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(String str, F3.c cVar, float f10, boolean z10) {
        if (!D(str, cVar)) {
            F("ignore_old_datasource @ onProgress", null);
            cVar.close();
        } else {
            if (z10) {
                return;
            }
            this.f5679h.d(f10, false);
        }
    }

    private void P() {
        Map extras;
        boolean z10 = this.f5684m;
        this.f5684m = false;
        this.f5686o = false;
        F3.c cVar = this.f5689r;
        Map map = null;
        if (cVar != null) {
            extras = cVar.getExtras();
            this.f5689r.close();
            this.f5689r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f5693v;
        if (drawable != null) {
            O(drawable);
        }
        if (this.f5688q != null) {
            this.f5688q = null;
        }
        this.f5693v = null;
        Object obj = this.f5690s;
        if (obj != null) {
            Map mapJ = J(x(obj));
            G("release", this.f5690s);
            Q(this.f5690s);
            this.f5690s = null;
            map = mapJ;
        }
        if (z10) {
            V(extras, map);
        }
    }

    private void S(Throwable th, F3.c cVar) {
        W3.b.a aVarH = H(cVar, null, null);
        o().onFailure(this.f5681j, th);
        p().i(this.f5681j, th, aVarH);
    }

    private void T(Throwable th) {
        o().onIntermediateImageFailed(this.f5681j, th);
        p().d(this.f5681j);
    }

    private void U(String str, Object obj) {
        Object objX = x(obj);
        o().onIntermediateImageSet(str, objX);
        p().onIntermediateImageSet(str, objX);
    }

    private void V(Map map, Map map2) {
        o().onRelease(this.f5681j);
        p().k(this.f5681j, I(map, map2, null));
    }

    private void X(String str, Object obj, F3.c cVar) {
        Object objX = x(obj);
        o().onFinalImageSet(str, objX, l());
        p().b(str, objX, H(cVar, objX, null));
    }

    private boolean f0() {
        O3.d dVar;
        return this.f5686o && (dVar = this.f5675d) != null && dVar.e();
    }

    private Rect s() {
        U3.c cVar = this.f5679h;
        if (cVar == null) {
            return null;
        }
        return cVar.a();
    }

    protected void C(String str, Object obj) {
        B(str, obj);
        this.f5691t = false;
        this.f5692u = false;
    }

    protected boolean E() {
        return this.f5692u;
    }

    public abstract Map J(Object obj);

    protected abstract void O(Drawable drawable);

    protected abstract void Q(Object obj);

    public void R(W3.b bVar) {
        this.f5678g.v(bVar);
    }

    protected void W(F3.c cVar, Object obj) {
        o().onSubmit(this.f5681j, this.f5682k);
        p().a(this.f5681j, this.f5682k, H(cVar, obj, y()));
    }

    public void Y(String str) {
        this.f5688q = str;
    }

    protected void Z(Drawable drawable) {
        this.f5680i = drawable;
        U3.c cVar = this.f5679h;
        if (cVar != null) {
            cVar.g(drawable);
        }
    }

    @Override // T3.a.InterfaceC0164a
    public boolean a() {
        if (p298w3.a.w(2)) {
            p298w3.a.z(f5671y, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.f5681j);
        }
        if (!f0()) {
            return false;
        }
        this.f5675d.b();
        this.f5679h.reset();
        g0();
        return true;
    }

    @Override // U3.a
    public void b(U3.b bVar) {
        if (p298w3.a.w(2)) {
            p298w3.a.A(f5671y, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f5681j, bVar);
        }
        this.f5672a.b(bVar != null ? O3.c.a.ON_SET_HIERARCHY : O3.c.a.ON_CLEAR_HIERARCHY);
        if (this.f5684m) {
            this.f5673b.a(this);
            release();
        }
        U3.c cVar = this.f5679h;
        if (cVar != null) {
            cVar.g(null);
            this.f5679h = null;
        }
        if (bVar != null) {
            k.b(Boolean.valueOf(bVar instanceof U3.c));
            U3.c cVar2 = (U3.c) bVar;
            this.f5679h = cVar2;
            cVar2.g(this.f5680i);
        }
    }

    protected void b0(T3.a aVar) {
        this.f5676e = aVar;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // U3.a
    public void c() {
        if (p221q4.b.d()) {
            p221q4.b.a("AbstractDraweeController#onAttach");
        }
        if (p298w3.a.w(2)) {
            p298w3.a.A(f5671y, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.f5681j, this.f5684m ? "request already submitted" : "request needs submit");
        }
        this.f5672a.b(O3.c.a.ON_ATTACH_CONTROLLER);
        k.g(this.f5679h);
        this.f5673b.a(this);
        this.f5683l = true;
        if (!this.f5684m) {
            g0();
        }
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    protected void c0(boolean z10) {
        this.f5692u = z10;
    }

    @Override // U3.a
    public void d() {
        if (p221q4.b.d()) {
            p221q4.b.a("AbstractDraweeController#onDetach");
        }
        if (p298w3.a.w(2)) {
            p298w3.a.z(f5671y, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.f5681j);
        }
        this.f5672a.b(O3.c.a.ON_DETACH_CONTROLLER);
        this.f5683l = false;
        this.f5673b.d(this);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    protected void d0(boolean z10) {
        this.f5687p = z10;
    }

    @Override // U3.a
    public U3.b e() {
        return this.f5679h;
    }

    protected boolean e0() {
        return f0();
    }

    protected void g0() {
        if (p221q4.b.d()) {
            p221q4.b.a("AbstractDraweeController#submitRequest");
        }
        Object objM = m();
        if (objM != null) {
            if (p221q4.b.d()) {
                p221q4.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.f5689r = null;
            this.f5684m = true;
            this.f5686o = false;
            this.f5672a.b(O3.c.a.ON_SUBMIT_CACHE_HIT);
            W(this.f5689r, x(objM));
            L(this.f5681j, objM);
            M(this.f5681j, this.f5689r, objM, 1.0f, true, true, true);
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            if (p221q4.b.d()) {
                p221q4.b.b();
                return;
            }
            return;
        }
        this.f5672a.b(O3.c.a.ON_DATASOURCE_SUBMIT);
        this.f5679h.d(0.0f, true);
        this.f5684m = true;
        this.f5686o = false;
        F3.c cVarR = r();
        this.f5689r = cVarR;
        W(cVarR, null);
        if (p298w3.a.w(2)) {
            p298w3.a.A(f5671y, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.f5681j, Integer.valueOf(System.identityHashCode(this.f5689r)));
        }
        this.f5689r.c(new C0121a(this.f5681j, this.f5689r.a()), this.f5674c);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    public void i(d dVar) {
        k.g(dVar);
        d dVar2 = this.f5677f;
        if (dVar2 instanceof b) {
            ((b) dVar2).a(dVar);
        } else if (dVar2 != null) {
            this.f5677f = b.d(dVar2, dVar);
        } else {
            this.f5677f = dVar;
        }
    }

    public void j(W3.b bVar) {
        this.f5678g.o(bVar);
    }

    protected abstract Drawable k(Object obj);

    public Animatable l() {
        Object obj = this.f5693v;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected abstract Object m();

    public Object n() {
        return this.f5682k;
    }

    protected d o() {
        d dVar = this.f5677f;
        return dVar == null ? c.a() : dVar;
    }

    @Override // U3.a
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (p298w3.a.w(2)) {
            p298w3.a.A(f5671y, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.f5681j, motionEvent);
        }
        T3.a aVar = this.f5676e;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b() && !e0()) {
            return false;
        }
        this.f5676e.d(motionEvent);
        return true;
    }

    protected W3.b p() {
        return this.f5678g;
    }

    protected Drawable q() {
        return this.f5680i;
    }

    protected abstract F3.c r();

    @Override // O3.a.InterfaceC0111a
    public void release() {
        this.f5672a.b(O3.c.a.ON_RELEASE_CONTROLLER);
        O3.d dVar = this.f5675d;
        if (dVar != null) {
            dVar.c();
        }
        T3.a aVar = this.f5676e;
        if (aVar != null) {
            aVar.e();
        }
        U3.c cVar = this.f5679h;
        if (cVar != null) {
            cVar.reset();
        }
        P();
    }

    protected T3.a t() {
        return this.f5676e;
    }

    public String toString() {
        return i.b(this).c("isAttached", this.f5683l).c("isRequestSubmitted", this.f5684m).c("hasFetchFailed", this.f5686o).a("fetchedImage", w(this.f5690s)).b("events", this.f5672a.toString()).toString();
    }

    public String u() {
        return this.f5681j;
    }

    protected String v(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "<null>";
    }

    protected abstract int w(Object obj);

    protected abstract Object x(Object obj);

    protected abstract Uri y();

    protected O3.d z() {
        if (this.f5675d == null) {
            this.f5675d = new O3.d();
        }
        return this.f5675d;
    }

    public void a0(e eVar) {
    }

    protected void L(String str, Object obj) {
    }
}
