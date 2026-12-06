package p230r0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f35004a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f35005b;

    public synchronized void a(Map map) {
        this.f35005b = null;
        this.f35004a.clear();
        this.f35004a.putAll(map);
    }

    public synchronized Map b() {
        try {
            if (this.f35005b == null) {
                this.f35005b = Collections.unmodifiableMap(new HashMap(this.f35004a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f35005b;
    }
}
