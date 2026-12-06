package p286v4;

import F4.H;
import Rb.m;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import app.notifee.core.event.LogEvent;
import com.facebook.A;
import com.facebook.B;
import com.facebook.C;
import com.facebook.C1378a;
import com.facebook.C1510x;
import com.facebook.C1512z;
import com.facebook.M;
import com.facebook.O;
import com.facebook.Q;
import com.facebook.U;
import com.facebook.W;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends Dialog {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f36552m = new b(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f36553n = p233r3.f.f35111a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile int f36554o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f36556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f36557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebView f36558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressDialog f36559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f36560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f36561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f36562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f36563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f36564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f36565k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WindowManager.LayoutParams f36566l;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            Z.o();
            return d0.f36554o;
        }

        protected final void b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && d0.f36554o == 0) {
                    e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        public final d0 c(Context context, String str, Bundle bundle, int i10, H targetApp, d dVar) {
            q.g(context, "context");
            q.g(targetApp, "targetApp");
            d0.s(context);
            return new d0(context, str, bundle, i10, targetApp, dVar, null);
        }

        public final d0 d(Context context, String str, Bundle bundle, int i10, d dVar) {
            q.g(context, "context");
            d0.s(context);
            return new d0(context, str, bundle, i10, H.FACEBOOK, dVar, null);
        }

        public final void e(int i10) {
            if (i10 == 0) {
                i10 = d0.f36553n;
            }
            d0.f36554o = i10;
        }

        private b() {
        }
    }

    private final class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            ProgressDialog progressDialog;
            q.g(view, "view");
            q.g(url, "url");
            super.onPageFinished(view, url);
            if (!d0.this.f36564j && (progressDialog = d0.this.f36559e) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = d0.this.f36561g;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webViewR = d0.this.r();
            if (webViewR != null) {
                webViewR.setVisibility(0);
            }
            ImageView imageView = d0.this.f36560f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            d0.this.f36565k = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bitmap) {
            ProgressDialog progressDialog;
            q.g(view, "view");
            q.g(url, "url");
            Y.l0("FacebookSDK.WebDialog", "Webview loading URL: " + url);
            super.onPageStarted(view, url, bitmap);
            if (d0.this.f36564j || (progressDialog = d0.this.f36559e) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            q.g(view, "view");
            q.g(description, "description");
            q.g(failingUrl, "failingUrl");
            super.onReceivedError(view, i10, description, failingUrl);
            d0.this.y(new C1510x(description, i10, failingUrl));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            q.g(view, "view");
            q.g(handler, "handler");
            q.g(error, "error");
            super.onReceivedSslError(view, handler, error);
            handler.cancel();
            d0.this.y(new C1510x(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            int i10;
            q.g(view, "view");
            q.g(url, "url");
            Y.l0("FacebookSDK.WebDialog", "Redirect URL: " + url);
            Uri uri = Uri.parse(url);
            boolean z10 = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            if (!m.I(url, d0.this.f36556b, false, 2, null)) {
                if (m.I(url, "fbconnect://cancel", false, 2, null)) {
                    d0.this.cancel();
                    return true;
                }
                if (!z10 && !m.N(url, PointerEventHelper.POINTER_TYPE_TOUCH, false, 2, null)) {
                    try {
                        d0.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                return false;
            }
            Bundle bundleW = d0.this.w(url);
            String string = bundleW.getString(LogEvent.LEVEL_ERROR);
            if (string == null) {
                string = bundleW.getString("error_type");
            }
            String string2 = bundleW.getString("error_msg");
            if (string2 == null) {
                string2 = bundleW.getString(DiagnosticsTracker.ERROR_MESSAGE_KEY);
            }
            if (string2 == null) {
                string2 = bundleW.getString("error_description");
            }
            String string3 = bundleW.getString(DiagnosticsTracker.ERROR_CODE_KEY);
            if (string3 == null || Y.e0(string3)) {
                i10 = -1;
            } else {
                try {
                    i10 = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i10 = -1;
                }
            }
            if (Y.e0(string) && Y.e0(string2) && i10 == -1) {
                d0.this.z(bundleW);
            } else if ((string == null || !(q.b(string, "access_denied") || q.b(string, "OAuthAccessDeniedException"))) && i10 != 4201) {
                d0.this.y(new O(new C(i10, string, string2), string2));
            } else {
                d0.this.cancel();
            }
            return true;
        }
    }

    public interface d {
        void a(Bundle bundle, C1512z c1512z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f36575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f36576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Exception[] f36577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0 f36578d;

        public e(d0 d0Var, String action, Bundle parameters) {
            q.g(action, "action");
            q.g(parameters, "parameters");
            this.f36578d = d0Var;
            this.f36575a = action;
            this.f36576b = parameters;
            this.f36577c = new Exception[0];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String[] results, int i10, e this$0, CountDownLatch latch, W response) {
            q.g(results, "$results");
            q.g(this$0, "this$0");
            q.g(latch, "$latch");
            q.g(response, "response");
            try {
                C cB = response.b();
                String str = "Error staging photo.";
                if (cB != null) {
                    String strV = cB.v();
                    if (strV != null) {
                        str = strV;
                    }
                    throw new A(response, str);
                }
                JSONObject jSONObjectC = response.c();
                if (jSONObjectC == null) {
                    throw new C1512z("Error staging photo.");
                }
                String strOptString = jSONObjectC.optString("uri");
                if (strOptString == null) {
                    throw new C1512z("Error staging photo.");
                }
                results[i10] = strOptString;
                latch.countDown();
            } catch (Exception e10) {
                this$0.f36577c[i10] = e10;
            }
        }

        protected String[] b(Void... p10) {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                if (A4.a.c(this)) {
                    return null;
                }
                try {
                    q.g(p10, "p0");
                    String[] stringArray = this.f36576b.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.f36577c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    C1378a c1378aE = C1378a.f19351l.e();
                    try {
                        int length = stringArray.length;
                        for (final int i10 = 0; i10 < length; i10++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((U) it.next()).cancel(true);
                                }
                                return null;
                            }
                            Uri uri = Uri.parse(stringArray[i10]);
                            if (Y.g0(uri)) {
                                strArr[i10] = uri.toString();
                                countDownLatch.countDown();
                            } else {
                                Q.b bVar = new Q.b() { // from class: v4.e0
                                    @Override // com.facebook.Q.b
                                    public final void a(W w10) {
                                        d0.e.c(strArr, i10, this, countDownLatch, w10);
                                    }
                                };
                                q.f(uri, "uri");
                                concurrentLinkedQueue.add(R4.m.u(c1378aE, uri, bVar).l());
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((U) it2.next()).cancel(true);
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    A4.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
                return null;
            }
        }

        protected void d(String[] strArr) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                if (A4.a.c(this)) {
                    return;
                }
                try {
                    ProgressDialog progressDialog = this.f36578d.f36559e;
                    if (progressDialog != null) {
                        progressDialog.dismiss();
                    }
                    for (Exception exc : this.f36577c) {
                        if (exc != null) {
                            this.f36578d.y(exc);
                            return;
                        }
                    }
                    if (strArr == null) {
                        this.f36578d.y(new C1512z("Failed to stage photos for web dialog"));
                        return;
                    }
                    List listD = AbstractC2392i.d(strArr);
                    if (listD.contains(null)) {
                        this.f36578d.y(new C1512z("Failed to stage photos for web dialog"));
                        return;
                    }
                    Y.s0(this.f36576b, "media", new JSONArray((Collection) listD));
                    this.f36578d.f36555a = Y.g(P.b(), M.x() + "/dialog/" + this.f36575a, this.f36576b).toString();
                    ImageView imageView = this.f36578d.f36560f;
                    if (imageView == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f36578d.C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                if (A4.a.c(this)) {
                    return null;
                }
                try {
                    return b((Void[]) objArr);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                if (A4.a.c(this)) {
                    return;
                }
                try {
                    d((String[]) obj);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }
    }

    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36579a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f36579a = iArr;
        }
    }

    public static final class g extends WebView {
        g(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            try {
                super.onWindowFocusChanged(z10);
            } catch (NullPointerException unused) {
            }
        }
    }

    public /* synthetic */ d0(Context context, String str, Bundle bundle, int i10, H h10, d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, bundle, i10, h10, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i10) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        g gVar = new g(getContext());
        this.f36558d = gVar;
        gVar.setVerticalScrollBarEnabled(false);
        WebView webView = this.f36558d;
        if (webView != null) {
            webView.setHorizontalScrollBarEnabled(false);
        }
        WebView webView2 = this.f36558d;
        if (webView2 != null) {
            webView2.setWebViewClient(new c());
        }
        WebView webView3 = this.f36558d;
        WebSettings settings = webView3 != null ? webView3.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView4 = this.f36558d;
        if (webView4 != null) {
            String str = this.f36555a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            webView4.loadUrl(str);
        }
        WebView webView5 = this.f36558d;
        if (webView5 != null) {
            webView5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView6 = this.f36558d;
        if (webView6 != null) {
            webView6.setVisibility(4);
        }
        WebView webView7 = this.f36558d;
        WebSettings settings2 = webView7 != null ? webView7.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView8 = this.f36558d;
        WebSettings settings3 = webView8 != null ? webView8.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView9 = this.f36558d;
        if (webView9 != null) {
            webView9.setFocusable(true);
        }
        WebView webView10 = this.f36558d;
        if (webView10 != null) {
            webView10.setFocusableInTouchMode(true);
        }
        WebView webView11 = this.f36558d;
        if (webView11 != null) {
            webView11.setOnTouchListener(new View.OnTouchListener() { // from class: v4.a0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return d0.D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(i10, i10, i10, i10);
        linearLayout.addView(this.f36558d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f36561g;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    private final void o() {
        ImageView imageView = new ImageView(getContext());
        this.f36560f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: v4.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d0.p(this.f36549a, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(p233r3.b.f35093b);
        ImageView imageView2 = this.f36560f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f36560f;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(d0 this$0, View view) {
        q.g(this$0, "this$0");
        this$0.cancel();
    }

    private final int q(int i10, float f10, int i11, int i12) {
        double d10;
        int i13 = (int) (i10 / f10);
        if (i13 <= i11) {
            d10 = 1.0d;
        } else {
            d10 = i13 >= i12 ? 0.5d : ((((double) (i12 - i13)) / ((double) (i12 - i11))) * 0.5d) + 0.5d;
        }
        return (int) (((double) i10) * d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final void s(Context context) {
        f36552m.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(d0 this$0, DialogInterface dialogInterface) {
        q.g(this$0, "this$0");
        this$0.cancel();
    }

    protected final void A(String expectedRedirectUrl) {
        q.g(expectedRedirectUrl, "expectedRedirectUrl");
        this.f36556b = expectedRedirectUrl;
    }

    public final void B(d dVar) {
        this.f36557c = dVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f36557c == null || this.f36563i) {
            return;
        }
        y(new B());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.f36558d;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.f36564j && (progressDialog = this.f36559e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f36564j = false;
        Context context = getContext();
        q.f(context, "context");
        if (Y.p0(context) && (layoutParams = this.f36566l) != null) {
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Set token on onAttachedToWindow(): ");
                WindowManager.LayoutParams layoutParams2 = this.f36566l;
                sb2.append(layoutParams2 != null ? layoutParams2.token : null);
                Y.l0("FacebookSDK.WebDialog", sb2.toString());
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f36559e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f36559e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(p233r3.e.f35107d));
        }
        ProgressDialog progressDialog3 = this.f36559e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f36559e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: v4.b0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    d0.v(this.f36544a, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.f36561g = new FrameLayout(getContext());
        x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        o();
        if (this.f36555a != null) {
            ImageView imageView = this.f36560f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f36561g;
        if (frameLayout != null) {
            frameLayout.addView(this.f36560f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f36561g;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f36564j = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent event) {
        q.g(event, "event");
        if (i10 == 4) {
            WebView webView = this.f36558d;
            if (webView != null && webView != null && webView.canGoBack()) {
                WebView webView2 = this.f36558d;
                if (webView2 != null) {
                    webView2.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i10, event);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        e eVar = this.f36562h;
        if (eVar != null) {
            if ((eVar != null ? eVar.getStatus() : null) == AsyncTask.Status.PENDING) {
                e eVar2 = this.f36562h;
                if (eVar2 != null) {
                    eVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f36559e;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        x();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        e eVar = this.f36562h;
        if (eVar != null) {
            eVar.cancel(true);
            ProgressDialog progressDialog = this.f36559e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        q.g(params, "params");
        if (params.token == null) {
            this.f36566l = params;
        }
        super.onWindowAttributesChanged(params);
    }

    protected final WebView r() {
        return this.f36558d;
    }

    protected final boolean t() {
        return this.f36563i;
    }

    protected final boolean u() {
        return this.f36565k;
    }

    public Bundle w(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleQ0 = Y.q0(uri.getQuery());
        bundleQ0.putAll(Y.q0(uri.getFragment()));
        return bundleQ0;
    }

    public final void x() {
        Object systemService = getContext().getSystemService("window");
        q.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int i12 = i10 < i11 ? i10 : i11;
        if (i10 < i11) {
            i10 = i11;
        }
        int iMin = Math.min(q(i12, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(q(i10, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(iMin, iMin2);
        }
    }

    protected final void y(Throwable th) {
        if (this.f36557c == null || this.f36563i) {
            return;
        }
        this.f36563i = true;
        C1512z c1512z = th instanceof C1512z ? (C1512z) th : new C1512z(th);
        d dVar = this.f36557c;
        if (dVar != null) {
            dVar.a(null, c1512z);
        }
        dismiss();
    }

    protected final void z(Bundle bundle) {
        d dVar = this.f36557c;
        if (dVar == null || this.f36563i) {
            return;
        }
        this.f36563i = true;
        if (dVar != null) {
            dVar.a(bundle, null);
        }
        dismiss();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    protected d0(Context context, String url) {
        this(context, url, f36552m.a());
        q.g(context, "context");
        q.g(url, "url");
    }

    private d0(Context context, String str, int i10) {
        super(context, i10 == 0 ? f36552m.a() : i10);
        this.f36556b = "fbconnect://success";
        this.f36555a = str;
    }

    private d0(Context context, String str, Bundle bundle, int i10, H h10, d dVar) {
        Uri uriG;
        super(context, i10 == 0 ? f36552m.a() : i10);
        this.f36556b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = Y.Y(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f36556b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", PointerEventHelper.POINTER_TYPE_TOUCH);
        bundle.putString("client_id", M.n());
        N n10 = N.f30998a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{M.E()}, 1));
        q.f(str3, "format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.f36557c = dVar;
        if (q.b(str, "share") && bundle.containsKey("media")) {
            this.f36562h = new e(this, str, bundle);
            return;
        }
        if (f.f36579a[h10.ordinal()] == 1) {
            uriG = Y.g(P.k(), "oauth/authorize", bundle);
        } else {
            uriG = Y.g(P.b(), M.x() + "/dialog/" + str, bundle);
        }
        this.f36555a = uriG.toString();
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f36567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f36568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f36569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f36570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f36571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bundle f36572f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C1378a f36573g;

        public a(Context context, String action, Bundle bundle) {
            q.g(context, "context");
            q.g(action, "action");
            C1378a.c cVar = C1378a.f19351l;
            this.f36573g = cVar.e();
            if (!cVar.g()) {
                String strK = Y.K(context);
                if (strK == null) {
                    throw new C1512z("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.f36568b = strK;
            }
            b(context, action, bundle);
        }

        private final void b(Context context, String str, Bundle bundle) {
            this.f36567a = context;
            this.f36569c = str;
            if (bundle != null) {
                this.f36572f = bundle;
            } else {
                this.f36572f = new Bundle();
            }
        }

        public d0 a() {
            C1378a c1378a = this.f36573g;
            if (c1378a != null) {
                Bundle bundle = this.f36572f;
                if (bundle != null) {
                    bundle.putString("app_id", c1378a != null ? c1378a.o() : null);
                }
                Bundle bundle2 = this.f36572f;
                if (bundle2 != null) {
                    C1378a c1378a2 = this.f36573g;
                    bundle2.putString("access_token", c1378a2 != null ? c1378a2.E() : null);
                }
            } else {
                Bundle bundle3 = this.f36572f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.f36568b);
                }
            }
            b bVar = d0.f36552m;
            Context context = this.f36567a;
            if (context != null) {
                return bVar.d(context, this.f36569c, this.f36572f, this.f36570d, this.f36571e);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String c() {
            return this.f36568b;
        }

        public final Context d() {
            return this.f36567a;
        }

        public final d e() {
            return this.f36571e;
        }

        public final Bundle f() {
            return this.f36572f;
        }

        public final int g() {
            return this.f36570d;
        }

        public final a h(d dVar) {
            this.f36571e = dVar;
            return this;
        }

        public a(Context context, String str, String action, Bundle bundle) {
            q.g(context, "context");
            q.g(action, "action");
            this.f36568b = Z.n(str == null ? Y.K(context) : str, "applicationId");
            b(context, action, bundle);
        }
    }
}
