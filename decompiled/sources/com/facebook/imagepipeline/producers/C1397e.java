package com.facebook.imagepipeline.producers;

import com.facebook.hermes.intl.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p089g4.InterfaceC2017v;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1397e implements e0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Set f19829n = p285v3.h.b("id", "uri_source");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f19830o = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.facebook.imagepipeline.request.b f19831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f19834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f19835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.facebook.imagepipeline.request.b.c f19836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f19837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p075f4.f f19839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f19842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC2017v f19843m;

    public C1397e(com.facebook.imagepipeline.request.b bVar, String str, g0 g0Var, Object obj, com.facebook.imagepipeline.request.b.c cVar, boolean z10, boolean z11, p075f4.f fVar, InterfaceC2017v interfaceC2017v) {
        this(bVar, str, null, null, g0Var, obj, cVar, z10, z11, fVar, interfaceC2017v);
    }

    public static void c(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).b();
        }
    }

    public static void e(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).a();
        }
    }

    public static void f(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).d();
        }
    }

    public static void g(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized boolean M() {
        return this.f19840j;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public com.facebook.imagepipeline.request.b V() {
        return this.f19831a;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized boolean X() {
        return this.f19838h;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public com.facebook.imagepipeline.request.b.c Y() {
        return this.f19836f;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized p075f4.f a() {
        return this.f19839i;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public Object b() {
        return this.f19835e;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void d(f0 f0Var) {
        boolean z10;
        synchronized (this) {
            this.f19842l.add(f0Var);
            z10 = this.f19841k;
        }
        if (z10) {
            f0Var.b();
        }
    }

    @Override // V3.a
    public Object getExtra(String str) {
        return this.f19837g.get(str);
    }

    @Override // V3.a
    public Map getExtras() {
        return this.f19837g;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public String getId() {
        return this.f19832b;
    }

    public void h() {
        c(l());
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public InterfaceC2017v i() {
        return this.f19843m;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void j(String str, String str2) {
        this.f19837g.put("origin", str);
        this.f19837g.put("origin_sub", str2);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public String k() {
        return this.f19833c;
    }

    public synchronized List l() {
        if (this.f19841k) {
            return null;
        }
        this.f19841k = true;
        return new ArrayList(this.f19842l);
    }

    public synchronized List m(boolean z10) {
        if (z10 == this.f19840j) {
            return null;
        }
        this.f19840j = z10;
        return new ArrayList(this.f19842l);
    }

    public synchronized List n(boolean z10) {
        if (z10 == this.f19838h) {
            return null;
        }
        this.f19838h = z10;
        return new ArrayList(this.f19842l);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void o(String str) {
        j(str, Constants.COLLATION_DEFAULT);
    }

    public synchronized List p(p075f4.f fVar) {
        if (fVar == this.f19839i) {
            return null;
        }
        this.f19839i = fVar;
        return new ArrayList(this.f19842l);
    }

    @Override // V3.a
    public void putExtra(String str, Object obj) {
        if (f19829n.contains(str)) {
            return;
        }
        this.f19837g.put(str, obj);
    }

    @Override // V3.a
    public void putExtras(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            putExtra((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public g0 v() {
        return this.f19834d;
    }

    public C1397e(com.facebook.imagepipeline.request.b bVar, String str, String str2, Map map, g0 g0Var, Object obj, com.facebook.imagepipeline.request.b.c cVar, boolean z10, boolean z11, p075f4.f fVar, InterfaceC2017v interfaceC2017v) {
        this.f19831a = bVar;
        this.f19832b = str;
        HashMap map2 = new HashMap();
        this.f19837g = map2;
        map2.put("id", str);
        map2.put("uri_source", bVar == null ? "null-request" : bVar.getSourceUri());
        putExtras(map);
        this.f19833c = str2;
        this.f19834d = g0Var;
        this.f19835e = obj == null ? f19830o : obj;
        this.f19836f = cVar;
        this.f19838h = z10;
        this.f19839i = fVar;
        this.f19840j = z11;
        this.f19841k = false;
        this.f19842l = new ArrayList();
        this.f19843m = interfaceC2017v;
    }
}
