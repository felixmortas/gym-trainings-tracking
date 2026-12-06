package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends a {
    private final Ab.g _context;
    private transient Ab.d intercepted;

    public d(Ab.d dVar, Ab.g gVar) {
        super(dVar);
        this._context = gVar;
    }

    @Override // Ab.d
    public Ab.g getContext() {
        Ab.g gVar = this._context;
        q.d(gVar);
        return gVar;
    }

    public final Ab.d intercepted() {
        Ab.d dVarR0 = this.intercepted;
        if (dVarR0 == null) {
            Ab.e eVar = (Ab.e) getContext().d(Ab.e.f577J);
            if (eVar == null || (dVarR0 = eVar.R0(this)) == null) {
                dVarR0 = this;
            }
            this.intercepted = dVarR0;
        }
        return dVarR0;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        Ab.d dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            Ab.g.b bVarD = getContext().d(Ab.e.f577J);
            q.d(bVarD);
            ((Ab.e) bVarD).Y(dVar);
        }
        this.intercepted = c.f30983a;
    }

    public d(Ab.d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
