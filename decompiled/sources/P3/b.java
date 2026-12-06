package P3;

import F3.h;
import android.content.Context;
import android.graphics.drawable.Animatable;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p285v3.i;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final d f5697q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final NullPointerException f5698r = new NullPointerException("No image request was specified!");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AtomicLong f5699s = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f5701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f5703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f5704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f5705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object[] f5706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n f5708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f5709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5713n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f5714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private U3.a f5715p;

    class a extends P3.c {
        a() {
        }

        @Override // P3.c, P3.d
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    /* JADX INFO: renamed from: P3.b$b, reason: collision with other inner class name */
    class C0122b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ U3.a f5716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f5719d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f5720e;

        C0122b(U3.a aVar, String str, Object obj, Object obj2, c cVar) {
            this.f5716a = aVar;
            this.f5717b = str;
            this.f5718c = obj;
            this.f5719d = obj2;
            this.f5720e = cVar;
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public F3.c get() {
            return b.this.g(this.f5716a, this.f5717b, this.f5718c, this.f5719d, this.f5720e);
        }

        public String toString() {
            return i.b(this).b(SentryBaseEvent.JsonKeys.REQUEST, this.f5718c.toString()).toString();
        }
    }

    public enum c {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    protected b(Context context, Set set, Set set2) {
        this.f5700a = context;
        this.f5701b = set;
        this.f5702c = set2;
        q();
    }

    protected static String c() {
        return String.valueOf(f5699s.getAndIncrement());
    }

    private void q() {
        this.f5703d = null;
        this.f5704e = null;
        this.f5705f = null;
        this.f5706g = null;
        this.f5707h = true;
        this.f5709j = null;
        this.f5710k = false;
        this.f5711l = false;
        this.f5713n = false;
        this.f5715p = null;
        this.f5714o = null;
    }

    public b A(d dVar) {
        this.f5709j = dVar;
        return p();
    }

    public b B(Object obj) {
        this.f5704e = obj;
        return p();
    }

    public b C(Object obj) {
        this.f5705f = obj;
        return p();
    }

    public b D(U3.a aVar) {
        this.f5715p = aVar;
        return p();
    }

    protected void E() {
        boolean z10 = true;
        k.j(this.f5706g == null || this.f5704e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.f5708i != null && (this.f5706g != null || this.f5704e != null || this.f5705f != null)) {
            z10 = false;
        }
        k.j(z10, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    public P3.a a() {
        Object obj;
        E();
        if (this.f5704e == null && this.f5706g == null && (obj = this.f5705f) != null) {
            this.f5704e = obj;
            this.f5705f = null;
        }
        return b();
    }

    protected P3.a b() {
        if (p221q4.b.d()) {
            p221q4.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        P3.a aVarV = v();
        aVarV.c0(r());
        aVarV.d0(o());
        aVarV.Y(e());
        f();
        aVarV.a0(null);
        u(aVarV);
        s(aVarV);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
        return aVarV;
    }

    public Object d() {
        return this.f5703d;
    }

    public String e() {
        return this.f5714o;
    }

    public e f() {
        return null;
    }

    protected abstract F3.c g(U3.a aVar, String str, Object obj, Object obj2, c cVar);

    protected n h(U3.a aVar, String str, Object obj) {
        return i(aVar, str, obj, c.FULL_FETCH);
    }

    protected n i(U3.a aVar, String str, Object obj, c cVar) {
        return new C0122b(aVar, str, obj, d(), cVar);
    }

    protected n j(U3.a aVar, String str, Object[] objArr, boolean z10) {
        ArrayList arrayList = new ArrayList(objArr.length * 2);
        if (z10) {
            for (Object obj : objArr) {
                arrayList.add(i(aVar, str, obj, c.BITMAP_MEMORY_CACHE));
            }
        }
        for (Object obj2 : objArr) {
            arrayList.add(h(aVar, str, obj2));
        }
        return F3.f.b(arrayList);
    }

    public Object[] k() {
        return this.f5706g;
    }

    public Object l() {
        return this.f5704e;
    }

    public Object m() {
        return this.f5705f;
    }

    public U3.a n() {
        return this.f5715p;
    }

    public boolean o() {
        return this.f5712m;
    }

    public boolean r() {
        return this.f5713n;
    }

    protected void s(P3.a aVar) {
        Set set = this.f5701b;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                aVar.i((d) it.next());
            }
        }
        Set set2 = this.f5702c;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                aVar.j((W3.b) it2.next());
            }
        }
        d dVar = this.f5709j;
        if (dVar != null) {
            aVar.i(dVar);
        }
        if (this.f5711l) {
            aVar.i(f5697q);
        }
    }

    protected void t(P3.a aVar) {
        if (aVar.t() == null) {
            aVar.b0(T3.a.c(this.f5700a));
        }
    }

    protected void u(P3.a aVar) {
        if (this.f5710k) {
            aVar.z().d(this.f5710k);
            t(aVar);
        }
    }

    protected abstract P3.a v();

    protected n w(U3.a aVar, String str) {
        n nVarJ;
        n nVar = this.f5708i;
        if (nVar != null) {
            return nVar;
        }
        Object obj = this.f5704e;
        if (obj != null) {
            nVarJ = h(aVar, str, obj);
        } else {
            Object[] objArr = this.f5706g;
            nVarJ = objArr != null ? j(aVar, str, objArr, this.f5707h) : null;
        }
        if (nVarJ != null && this.f5705f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(nVarJ);
            arrayList.add(h(aVar, str, this.f5705f));
            nVarJ = h.c(arrayList, false);
        }
        return nVarJ == null ? F3.d.a(f5698r) : nVarJ;
    }

    public b x() {
        q();
        return p();
    }

    public b y(boolean z10) {
        this.f5711l = z10;
        return p();
    }

    public b z(Object obj) {
        this.f5703d = obj;
        return p();
    }

    protected final b p() {
        return this;
    }
}
