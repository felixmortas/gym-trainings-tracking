package p129j3;

import A4.a;
import V2.C1001e;
import android.os.Bundle;
import java.util.List;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import p286v4.A;
import p286v4.C2319w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30497a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f30498b = e.class.getSimpleName();

    private d() {
    }

    public static final Bundle a(e.a eventType, String applicationId, List appEvents) {
        if (a.c(d.class)) {
            return null;
        }
        try {
            q.g(eventType, "eventType");
            q.g(applicationId, "applicationId");
            q.g(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.toString());
            bundle.putString("app_id", applicationId);
            if (e.a.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray jSONArrayB = f30497a.b(appEvents, applicationId);
            if (jSONArrayB.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArrayB.toString());
            return bundle;
        } catch (Throwable th) {
            a.b(th, d.class);
            return null;
        }
    }

    private final JSONArray b(List list, String str) {
        if (a.c(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<C1001e> listH0 = AbstractC2399p.H0(list);
            p004a3.a.d(listH0);
            boolean zC = c(str);
            for (C1001e c1001e : listH0) {
                if (!c1001e.h() || (c1001e.h() && zC)) {
                    jSONArray.put(c1001e.e());
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    private final boolean c(String str) {
        if (a.c(this)) {
            return false;
        }
        try {
            C2319w c2319wV = A.v(str, false);
            if (c2319wV != null) {
                return c2319wV.B();
            }
            return false;
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }
}
