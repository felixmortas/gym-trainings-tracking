package p004a3;

import V2.C1001e;
import com.facebook.M;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f10226b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10225a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f10227c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f10228d = new HashSet();

    /* JADX INFO: renamed from: a3.a$a, reason: collision with other inner class name */
    public static final class C0211a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f10230b;

        public C0211a(String eventName, List deprecateParams) {
            q.g(eventName, "eventName");
            q.g(deprecateParams, "deprecateParams");
            this.f10229a = eventName;
            this.f10230b = deprecateParams;
        }

        public final List a() {
            return this.f10230b;
        }

        public final String b() {
            return this.f10229a;
        }

        public final void c(List list) {
            q.g(list, "<set-?>");
            this.f10230b = list;
        }
    }

    private a() {
    }

    public static final void a() {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            f10226b = true;
            f10225a.b();
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }

    private final synchronized void b() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null) {
                return;
            }
            String strS = c2319wV.s();
            if (strS != null && strS.length() > 0) {
                JSONObject jSONObject = new JSONObject(strS);
                f10227c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            Set set = f10228d;
                            q.f(key, "key");
                            set.add(key);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            q.f(key, "key");
                            C0211a c0211a = new C0211a(key, new ArrayList());
                            if (jSONArrayOptJSONArray != null) {
                                c0211a.c(Y.n(jSONArrayOptJSONArray));
                            }
                            f10227c.add(c0211a);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final void c(Map parameters, String eventName) {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            q.g(parameters, "parameters");
            q.g(eventName, "eventName");
            if (f10226b) {
                ArrayList<String> arrayList = new ArrayList(parameters.keySet());
                for (C0211a c0211a : new ArrayList(f10227c)) {
                    if (q.b(c0211a.b(), eventName)) {
                        for (String str : arrayList) {
                            if (c0211a.a().contains(str)) {
                                parameters.remove(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }

    public static final void d(List events) {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            q.g(events, "events");
            if (f10226b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f10228d.contains(((C1001e) it.next()).f())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }
}
