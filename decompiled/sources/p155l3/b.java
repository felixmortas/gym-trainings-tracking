package p155l3;

import A4.a;
import Z2.f;
import android.content.SharedPreferences;
import android.view.View;
import com.facebook.M;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f31788c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f31786a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f31787b = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f31789d = new AtomicBoolean(false);

    private b() {
    }

    public static final void a(String pathID, String predictedEvent) {
        if (a.c(b.class)) {
            return;
        }
        try {
            q.g(pathID, "pathID");
            q.g(predictedEvent, "predictedEvent");
            if (!f31789d.get()) {
                f31786a.c();
            }
            Map map = f31787b;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = f31788c;
            if (sharedPreferences == null) {
                q.v("shardPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", Y.n0(L.x(map))).apply();
        } catch (Throwable th) {
            a.b(th, b.class);
        }
    }

    public static final String b(View view, String text) {
        if (a.c(b.class)) {
            return null;
        }
        try {
            q.g(view, "view");
            q.g(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = f.j(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return Y.J0(jSONObject.toString());
        } catch (Throwable th) {
            a.b(th, b.class);
            return null;
        }
    }

    private final void c() {
        String str = "";
        if (a.c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f31789d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            q.f(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            f31788c = sharedPreferences;
            Map map = f31787b;
            if (sharedPreferences == null) {
                q.v("shardPreferences");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(Y.j0(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final String d(String pathID) {
        if (a.c(b.class)) {
            return null;
        }
        try {
            q.g(pathID, "pathID");
            Map map = f31787b;
            if (map.containsKey(pathID)) {
                return (String) map.get(pathID);
            }
            return null;
        } catch (Throwable th) {
            a.b(th, b.class);
            return null;
        }
    }
}
