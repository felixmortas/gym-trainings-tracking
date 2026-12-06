package p113i0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {
    /* JADX WARN: Multi-variable type inference failed */
    public d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p113i0.a
    public Object a(a.b key) {
        q.g(key, "key");
        return b().get(key);
    }

    public final void c(a.b key, Object obj) {
        q.g(key, "key");
        b().put(key, obj);
    }

    public d(a initialExtras) {
        q.g(initialExtras, "initialExtras");
        b().putAll(initialExtras.b());
    }

    public /* synthetic */ d(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.C0554a.f29438b : aVar);
    }
}
