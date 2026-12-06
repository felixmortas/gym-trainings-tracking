package p286v4;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f36639q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f36640r = r.class.getName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f36641p;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a(Context context, String url, String expectedRedirectUrl) {
            q.g(context, "context");
            q.g(url, "url");
            q.g(expectedRedirectUrl, "expectedRedirectUrl");
            d0.s(context);
            return new r(context, url, expectedRedirectUrl, null);
        }

        private a() {
        }
    }

    public /* synthetic */ r(Context context, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(r this$0) {
        q.g(this$0, "this$0");
        super.cancel();
    }

    @Override // p286v4.d0, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webViewR = r();
        if (!u() || t() || webViewR == null || !webViewR.isShown()) {
            super.cancel();
            return;
        }
        if (this.f36641p) {
            return;
        }
        this.f36641p = true;
        webViewR.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: v4.q
            @Override // java.lang.Runnable
            public final void run() {
                r.F(this.f36638a);
            }
        }, 1500L);
    }

    @Override // p286v4.d0
    public Bundle w(String str) {
        Bundle bundleQ0 = Y.q0(Uri.parse(str).getQuery());
        String string = bundleQ0.getString("bridge_args");
        bundleQ0.remove("bridge_args");
        if (!Y.e0(string)) {
            try {
                bundleQ0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", C2301d.a(new JSONObject(string)));
            } catch (JSONException e10) {
                Y.m0(f36640r, "Unable to parse bridge_args JSON", e10);
            }
        }
        String string2 = bundleQ0.getString("method_results");
        bundleQ0.remove("method_results");
        if (!Y.e0(string2)) {
            try {
                bundleQ0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", C2301d.a(new JSONObject(string2)));
            } catch (JSONException e11) {
                Y.m0(f36640r, "Unable to parse bridge_args JSON", e11);
            }
        }
        bundleQ0.remove("version");
        bundleQ0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", M.z());
        return bundleQ0;
    }

    private r(Context context, String str, String str2) {
        super(context, str);
        A(str2);
    }
}
