package com.onesignal.core.internal.config;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.onesignal.common.modeling.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23926e = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23927a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return 10;
        }
    }

    static final class c extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f23928a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return 1440;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.d$d, reason: collision with other inner class name */
    static final class C0405d extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0405d f23929a = new C0405d();

        C0405d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return 1440;
        }
    }

    static final class e extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f23930a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static final class f extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f23931a = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static final class g extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f23932a = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static final class h extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f23933a = new h();

        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return 10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.onesignal.common.modeling.g parentModel, String parentProperty) {
        super(parentModel, parentProperty);
        q.g(parentModel, "parentModel");
        q.g(parentProperty, "parentProperty");
    }

    public final void X0(boolean z10) {
        com.onesignal.common.modeling.g.u0(this, "isDirectEnabled", z10, null, false, 12, null);
    }

    public final void Y0(int i10) {
        com.onesignal.common.modeling.g.x0(this, "iamLimit", i10, null, false, 12, null);
    }

    public final void Z0(boolean z10) {
        com.onesignal.common.modeling.g.u0(this, "isIndirectEnabled", z10, null, false, 12, null);
    }

    public final void a1(int i10) {
        com.onesignal.common.modeling.g.x0(this, "indirectIAMAttributionWindow", i10, null, false, 12, null);
    }

    public final void b1(int i10) {
        com.onesignal.common.modeling.g.x0(this, "indirectNotificationAttributionWindow", i10, null, false, 12, null);
    }

    public final void c1(int i10) {
        com.onesignal.common.modeling.g.x0(this, "notificationLimit", i10, null, false, 12, null);
    }

    public final void d1(boolean z10) {
        com.onesignal.common.modeling.g.u0(this, "isUnattributedEnabled", z10, null, false, 12, null);
    }

    public final int getIamLimit() {
        return F("iamLimit", b.f23927a);
    }

    public final int getIndirectIAMAttributionWindow() {
        return F("indirectIAMAttributionWindow", c.f23928a);
    }

    public final int getIndirectNotificationAttributionWindow() {
        return F("indirectNotificationAttributionWindow", C0405d.f23929a);
    }

    public final int getNotificationLimit() {
        return F("notificationLimit", h.f23933a);
    }

    public final boolean isDirectEnabled() {
        return v("isDirectEnabled", e.f23930a);
    }

    public final boolean isIndirectEnabled() {
        return v("isIndirectEnabled", f.f23931a);
    }

    public final boolean isUnattributedEnabled() {
        return v("isUnattributedEnabled", g.f23932a);
    }
}
