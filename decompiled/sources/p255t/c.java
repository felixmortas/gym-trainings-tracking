package p255t;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f35816a;

    public c(int i10, float f10) {
        this.f35816a = new LinkedHashMap(i10, f10, true);
    }

    public final Object a(Object key) {
        q.g(key, "key");
        return this.f35816a.get(key);
    }

    public final Set b() {
        Set setEntrySet = this.f35816a.entrySet();
        q.f(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f35816a.isEmpty();
    }

    public final Object d(Object key, Object value) {
        q.g(key, "key");
        q.g(value, "value");
        return this.f35816a.put(key, value);
    }

    public final Object e(Object key) {
        q.g(key, "key");
        return this.f35816a.remove(key);
    }
}
