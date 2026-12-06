package com.onesignal;

import android.content.Context;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p023b8.j;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24271a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f24272b = k.a(a.f24273a);

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24273a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.internal.b invoke() {
            return new com.onesignal.internal.b();
        }
    }

    private f() {
    }

    public static final Z7.a a() {
        return f24271a.e().k();
    }

    public static final j b() {
        return f24271a.e().g();
    }

    public static final com.onesignal.location.a c() {
        return f24271a.e().n();
    }

    public static final com.onesignal.notifications.k d() {
        return f24271a.e().i();
    }

    private final c e() {
        return (c) f24272b.getValue();
    }

    public static final Q8.a g() {
        return f24271a.e().getSession();
    }

    public static final V8.a h() {
        return f24271a.e().getUser();
    }

    public static final Object i(Context context, Ab.d dVar) {
        return f24271a.e().h(context, dVar);
    }

    public static final void j(Context context, String appId) {
        q.g(context, "context");
        q.g(appId, "appId");
        f24271a.e().e(context, appId);
    }

    public static final void k(String externalId) {
        q.g(externalId, "externalId");
        f24271a.e().m(externalId);
    }

    public static final void l() {
        f24271a.e().a();
    }

    public static final void m(boolean z10) {
        f24271a.e().f(z10);
    }

    public static final void n(boolean z10) {
        f24271a.e().b(z10);
    }

    public final K7.a f() {
        c cVarE = e();
        q.e(cVarE, "null cannot be cast to non-null type com.onesignal.common.services.IServiceProvider");
        return (K7.a) cVarE;
    }
}
