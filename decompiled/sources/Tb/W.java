package Tb;

import Yb.C1043j;
import java.util.concurrent.CancellationException;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class W extends p013ac.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7710c;

    public W(int i10) {
        this.f7710c = i10;
    }

    public abstract void a(Object obj, Throwable th);

    public abstract Ab.d d();

    public Throwable e(Object obj) {
        A a10 = obj instanceof A ? (A) obj : null;
        if (a10 != null) {
            return a10.f7657a;
        }
        return null;
    }

    public final void j(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC2327e.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.q.d(th);
        I.a(d().getContext(), new M("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        Object objB;
        Object objB2;
        p013ac.i iVar = this.f10453b;
        try {
            Ab.d dVarD = d();
            kotlin.jvm.internal.q.e(dVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C1043j c1043j = (C1043j) dVarD;
            Ab.d dVar = c1043j.f9922e;
            Object obj = c1043j.f9924g;
            Ab.g context = dVar.getContext();
            Object objC = Yb.J.c(context, obj);
            c1 c1VarG = objC != Yb.J.f9898a ? F.g(dVar, context, objC) : null;
            try {
                Ab.g context2 = dVar.getContext();
                Object objK = k();
                Throwable thE = e(objK);
                InterfaceC0956u0 interfaceC0956u0 = (thE == null && X.b(this.f7710c)) ? (InterfaceC0956u0) context2.d(InterfaceC0956u0.f7773N) : null;
                if (interfaceC0956u0 != null && !interfaceC0956u0.b()) {
                    CancellationException cancellationExceptionO = interfaceC0956u0.o();
                    a(objK, cancellationExceptionO);
                    vb.r.a aVar = p293vb.r.f36884b;
                    dVar.resumeWith(p293vb.r.b(p293vb.s.a(cancellationExceptionO)));
                } else if (thE != null) {
                    vb.r.a aVar2 = p293vb.r.f36884b;
                    dVar.resumeWith(p293vb.r.b(p293vb.s.a(thE)));
                } else {
                    vb.r.a aVar3 = p293vb.r.f36884b;
                    dVar.resumeWith(p293vb.r.b(g(objK)));
                }
                p293vb.H h10 = p293vb.H.f36859a;
                if (c1VarG == null || c1VarG.L0()) {
                    Yb.J.a(context, objC);
                }
                try {
                    iVar.a();
                    objB2 = p293vb.r.b(p293vb.H.f36859a);
                } catch (Throwable th) {
                    vb.r.a aVar4 = p293vb.r.f36884b;
                    objB2 = p293vb.r.b(p293vb.s.a(th));
                }
                j(null, p293vb.r.e(objB2));
            } catch (Throwable th2) {
                if (c1VarG == null || c1VarG.L0()) {
                    Yb.J.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                vb.r.a aVar5 = p293vb.r.f36884b;
                iVar.a();
                objB = p293vb.r.b(p293vb.H.f36859a);
            } catch (Throwable th4) {
                vb.r.a aVar6 = p293vb.r.f36884b;
                objB = p293vb.r.b(p293vb.s.a(th4));
            }
            j(th3, p293vb.r.e(objB));
        }
    }

    public Object g(Object obj) {
        return obj;
    }
}
