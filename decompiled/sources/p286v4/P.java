package p286v4;

import com.facebook.M;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f36504a = new P();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36505b = P.class.getName();

    private P() {
    }

    public static final String a() {
        return "v16.0";
    }

    public static final String b() {
        N n10 = N.f30998a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{M.v()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String c() {
        return "CONNECTION_FAILURE";
    }

    public static final Collection d() {
        return AbstractC2399p.n("service_disabled", "AndroidAuthKillSwitchException");
    }

    public static final Collection e() {
        return AbstractC2399p.n("access_denied", "OAuthAccessDeniedException");
    }

    public static final String f() {
        N n10 = N.f30998a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{M.v()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String g() {
        N n10 = N.f30998a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{M.w()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String h() {
        N n10 = N.f30998a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{M.y()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String i(String subdomain) {
        q.g(subdomain, "subdomain");
        N n10 = N.f30998a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String j() {
        N n10 = N.f30998a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{M.y()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }

    public static final String k() {
        N n10 = N.f30998a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{M.z()}, 1));
        q.f(str, "format(format, *args)");
        return str;
    }
}
