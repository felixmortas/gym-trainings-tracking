package T;

import Wb.I;
import Wb.InterfaceC1024d;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Wb.r f7485a;

    public k() {
        z zVar = z.f7527b;
        kotlin.jvm.internal.q.e(zVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f7485a = I.a(zVar);
    }

    public final v a() {
        return (v) this.f7485a.getValue();
    }

    public final InterfaceC1024d b() {
        return this.f7485a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final v c(v newState) {
        Object value;
        v vVar;
        kotlin.jvm.internal.q.g(newState, "newState");
        Wb.r rVar = this.f7485a;
        do {
            value = rVar.getValue();
            vVar = (v) value;
            if (vVar instanceof q ? true : kotlin.jvm.internal.q.b(vVar, z.f7527b)) {
                vVar = newState;
            } else if (vVar instanceof e) {
                if (newState.a() > vVar.a()) {
                    vVar = newState;
                }
            } else if (!(vVar instanceof l)) {
                throw new p293vb.o();
            }
        } while (!rVar.j(value, vVar));
        return vVar;
    }
}
