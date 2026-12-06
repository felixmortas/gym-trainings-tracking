package Z2;

import io.sentry.protocol.App;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f10036j = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC0203a f10039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f10041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f10042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f10043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f10044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f10045i;

    /* JADX INFO: renamed from: Z2.a$a, reason: collision with other inner class name */
    public enum EnumC0203a {
        CLICK,
        SELECTED,
        TEXT_CHANGED
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(JSONObject mapping) throws JSONException {
            q.g(mapping, "mapping");
            String eventName = mapping.getString("event_name");
            String string = mapping.getString(Request.JsonKeys.METHOD);
            q.f(string, "mapping.getString(\"method\")");
            Locale ENGLISH = Locale.ENGLISH;
            q.f(ENGLISH, "ENGLISH");
            String upperCase = string.toUpperCase(ENGLISH);
            q.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
            c cVarValueOf = c.valueOf(upperCase);
            String string2 = mapping.getString("event_type");
            q.f(string2, "mapping.getString(\"event_type\")");
            q.f(ENGLISH, "ENGLISH");
            String upperCase2 = string2.toUpperCase(ENGLISH);
            q.f(upperCase2, "this as java.lang.String).toUpperCase(locale)");
            EnumC0203a enumC0203aValueOf = EnumC0203a.valueOf(upperCase2);
            String appVersion = mapping.getString(App.JsonKeys.APP_VERSION);
            JSONArray jSONArray = mapping.getJSONArray("path");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jsonPath = jSONArray.getJSONObject(i10);
                q.f(jsonPath, "jsonPath");
                arrayList.add(new Z2.c(jsonPath));
            }
            String pathType = mapping.optString("path_type", "absolute");
            JSONArray jSONArrayOptJSONArray = mapping.optJSONArray("parameters");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jsonParameter = jSONArrayOptJSONArray.getJSONObject(i11);
                    q.f(jsonParameter, "jsonParameter");
                    arrayList2.add(new Z2.b(jsonParameter));
                }
            }
            String componentId = mapping.optString("component_id");
            String activityName = mapping.optString("activity_name");
            q.f(eventName, "eventName");
            q.f(appVersion, "appVersion");
            q.f(componentId, "componentId");
            q.f(pathType, "pathType");
            q.f(activityName, "activityName");
            return new a(eventName, cVarValueOf, enumC0203aValueOf, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
        }

        public final List b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                try {
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        q.f(jSONObject, "array.getJSONObject(i)");
                        arrayList.add(a(jSONObject));
                    }
                } catch (IllegalArgumentException | JSONException unused) {
                }
            }
            return arrayList;
        }

        private b() {
        }
    }

    public enum c {
        MANUAL,
        INFERENCE
    }

    public a(String eventName, c method, EnumC0203a type, String appVersion, List path, List parameters, String componentId, String pathType, String activityName) {
        q.g(eventName, "eventName");
        q.g(method, "method");
        q.g(type, "type");
        q.g(appVersion, "appVersion");
        q.g(path, "path");
        q.g(parameters, "parameters");
        q.g(componentId, "componentId");
        q.g(pathType, "pathType");
        q.g(activityName, "activityName");
        this.f10037a = eventName;
        this.f10038b = method;
        this.f10039c = type;
        this.f10040d = appVersion;
        this.f10041e = path;
        this.f10042f = parameters;
        this.f10043g = componentId;
        this.f10044h = pathType;
        this.f10045i = activityName;
    }

    public final String a() {
        return this.f10045i;
    }

    public final String b() {
        return this.f10037a;
    }

    public final List c() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f10042f);
        q.f(listUnmodifiableList, "unmodifiableList(parameters)");
        return listUnmodifiableList;
    }

    public final List d() {
        List listUnmodifiableList = Collections.unmodifiableList(this.f10041e);
        q.f(listUnmodifiableList, "unmodifiableList(path)");
        return listUnmodifiableList;
    }
}
