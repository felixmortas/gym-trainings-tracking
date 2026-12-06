package W2;

import Rb.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8891d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f8892e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8895c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
                if (jSONObjectOptJSONObject != null) {
                    String k10 = jSONObjectOptJSONObject.optString("k");
                    String v10 = jSONObjectOptJSONObject.optString("v");
                    q.f(k10, "k");
                    if (k10.length() != 0) {
                        Set setA = d.a();
                        q.f(key, "key");
                        List listZ0 = m.z0(k10, new String[]{com.amazon.a.a.o.b.f.f17904a}, false, 0, 6, null);
                        q.f(v10, "v");
                        setA.add(new d(key, listZ0, v10, null));
                    }
                }
            }
        }

        public final Set b() {
            HashSet hashSet = new HashSet();
            Iterator it = d.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((d) it.next()).c());
            }
            return hashSet;
        }

        public final Set c() {
            return new HashSet(d.a());
        }

        public final void d(String rulesFromServer) {
            q.g(rulesFromServer, "rulesFromServer");
            try {
                d.a().clear();
                a(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        private a() {
        }
    }

    public /* synthetic */ d(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    public static final /* synthetic */ Set a() {
        if (A4.a.c(d.class)) {
            return null;
        }
        try {
            return f8892e;
        } catch (Throwable th) {
            A4.a.b(th, d.class);
            return null;
        }
    }

    public final List b() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return new ArrayList(this.f8895c);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String c() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f8893a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f8894b;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private d(String str, List list, String str2) {
        this.f8893a = str;
        this.f8894b = str2;
        this.f8895c = list;
    }
}
