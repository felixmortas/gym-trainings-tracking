package com.bumptech.glide.request;

import A2.q;
import A2.v;
import S2.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p323y2.m;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d, P2.i, i {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final boolean f19153E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f19154A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f19155B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f19156C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private RuntimeException f19157D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T2.c f19160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f19161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f19162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f19163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f19164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.e f19165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f19166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f19167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.bumptech.glide.request.a f19168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f19169l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f19170m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.bumptech.glide.h f19171n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final P2.j f19172o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f19173p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Q2.e f19174q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f19175r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private v f19176s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private A2.k.d f19177t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f19178u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile A2.k f19179v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f19180w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f19181x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f19182y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f19183z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private j(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, com.bumptech.glide.request.a aVar, int i10, int i11, com.bumptech.glide.h hVar, P2.j jVar, g gVar, List list, e eVar2, A2.k kVar, Q2.e eVar3, Executor executor) {
        this.f19159b = f19153E ? String.valueOf(super.hashCode()) : null;
        this.f19160c = T2.c.a();
        this.f19161d = obj;
        this.f19164g = context;
        this.f19165h = eVar;
        this.f19166i = obj2;
        this.f19167j = cls;
        this.f19168k = aVar;
        this.f19169l = i10;
        this.f19170m = i11;
        this.f19171n = hVar;
        this.f19172o = jVar;
        this.f19162e = gVar;
        this.f19173p = list;
        this.f19163f = eVar2;
        this.f19179v = kVar;
        this.f19174q = eVar3;
        this.f19175r = executor;
        this.f19180w = a.PENDING;
        if (this.f19157D == null && eVar.g().a(com.bumptech.glide.d.c.class)) {
            this.f19157D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(v vVar, Object obj, p323y2.a aVar, boolean z10) {
        boolean zOnResourceReady;
        boolean zS = s();
        this.f19180w = a.COMPLETE;
        this.f19176s = vVar;
        if (this.f19165h.h() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + aVar + " for " + this.f19166i + " with size [" + this.f19154A + "x" + this.f19155B + "] in " + S2.g.a(this.f19178u) + " ms");
        }
        x();
        boolean z11 = true;
        this.f19156C = true;
        try {
            List list = this.f19173p;
            if (list != null) {
                Iterator it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    p323y2.a aVar2 = aVar;
                    zOnResourceReady |= ((g) it.next()).onResourceReady(obj2, this.f19166i, this.f19172o, aVar2, zS);
                    obj = obj2;
                    aVar = aVar2;
                }
            } else {
                zOnResourceReady = false;
            }
            Object obj3 = obj;
            p323y2.a aVar3 = aVar;
            g gVar = this.f19162e;
            if (gVar == null || !gVar.onResourceReady(obj3, this.f19166i, this.f19172o, aVar3, zS)) {
                z11 = false;
            }
            if (!(z11 | zOnResourceReady)) {
                this.f19172o.h(obj3, this.f19174q.a(aVar3, zS));
            }
            this.f19156C = false;
            T2.b.f("GlideRequest", this.f19158a);
        } catch (Throwable th) {
            this.f19156C = false;
            throw th;
        }
    }

    private void B() {
        if (l()) {
            Drawable drawableQ = this.f19166i == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.f19172o.g(drawableQ);
        }
    }

    private void j() {
        if (this.f19156C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean k() {
        e eVar = this.f19163f;
        return eVar == null || eVar.k(this);
    }

    private boolean l() {
        e eVar = this.f19163f;
        return eVar == null || eVar.c(this);
    }

    private boolean m() {
        e eVar = this.f19163f;
        return eVar == null || eVar.d(this);
    }

    private void n() {
        j();
        this.f19160c.c();
        this.f19172o.a(this);
        A2.k.d dVar = this.f19177t;
        if (dVar != null) {
            dVar.a();
            this.f19177t = null;
        }
    }

    private void o(Object obj) {
        List<g> list = this.f19173p;
        if (list == null) {
            return;
        }
        for (g gVar : list) {
        }
    }

    private Drawable p() {
        if (this.f19181x == null) {
            Drawable errorPlaceholder = this.f19168k.getErrorPlaceholder();
            this.f19181x = errorPlaceholder;
            if (errorPlaceholder == null && this.f19168k.getErrorId() > 0) {
                this.f19181x = t(this.f19168k.getErrorId());
            }
        }
        return this.f19181x;
    }

    private Drawable q() {
        if (this.f19183z == null) {
            Drawable fallbackDrawable = this.f19168k.getFallbackDrawable();
            this.f19183z = fallbackDrawable;
            if (fallbackDrawable == null && this.f19168k.getFallbackId() > 0) {
                this.f19183z = t(this.f19168k.getFallbackId());
            }
        }
        return this.f19183z;
    }

    private Drawable r() {
        if (this.f19182y == null) {
            Drawable placeholderDrawable = this.f19168k.getPlaceholderDrawable();
            this.f19182y = placeholderDrawable;
            if (placeholderDrawable == null && this.f19168k.getPlaceholderId() > 0) {
                this.f19182y = t(this.f19168k.getPlaceholderId());
            }
        }
        return this.f19182y;
    }

    private boolean s() {
        e eVar = this.f19163f;
        return eVar == null || !eVar.a().b();
    }

    private Drawable t(int i10) {
        return J2.i.a(this.f19164g, i10, this.f19168k.getTheme() != null ? this.f19168k.getTheme() : this.f19164g.getTheme());
    }

    private void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.f19159b);
    }

    private static int v(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void w() {
        e eVar = this.f19163f;
        if (eVar != null) {
            eVar.f(this);
        }
    }

    private void x() {
        e eVar = this.f19163f;
        if (eVar != null) {
            eVar.j(this);
        }
    }

    public static j y(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, com.bumptech.glide.request.a aVar, int i10, int i11, com.bumptech.glide.h hVar, P2.j jVar, g gVar, List list, e eVar2, A2.k kVar, Q2.e eVar3, Executor executor) {
        return new j(context, eVar, obj, obj2, cls, aVar, i10, i11, hVar, jVar, gVar, list, eVar2, kVar, eVar3, executor);
    }

    private void z(q qVar, int i10) {
        boolean zOnLoadFailed;
        this.f19160c.c();
        synchronized (this.f19161d) {
            try {
                qVar.k(this.f19157D);
                int iH = this.f19165h.h();
                if (iH <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f19166i + "] with dimensions [" + this.f19154A + "x" + this.f19155B + "]", qVar);
                    if (iH <= 4) {
                        qVar.g("Glide");
                    }
                }
                this.f19177t = null;
                this.f19180w = a.FAILED;
                w();
                boolean z10 = true;
                this.f19156C = true;
                try {
                    List list = this.f19173p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= ((g) it.next()).onLoadFailed(qVar, this.f19166i, this.f19172o, s());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    g gVar = this.f19162e;
                    if (gVar == null || !gVar.onLoadFailed(qVar, this.f19166i, this.f19172o, s())) {
                        z10 = false;
                    }
                    if (!(zOnLoadFailed | z10)) {
                        B();
                    }
                    this.f19156C = false;
                    T2.b.f("GlideRequest", this.f19158a);
                } catch (Throwable th) {
                    this.f19156C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.i
    public void a(q qVar) {
        z(qVar, 5);
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f19161d) {
            z10 = this.f19180w == a.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.i
    public void c(v vVar, p323y2.a aVar, boolean z10) {
        this.f19160c.c();
        v vVar2 = null;
        try {
            synchronized (this.f19161d) {
                try {
                    this.f19177t = null;
                    if (vVar == null) {
                        a(new q("Expected to receive a Resource<R> with an object of " + this.f19167j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj == null || !this.f19167j.isAssignableFrom(obj.getClass())) {
                            this.f19176s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f19167j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(vVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            a(new q(sb2.toString()));
                        } else if (m()) {
                            A(vVar, obj, aVar, z10);
                            return;
                        } else {
                            this.f19176s = null;
                            this.f19180w = a.COMPLETE;
                            T2.b.f("GlideRequest", this.f19158a);
                        }
                        this.f19179v.l(vVar);
                    } catch (Throwable th) {
                        vVar2 = vVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (vVar2 != null) {
                this.f19179v.l(vVar2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f19161d) {
            try {
                j();
                this.f19160c.c();
                a aVar = this.f19180w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                n();
                v vVar = this.f19176s;
                if (vVar != null) {
                    this.f19176s = null;
                } else {
                    vVar = null;
                }
                if (k()) {
                    this.f19172o.d(r());
                }
                T2.b.f("GlideRequest", this.f19158a);
                this.f19180w = aVar2;
                if (vVar != null) {
                    this.f19179v.l(vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // P2.i
    public void d(int i10, int i11) throws Throwable {
        Object obj;
        j jVar = this;
        jVar.f19160c.c();
        Object obj2 = jVar.f19161d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = f19153E;
                    if (z10) {
                        jVar.u("Got onSizeReady in " + S2.g.a(jVar.f19178u));
                    }
                    if (jVar.f19180w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        jVar.f19180w = aVar;
                        float sizeMultiplier = jVar.f19168k.getSizeMultiplier();
                        jVar.f19154A = v(i10, sizeMultiplier);
                        jVar.f19155B = v(i11, sizeMultiplier);
                        if (z10) {
                            jVar.u("finished setup for calling load in " + S2.g.a(jVar.f19178u));
                        }
                        try {
                            A2.k kVar = jVar.f19179v;
                            com.bumptech.glide.e eVar = jVar.f19165h;
                            try {
                                Object obj3 = jVar.f19166i;
                                p323y2.f signature = jVar.f19168k.getSignature();
                                try {
                                    int i12 = jVar.f19154A;
                                    int i13 = jVar.f19155B;
                                    Class<?> resourceClass = jVar.f19168k.getResourceClass();
                                    Class cls = jVar.f19167j;
                                    try {
                                        com.bumptech.glide.h hVar = jVar.f19171n;
                                        A2.j diskCacheStrategy = jVar.f19168k.getDiskCacheStrategy();
                                        Map<Class<?>, m> transformations = jVar.f19168k.getTransformations();
                                        boolean zIsTransformationRequired = jVar.f19168k.isTransformationRequired();
                                        boolean zIsScaleOnlyOrNoTransform = jVar.f19168k.isScaleOnlyOrNoTransform();
                                        p323y2.i options = jVar.f19168k.getOptions();
                                        boolean zIsMemoryCacheable = jVar.f19168k.isMemoryCacheable();
                                        boolean useUnlimitedSourceGeneratorsPool = jVar.f19168k.getUseUnlimitedSourceGeneratorsPool();
                                        boolean useAnimationPool = jVar.f19168k.getUseAnimationPool();
                                        boolean onlyRetrieveFromCache = jVar.f19168k.getOnlyRetrieveFromCache();
                                        Executor executor = jVar.f19175r;
                                        Object obj4 = obj2;
                                        try {
                                            jVar.f19177t = kVar.g(eVar, obj3, signature, i12, i13, resourceClass, cls, hVar, diskCacheStrategy, transformations, zIsTransformationRequired, zIsScaleOnlyOrNoTransform, options, zIsMemoryCacheable, useUnlimitedSourceGeneratorsPool, useAnimationPool, onlyRetrieveFromCache, jVar, executor);
                                            if (jVar.f19180w != aVar) {
                                                jVar.f19177t = null;
                                            }
                                            if (z10) {
                                                jVar.u("finished onSizeReady in " + S2.g.a(jVar.f19178u));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = obj2;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = jVar;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z10;
        synchronized (this.f19161d) {
            z10 = this.f19180w == a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.i
    public Object f() {
        this.f19160c.c();
        return this.f19161d;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        boolean z10;
        synchronized (this.f19161d) {
            z10 = this.f19180w == a.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean h(d dVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        com.bumptech.glide.request.a aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        com.bumptech.glide.request.a aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(dVar instanceof j)) {
            return false;
        }
        synchronized (this.f19161d) {
            try {
                i10 = this.f19169l;
                i11 = this.f19170m;
                obj = this.f19166i;
                cls = this.f19167j;
                aVar = this.f19168k;
                hVar = this.f19171n;
                List list = this.f19173p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        j jVar = (j) dVar;
        synchronized (jVar.f19161d) {
            try {
                i12 = jVar.f19169l;
                i13 = jVar.f19170m;
                obj2 = jVar.f19166i;
                cls2 = jVar.f19167j;
                aVar2 = jVar.f19168k;
                hVar2 = jVar.f19171n;
                List list2 = jVar.f19173p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && l.d(obj, obj2) && cls.equals(cls2) && l.c(aVar, aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f19161d) {
            try {
                j();
                this.f19160c.c();
                this.f19178u = S2.g.b();
                Object obj = this.f19166i;
                if (obj == null) {
                    if (l.u(this.f19169l, this.f19170m)) {
                        this.f19154A = this.f19169l;
                        this.f19155B = this.f19170m;
                    }
                    z(new q("Received null model"), q() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f19180w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    c(this.f19176s, p323y2.a.MEMORY_CACHE, false);
                    return;
                }
                o(obj);
                this.f19158a = T2.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f19180w = aVar3;
                if (l.u(this.f19169l, this.f19170m)) {
                    d(this.f19169l, this.f19170m);
                } else {
                    this.f19172o.e(this);
                }
                a aVar4 = this.f19180w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                    this.f19172o.c(r());
                }
                if (f19153E) {
                    u("finished run method in " + S2.g.a(this.f19178u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f19161d) {
            try {
                a aVar = this.f19180w;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f19161d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f19161d) {
            obj = this.f19166i;
            cls = this.f19167j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
