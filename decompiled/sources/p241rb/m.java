package p241rb;

import Ya.b;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import p012ab.q;
import p012ab.x;
import p228qb.c;
import p267tb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e f35353i = e.c(e.b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35354a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f35355b = b.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f35356c = c.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f35357d = c.g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Supplier f35358e = new Supplier() { // from class: rb.l
        @Override // java.util.function.Supplier
        public final Object get() {
            return n.b();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f35359f = f35353i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x f35360g = p254sb.c.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f35361h = q.a();

    m() {
    }

    public k a() {
        return new k(this.f35355b, this.f35356c, this.f35357d, this.f35358e, this.f35359f, this.f35354a, this.f35360g.a(), this.f35361h);
    }
}
