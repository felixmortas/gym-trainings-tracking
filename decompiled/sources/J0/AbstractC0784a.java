package J0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p191o0.AbstractC2240a;
import p295w0.x1;

/* JADX INFO: renamed from: J0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0784a implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f3890a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f3891b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K.a f3892c = new K.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A0.t.a f3893d = new A0.t.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f3894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p152l0.K f3895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x1 f3896g;

    protected final x1 A() {
        return (x1) AbstractC2240a.i(this.f3896g);
    }

    protected final boolean B() {
        return !this.f3891b.isEmpty();
    }

    protected abstract void C(p230r0.C c10);

    protected final void D(p152l0.K k10) {
        this.f3895f = k10;
        Iterator it = this.f3890a.iterator();
        while (it.hasNext()) {
            ((D.c) it.next()).a(this, k10);
        }
    }

    protected abstract void E();

    @Override // J0.D
    public final void b(Handler handler, K k10) {
        AbstractC2240a.e(handler);
        AbstractC2240a.e(k10);
        this.f3892c.g(handler, k10);
    }

    @Override // J0.D
    public final void c(Handler handler, A0.t tVar) {
        AbstractC2240a.e(handler);
        AbstractC2240a.e(tVar);
        this.f3893d.g(handler, tVar);
    }

    @Override // J0.D
    public final void f(K k10) {
        this.f3892c.v(k10);
    }

    @Override // J0.D
    public final void g(A0.t tVar) {
        this.f3893d.n(tVar);
    }

    @Override // J0.D
    public final void h(D.c cVar) {
        this.f3890a.remove(cVar);
        if (!this.f3890a.isEmpty()) {
            j(cVar);
            return;
        }
        this.f3894e = null;
        this.f3895f = null;
        this.f3896g = null;
        this.f3891b.clear();
        E();
    }

    @Override // J0.D
    public final void j(D.c cVar) {
        boolean zIsEmpty = this.f3891b.isEmpty();
        this.f3891b.remove(cVar);
        if (zIsEmpty || !this.f3891b.isEmpty()) {
            return;
        }
        y();
    }

    @Override // J0.D
    public final void k(D.c cVar, p230r0.C c10, x1 x1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f3894e;
        AbstractC2240a.a(looper == null || looper == looperMyLooper);
        this.f3896g = x1Var;
        p152l0.K k10 = this.f3895f;
        this.f3890a.add(cVar);
        if (this.f3894e == null) {
            this.f3894e = looperMyLooper;
            this.f3891b.add(cVar);
            C(c10);
        } else if (k10 != null) {
            l(cVar);
            cVar.a(this, k10);
        }
    }

    @Override // J0.D
    public final void l(D.c cVar) {
        AbstractC2240a.e(this.f3894e);
        boolean zIsEmpty = this.f3891b.isEmpty();
        this.f3891b.add(cVar);
        if (zIsEmpty) {
            z();
        }
    }

    protected final A0.t.a u(int i10, D.b bVar) {
        return this.f3893d.o(i10, bVar);
    }

    protected final A0.t.a v(D.b bVar) {
        return this.f3893d.o(0, bVar);
    }

    protected final K.a w(int i10, D.b bVar) {
        return this.f3892c.y(i10, bVar);
    }

    protected final K.a x(D.b bVar) {
        return this.f3892c.y(0, bVar);
    }

    protected void y() {
    }

    protected void z() {
    }
}
