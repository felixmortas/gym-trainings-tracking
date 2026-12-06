package com.amazon.a.a.n.a;

import com.amazon.d.a.j;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f17774b = new com.amazon.a.a.o.c("KiwiCommand");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.amazon.a.a.j.a f17775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f17777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f17778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, Object> f17779g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f17782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private h f17783k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.amazon.a.b.f f17780h = new com.amazon.a.b.f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17784l = false;

    public h(com.amazon.a.a.j.a aVar, String str, String str2, String str3, String str4) {
        this.f17775c = aVar;
        this.f17776d = str3;
        this.f17777e = str;
        this.f17778f = str2;
        HashMap map = new HashMap();
        this.f17779g = map;
        map.put(com.amazon.a.a.o.b.f17825B, str3);
        map.put(com.amazon.a.a.o.b.f17832I, str4);
        this.f17781i = true;
        this.f17782j = null;
        this.f17783k = null;
    }

    public h a(boolean z10) {
        this.f17784l = z10;
        return this;
    }

    @Override // com.amazon.a.a.n.a.a
    protected String a_() {
        return this.f17777e;
    }

    protected void b(com.amazon.d.a.h hVar) {
    }

    protected abstract boolean b(j jVar);

    protected void c(com.amazon.a.a.d.b bVar) {
    }

    @Override // com.amazon.a.a.n.a.a
    protected boolean d() {
        return true;
    }

    public boolean i() {
        return this.f17784l;
    }

    protected com.amazon.a.a.j.a j() {
        return this.f17775c;
    }

    protected String k() {
        return this.f17776d;
    }

    public void l() {
        com.amazon.a.a.a(this);
    }

    public void a(h hVar) {
        this.f17782j = hVar;
    }

    public void b(h hVar) {
        this.f17783k = hVar;
    }

    @Override // com.amazon.a.a.n.a.a
    protected String c() {
        return this.f17778f;
    }

    protected void a(String str, Object obj) {
        this.f17779g.put(str, obj);
    }

    @Override // com.amazon.a.a.n.a.a
    protected Map<String, Object> b() {
        return this.f17779g;
    }

    private void a(com.amazon.a.a.i.c cVar) {
        if (cVar == null) {
            return;
        }
        com.amazon.a.a.i.a aVar = new com.amazon.a.a.i.a(cVar);
        com.amazon.a.a.i.e eVarA = com.amazon.a.a.a();
        if (eVarA == null) {
            f17774b.b("Prompt manager is null. Cannot show prompt dropping request");
        } else {
            eVarA.a((com.amazon.a.a.i.b) aVar);
        }
    }

    protected void b(boolean z10) {
        this.f17781i = z10;
    }

    @Override // com.amazon.a.a.n.a.a
    protected void b(com.amazon.a.a.d.b bVar) {
        h hVar;
        if ("UNHANDLED_EXCEPTION".equals(bVar.a()) && com.amazon.a.a.o.b.ah.equals(this.f17778f) && (hVar = this.f17783k) != null) {
            hVar.a(this.f17784l);
            this.f17783k.l();
            return;
        }
        try {
            c(bVar);
        } catch (Exception e10) {
            f17774b.a("Error calling onResult: " + e10);
        }
        if (this.f17781i) {
            a(this.f17780h.a(bVar));
        }
        if (this.f17784l) {
            return;
        }
        this.f17775c.c();
    }

    @Override // com.amazon.a.a.n.a.a
    protected void a(j jVar) {
        boolean zB;
        h hVar;
        String str = (String) jVar.b().get(com.amazon.a.a.o.b.f17858f);
        f17774b.a("onSuccess: result = " + jVar + ", errorMessage: " + str);
        if (com.amazon.a.a.o.f.a(str)) {
            try {
                zB = b(jVar);
            } catch (Exception e10) {
                f17774b.a("Error calling onResult: " + e10);
                zB = false;
            }
            if (zB && (hVar = this.f17782j) != null) {
                hVar.l();
                return;
            } else {
                if (this.f17784l) {
                    return;
                }
                if (zB) {
                    this.f17775c.b();
                    return;
                } else {
                    this.f17775c.c();
                    return;
                }
            }
        }
        if (this.f17784l) {
            return;
        }
        this.f17775c.c();
    }

    @Override // com.amazon.a.a.n.a.a
    protected void a(com.amazon.d.a.h hVar) {
        String str;
        h hVar2;
        f17774b.a("onFailure: result = " + hVar);
        if (hVar != null && (str = (String) hVar.f().get(com.amazon.a.a.o.b.an)) != null && str.equalsIgnoreCase("1.0") && (hVar2 = this.f17783k) != null) {
            hVar2.a(this.f17784l);
            this.f17783k.l();
            return;
        }
        try {
            b(hVar);
        } catch (Exception e10) {
            f17774b.a("Error calling onResult: " + e10);
        }
        if (this.f17781i) {
            a(new com.amazon.a.a.i.c(hVar.b(), hVar.c(), hVar.d(), hVar.e()));
        }
        if (this.f17784l) {
            return;
        }
        this.f17775c.c();
    }
}
