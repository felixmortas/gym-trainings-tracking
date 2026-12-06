package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements InterfaceC2190l, Serializable {
    private final int arity;

    public r(int i10) {
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC2190l
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strJ = K.j(this);
        q.f(strJ, "renderLambdaToString(...)");
        return strJ;
    }
}
