package kc;

import ic.C2059v;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2192n;

/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2059v f30872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30873b;

    /* synthetic */ class a extends AbstractC2192n implements Function2 {
        a(Object obj) {
            super(2, obj, C.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean b(p097gc.e p10, int i10) {
            kotlin.jvm.internal.q.g(p10, "p0");
            return Boolean.valueOf(((C) this.receiver).e(p10, i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b((p097gc.e) obj, ((Number) obj2).intValue());
        }
    }

    public C(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        this.f30872a = new C2059v(descriptor, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(p097gc.e eVar, int i10) {
        boolean z10 = !eVar.j(i10) && eVar.h(i10).b();
        this.f30873b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f30873b;
    }

    public final void c(int i10) {
        this.f30872a.a(i10);
    }

    public final int d() {
        return this.f30872a.d();
    }
}
