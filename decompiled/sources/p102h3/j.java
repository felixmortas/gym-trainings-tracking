package p102h3;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.M;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
import p293vb.k;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f29337b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile j f29338c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f29339a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            j jVarA = j.a();
            if (jVarA != null) {
                return jVarA;
            }
            synchronized (this) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (!M.J()) {
                    return null;
                }
                j jVarA2 = j.a();
                if (jVarA2 == null) {
                    jVarA2 = new j(defaultConstructorMarker);
                    j.b(jVarA2);
                }
                return jVarA2;
            }
        }

        private a() {
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29340a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return M.m().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
        }
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {
        c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            q.g(activity, "activity");
            j jVarA = j.f29337b.a();
            if (jVarA != null) {
                jVarA.g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            q.g(activity, "activity");
            q.g(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            q.g(activity, "activity");
            j jVarA = j.f29337b.a();
            if (jVarA != null) {
                jVarA.g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
        }
    }

    public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ j a() {
        if (A4.a.c(j.class)) {
            return null;
        }
        try {
            return f29338c;
        } catch (Throwable th) {
            A4.a.b(th, j.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(j jVar) {
        if (A4.a.c(j.class)) {
            return;
        }
        try {
            f29338c = jVar;
        } catch (Throwable th) {
            A4.a.b(th, j.class);
        }
    }

    private final SharedPreferences f() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Object value = this.f29339a.getValue();
            q.f(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String c(Intent intent) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(intent, "intent");
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString("campaign_ids");
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String d(Uri uri) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(uri, "uri");
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter).getString("campaign_ids");
            } catch (Exception unused) {
                Log.d("AppLinkManager", "Fail to parse Applink data from Uri");
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String e(String key) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(key, "key");
            return f().getString(key, null);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final void g(Activity activity) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(activity, "activity");
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            q.f(intent, "activity.intent");
            h(data, intent);
            i(data);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void h(Uri uri, Intent intent) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(uri, "uri");
            q.g(intent, "intent");
            String strD = d(uri);
            if (strD == null) {
                strD = c(intent);
            }
            if (strD != null) {
                f().edit().putString("campaign_ids", strD).apply();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void i(Uri uri) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(uri, "uri");
            String queryParameter = uri.getQueryParameter("fbclid");
            if (queryParameter != null && queryParameter.length() != 0) {
                f().edit().putString("click_id", queryParameter).apply();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void j(Application application) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(application, "application");
            application.registerActivityLifecycleCallbacks(new c());
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private j() {
        this.f29339a = k.a(b.f29340a);
    }
}
