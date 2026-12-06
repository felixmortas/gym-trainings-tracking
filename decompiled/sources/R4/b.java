package R4;

import java.util.HashMap;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6375a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f6376b = L.j(w.a(String.class, new a()), w.a(String[].class, new C0137b()), w.a(JSONArray.class, new c()));

    public static final class a implements d {
        a() {
        }

        @Override // R4.b.d
        public void a(JSONObject json, String key, Object obj) throws JSONException {
            q.g(json, "json");
            q.g(key, "key");
            json.put(key, obj);
        }
    }

    /* JADX INFO: renamed from: R4.b$b, reason: collision with other inner class name */
    public static final class C0137b implements d {
        C0137b() {
        }

        @Override // R4.b.d
        public void a(JSONObject json, String key, Object obj) throws JSONException {
            q.g(json, "json");
            q.g(key, "key");
            JSONArray jSONArray = new JSONArray();
            q.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
            for (String str : (String[]) obj) {
                jSONArray.put(str);
            }
            json.put(key, jSONArray);
        }
    }

    public static final class c implements d {
        c() {
        }

        @Override // R4.b.d
        public void a(JSONObject json, String key, Object obj) {
            q.g(json, "json");
            q.g(key, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    private interface d {
        void a(JSONObject jSONObject, String str, Object obj);
    }

    private b() {
    }

    public static final JSONObject a(S4.a aVar) {
        if (aVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : aVar.o()) {
            Object objJ = aVar.j(str);
            if (objJ != null) {
                d dVar = (d) f6376b.get(objJ.getClass());
                if (dVar == null) {
                    throw new IllegalArgumentException("Unsupported type: " + objJ.getClass());
                }
                dVar.a(jSONObject, str, objJ);
            }
        }
        return jSONObject;
    }
}
