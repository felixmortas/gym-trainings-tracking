package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.InterfaceC2190l;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends j implements InterfaceC2190l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30990a;

    public k(int i10, Ab.d dVar) {
        super(dVar);
        this.f30990a = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC2190l
    public int getArity() {
        return this.f30990a;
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
