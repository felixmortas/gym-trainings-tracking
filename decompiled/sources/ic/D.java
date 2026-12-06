package ic;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class D extends C2038b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f29658m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(String name, C generatedSerializer) {
        super(name, generatedSerializer, 1);
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(generatedSerializer, "generatedSerializer");
        this.f29658m = true;
    }

    @Override // ic.C2038b0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        p097gc.e eVar = (p097gc.e) obj;
        if (!kotlin.jvm.internal.q.b(i(), eVar.i())) {
            return false;
        }
        D d10 = (D) obj;
        if (!d10.isInline() || !Arrays.equals(p(), d10.p()) || e() != eVar.e()) {
            return false;
        }
        int iE = e();
        for (int i10 = 0; i10 < iE; i10++) {
            if (!kotlin.jvm.internal.q.b(h(i10).i(), eVar.h(i10).i()) || !kotlin.jvm.internal.q.b(h(i10).d(), eVar.h(i10).d())) {
                return false;
            }
        }
        return true;
    }

    @Override // ic.C2038b0
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // ic.C2038b0, p097gc.e
    public boolean isInline() {
        return this.f29658m;
    }
}
