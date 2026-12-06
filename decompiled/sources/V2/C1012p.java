package V2;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.C1378a;
import java.math.BigDecimal;
import java.util.Currency;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: V2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1012p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8694b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f8695c = C1012p.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1015t f8696a;

    /* JADX INFO: renamed from: V2.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Application application) {
            kotlin.jvm.internal.q.g(application, "application");
            C1015t.f8712c.f(application, null);
        }

        public final void b(Application application, String str) {
            kotlin.jvm.internal.q.g(application, "application");
            C1015t.f8712c.f(application, str);
        }

        public final void c() {
            C1000d.g(null);
        }

        public final String d(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            return C1015t.f8712c.j(context);
        }

        public final b e() {
            return C1015t.f8712c.k();
        }

        public final String f() {
            return C1000d.c();
        }

        public final void g(Context context, String str) {
            kotlin.jvm.internal.q.g(context, "context");
            C1015t.f8712c.o(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final C1012p h(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            return new C1012p(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        public final void i() {
            C1015t.f8712c.u();
        }

        public final void j(b flushBehavior) {
            kotlin.jvm.internal.q.g(flushBehavior, "flushBehavior");
            C1015t.f8712c.w(flushBehavior);
        }

        public final void k(String str) {
            C1015t.f8712c.y(str);
        }

        public final void l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            Y.l(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, null, 1024, null);
        }

        public final void m(String str) {
            C1000d.g(str);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V2.p$b */
    public enum b {
        AUTO,
        EXPLICIT_ONLY
    }

    /* JADX INFO: renamed from: V2.p$c */
    public enum c {
        IN_STOCK,
        OUT_OF_STOCK,
        PREORDER,
        AVALIABLE_FOR_ORDER,
        DISCONTINUED
    }

    /* JADX INFO: renamed from: V2.p$d */
    public enum d {
        NEW,
        REFURBISHED,
        USED
    }

    public /* synthetic */ C1012p(Context context, String str, C1378a c1378a, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, c1378a);
    }

    public static final void a() {
        f8694b.c();
    }

    public static final String c(Context context) {
        return f8694b.d(context);
    }

    public static final String d() {
        return f8694b.f();
    }

    public static final C1012p j(Context context) {
        return f8694b.h(context);
    }

    public static final void k(b bVar) {
        f8694b.j(bVar);
    }

    public static final void l(String str) {
        f8694b.k(str);
    }

    public static final void m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        f8694b.l(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public static final void n(String str) {
        f8694b.m(str);
    }

    public final void b() {
        this.f8696a.n();
    }

    public final void e(String str, double d10, Bundle bundle) {
        this.f8696a.r(str, d10, bundle);
    }

    public final void f(String str, Bundle bundle) {
        this.f8696a.s(str, bundle);
    }

    public final void g(String str, c cVar, d dVar, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Currency currency, String str6, String str7, String str8, Bundle bundle) {
        this.f8696a.y(str, cVar, dVar, str2, str3, str4, str5, bigDecimal, currency, str6, str7, str8, bundle);
    }

    public final void h(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        this.f8696a.z(bigDecimal, currency, bundle);
    }

    public final void i(Bundle payload) {
        kotlin.jvm.internal.q.g(payload, "payload");
        this.f8696a.D(payload, null);
    }

    private C1012p(Context context, String str, C1378a c1378a) {
        this.f8696a = new C1015t(context, str, c1378a);
    }
}
