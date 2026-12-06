package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.InterfaceC2190l;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends d implements InterfaceC2190l {
    private final int arity;

    public l(int i10, Ab.d dVar) {
        super(dVar);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC2190l
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strI = K.i(this);
        q.f(strI, "renderLambdaToString(...)");
        return strI;
    }
}
