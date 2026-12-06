package p155l3;

import A4.a;
import android.app.Activity;
import com.facebook.M;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p102h3.g;
import p116i3.f;
import p286v4.A;
import p286v4.C2319w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f31792a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f31793b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f31794c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f31795d = new LinkedHashSet();

    private e() {
    }

    public static final synchronized void b() {
        if (a.c(e.class)) {
            return;
        }
        try {
            M.u().execute(new Runnable() { // from class: l3.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.c();
                }
            });
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        if (a.c(e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f31793b;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            f31792a.d();
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }

    private final void d() {
        String strY;
        if (a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV != null && (strY = c2319wV.y()) != null) {
                g(strY);
                if (f31794c.isEmpty() && f31795d.isEmpty()) {
                    return;
                }
                File fileL = f.l(f.a.MTML_APP_EVENT_PREDICTION);
                if (fileL == null) {
                    return;
                }
                a.d(fileL);
                Activity activityM = g.m();
                if (activityM != null) {
                    h(activityM);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final boolean e(String event) {
        if (a.c(e.class)) {
            return false;
        }
        try {
            q.g(event, "event");
            return f31795d.contains(event);
        } catch (Throwable th) {
            a.b(th, e.class);
            return false;
        }
    }

    public static final boolean f(String event) {
        if (a.c(e.class)) {
            return false;
        }
        try {
            q.g(event, "event");
            return f31794c.contains(event);
        } catch (Throwable th) {
            a.b(th, e.class);
            return false;
        }
    }

    public static final void h(Activity activity) {
        if (a.c(e.class)) {
            return;
        }
        try {
            q.g(activity, "activity");
            try {
                if (!f31793b.get() || !a.f() || (f31794c.isEmpty() && f31795d.isEmpty())) {
                    g.f31797d.b(activity);
                    return;
                }
                g.f31797d.a(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, e.class);
        }
    }

    public final void g(String str) {
        if (a.c(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    Set set = f31794c;
                    String string = jSONArray.getString(i10);
                    q.f(string, "jsonArray.getString(i)");
                    set.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    Set set2 = f31795d;
                    String string2 = jSONArray2.getString(i11);
                    q.f(string2, "jsonArray.getString(i)");
                    set2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a.b(th, this);
        }
    }
}
