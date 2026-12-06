package K7;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4318a = new ArrayList();

    public c a() {
        return new c(this.f4318a);
    }

    public d b(Class c10) {
        q.g(c10, "c");
        f fVar = new f(c10);
        this.f4318a.add(fVar);
        return fVar;
    }

    public d c(Function1 create) {
        q.g(create, "create");
        e eVar = new e(create);
        this.f4318a.add(eVar);
        return eVar;
    }
}
