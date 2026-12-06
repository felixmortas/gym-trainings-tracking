package p286v4;

import A4.a;
import android.content.Intent;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: v4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2298a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0640a f36527d = new C0640a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static C2298a f36528e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f36530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f36531c;

    /* JADX INFO: renamed from: v4.a$a, reason: collision with other inner class name */
    public static final class C0640a {
        public /* synthetic */ C0640a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized boolean d(C2298a c2298a) {
            C2298a c2298aC;
            c2298aC = c();
            C2298a.b(c2298a);
            return c2298aC != null;
        }

        public final synchronized C2298a b(UUID callId, int i10) {
            q.g(callId, "callId");
            C2298a c2298aC = c();
            if (c2298aC != null && q.b(c2298aC.c(), callId) && c2298aC.d() == i10) {
                d(null);
                return c2298aC;
            }
            return null;
        }

        public final C2298a c() {
            return C2298a.a();
        }

        private C0640a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2298a(int i10) {
        this(i10, null, 2, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ C2298a a() {
        if (a.c(C2298a.class)) {
            return null;
        }
        try {
            return f36528e;
        } catch (Throwable th) {
            a.b(th, C2298a.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(C2298a c2298a) {
        if (a.c(C2298a.class)) {
            return;
        }
        try {
            f36528e = c2298a;
        } catch (Throwable th) {
            a.b(th, C2298a.class);
        }
    }

    public final UUID c() {
        if (a.c(this)) {
            return null;
        }
        try {
            return this.f36530b;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public final int d() {
        if (a.c(this)) {
            return 0;
        }
        try {
            return this.f36529a;
        } catch (Throwable th) {
            a.b(th, this);
            return 0;
        }
    }

    public final Intent e() {
        if (a.c(this)) {
            return null;
        }
        try {
            return this.f36531c;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public final boolean f() {
        if (a.c(this)) {
            return false;
        }
        try {
            return f36527d.d(this);
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }

    public final void g(Intent intent) {
        if (a.c(this)) {
            return;
        }
        try {
            this.f36531c = intent;
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public C2298a(int i10, UUID callId) {
        q.g(callId, "callId");
        this.f36529a = i10;
        this.f36530b = callId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2298a(int i10, UUID uuid, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            uuid = UUID.randomUUID();
            q.f(uuid, "randomUUID()");
        }
        this(i10, uuid);
    }
}
