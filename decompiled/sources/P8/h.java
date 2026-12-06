package P8;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5843a = new h();

    private h() {
    }

    public final p228qb.c a(Map attributes) {
        q.g(attributes, "attributes");
        p228qb.d dVarB = p228qb.c.g().l().b(p280ub.a.f36262a, "OneSignalDeviceSDK");
        q.f(dVarB, "put(...)");
        p228qb.c cVarA = i.a(dVarB, attributes).a();
        q.f(cVarA, "build(...)");
        return cVarA;
    }
}
