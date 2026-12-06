package p018b3;

import Mb.c;
import Rb.m;
import V2.P;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0298a f16827b = new C0298a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f16828c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P f16829a;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    public static final class C0298a {
        public /* synthetic */ C0298a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0298a() {
        }
    }

    static {
        f16828c = c.f4941a.c() <= 1.0E-4d;
    }

    public a(Context context) {
        q.g(context, "context");
        this.f16829a = new P(context);
    }

    private final boolean a(String str) {
        if (str != null) {
            return m.N(str, "gps", false, 2, null);
        }
        return false;
    }

    public final void b(String str, Bundle bundle) {
        if (f16828c && a(str)) {
            this.f16829a.g(str, bundle);
        }
    }
}
