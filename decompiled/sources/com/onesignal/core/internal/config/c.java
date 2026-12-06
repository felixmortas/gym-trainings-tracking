package com.onesignal.core.internal.config;

import com.onesignal.common.modeling.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23923a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return null;
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23924a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.c$c, reason: collision with other inner class name */
    static final class C0404c extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0404c f23925a = new C0404c();

        C0404c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g parentModel, String parentProperty) {
        super(parentModel, parentProperty);
        q.g(parentModel, "parentModel");
        q.g(parentProperty, "parentProperty");
    }

    public final void X0(String str) {
        g.R0(this, "apiKey", str, null, false, 12, null);
    }

    public final void Y0(String str) {
        g.R0(this, "appId", str, null, false, 12, null);
    }

    public final void Z0(String str) {
        g.R0(this, "projectId", str, null, false, 12, null);
    }

    public final String getApiKey() {
        return h0("apiKey", a.f23923a);
    }

    public final String getAppId() {
        return h0("appId", b.f23924a);
    }

    public final String getProjectId() {
        return h0("projectId", C0404c.f23925a);
    }
}
