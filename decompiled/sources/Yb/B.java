package Yb;

import Tb.AbstractC0916a;

/* JADX INFO: loaded from: classes3.dex */
public class B extends AbstractC0916a implements kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ab.d f9890d;

    public B(Ab.g gVar, Ab.d dVar) {
        super(gVar, true, true);
        this.f9890d = dVar;
    }

    @Override // Tb.AbstractC0916a
    protected void H0(Object obj) {
        Ab.d dVar = this.f9890d;
        dVar.resumeWith(Tb.E.a(obj, dVar));
    }

    @Override // Tb.C0
    protected final boolean W() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ab.d dVar = this.f9890d;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // Tb.C0
    protected void t(Object obj) {
        AbstractC1044k.c(Bb.b.c(this.f9890d), Tb.E.a(obj, this.f9890d), null, 2, null);
    }
}
