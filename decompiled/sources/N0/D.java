package N0;

import J0.l0;
import androidx.media3.exoplayer.t0;
import androidx.media3.exoplayer.u0;
import p152l0.C2197d;
import p152l0.K;
import p152l0.N;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O0.d f4948b;

    public interface a {
        void a(t0 t0Var);

        void c();
    }

    protected final O0.d b() {
        return (O0.d) AbstractC2240a.i(this.f4948b);
    }

    public abstract N c();

    public abstract u0.a d();

    public void e(a aVar, O0.d dVar) {
        this.f4947a = aVar;
        this.f4948b = dVar;
    }

    protected final void f() {
        a aVar = this.f4947a;
        if (aVar != null) {
            aVar.c();
        }
    }

    protected final void g(t0 t0Var) {
        a aVar = this.f4947a;
        if (aVar != null) {
            aVar.a(t0Var);
        }
    }

    public abstract boolean h();

    public abstract void i(Object obj);

    public void j() {
        this.f4947a = null;
        this.f4948b = null;
    }

    public abstract E k(u0[] u0VarArr, l0 l0Var, J0.D.b bVar, K k10);

    public abstract void l(C2197d c2197d);

    public abstract void m(N n10);
}
