package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private A2.k f18959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private B2.d f18960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private B2.b f18961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C2.h f18962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private D2.a f18963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private D2.a f18964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2.a.InterfaceC0022a f18965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2.i f18966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.bumptech.glide.manager.c f18967k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.bumptech.glide.manager.n.b f18970n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private D2.a f18971o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18972p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f18973q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18957a = new p242s.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f18958b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18968l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.c.a f18969m = new a();

    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public com.bumptech.glide.request.h a() {
            return new com.bumptech.glide.request.h();
        }
    }

    static final class b {
    }

    public static final class c {
    }

    com.bumptech.glide.c a(Context context, List list, N2.a aVar) {
        if (this.f18963g == null) {
            this.f18963g = D2.a.M();
        }
        if (this.f18964h == null) {
            this.f18964h = D2.a.o();
        }
        if (this.f18971o == null) {
            this.f18971o = D2.a.j();
        }
        if (this.f18966j == null) {
            this.f18966j = new C2.i.a(context).a();
        }
        if (this.f18967k == null) {
            this.f18967k = new com.bumptech.glide.manager.e();
        }
        if (this.f18960d == null) {
            int iB = this.f18966j.b();
            if (iB > 0) {
                this.f18960d = new B2.j(iB);
            } else {
                this.f18960d = new B2.e();
            }
        }
        if (this.f18961e == null) {
            this.f18961e = new B2.i(this.f18966j.a());
        }
        if (this.f18962f == null) {
            this.f18962f = new C2.g(this.f18966j.d());
        }
        if (this.f18965i == null) {
            this.f18965i = new C2.f(context);
        }
        if (this.f18959c == null) {
            this.f18959c = new A2.k(this.f18962f, this.f18965i, this.f18964h, this.f18963g, D2.a.V(), this.f18971o, this.f18972p);
        }
        List list2 = this.f18973q;
        if (list2 == null) {
            this.f18973q = Collections.EMPTY_LIST;
        } else {
            this.f18973q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.c(context, this.f18959c, this.f18962f, this.f18960d, this.f18961e, new com.bumptech.glide.manager.n(this.f18970n), this.f18967k, this.f18968l, this.f18969m, this.f18957a, this.f18973q, list, aVar, this.f18958b.b());
    }

    void b(com.bumptech.glide.manager.n.b bVar) {
        this.f18970n = bVar;
    }
}
