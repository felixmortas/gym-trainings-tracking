package K7;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f4322a = new LinkedHashSet();

    public final Set a() {
        return this.f4322a;
    }

    public final d b(Class c10) {
        q.g(c10, "c");
        this.f4322a.add(c10);
        return this;
    }

    public abstract Object c(a aVar);
}
