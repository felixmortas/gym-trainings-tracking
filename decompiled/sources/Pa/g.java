package Pa;

import Ma.n;
import Ma.o;
import Ma.w;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l[] f5879b;

    private g(l[] lVarArr) {
        super(n.m(Ta.a.f7655a, lVarArr));
        this.f5879b = lVarArr;
    }

    public static g e(Collection collection) {
        return new g(l.f(collection));
    }

    @Override // Ma.AbstractC0818f
    public void d(w wVar) {
        wVar.X(Ta.a.f7655a, this.f5879b);
    }
}
