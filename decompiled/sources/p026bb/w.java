package p026bb;

import Ya.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import p012ab.q;
import p012ab.x;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17049a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f17050b = c.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Supplier f17051c = new Supplier() { // from class: bb.v
        @Override // java.util.function.Supplier
        public final Object get() {
            return i.c();
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f17052d = b.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x f17053e = p082fb.b.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q f17054f = q.a();

    w() {
    }

    public w a(k kVar) {
        Objects.requireNonNull(kVar, "processor");
        this.f17049a.add(kVar);
        return this;
    }

    public u b() {
        return new u(this.f17050b, this.f17051c, this.f17049a, this.f17052d, this.f17053e.a(), this.f17054f);
    }

    public w c(Supplier supplier) {
        Objects.requireNonNull(supplier, "logLimitsSupplier");
        this.f17051c = supplier;
        return this;
    }

    public w d(c cVar) {
        Objects.requireNonNull(cVar, "resource");
        this.f17050b = cVar;
        return this;
    }
}
