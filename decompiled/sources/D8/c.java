package D8;

import android.content.Intent;
import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f1602a = new c();

    private c() {
    }

    private final String a(Bundle bundle) {
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("custom", null);
            if (string != null) {
                return c(string);
            }
            com.onesignal.debug.internal.logging.a.d("Not a OneSignal formatted Bundle. No 'custom' field in the bundle.", null, 2, null);
        }
        return null;
    }

    private final String c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("i")) {
                return jSONObject.optString("i", null);
            }
            com.onesignal.debug.internal.logging.a.d("Not a OneSignal formatted JSON string. No 'i' field in custom.", null, 2, null);
            return null;
        } catch (JSONException unused) {
            com.onesignal.debug.internal.logging.a.d("Not a OneSignal formatted JSON String, error parsing string as JSON.", null, 2, null);
        }
    }

    public final String b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return c(jSONObject.optString("custom", null));
    }

    public final boolean d(Bundle bundle) {
        return a(bundle) != null;
    }

    public final boolean e(Intent intent) {
        if (intent == null) {
            return false;
        }
        return d(intent.getExtras());
    }
}
