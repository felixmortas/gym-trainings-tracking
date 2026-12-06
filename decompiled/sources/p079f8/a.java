package p079f8;

import com.onesignal.common.modeling.f;
import com.onesignal.inAppMessages.internal.d;
import com.onesignal.user.internal.properties.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0537a f28075c = new C0537a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7.a f28076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f28077b;

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    public static final class C0537a {
        public /* synthetic */ C0537a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0537a() {
        }
    }

    public a(X7.a _time, b _propertiesModelStore) {
        q.g(_time, "_time");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        this.f28076a = _time;
        this.f28077b = _propertiesModelStore;
    }

    private final String c(String str) {
        f tags = ((com.onesignal.user.internal.properties.a) this.f28077b.a()).getTags();
        q.e(tags, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        String string = new JSONObject(tags).toString();
        q.f(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        N n10 = N.f30998a;
        String str2 = String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", Arrays.copyOf(new Object[]{string}, 1));
        q.f(str2, "format(...)");
        sb2.append(str2);
        return sb2.toString();
    }

    public final d a(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        try {
            d dVar = new d(jsonObject);
            if (dVar.a() == null) {
                com.onesignal.debug.internal.logging.a.k("displayMessage:OnSuccess: No HTML retrieved from loadMessageContent", null, 2, null);
                return null;
            }
            String strA = dVar.a();
            q.d(strA);
            dVar.h(c(strA));
            return dVar;
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.e("Error attempting to hydrate InAppMessageContent: " + jsonObject, e10);
            return null;
        }
    }

    public final List b(JSONArray jsonArray) throws JSONException {
        q.g(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject = jsonArray.getJSONObject(i10);
            q.f(jSONObject, "getJSONObject(...)");
            com.onesignal.inAppMessages.internal.a aVar = new com.onesignal.inAppMessages.internal.a(jSONObject, this.f28076a);
            if (aVar.a() != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
