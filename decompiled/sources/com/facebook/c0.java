package com.facebook;

import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19383d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c0 f19384e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k0.a f19385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f19386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0 f19387c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized c0 a() {
            c0 c0Var;
            try {
                if (c0.f19384e == null) {
                    p139k0.a aVarB = p139k0.a.b(M.m());
                    kotlin.jvm.internal.q.f(aVarB, "getInstance(applicationContext)");
                    c0.f19384e = new c0(aVarB, new b0());
                }
                c0Var = c0.f19384e;
                if (c0Var == null) {
                    kotlin.jvm.internal.q.v("instance");
                    c0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return c0Var;
        }

        private a() {
        }
    }

    public c0(p139k0.a localBroadcastManager, b0 profileCache) {
        kotlin.jvm.internal.q.g(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.q.g(profileCache, "profileCache");
        this.f19385a = localBroadcastManager;
        this.f19386b = profileCache;
    }

    private final void e(a0 a0Var, a0 a0Var2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", a0Var);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", a0Var2);
        this.f19385a.d(intent);
    }

    private final void g(a0 a0Var, boolean z10) {
        a0 a0Var2 = this.f19387c;
        this.f19387c = a0Var;
        if (z10) {
            if (a0Var != null) {
                this.f19386b.c(a0Var);
            } else {
                this.f19386b.a();
            }
        }
        if (p286v4.Y.e(a0Var2, a0Var)) {
            return;
        }
        e(a0Var2, a0Var);
    }

    public final a0 c() {
        return this.f19387c;
    }

    public final boolean d() {
        a0 a0VarB = this.f19386b.b();
        if (a0VarB == null) {
            return false;
        }
        g(a0VarB, false);
        return true;
    }

    public final void f(a0 a0Var) {
        g(a0Var, true);
    }
}
