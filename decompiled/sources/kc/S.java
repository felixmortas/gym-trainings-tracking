package kc;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
final class S extends N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f30900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30901h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(jc.b json, Function1 nodeConsumer) {
        super(json, nodeConsumer);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(nodeConsumer, "nodeConsumer");
        this.f30901h = true;
    }

    @Override // kc.N, kc.AbstractC2157d
    public jc.i q0() {
        return new jc.v(v0());
    }

    @Override // kc.N, kc.AbstractC2157d
    public void u0(String key, jc.i element) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(element, "element");
        if (!this.f30901h) {
            Map mapV0 = v0();
            String str = this.f30900g;
            if (str == null) {
                kotlin.jvm.internal.q.v("tag");
                str = null;
            }
            mapV0.put(str, element);
            this.f30901h = true;
            return;
        }
        if (element instanceof jc.y) {
            this.f30900g = ((jc.y) element).b();
            this.f30901h = false;
        } else {
            if (element instanceof jc.v) {
                throw F.d(jc.x.f30627a.getDescriptor());
            }
            if (!(element instanceof jc.c)) {
                throw new p293vb.o();
            }
            throw F.d(jc.d.f30568a.getDescriptor());
        }
    }
}
