package jc;

import kc.V;

/* JADX INFO: loaded from: classes3.dex */
final class n extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g configuration, lc.e module) {
        super(configuration, module, null);
        kotlin.jvm.internal.q.g(configuration, "configuration");
        kotlin.jvm.internal.q.g(module, "module");
        i();
    }

    private final void i() {
        if (kotlin.jvm.internal.q.b(a(), lc.g.a())) {
            return;
        }
        a().a(new V(f().o(), f().d()));
    }
}
