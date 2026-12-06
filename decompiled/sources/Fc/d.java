package Fc;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ExecutorService f2962m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f2967e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f2969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2970h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List f2972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    g f2973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    h f2974l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f2963a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2964b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f2965c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2966d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f2968f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f2971i = f2962m;

    d() {
    }

    public c a() {
        return new c(this);
    }

    g b() {
        g gVar = this.f2973k;
        return gVar != null ? gVar : g.a.a();
    }

    h c() {
        h hVar = this.f2974l;
        if (hVar != null) {
            return hVar;
        }
        if (Gc.a.a()) {
            return Gc.a.b().f3319b;
        }
        return null;
    }
}
