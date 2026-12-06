package p286v4;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f36502a = new O();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f36503b = new ConcurrentHashMap();

    private O() {
    }

    public static final JSONObject a(String accessToken) {
        q.g(accessToken, "accessToken");
        return (JSONObject) f36503b.get(accessToken);
    }

    public static final void b(String key, JSONObject value) {
        q.g(key, "key");
        q.g(value, "value");
        f36503b.put(key, value);
    }
}
