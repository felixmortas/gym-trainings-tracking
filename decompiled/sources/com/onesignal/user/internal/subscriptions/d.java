package com.onesignal.user.internal.subscriptions;

import io.sentry.SentryLockReason;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.onesignal.common.modeling.g {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26164a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f26165a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }

    static final class c extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f26166a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.subscriptions.d$d, reason: collision with other inner class name */
    static final class C0479d extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0479d f26167a = new C0479d();

        C0479d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static final class e extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f26168a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }

    public d() {
        super(null, null, 3, null);
    }

    public final void X0(String value) {
        q.g(value, "value");
        com.onesignal.common.modeling.g.T0(this, SentryLockReason.JsonKeys.ADDRESS, value, null, false, 12, null);
    }

    public final void Y0(String value) {
        q.g(value, "value");
        com.onesignal.common.modeling.g.T0(this, "appVersion", value, null, false, 12, null);
    }

    public final void Z0(String value) {
        q.g(value, "value");
        com.onesignal.common.modeling.g.T0(this, "carrier", value, null, false, 12, null);
    }

    public final void a1(String value) {
        q.g(value, "value");
        com.onesignal.common.modeling.g.T0(this, "deviceOS", value, null, false, 12, null);
    }

    public final void b1(boolean z10) {
        com.onesignal.common.modeling.g.u0(this, "isDisabledInternally", z10, null, false, 12, null);
    }

    public final void c1(boolean z10) {
        com.onesignal.common.modeling.g.u0(this, "optedIn", z10, null, false, 12, null);
    }

    public final void d1(String value) {
        q.g(value, "value");
        com.onesignal.common.modeling.g.T0(this, "sdk", value, null, false, 12, null);
    }

    public final void e1(f value) {
        q.g(value, "value");
        C0("status", value.toString(), "NORMAL", false);
    }

    public final void f1(g value) {
        q.g(value, "value");
        C0("type", value.toString(), "NORMAL", false);
    }

    public final String getAddress() {
        return com.onesignal.common.modeling.g.k0(this, SentryLockReason.JsonKeys.ADDRESS, null, 2, null);
    }

    public final String getAppVersion() {
        return j0("appVersion", a.f26164a);
    }

    public final String getCarrier() {
        return j0("carrier", b.f26165a);
    }

    public final String getDeviceOS() {
        return j0("deviceOS", c.f26166a);
    }

    public final boolean getOptedIn() {
        return com.onesignal.common.modeling.g.y(this, "optedIn", null, 2, null);
    }

    public final String getSdk() {
        return j0("sdk", e.f26168a);
    }

    public final f getStatus() {
        Enum enumValueOf = null;
        if (!l0("status")) {
            f fVar = f.SUBSCRIBED;
            C0("status", fVar != null ? fVar.toString() : null, "NORMAL", false);
        }
        Object objT = com.onesignal.common.modeling.g.T(this, "status", null, 2, null);
        if (objT != null) {
            if (objT instanceof f) {
                enumValueOf = (Enum) objT;
            } else {
                enumValueOf = objT instanceof String ? f.valueOf((String) objT) : (f) objT;
            }
        }
        if (enumValueOf != null) {
            return (f) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionStatus");
    }

    public final g getType() {
        Enum enumValueOf = null;
        Object objT = com.onesignal.common.modeling.g.T(this, "type", null, 2, null);
        if (objT != null) {
            if (objT instanceof g) {
                enumValueOf = (Enum) objT;
            } else {
                enumValueOf = objT instanceof String ? g.valueOf((String) objT) : (g) objT;
            }
        }
        if (enumValueOf != null) {
            return (g) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    public final boolean isDisabledInternally() {
        return v("isDisabledInternally", C0479d.f26167a);
    }
}
