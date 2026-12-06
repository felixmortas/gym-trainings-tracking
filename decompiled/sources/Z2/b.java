package Z2;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10053e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f10056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10057d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(JSONObject component) throws JSONException {
        q.g(component, "component");
        String string = component.getString("name");
        q.f(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f10054a = string;
        String strOptString = component.optString("value");
        q.f(strOptString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f10055b = strOptString;
        String strOptString2 = component.optString("path_type", "absolute");
        q.f(strOptString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.f10057d = strOptString2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = component.optJSONArray("path");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                q.f(jSONObject, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new c(jSONObject));
            }
        }
        this.f10056c = arrayList;
    }

    public final String a() {
        return this.f10054a;
    }

    public final List b() {
        return this.f10056c;
    }

    public final String c() {
        return this.f10057d;
    }

    public final String d() {
        return this.f10055b;
    }
}
