package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f24355h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.display.impl.j.c f24360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Double f24361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24362g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(JSONObject jsonObject) {
        Boolean boolH;
        Boolean boolH2;
        q.g(jsonObject, "jsonObject");
        this.f24357b = true;
        this.f24358c = true;
        this.f24356a = com.onesignal.common.d.m(jsonObject, "html");
        this.f24361f = com.onesignal.common.d.i(jsonObject, "display_duration");
        JSONObject jSONObjectK = com.onesignal.common.d.k(jsonObject, "styles");
        boolean zBooleanValue = false;
        this.f24357b = !((jSONObjectK == null || (boolH2 = com.onesignal.common.d.h(jSONObjectK, "remove_height_margin")) == null) ? false : boolH2.booleanValue());
        if (jSONObjectK != null && (boolH = com.onesignal.common.d.h(jSONObjectK, "remove_width_margin")) != null) {
            zBooleanValue = boolH.booleanValue();
        }
        this.f24358c = !zBooleanValue;
        this.f24359d = !this.f24357b;
    }

    public final String a() {
        return this.f24356a;
    }

    public final Double b() {
        return this.f24361f;
    }

    public final com.onesignal.inAppMessages.internal.display.impl.j.c c() {
        return this.f24360e;
    }

    public final int d() {
        return this.f24362g;
    }

    public final boolean e() {
        return this.f24357b;
    }

    public final boolean f() {
        return this.f24358c;
    }

    public final boolean g() {
        return this.f24359d;
    }

    public final void h(String str) {
        this.f24356a = str;
    }

    public final void i(com.onesignal.inAppMessages.internal.display.impl.j.c cVar) {
        this.f24360e = cVar;
    }

    public final void j(int i10) {
        this.f24362g = i10;
    }
}
