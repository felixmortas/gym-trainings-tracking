package F1;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f2115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f2116b;

    public m(u database) {
        kotlin.jvm.internal.q.g(database, "database");
        this.f2115a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        kotlin.jvm.internal.q.f(setNewSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.f2116b = setNewSetFromMap;
    }
}
