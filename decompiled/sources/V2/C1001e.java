package V2;

import android.os.Bundle;
import com.facebook.C1512z;
import com.facebook.Z;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: V2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1001e implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f8660f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HashSet f8661g = new HashSet();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f8662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f8663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8666e;

    /* JADX INFO: renamed from: V2.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String identifier) {
            boolean zContains;
            kotlin.jvm.internal.q.g(identifier, "identifier");
            if (identifier.length() == 0 || identifier.length() > 40) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{identifier, 40}, 2));
                kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
                throw new C1512z(str);
            }
            synchronized (C1001e.f8661g) {
                zContains = C1001e.f8661g.contains(identifier);
                p293vb.H h10 = p293vb.H.f36859a;
            }
            if (zContains) {
                return;
            }
            if (new Rb.j("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").d(identifier)) {
                synchronized (C1001e.f8661g) {
                    C1001e.f8661g.add(identifier);
                }
            } else {
                kotlin.jvm.internal.N n11 = kotlin.jvm.internal.N.f30998a;
                String str2 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{identifier}, 1));
                kotlin.jvm.internal.q.f(str2, "format(format, *args)");
                throw new C1512z(str2);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V2.e$b */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8667e = new a(null);
        private static final long serialVersionUID = 20160803001L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f8671d;

        /* JADX INFO: renamed from: V2.e$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String jsonString, String operationalJsonString, boolean z10, boolean z11) {
            kotlin.jvm.internal.q.g(jsonString, "jsonString");
            kotlin.jvm.internal.q.g(operationalJsonString, "operationalJsonString");
            this.f8668a = jsonString;
            this.f8669b = operationalJsonString;
            this.f8670c = z10;
            this.f8671d = z11;
        }

        private final Object readResolve() {
            return new C1001e(this.f8668a, this.f8669b, this.f8670c, this.f8671d, null);
        }
    }

    public /* synthetic */ C1001e(String str, String str2, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, z11);
    }

    private final JSONObject d(String str, String str2, Double d10, Bundle bundle, UUID uuid) throws JSONException {
        f8660f.a(str2);
        JSONObject jSONObject = new JSONObject();
        String strE = p142k3.a.e(str2);
        if (kotlin.jvm.internal.q.b(strE, str2)) {
            strE = p088g3.f.d(str2);
        }
        jSONObject.put("_eventName", strE);
        jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map mapJ = j(this, bundle, false, 2, null);
            for (String str3 : mapJ.keySet()) {
                jSONObject.put(str3, mapJ.get(str3));
            }
        }
        if (d10 != null) {
            jSONObject.put("_valueToSum", d10.doubleValue());
        }
        if (this.f8665d) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.f8664c) {
            jSONObject.put("_implicitlyLogged", "1");
            return jSONObject;
        }
        v4.J.a aVar = p286v4.J.f36463e;
        Z z10 = Z.APP_EVENTS;
        String string = jSONObject.toString();
        kotlin.jvm.internal.q.f(string, "eventObject.toString()");
        aVar.c(z10, "AppEvents", "Created app event '%s'", string);
        return jSONObject;
    }

    private final Map i(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String key : bundle.keySet()) {
            a aVar = f8660f;
            kotlin.jvm.internal.q.f(key, "key");
            aVar.a(key);
            Object obj = bundle.get(key);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2));
                kotlin.jvm.internal.q.f(str, "format(format, *args)");
                throw new C1512z(str);
            }
            map.put(key, obj.toString());
        }
        if (!z10) {
            p088g3.c.c(map);
            p142k3.a.f(kotlin.jvm.internal.O.d(map), this.f8666e);
            p004a3.a.c(kotlin.jvm.internal.O.d(map), this.f8666e);
        }
        return map;
    }

    static /* synthetic */ Map j(C1001e c1001e, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c1001e.i(bundle, z10);
    }

    private final Object writeReplace() {
        String string = this.f8662a.toString();
        kotlin.jvm.internal.q.f(string, "jsonObject.toString()");
        String string2 = this.f8663b.toString();
        kotlin.jvm.internal.q.f(string2, "operationalJsonObject.toString()");
        return new b(string, string2, this.f8664c, this.f8665d);
    }

    public final boolean b() {
        return this.f8664c;
    }

    public final JSONObject c() {
        return this.f8662a;
    }

    public final JSONObject e() {
        return this.f8662a;
    }

    public final String f() {
        return this.f8666e;
    }

    public final JSONObject g() {
        return this.f8663b;
    }

    public final boolean h() {
        return this.f8664c;
    }

    public String toString() {
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.f8662a.optString("_eventName"), Boolean.valueOf(this.f8664c), this.f8662a.toString()}, 3));
        kotlin.jvm.internal.q.f(str, "format(format, *args)");
        return str;
    }

    public C1001e(String contextName, String eventName, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, Q q10) {
        JSONObject jSONObjectE;
        kotlin.jvm.internal.q.g(contextName, "contextName");
        kotlin.jvm.internal.q.g(eventName, "eventName");
        this.f8664c = z10;
        this.f8665d = z11;
        this.f8666e = eventName;
        this.f8663b = (q10 == null || (jSONObjectE = q10.e()) == null) ? new JSONObject() : jSONObjectE;
        this.f8662a = d(contextName, eventName, d10, bundle, uuid);
    }

    private C1001e(String str, String str2, boolean z10, boolean z11) {
        JSONObject jSONObject = new JSONObject(str);
        this.f8662a = jSONObject;
        this.f8663b = new JSONObject(str2);
        this.f8664c = z10;
        String strOptString = jSONObject.optString("_eventName");
        kotlin.jvm.internal.q.f(strOptString, "jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)");
        this.f8666e = strOptString;
        this.f8665d = z11;
    }
}
