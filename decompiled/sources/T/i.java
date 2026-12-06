package T;

import Tb.J;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f7338a = new i();

    private i() {
    }

    public final h a(w storage, U.b bVar, List migrations, J scope) {
        kotlin.jvm.internal.q.g(storage, "storage");
        kotlin.jvm.internal.q.g(migrations, "migrations");
        kotlin.jvm.internal.q.g(scope, "scope");
        return new j(storage, AbstractC2399p.e(g.f7320a.b(migrations)), new U.a(), scope);
    }
}
