package p215pb;

import p096gb.M;
import p096gb.q;
import p150kb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    j() {
    }

    public static j a(q qVar, M m10, b bVar, int i10, c cVar) {
        return new c(qVar, m10, bVar, i10, cVar);
    }

    public abstract int b();

    public abstract q c();

    public abstract M d();

    public abstract b e();

    public abstract c f();

    public final String toString() {
        return "RegisteredView{instrumentSelector=" + c() + ", view=" + d() + "}";
    }
}
