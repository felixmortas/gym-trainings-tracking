package p286v4;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.M;
import com.facebook.Q;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import io.sentry.ProfileChunk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p299w4.b;

/* JADX INFO: renamed from: v4.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2318v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2318v f36703a = new C2318v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f36704b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f36705c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f36706d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile Long f36707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f36708f;

    /* JADX INFO: renamed from: v4.v$a */
    public interface a {
        void a();
    }

    private C2318v() {
    }

    private final JSONObject c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", ProfileChunk.PLATFORM_ANDROID);
        bundle.putString("sdk_version", M.E());
        bundle.putString("fields", "gatekeepers");
        Q.c cVar = Q.f19280n;
        N n10 = N.f30998a;
        String str2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        q.f(str2, "format(format, *args)");
        Q qX = cVar.x(null, str2, null);
        qX.J(bundle);
        JSONObject jSONObjectD = qX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public static final boolean d(String name, String str, boolean z10) {
        Boolean bool;
        q.g(name, "name");
        Map mapF = f36703a.f(str);
        return (mapF.containsKey(name) && (bool = (Boolean) mapF.get(name)) != null) ? bool.booleanValue() : z10;
    }

    private final synchronized JSONObject e(String str) {
        return (JSONObject) f36706d.get(str);
    }

    private final boolean g(Long l10) {
        return l10 != null && System.currentTimeMillis() - l10.longValue() < 3600000;
    }

    public static final synchronized void i(a aVar) {
        if (aVar != null) {
            try {
                f36705c.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        final String strN = M.n();
        C2318v c2318v = f36703a;
        if (c2318v.g(f36707e) && c2318v.e(strN) != null) {
            c2318v.l();
            return;
        }
        final Context contextM = M.m();
        N n10 = N.f30998a;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        q.f(str, "format(format, *args)");
        if (contextM == null) {
            return;
        }
        JSONObject jSONObject = null;
        String string = contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!Y.e0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                Y.k0("FacebookSDK", e10);
            }
            if (jSONObject != null) {
                k(strN, jSONObject);
            }
        }
        Executor executorU = M.u();
        if (executorU == null) {
            return;
        }
        if (f36704b.compareAndSet(false, true)) {
            executorU.execute(new Runnable() { // from class: v4.t
                @Override // java.lang.Runnable
                public final void run() {
                    C2318v.j(strN, contextM, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String applicationId, Context context, String gateKeepersKey) {
        q.g(applicationId, "$applicationId");
        q.g(context, "$context");
        q.g(gateKeepersKey, "$gateKeepersKey");
        C2318v c2318v = f36703a;
        JSONObject jSONObjectC = c2318v.c(applicationId);
        if (jSONObjectC.length() != 0) {
            k(applicationId, jSONObjectC);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectC.toString()).apply();
            f36707e = Long.valueOf(System.currentTimeMillis());
        }
        c2318v.l();
        f36704b.set(false);
    }

    public static final synchronized JSONObject k(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        try {
            q.g(applicationId, "applicationId");
            JSONObject jSONObjectE = f36703a.e(applicationId);
            jSONObject2 = jSONObjectE != null ? new JSONObject(jSONObjectE.toString()) : new JSONObject();
            JSONObject jSONObjectOptJSONObject = (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null) ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                    jSONObject2.put(jSONObject3.getString(SubscriberAttributeKt.JSON_NAME_KEY), jSONObject3.getBoolean("value"));
                } catch (JSONException e10) {
                    Y.k0("FacebookSDK", e10);
                }
            }
            f36703a.o(applicationId, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    private final void l() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f36705c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVar = (a) concurrentLinkedQueue.poll();
            if (aVar != null) {
                handler.post(new Runnable() { // from class: v4.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2318v.m(aVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(a aVar) {
        aVar.a();
    }

    public static final JSONObject n(String applicationId, boolean z10) {
        JSONObject jSONObjectE;
        q.g(applicationId, "applicationId");
        if (!z10 && (jSONObjectE = f36703a.e(applicationId)) != null) {
            return jSONObjectE;
        }
        JSONObject jSONObjectC = f36703a.c(applicationId);
        Context contextM = M.m();
        N n10 = N.f30998a;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        q.f(str, "format(format, *args)");
        contextM.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectC.toString()).apply();
        return k(applicationId, jSONObjectC);
    }

    private final synchronized void o(String str, JSONObject jSONObject) {
        f36706d.put(str, jSONObject);
    }

    public final Map f(String str) {
        h();
        if (str == null || e(str) == null) {
            return new HashMap();
        }
        b bVar = f36708f;
        List<p299w4.a> listA = bVar != null ? bVar.a(str) : null;
        if (listA != null) {
            HashMap map = new HashMap();
            for (p299w4.a aVar : listA) {
                map.put(aVar.a(), Boolean.valueOf(aVar.b()));
            }
            return map;
        }
        HashMap map2 = new HashMap();
        JSONObject jSONObjectE = e(str);
        if (jSONObjectE == null) {
            jSONObjectE = new JSONObject();
        }
        Iterator<String> itKeys = jSONObjectE.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            q.f(key, "key");
            map2.put(key, Boolean.valueOf(jSONObjectE.optBoolean(key)));
        }
        b bVar2 = f36708f;
        if (bVar2 == null) {
            bVar2 = new b();
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(new p299w4.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
        }
        bVar2.b(str, arrayList);
        f36708f = bVar2;
        return map2;
    }

    public final void h() {
        i(null);
    }
}
