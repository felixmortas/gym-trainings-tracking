package p038c9;

import com.onesignal.core.internal.config.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7.a f17185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f17186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f17187c;

    public a(X7.a _time, b _configModelStore) {
        q.g(_time, "_time");
        q.g(_configModelStore, "_configModelStore");
        this.f17185a = _time;
        this.f17186b = _configModelStore;
        this.f17187c = new LinkedHashMap();
    }

    public final void a(String key) {
        q.g(key, "key");
        this.f17187c.put(key, Long.valueOf(this.f17185a.getCurrentTimeMillis()));
    }

    public final boolean b(String key) {
        q.g(key, "key");
        Long l10 = (Long) this.f17187c.get(key);
        if (l10 != null) {
            return this.f17185a.getCurrentTimeMillis() - l10.longValue() >= ((com.onesignal.core.internal.config.a) this.f17186b.a()).getOpRepoPostCreateDelay();
        }
        return true;
    }

    public final boolean c(String key) {
        q.g(key, "key");
        Long l10 = (Long) this.f17187c.get(key);
        if (l10 != null) {
            if (this.f17185a.getCurrentTimeMillis() - l10.longValue() <= ((com.onesignal.core.internal.config.a) this.f17186b.a()).getOpRepoPostCreateRetryUpTo()) {
                return true;
            }
        }
        return false;
    }
}
