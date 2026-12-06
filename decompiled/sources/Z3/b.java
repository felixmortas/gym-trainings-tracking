package Z3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import app.notifee.core.event.LogEvent;
import com.facebook.C;
import com.facebook.Q;
import com.facebook.W;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f10083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap f10084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p005a4.a f10085c;

    /* JADX INFO: renamed from: Z3.b$b, reason: collision with other inner class name */
    private static class C0204b extends BroadcastReceiver {
        private C0204b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CompletableFuture completableFuture;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra("returnPayload"));
                String string = jSONObject.getString("requestID");
                if (!b.f10084b.containsKey(string) || (completableFuture = (CompletableFuture) b.f10084b.remove(string)) == null) {
                    return;
                }
                completableFuture.complete(b.i(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    private b(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.facebook.gamingservices.DAEMON_RESPONSE");
        HandlerThread handlerThread = new HandlerThread("com.facebook.gamingservices.DAEMON_RESPONSE_HANDLER");
        handlerThread.start();
        context.registerReceiver(new C0204b(), intentFilter, null, new Handler(handlerThread.getLooper()));
        f10084b = new ConcurrentHashMap();
        f10085c = p005a4.a.b(context);
    }

    private static W c(String str) {
        return d(new C(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    static W d(C c10, String str) {
        f10085c.f(c10, str);
        return new W(new Q(), null, c10);
    }

    private static W e(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(LogEvent.LEVEL_ERROR);
        return jSONObjectOptJSONObject != null ? d(new C(jSONObjectOptJSONObject.optInt("code"), jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("message")), str) : c(str);
    }

    private static W f(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject(com.amazon.device.simplesignin.a.a.a.f18389s) != null) {
            f10085c.g(str);
            return new W(new Q(), (HttpURLConnection) null, "", jSONObject.optJSONObject(com.amazon.device.simplesignin.a.a.a.f18389s));
        }
        if (jSONObject.optJSONArray(com.amazon.device.simplesignin.a.a.a.f18389s) == null) {
            return c(str);
        }
        f10085c.g(str);
        return new W(new Q(), (HttpURLConnection) null, "", jSONObject.optJSONArray(com.amazon.device.simplesignin.a.a.a.f18389s));
    }

    static synchronized b g(Context context) {
        try {
            if (f10083a == null) {
                f10083a = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10083a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static W i(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(com.amazon.device.simplesignin.a.a.a.f18389s)) {
            return !jSONObject.isNull(LogEvent.LEVEL_ERROR) ? e(jSONObject, str) : c(str);
        }
        return f(jSONObject, str);
    }

    synchronized ConcurrentHashMap h() {
        return f10084b;
    }
}
