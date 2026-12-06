package V2;

import android.content.Context;
import android.os.Bundle;
import com.facebook.C1378a;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8611b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1015t f8612a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final P a(Context context, String str) {
            return new P(context, str);
        }

        public final P b(String activityName, String str, C1378a c1378a) {
            kotlin.jvm.internal.q.g(activityName, "activityName");
            return new P(activityName, str, c1378a);
        }

        public final Executor c() {
            return C1015t.f8712c.i();
        }

        public final C1012p.b d() {
            return C1015t.f8712c.k();
        }

        public final String e() {
            return C1015t.f8712c.n();
        }

        public final void f(Map ud) {
            kotlin.jvm.internal.q.g(ud, "ud");
            Y.i(ud);
        }

        private a() {
        }
    }

    public P(C1015t loggerImpl) {
        kotlin.jvm.internal.q.g(loggerImpl, "loggerImpl");
        this.f8612a = loggerImpl;
    }

    public final void a() {
        this.f8612a.n();
    }

    public final void b(Bundle parameters) {
        kotlin.jvm.internal.q.g(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || com.facebook.M.q()) {
            this.f8612a.w("fb_sdk_settings_changed", null, parameters);
        }
    }

    public final void c(String str, double d10, Bundle bundle) {
        if (com.facebook.M.q()) {
            this.f8612a.r(str, d10, bundle);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (com.facebook.M.q()) {
            this.f8612a.s(str, bundle);
        }
    }

    public final void e(String str, String str2) {
        this.f8612a.v(str, str2);
    }

    public final void f(String str) {
        if (com.facebook.M.q()) {
            this.f8612a.w(str, null, null);
        }
    }

    public final void g(String str, Bundle bundle) {
        if (com.facebook.M.q()) {
            this.f8612a.w(str, null, bundle);
        }
    }

    public final void h(String str, Double d10, Bundle bundle) {
        if (com.facebook.M.q()) {
            this.f8612a.w(str, d10, bundle);
        }
    }

    public final void i(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, Q q10) {
        if (com.facebook.M.q()) {
            this.f8612a.x(str, bigDecimal, currency, bundle, q10);
        }
    }

    public final void j(BigDecimal bigDecimal, Currency currency, Bundle bundle, Q q10) {
        if (com.facebook.M.q()) {
            this.f8612a.C(bigDecimal, currency, bundle, q10);
        }
    }

    public P(Context context) {
        this(new C1015t(context, (String) null, (C1378a) null));
    }

    public P(Context context, String str) {
        this(new C1015t(context, str, (C1378a) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P(String activityName, String str, C1378a c1378a) {
        this(new C1015t(activityName, str, c1378a));
        kotlin.jvm.internal.q.g(activityName, "activityName");
    }
}
