package p102h3;

import A4.a;
import V2.C1012p;
import V2.P;
import android.content.Context;
import android.os.Bundle;
import com.facebook.Z;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p286v4.J;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f29359a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f29360b = o.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long[] f29361c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private o() {
    }

    public static final int a(long j10) {
        if (a.c(o.class)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            try {
                long[] jArr = f29361c;
                if (i10 >= jArr.length || jArr[i10] >= j10) {
                    break;
                }
                i10++;
            } catch (Throwable th) {
                a.b(th, o.class);
                return 0;
            }
        }
        return i10;
    }

    public static final void b(String activityName, p pVar, String str, Context context) {
        String string;
        if (a.c(o.class)) {
            return;
        }
        try {
            q.g(activityName, "activityName");
            q.g(context, "context");
            if (pVar == null || (string = pVar.toString()) == null) {
                string = "Unclassified";
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", string);
            P.a aVar = P.f8611b;
            P pB = aVar.b(activityName, str, null);
            pB.d("fb_mobile_activate_app", bundle);
            if (aVar.d() != C1012p.b.EXPLICIT_ONLY) {
                pB.a();
            }
        } catch (Throwable th) {
            a.b(th, o.class);
        }
    }

    private final void c() {
        if (a.c(this)) {
            return;
        }
        try {
            J.a aVar = J.f36463e;
            Z z10 = Z.APP_EVENTS;
            String str = f29360b;
            q.d(str);
            aVar.b(z10, str, "Clock skew detected");
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final void d(String activityName, n nVar, String str) {
        long jLongValue;
        String string;
        if (a.c(o.class)) {
            return;
        }
        try {
            q.g(activityName, "activityName");
            if (nVar == null) {
                return;
            }
            Long lB = nVar.b();
            if (lB != null) {
                jLongValue = lB.longValue();
            } else {
                Long lE = nVar.e();
                jLongValue = 0 - (lE != null ? lE.longValue() : 0L);
            }
            if (jLongValue < 0) {
                f29359a.c();
                jLongValue = 0;
            }
            long jF = nVar.f();
            if (jF < 0) {
                f29359a.c();
                jF = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", nVar.c());
            N n10 = N.f30998a;
            String str2 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(a(jLongValue))}, 1));
            q.f(str2, "format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            p pVarG = nVar.g();
            if (pVarG == null || (string = pVarG.toString()) == null) {
                string = "Unclassified";
            }
            bundle.putString("fb_mobile_launch_source", string);
            Long lE2 = nVar.e();
            bundle.putLong("_logTime", (lE2 != null ? lE2.longValue() : 0L) / ((long) 1000));
            P.f8611b.b(activityName, str, null).c("fb_mobile_deactivate_app", jF / 1000, bundle);
        } catch (Throwable th) {
            a.b(th, o.class);
        }
    }
}
