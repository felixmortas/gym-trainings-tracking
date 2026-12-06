package kc;

import io.sentry.protocol.FeatureFlag;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {

    static final class a extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f30949a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.J j10) {
            super(1);
            this.f30949a = j10;
        }

        public final void a(jc.i it) {
            kotlin.jvm.internal.q.g(it, "it");
            this.f30949a.f30994a = it;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((jc.i) obj);
            return p293vb.H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(p097gc.e eVar) {
        return (eVar.d() instanceof p097gc.d) || eVar.d() == gc.i.b.f28835a;
    }

    public static final jc.i c(jc.b json, Object obj, p069ec.h serializer) {
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
        new N(json, new a(j10)).r(serializer, obj);
        Object obj2 = j10.f30994a;
        if (obj2 != null) {
            return (jc.i) obj2;
        }
        kotlin.jvm.internal.q.v(FeatureFlag.JsonKeys.RESULT);
        return null;
    }
}
