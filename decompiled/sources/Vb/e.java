package Vb;

import Tb.AbstractC0916a;
import Tb.C0;
import Tb.C0958v0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends AbstractC0916a implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f8851d;

    public e(Ab.g gVar, d dVar, boolean z10, boolean z11) {
        super(gVar, z10, z11);
        this.f8851d = dVar;
    }

    protected final d L0() {
        return this.f8851d;
    }

    @Override // Tb.C0, Tb.InterfaceC0956u0
    public final void a(CancellationException cancellationException) {
        if (U()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C0958v0(C(), null, this);
        }
        z(cancellationException);
    }

    @Override // Vb.s
    public Object c(Ab.d dVar) {
        return this.f8851d.c(dVar);
    }

    @Override // Vb.t
    public Object e(Object obj) {
        return this.f8851d.e(obj);
    }

    @Override // Vb.t
    public Object g(Object obj, Ab.d dVar) {
        return this.f8851d.g(obj, dVar);
    }

    @Override // Vb.s
    public f iterator() {
        return this.f8851d.iterator();
    }

    @Override // Vb.s
    public Object j() {
        return this.f8851d.j();
    }

    @Override // Vb.t
    public boolean m(Throwable th) {
        return this.f8851d.m(th);
    }

    @Override // Tb.C0
    public void z(Throwable th) {
        CancellationException cancellationExceptionZ0 = C0.z0(this, th, null, 1, null);
        this.f8851d.a(cancellationExceptionZ0);
        x(cancellationExceptionZ0);
    }
}
