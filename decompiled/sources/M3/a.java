package M3;

import C3.b;
import L3.e;
import W3.g;
import W3.i;
import W3.j;
import W3.k;
import W3.n;
import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p169m4.c;

/* JADX INFO: loaded from: classes.dex */
public class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f4692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f4694c = new j(k.DRAWEE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private N3.a f4695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private N3.b f4696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f4697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f4698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4699h;

    public a(b bVar, e eVar) {
        this.f4693b = bVar;
        this.f4692a = eVar;
    }

    private void h() {
        if (this.f4696e == null) {
            this.f4696e = new N3.b(this.f4693b, this.f4694c, this);
        }
        if (this.f4695d == null) {
            this.f4695d = new N3.a(this.f4693b, this.f4694c);
        }
        if (this.f4697f == null) {
            this.f4697f = new c(this.f4695d);
        }
    }

    @Override // W3.i
    public void a(j jVar, W3.e eVar) {
        List list;
        jVar.H(eVar);
        if (!this.f4699h || (list = this.f4698g) == null || list.isEmpty()) {
            return;
        }
        if (eVar == W3.e.SUCCESS) {
            d();
        }
        jVar.S();
        Iterator it = this.f4698g.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // W3.i
    public void b(j jVar, n nVar) {
        List list;
        if (!this.f4699h || (list = this.f4698g) == null || list.isEmpty()) {
            return;
        }
        jVar.S();
        Iterator it = this.f4698g.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public void c(g gVar) {
        if (gVar == null) {
            return;
        }
        if (this.f4698g == null) {
            this.f4698g = new CopyOnWriteArrayList();
        }
        this.f4698g.add(gVar);
    }

    public void d() {
        U3.b bVarE = this.f4692a.e();
        if (bVarE == null || bVarE.e() == null) {
            return;
        }
        Rect bounds = bVarE.e().getBounds();
        this.f4694c.N(bounds.width());
        this.f4694c.M(bounds.height());
    }

    public void e() {
        List list = this.f4698g;
        if (list != null) {
            list.clear();
        }
    }

    public void f() {
        e();
        g(false);
        this.f4694c.w();
    }

    public void g(boolean z10) {
        this.f4699h = z10;
        if (!z10) {
            N3.b bVar = this.f4696e;
            if (bVar != null) {
                this.f4692a.R(bVar);
            }
            c cVar = this.f4697f;
            if (cVar != null) {
                this.f4692a.x0(cVar);
                return;
            }
            return;
        }
        h();
        N3.b bVar2 = this.f4696e;
        if (bVar2 != null) {
            this.f4692a.j(bVar2);
        }
        c cVar2 = this.f4697f;
        if (cVar2 != null) {
            this.f4692a.h0(cVar2);
        }
    }
}
