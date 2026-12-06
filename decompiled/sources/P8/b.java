package P8;

import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.File;
import kotlin.jvm.internal.q;
import p026bb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5832a = new b();

    private b() {
    }

    public final u a(p228qb.c resource, String rootDir, long j10) {
        q.g(resource, "resource");
        q.g(rootDir, "rootDir");
        u uVarB = u.j().d(resource).a(p068eb.a.i(p162la.a.d(b(rootDir, j10)).a()).a()).c(new a(f.f5841a)).b();
        q.f(uVarB, "build(...)");
        return uVarB;
    }

    public final Ca.b b(String rootDir, long j10) {
        q.g(rootDir, "rootDir");
        File file = new File(rootDir);
        Ca.c.a aVarF = Ca.c.a().d(HTTPTimeoutManager.REDUCED_TIMEOUT_MS).f(j10);
        Sb.a.C0152a c0152a = Sb.a.f7295b;
        Ca.b bVarB = Ca.b.b(file, aVarF.c(Sb.a.q(Sb.c.s(72, Sb.d.HOURS))).b());
        q.f(bVarB, "create(...)");
        return bVarB;
    }
}
