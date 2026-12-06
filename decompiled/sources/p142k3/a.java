package p142k3;

import android.util.Log;
import com.facebook.M;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f30784b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30783a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f30785c = a.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f30786d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f30787e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    public static final class C0570a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f30788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f30789b;

        public C0570a(String eventName, Map restrictiveParams) {
            q.g(eventName, "eventName");
            q.g(restrictiveParams, "restrictiveParams");
            this.f30788a = eventName;
            this.f30789b = restrictiveParams;
        }

        public final String a() {
            return this.f30788a;
        }

        public final Map b() {
            return this.f30789b;
        }

        public final void c(Map map) {
            q.g(map, "<set-?>");
            this.f30789b = map;
        }
    }

    private a() {
    }

    public static final void a() {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            f30784b = true;
            f30783a.c();
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }

    private final String b(String str, String str2) {
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                for (C0570a c0570a : new ArrayList(f30786d)) {
                    if (c0570a != null && q.b(str, c0570a.a())) {
                        for (String str3 : c0570a.b().keySet()) {
                            if (q.b(str2, str3)) {
                                return (String) c0570a.b().get(str3);
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                Log.w(f30785c, "getMatchedRuleType failed", e10);
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final void c() {
        String strS;
        if (A4.a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null || (strS = c2319wV.s()) == null || strS.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strS);
            f30786d.clear();
            f30787e.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    q.f(key, "key");
                    C0570a c0570a = new C0570a(key, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        c0570a.c(Y.p(jSONObjectOptJSONObject));
                        f30786d.add(c0570a);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        f30787e.add(c0570a.a());
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final boolean d(String str) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            return f30787e.contains(str);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    public static final String e(String eventName) {
        if (A4.a.c(a.class)) {
            return null;
        }
        try {
            q.g(eventName, "eventName");
            return (f30784b && f30783a.d(eventName)) ? "_removed_" : eventName;
        } catch (Throwable th) {
            A4.a.b(th, a.class);
            return null;
        }
    }

    public static final void f(Map parameters, String eventName) {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            q.g(parameters, "parameters");
            q.g(eventName, "eventName");
            if (f30784b) {
                HashMap map = new HashMap();
                for (String str : new ArrayList(parameters.keySet())) {
                    String strB = f30783a.b(eventName, str);
                    if (strB != null) {
                        map.put(str, strB);
                        parameters.remove(str);
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    parameters.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }
}
