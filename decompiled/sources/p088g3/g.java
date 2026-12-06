package p088g3;

import A4.a;
import android.os.Bundle;
import com.facebook.M;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28330b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f28329a = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet f28331c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f28332d = new HashMap();

    private g() {
    }

    public static final void a() {
        if (a.c(g.class)) {
            return;
        }
        try {
            f28329a.b();
            if (f28331c.isEmpty() && f28332d.isEmpty()) {
                f28330b = false;
            } else {
                f28330b = true;
            }
        } catch (Throwable th) {
            a.b(th, g.class);
        }
    }

    private final void b() {
        HashSet hashSetM;
        if (a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null) {
                return;
            }
            try {
                f28331c = new HashSet();
                f28332d = new HashMap();
                JSONArray jSONArrayV = c2319wV.v();
                if (jSONArrayV == null || jSONArrayV.length() == 0) {
                    return;
                }
                int length = jSONArrayV.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayV.getJSONObject(i10);
                    boolean zHas = jSONObject.has(SubscriberAttributeKt.JSON_NAME_KEY);
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String sensitiveParamsScope = jSONObject.getString(SubscriberAttributeKt.JSON_NAME_KEY);
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (jSONArray != null && (hashSetM = Y.m(jSONArray)) != null) {
                            if (sensitiveParamsScope.equals("_MTSDK_Default_")) {
                                f28331c = hashSetM;
                            } else {
                                Map map = f28332d;
                                q.f(sensitiveParamsScope, "sensitiveParamsScope");
                                map.put(sensitiveParamsScope, hashSetM);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final void c(Bundle bundle, String eventName) {
        if (a.c(g.class)) {
            return;
        }
        try {
            q.g(eventName, "eventName");
            if (f28330b && bundle != null) {
                if (!f28331c.isEmpty() || f28332d.containsKey(eventName)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        HashSet hashSet = (HashSet) f28332d.get(eventName);
                        for (String key : new ArrayList(bundle.keySet())) {
                            g gVar = f28329a;
                            q.f(key, "key");
                            if (gVar.d(key, hashSet)) {
                                bundle.remove(key);
                                jSONArray.put(key);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (jSONArray.length() > 0) {
                        bundle.putString("_filteredKey", jSONArray.toString());
                    }
                }
            }
        } catch (Throwable th) {
            a.b(th, g.class);
        }
    }

    private final boolean d(String str, HashSet hashSet) {
        if (a.c(this)) {
            return false;
        }
        try {
            if (f28331c.contains(str)) {
                return true;
            }
            return (hashSet == null || hashSet.isEmpty() || !hashSet.contains(str)) ? false : true;
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }
}
