package p005a4;

import V2.P;
import android.content.Context;
import android.os.Bundle;
import com.facebook.C;
import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a f10231f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f10232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10233b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10234c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f10235d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap f10236e = new ConcurrentHashMap();

    private a(Context context) {
        this.f10232a = new P(context);
    }

    private Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f10233b;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = this.f10235d;
        if (str2 != null) {
            bundle.putString("session_id", str2);
        }
        return bundle;
    }

    public static synchronized a b(Context context) {
        try {
            if (f10231f == null) {
                f10231f = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10231f;
    }

    private Bundle c(String str) {
        Bundle bundleA = a();
        if (str != null) {
            String str2 = (String) this.f10236e.getOrDefault(str, null);
            bundleA.putString(ProxyAmazonBillingActivity.EXTRAS_REQUEST_ID, str);
            if (str2 != null) {
                bundleA.putString("function_type", str2);
                this.f10236e.remove(str);
            }
        }
        return bundleA;
    }

    private Bundle d(String str, String str2) {
        Bundle bundleA = a();
        bundleA.putString(ProxyAmazonBillingActivity.EXTRAS_REQUEST_ID, str);
        bundleA.putString("function_type", str2);
        return bundleA;
    }

    public void e(String str, String str2, JSONObject jSONObject) {
        Bundle bundleD = d(str2, str);
        bundleD.putString("payload", jSONObject.toString());
        this.f10232a.g("cloud_games_preparing_request", bundleD);
    }

    public void f(C c10, String str) {
        Bundle bundleC = c(str);
        bundleC.putString(DiagnosticsTracker.ERROR_CODE_KEY, Integer.toString(c10.o()));
        bundleC.putString("error_type", c10.w());
        bundleC.putString(DiagnosticsTracker.ERROR_MESSAGE_KEY, c10.v());
        this.f10232a.g("cloud_games_sending_error_response", bundleC);
    }

    public void g(String str) {
        this.f10232a.g("cloud_games_sending_success_response", c(str));
    }

    public void h(String str, String str2, JSONObject jSONObject) {
        Bundle bundleD = d(str2, str);
        this.f10236e.put(str2, str);
        bundleD.putString("payload", jSONObject.toString());
        this.f10232a.g("cloud_games_sent_request", bundleD);
    }
}
