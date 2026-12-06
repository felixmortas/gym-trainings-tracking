package I1;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1203g;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f3584d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.savedstate.a f3586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3587c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(d owner) {
            q.g(owner, "owner");
            return new c(owner, null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f3584d.a(dVar);
    }

    public final androidx.savedstate.a b() {
        return this.f3586b;
    }

    public final void c() {
        AbstractC1203g lifecycle = this.f3585a.getLifecycle();
        if (lifecycle.b() != AbstractC1203g.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(this.f3585a));
        this.f3586b.e(lifecycle);
        this.f3587c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f3587c) {
            c();
        }
        AbstractC1203g lifecycle = this.f3585a.getLifecycle();
        if (!lifecycle.b().b(AbstractC1203g.b.STARTED)) {
            this.f3586b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle outBundle) {
        q.g(outBundle, "outBundle");
        this.f3586b.g(outBundle);
    }

    private c(d dVar) {
        this.f3585a = dVar;
        this.f3586b = new androidx.savedstate.a();
    }
}
