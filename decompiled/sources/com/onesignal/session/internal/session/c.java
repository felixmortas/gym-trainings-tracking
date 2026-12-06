package com.onesignal.session.internal.session;

import com.onesignal.common.modeling.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25868a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return 0L;
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25869a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.onesignal.session.internal.session.c$c, reason: collision with other inner class name */
    static final class C0468c extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0468c f25870a = new C0468c();

        C0468c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static final class d extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f25871a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public c() {
        super(null, null, 3, null);
    }

    public final void X0(long j10) {
        g.B0(this, "activeDuration", j10, null, false, 12, null);
    }

    public final void Y0(long j10) {
        g.B0(this, "focusTime", j10, null, false, 12, null);
    }

    public final void Z0(String value) {
        q.g(value, "value");
        g.T0(this, "sessionId", value, null, false, 12, null);
    }

    public final void a1(long j10) {
        g.B0(this, "startTime", j10, null, false, 12, null);
    }

    public final void b1(boolean z10) {
        g.u0(this, "isValid", z10, null, false, 12, null);
    }

    public final long getActiveDuration() {
        return P("activeDuration", a.f25868a);
    }

    public final long getFocusTime() {
        return P("focusTime", b.f25869a);
    }

    public final String getSessionId() {
        return g.k0(this, "sessionId", null, 2, null);
    }

    public final long getStartTime() {
        return P("startTime", d.f25871a);
    }

    public final boolean isValid() {
        return v("isValid", C0468c.f25870a);
    }
}
