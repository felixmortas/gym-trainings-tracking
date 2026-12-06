package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1421m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f20126d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f20127e = AbstractC1421m.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f20128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k0.a f20129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20130c;

    /* JADX INFO: renamed from: com.facebook.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.m$b */
    private final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(intent, "intent");
            if (kotlin.jvm.internal.q.b("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", intent.getAction())) {
                p286v4.Y.l0(AbstractC1421m.f20127e, "AccessTokenChanged");
                AbstractC1421m.this.d((C1378a) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (C1378a) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public AbstractC1421m() {
        p286v4.Z.o();
        this.f20128a = new b();
        p139k0.a aVarB = p139k0.a.b(M.m());
        kotlin.jvm.internal.q.f(aVarB, "getInstance(FacebookSdk.getApplicationContext())");
        this.f20129b = aVarB;
        e();
    }

    private final void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.f20129b.c(this.f20128a, intentFilter);
    }

    public final boolean c() {
        return this.f20130c;
    }

    protected abstract void d(C1378a c1378a, C1378a c1378a2);

    public final void e() {
        if (this.f20130c) {
            return;
        }
        b();
        this.f20130c = true;
    }

    public final void f() {
        if (this.f20130c) {
            this.f20129b.e(this.f20128a);
            this.f20130c = false;
        }
    }
}
