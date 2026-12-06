package p032c3;

import Qb.j;
import Rb.m;
import V2.C1001e;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.M;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f17169a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f17171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static p018b3.a f17172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f17173e;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f17174a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.f17174a = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            Object objOpt = this.f17174a.opt(str);
            if (objOpt == null) {
                return null;
            }
            try {
                return URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(objOpt.toString(), "UTF-8");
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static final class b implements OutcomeReceiver {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            q.g(error, "error");
            Log.d(g.c(), "OUTCOME_RECEIVER_TRIGGER_FAILURE");
            p018b3.a aVarB = g.b();
            if (aVarB == null) {
                q.v("gpsDebugLogger");
                aVarB = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_ara_failed_reason", error.toString());
            H h10 = H.f36859a;
            aVarB.b("gps_ara_failed", bundle);
        }

        public void onResult(Object result) {
            q.g(result, "result");
            Log.d(g.c(), "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
            p018b3.a aVarB = g.b();
            if (aVarB == null) {
                q.v("gpsDebugLogger");
                aVarB = null;
            }
            aVarB.b("gps_ara_succeed", null);
        }
    }

    static {
        String string = g.class.toString();
        q.f(string, "GpsAraTriggersManager::class.java.toString()");
        f17170b = string;
    }

    private g() {
    }

    public static final /* synthetic */ p018b3.a b() {
        if (A4.a.c(g.class)) {
            return null;
        }
        try {
            return f17172d;
        } catch (Throwable th) {
            A4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (A4.a.c(g.class)) {
            return null;
        }
        try {
            return f17170b;
        } catch (Throwable th) {
            A4.a.b(th, g.class);
            return null;
        }
    }

    private final boolean d() {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            if (!f17171c || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            p018b3.a aVar = null;
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                Class.forName("android.os.OutcomeReceiver");
                return true;
            } catch (Error e10) {
                Log.i(f17170b, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                p018b3.a aVar2 = f17172d;
                if (aVar2 == null) {
                    q.v("gpsDebugLogger");
                } else {
                    aVar = aVar2;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", e10.toString());
                H h10 = H.f36859a;
                aVar.b("gps_ara_failed", bundle);
                return false;
            } catch (Exception e11) {
                Log.i(f17170b, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                p018b3.a aVar3 = f17172d;
                if (aVar3 == null) {
                    q.v("gpsDebugLogger");
                } else {
                    aVar = aVar3;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_ara_failed_reason", e11.toString());
                H h11 = H.f36859a;
                aVar.b("gps_ara_failed", bundle2);
                return false;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    public static final void e() {
        if (A4.a.c(g.class)) {
            return;
        }
        try {
            f17171c = true;
            f17172d = new p018b3.a(M.m());
            f17173e = "https://www." + M.v() + "/privacy_sandbox/mobile/register/trigger";
        } catch (Throwable th) {
            A4.a.b(th, g.class);
        }
    }

    private final String f(C1001e c1001e) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObjectC = c1001e.c();
            if (jSONObjectC != null && jSONObjectC.length() != 0) {
                Iterator<String> itKeys = jSONObjectC.keys();
                q.f(itKeys, "params.keys()");
                return j.q(j.s(j.c(itKeys), new a(jSONObjectC)), "&", null, null, 0, null, null, 62, null);
            }
            return "";
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final boolean g(C1001e c1001e) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            String eventName = c1001e.c().getString("_eventName");
            if (!q.b(eventName, "_removed_")) {
                q.f(eventName, "eventName");
                if (!m.N(eventName, "gps", false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String applicationId, C1001e event) {
        if (A4.a.c(g.class)) {
            return;
        }
        try {
            q.g(applicationId, "$applicationId");
            q.g(event, "$event");
            f17169a.h(applicationId, event);
        } catch (Throwable th) {
            A4.a.b(th, g.class);
        }
    }

    public final void h(String applicationId, C1001e event) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(applicationId, "applicationId");
            q.g(event, "event");
            if (g(event) && d()) {
                Context contextM = M.m();
                p018b3.a aVar = null;
                try {
                    MeasurementManager measurementManagerA = p032c3.b.a(contextM.getSystemService(p032c3.a.a()));
                    if (measurementManagerA == null) {
                        measurementManagerA = MeasurementManager.get(contextM.getApplicationContext());
                    }
                    if (measurementManagerA == null) {
                        Log.w(f17170b, "FAILURE_GET_MEASUREMENT_MANAGER");
                        p018b3.a aVar2 = f17172d;
                        if (aVar2 == null) {
                            q.v("gpsDebugLogger");
                            aVar2 = null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                        H h10 = H.f36859a;
                        aVar2.b("gps_ara_failed", bundle);
                        return;
                    }
                    String strF = f(event);
                    StringBuilder sb2 = new StringBuilder();
                    String str = f17173e;
                    if (str == null) {
                        q.v("serverUri");
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append('?');
                    sb2.append("app_id");
                    sb2.append('=');
                    sb2.append(applicationId);
                    sb2.append('&');
                    sb2.append(strF);
                    Uri uri = Uri.parse(sb2.toString());
                    q.f(uri, "parse(\"$serverUri?$appId…=$applicationId&$params\")");
                    measurementManagerA.registerTrigger(uri, M.u(), d.a(new b()));
                } catch (Error e10) {
                    Log.w(f17170b, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    p018b3.a aVar3 = f17172d;
                    if (aVar3 == null) {
                        q.v("gpsDebugLogger");
                    } else {
                        aVar = aVar3;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("gps_ara_failed_reason", e10.toString());
                    H h11 = H.f36859a;
                    aVar.b("gps_ara_failed", bundle2);
                } catch (Exception e11) {
                    Log.w(f17170b, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    p018b3.a aVar4 = f17172d;
                    if (aVar4 == null) {
                        q.v("gpsDebugLogger");
                    } else {
                        aVar = aVar4;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("gps_ara_failed_reason", e11.toString());
                    H h12 = H.f36859a;
                    aVar.b("gps_ara_failed", bundle3);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void i(final String applicationId, final C1001e event) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(applicationId, "applicationId");
            q.g(event, "event");
            M.u().execute(new Runnable() { // from class: c3.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.j(applicationId, event);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
