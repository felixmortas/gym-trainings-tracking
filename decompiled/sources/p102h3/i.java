package p102h3;

import V2.C1012p;
import android.content.Context;
import com.facebook.Z;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2299b;
import p286v4.J;
import p286v4.Y;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f29332a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f29333b = L.j(w.a(a.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), w.a(a.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    public enum a {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    private i() {
    }

    public static final JSONObject a(a activityType, C2299b c2299b, String str, boolean z10, Context context) throws JSONException {
        q.g(activityType, "activityType");
        q.g(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f29333b.get(activityType));
        String strF = C1012p.f8694b.f();
        if (strF != null) {
            jSONObject.put("app_user_id", strF);
        }
        Y.G0(jSONObject, c2299b, str, z10, context);
        try {
            Y.H0(jSONObject, context);
        } catch (Exception e10) {
            J.f36463e.c(Z.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e10.toString());
        }
        JSONObject jSONObjectD = Y.D();
        if (jSONObjectD != null) {
            Iterator<String> itKeys = jSONObjectD.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectD.get(next));
            }
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
