package Y2;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.facebook.C1378a;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import com.facebook.Z;
import io.sentry.ProfileChunk;
import io.sentry.protocol.App;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.G;
import p286v4.J;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f9810e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static l f9812g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f9813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f9814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f9815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f9816d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(W it) {
            q.g(it, "it");
            J.f36463e.b(Z.APP_EVENTS, l.d(), "App index sent to FB!");
        }

        public final Q b(String str, C1378a c1378a, String str2, String requestType) {
            q.g(requestType, "requestType");
            if (str == null) {
                return null;
            }
            Q.c cVar = Q.f19280n;
            N n10 = N.f30998a;
            String str3 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            q.f(str3, "format(locale, format, *args)");
            Q qA = cVar.A(c1378a, str3, null, null);
            Bundle bundleU = qA.u();
            if (bundleU == null) {
                bundleU = new Bundle();
            }
            bundleU.putString("tree", str);
            bundleU.putString(App.JsonKeys.APP_VERSION, p102h3.h.c());
            bundleU.putString("platform", ProfileChunk.PLATFORM_ANDROID);
            bundleU.putString("request_type", requestType);
            if (q.b(requestType, "app_indexing")) {
                bundleU.putString("device_session_id", e.g());
            }
            qA.J(bundleU);
            qA.E(new Q.b() { // from class: Y2.k
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    l.a.c(w10);
                }
            });
            return qA;
        }

        private a() {
        }
    }

    private static final class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f9817a;

        public b(View rootView) {
            q.g(rootView, "rootView");
            this.f9817a = new WeakReference(rootView);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = (View) this.f9817a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            q.f(bitmapCreateBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            q.f(strEncodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    public static final class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) l.c(l.this).get();
                View viewD = p102h3.h.d(activity);
                if (activity != null && viewD != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (e.h()) {
                        if (G.b()) {
                            Z2.e.a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewD));
                        l.e(l.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception e10) {
                            Log.e(l.d(), "Failed to take screenshot.", e10);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(Z2.f.d(viewD));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused) {
                            Log.e(l.d(), "Failed to create JSONObject");
                        }
                        String string = jSONObject.toString();
                        q.f(string, "viewTree.toString()");
                        l.f(l.this, string);
                    }
                }
            } catch (Exception e11) {
                Log.e(l.d(), "UI Component tree indexing failure!", e11);
            }
        }
    }

    static {
        String canonicalName = l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f9811f = canonicalName;
    }

    public l(Activity activity) {
        q.g(activity, "activity");
        this.f9814b = new WeakReference(activity);
        this.f9816d = null;
        this.f9813a = new Handler(Looper.getMainLooper());
        f9812g = this;
    }

    public static final /* synthetic */ WeakReference c(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f9814b;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ String d() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f9811f;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Handler e(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f9813a;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ void f(l lVar, String str) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            lVar.j(str);
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(l this$0, TimerTask indexingTask) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            q.g(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.f9815c;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.f9816d = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.f9815c = timer2;
            } catch (Exception e10) {
                Log.e(f9811f, "Error scheduling indexing job", e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    private final void j(final String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            M.u().execute(new Runnable() { // from class: Y2.j
                @Override // java.lang.Runnable
                public final void run() {
                    l.k(str, this);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String tree, l this$0) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            q.g(tree, "$tree");
            q.g(this$0, "this$0");
            String strO0 = Y.o0(tree);
            C1378a c1378aE = C1378a.f19351l.e();
            if (strO0 == null || !q.b(strO0, this$0.f9816d)) {
                this$0.g(f9810e.b(tree, c1378aE, M.n(), "app_indexing"), strO0);
            }
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    public final void g(Q q10, String str) {
        if (A4.a.c(this) || q10 == null) {
            return;
        }
        try {
            W wK = q10.k();
            try {
                JSONObject jSONObjectC = wK.c();
                if (jSONObjectC == null) {
                    Log.e(f9811f, "Error sending UI component tree to Facebook: " + wK.b());
                    return;
                }
                if (q.b(com.amazon.a.a.o.b.af, jSONObjectC.optString(com.amazon.device.simplesignin.a.a.a.f18389s))) {
                    J.f36463e.b(Z.APP_EVENTS, f9811f, "Successfully send UI component tree to server");
                    this.f9816d = str;
                }
                if (jSONObjectC.has("is_app_indexing_enabled")) {
                    e.n(jSONObjectC.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException e10) {
                Log.e(f9811f, "Error decoding server response.", e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void h() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            final c cVar = new c();
            try {
                M.u().execute(new Runnable() { // from class: Y2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.i(this.f9806a, cVar);
                    }
                });
            } catch (RejectedExecutionException e10) {
                Log.e(f9811f, "Error scheduling indexing job", e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void l() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (((Activity) this.f9814b.get()) == null) {
                return;
            }
            try {
                Timer timer = this.f9815c;
                if (timer != null) {
                    timer.cancel();
                }
                this.f9815c = null;
            } catch (Exception e10) {
                Log.e(f9811f, "Error unscheduling indexing job", e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
