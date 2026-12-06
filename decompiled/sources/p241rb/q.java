package p241rb;

import Ya.b;
import java.util.List;
import java.util.function.Supplier;
import p228qb.c;
import p267tb.e;

/* JADX INFO: loaded from: classes2.dex */
final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f35370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f35371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f35373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Supplier f35374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f35375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f35376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p012ab.q f35377i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35369a = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile Ya.e f35378j = null;

    q(b bVar, c cVar, c cVar2, Supplier supplier, e eVar, List list, p012ab.q qVar) {
        this.f35370b = bVar;
        this.f35371c = cVar;
        this.f35372d = cVar instanceof g;
        this.f35373e = cVar2;
        this.f35374f = supplier;
        this.f35375g = eVar;
        this.f35376h = p.m(list);
        this.f35377i = qVar;
    }

    p a() {
        return this.f35376h;
    }

    b b() {
        return this.f35370b;
    }

    c c() {
        return this.f35371c;
    }

    c d() {
        return this.f35373e;
    }

    e e() {
        return this.f35375g;
    }

    n f() {
        return (n) this.f35374f.get();
    }

    boolean g() {
        return this.f35378j != null;
    }

    Ya.e h() {
        synchronized (this.f35369a) {
            try {
                if (this.f35378j != null) {
                    return this.f35378j;
                }
                this.f35378j = this.f35376h.shutdown();
                return this.f35378j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
