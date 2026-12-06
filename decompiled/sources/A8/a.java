package A8;

import D8.c;
import D8.f;
import G8.b;
import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p342z8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0009a f564c = new C0009a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f566b;

    /* JADX INFO: renamed from: A8.a$a, reason: collision with other inner class name */
    public static final class C0009a {
        public /* synthetic */ C0009a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0009a() {
        }
    }

    public a(b _workManager, X7.a _time) {
        q.g(_workManager, "_workManager");
        q.g(_time, "_time");
        this.f565a = _workManager;
        this.f566b = _time;
    }

    private final void b(Bundle bundle) {
        JSONObject jSONObject;
        String string;
        if (bundle.containsKey("o")) {
            try {
                JSONObject jSONObject2 = new JSONObject(bundle.getString("custom"));
                if (jSONObject2.has("a")) {
                    jSONObject = jSONObject2.getJSONObject("a");
                    q.d(jSONObject);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONArray jSONArray = new JSONArray(bundle.getString("o"));
                bundle.remove("o");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    String string2 = jSONObject3.getString("n");
                    jSONObject3.remove("n");
                    if (jSONObject3.has("i")) {
                        string = jSONObject3.getString("i");
                        jSONObject3.remove("i");
                    } else {
                        string = string2;
                    }
                    jSONObject3.put("id", string);
                    jSONObject3.put("text", string2);
                    if (jSONObject3.has("p")) {
                        jSONObject3.put("icon", jSONObject3.getString("p"));
                        jSONObject3.remove("p");
                    }
                }
                jSONObject.put("actionButtons", jSONArray);
                jSONObject.put("actionId", "__DEFAULT__");
                if (!jSONObject2.has("a")) {
                    jSONObject2.put("a", jSONObject);
                }
                bundle.putString("custom", jSONObject2.toString());
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // p342z8.a
    public p342z8.a.C0667a a(Context context, Bundle bundle) {
        q.g(context, "context");
        q.g(bundle, "bundle");
        p342z8.a.C0667a c0667a = new p342z8.a.C0667a();
        c cVar = c.f1602a;
        if (!cVar.d(bundle)) {
            return c0667a;
        }
        c0667a.b(true);
        b(bundle);
        JSONObject jSONObjectA = e.f23667a.a(bundle);
        long currentTimeMillis = this.f566b.getCurrentTimeMillis() / 1000;
        boolean z10 = bundle.getBoolean("is_restoring", false);
        f fVar = f.f1615a;
        String string = bundle.getString("pri", "0");
        q.f(string, "getString(...)");
        boolean zA = fVar.a(Integer.parseInt(string));
        String strB = cVar.b(jSONObjectA);
        int i10 = bundle.containsKey("android_notif_id") ? bundle.getInt("android_notif_id") : 0;
        b bVar = this.f565a;
        q.d(strB);
        c0667a.c(bVar.a(context, strB, i10, jSONObjectA, currentTimeMillis, z10, zA));
        return c0667a;
    }
}
