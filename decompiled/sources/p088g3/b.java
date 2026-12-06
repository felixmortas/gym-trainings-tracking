package p088g3;

import A4.a;
import com.facebook.M;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.q;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28312b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f28311a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set f28313c = new HashSet();

    private b() {
    }

    public static final void a() {
        if (a.c(b.class)) {
            return;
        }
        try {
            f28311a.c();
            Set set = f28313c;
            if (set != null && !set.isEmpty()) {
                f28312b = true;
            }
        } catch (Throwable th) {
            a.b(th, b.class);
        }
    }

    public static final boolean b(String eventName) {
        if (a.c(b.class)) {
            return false;
        }
        try {
            q.g(eventName, "eventName");
            if (f28312b) {
                return f28313c.contains(eventName);
            }
            return false;
        } catch (Throwable th) {
            a.b(th, b.class);
            return false;
        }
    }

    private final void c() {
        HashSet hashSetM;
        if (a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null || (hashSetM = Y.m(c2319wV.c())) == null) {
                return;
            }
            f28313c = hashSetM;
        } catch (Throwable th) {
            a.b(th, this);
        }
    }
}
