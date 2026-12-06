package p286v4;

import Rb.m;
import android.util.Log;
import com.facebook.M;
import com.facebook.Z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f36463e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f36464f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z f36465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f36466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f36467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36468d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final synchronized String f(String str) {
            String strE;
            strE = str;
            for (Map.Entry entry : J.f36464f.entrySet()) {
                strE = m.E(strE, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strE;
        }

        public final void a(Z behavior, int i10, String tag, String string) {
            q.g(behavior, "behavior");
            q.g(tag, "tag");
            q.g(string, "string");
            if (M.L(behavior)) {
                String strF = f(string);
                if (!m.I(tag, "FacebookSDK.", false, 2, null)) {
                    tag = "FacebookSDK." + tag;
                }
                Log.println(i10, tag, strF);
                if (behavior == Z.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        public final void b(Z behavior, String tag, String string) {
            q.g(behavior, "behavior");
            q.g(tag, "tag");
            q.g(string, "string");
            a(behavior, 3, tag, string);
        }

        public final void c(Z behavior, String tag, String format, Object... args) {
            q.g(behavior, "behavior");
            q.g(tag, "tag");
            q.g(format, "format");
            q.g(args, "args");
            if (M.L(behavior)) {
                N n10 = N.f30998a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                q.f(str, "format(format, *args)");
                a(behavior, 3, tag, str);
            }
        }

        public final synchronized void d(String accessToken) {
            q.g(accessToken, "accessToken");
            if (!M.L(Z.INCLUDE_ACCESS_TOKENS)) {
                e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(String original, String replace) {
            q.g(original, "original");
            q.g(replace, "replace");
            J.f36464f.put(original, replace);
        }

        private a() {
        }
    }

    public J(Z behavior, String tag) {
        q.g(behavior, "behavior");
        q.g(tag, "tag");
        this.f36468d = 3;
        this.f36465a = behavior;
        this.f36466b = "FacebookSDK." + Z.n(tag, "tag");
        this.f36467c = new StringBuilder();
    }

    private final boolean g() {
        return M.L(this.f36465a);
    }

    public final void b(String string) {
        q.g(string, "string");
        if (g()) {
            this.f36467c.append(string);
        }
    }

    public final void c(String format, Object... args) {
        q.g(format, "format");
        q.g(args, "args");
        if (g()) {
            StringBuilder sb2 = this.f36467c;
            N n10 = N.f30998a;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            q.f(str, "format(format, *args)");
            sb2.append(str);
        }
    }

    public final void d(String key, Object value) {
        q.g(key, "key");
        q.g(value, "value");
        c("  %s:\t%s\n", key, value);
    }

    public final void e() {
        String string = this.f36467c.toString();
        q.f(string, "contents.toString()");
        f(string);
        this.f36467c = new StringBuilder();
    }

    public final void f(String string) {
        q.g(string, "string");
        f36463e.a(this.f36465a, this.f36468d, this.f36466b, string);
    }
}
