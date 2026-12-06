package p286v4;

import Rb.j;
import V2.P;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: v4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2300c extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2300c f36546c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36545b = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f36547d = "com.parse.bolts.measurement_event";

    /* JADX INFO: renamed from: v4.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2300c a(Context context) {
            q.g(context, "context");
            if (C2300c.a() != null) {
                return C2300c.a();
            }
            C2300c c2300c = new C2300c(context, null);
            C2300c.b(c2300c);
            C2300c.c(c2300c);
            return C2300c.a();
        }

        private a() {
        }
    }

    public /* synthetic */ C2300c(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final /* synthetic */ C2300c a() {
        if (A4.a.c(C2300c.class)) {
            return null;
        }
        try {
            return f36546c;
        } catch (Throwable th) {
            A4.a.b(th, C2300c.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(C2300c c2300c) {
        if (A4.a.c(C2300c.class)) {
            return;
        }
        try {
            c2300c.e();
        } catch (Throwable th) {
            A4.a.b(th, C2300c.class);
        }
    }

    public static final /* synthetic */ void c(C2300c c2300c) {
        if (A4.a.c(C2300c.class)) {
            return;
        }
        try {
            f36546c = c2300c;
        } catch (Throwable th) {
            A4.a.b(th, C2300c.class);
        }
    }

    private final void d() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            p139k0.a aVarB = p139k0.a.b(this.f36548a);
            q.f(aVarB, "getInstance(applicationContext)");
            aVarB.e(this);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void e() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            p139k0.a aVarB = p139k0.a.b(this.f36548a);
            q.f(aVarB, "getInstance(applicationContext)");
            aVarB.c(this, new IntentFilter(f36547d));
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void finalize() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            d();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            P p10 = new P(context);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("bf_");
            sb2.append(intent != null ? intent.getStringExtra("event_name") : null);
            String string = sb2.toString();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
            Bundle bundle = new Bundle();
            Set<String> setKeySet = bundleExtra != null ? bundleExtra.keySet() : null;
            if (setKeySet != null) {
                for (String key : setKeySet) {
                    q.f(key, "key");
                    bundle.putString(new j("[ -]*$").e(new j("^[ -]*").e(new j("[^0-9a-zA-Z _-]").e(key, "-"), ""), ""), (String) bundleExtra.get(key));
                }
            }
            p10.d(string, bundle);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private C2300c(Context context) {
        Context applicationContext = context.getApplicationContext();
        q.f(applicationContext, "context.applicationContext");
        this.f36548a = applicationContext;
    }
}
