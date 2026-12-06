package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14090a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f14090a.values().iterator();
        while (it.hasNext()) {
            ((I) it.next()).a();
        }
        this.f14090a.clear();
    }

    public final I b(String key) {
        kotlin.jvm.internal.q.g(key, "key");
        return (I) this.f14090a.get(key);
    }

    public final Set c() {
        return new HashSet(this.f14090a.keySet());
    }

    public final void d(String key, I viewModel) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(viewModel, "viewModel");
        I i10 = (I) this.f14090a.put(key, viewModel);
        if (i10 != null) {
            i10.d();
        }
    }
}
