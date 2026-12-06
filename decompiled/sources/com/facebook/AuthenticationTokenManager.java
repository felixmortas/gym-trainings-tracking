package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationTokenManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19200d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AuthenticationTokenManager f19201e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k0.a f19202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1423o f19203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1422n f19204c;

    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(intent, "intent");
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AuthenticationTokenManager a() {
            AuthenticationTokenManager authenticationTokenManager;
            AuthenticationTokenManager authenticationTokenManager2 = AuthenticationTokenManager.f19201e;
            if (authenticationTokenManager2 != null) {
                return authenticationTokenManager2;
            }
            synchronized (this) {
                authenticationTokenManager = AuthenticationTokenManager.f19201e;
                if (authenticationTokenManager == null) {
                    p139k0.a aVarB = p139k0.a.b(M.m());
                    kotlin.jvm.internal.q.f(aVarB, "getInstance(applicationContext)");
                    AuthenticationTokenManager authenticationTokenManager3 = new AuthenticationTokenManager(aVarB, new C1423o());
                    AuthenticationTokenManager.f19201e = authenticationTokenManager3;
                    authenticationTokenManager = authenticationTokenManager3;
                }
            }
            return authenticationTokenManager;
        }

        private a() {
        }
    }

    public AuthenticationTokenManager(p139k0.a localBroadcastManager, C1423o authenticationTokenCache) {
        kotlin.jvm.internal.q.g(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.q.g(authenticationTokenCache, "authenticationTokenCache");
        this.f19202a = localBroadcastManager;
        this.f19203b = authenticationTokenCache;
    }

    private final void d(C1422n c1422n, C1422n c1422n2) {
        Intent intent = new Intent(M.m(), (Class<?>) CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", c1422n);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", c1422n2);
        this.f19202a.d(intent);
    }

    private final void f(C1422n c1422n, boolean z10) {
        C1422n c1422nC = c();
        this.f19204c = c1422n;
        if (z10) {
            if (c1422n != null) {
                this.f19203b.b(c1422n);
            } else {
                this.f19203b.a();
                p286v4.Y.i(M.m());
            }
        }
        if (p286v4.Y.e(c1422nC, c1422n)) {
            return;
        }
        d(c1422nC, c1422n);
    }

    public final C1422n c() {
        return this.f19204c;
    }

    public final void e(C1422n c1422n) {
        f(c1422n, true);
    }
}
