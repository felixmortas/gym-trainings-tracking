package p026bb;

import Ya.b;
import Ya.e;
import java.util.function.Supplier;
import p012ab.q;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f17014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Supplier f17015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f17016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f17017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f17018f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17013a = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile e f17019g = null;

    l(c cVar, Supplier supplier, k kVar, b bVar, q qVar) {
        this.f17014b = cVar;
        this.f17015c = supplier;
        this.f17016d = kVar;
        this.f17017e = bVar;
        this.f17018f = qVar;
    }

    b a() {
        return this.f17017e;
    }

    i b() {
        return (i) this.f17015c.get();
    }

    k c() {
        return this.f17016d;
    }

    c d() {
        return this.f17014b;
    }

    boolean e() {
        return this.f17019g != null;
    }

    e f() {
        synchronized (this.f17013a) {
            try {
                if (this.f17019g != null) {
                    return this.f17019g;
                }
                this.f17019g = this.f17016d.shutdown();
                return this.f17019g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
