package F1;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f2038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f2039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f2040c;

    static final class a extends kotlin.jvm.internal.r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final J1.k invoke() {
            return A.this.d();
        }
    }

    public A(u database) {
        kotlin.jvm.internal.q.g(database, "database");
        this.f2038a = database;
        this.f2039b = new AtomicBoolean(false);
        this.f2040c = p293vb.k.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final J1.k d() {
        return this.f2038a.f(e());
    }

    private final J1.k f() {
        return (J1.k) this.f2040c.getValue();
    }

    private final J1.k g(boolean z10) {
        return z10 ? f() : d();
    }

    public J1.k b() {
        c();
        return g(this.f2039b.compareAndSet(false, true));
    }

    protected void c() {
        this.f2038a.c();
    }

    protected abstract String e();

    public void h(J1.k statement) {
        kotlin.jvm.internal.q.g(statement, "statement");
        if (statement == f()) {
            this.f2039b.set(false);
        }
    }
}
