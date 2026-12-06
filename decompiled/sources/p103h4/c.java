package p103h4;

import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.l0;
import p169m4.d;
import p221q4.b;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    private c(d0 d0Var, l0 l0Var, d dVar) {
        super(d0Var, l0Var, dVar);
    }

    public static F3.c F(d0 d0Var, l0 l0Var, d dVar) {
        if (b.d()) {
            b.a("CloseableProducerToDataSourceAdapter#create");
        }
        c cVar = new c(d0Var, l0Var, dVar);
        if (b.d()) {
            b.b();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // F3.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void f(a aVar) {
        a.o(aVar);
    }

    @Override // F3.a, F3.c
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public a getResult() {
        return a.k((a) super.getResult());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p103h4.a
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void D(a aVar, int i10, e0 e0Var) {
        super.D(a.k(aVar), i10, e0Var);
    }
}
