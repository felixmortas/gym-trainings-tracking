package com.onesignal.debug.internal.logging.otel.android;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f24268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function0 f24269e;

    public d(String crashStoragePath, String appPackageId, String appVersion, Context context, Function0 function0) {
        q.g(crashStoragePath, "crashStoragePath");
        q.g(appPackageId, "appPackageId");
        q.g(appVersion, "appVersion");
        this.f24265a = crashStoragePath;
        this.f24266b = appPackageId;
        this.f24267c = appVersion;
        this.f24268d = context;
        this.f24269e = function0;
    }

    public final String a() {
        return this.f24266b;
    }

    public final String b() {
        return this.f24267c;
    }

    public final Context c() {
        return this.f24268d;
    }

    public final String d() {
        return this.f24265a;
    }

    public final Function0 e() {
        return this.f24269e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return q.b(this.f24265a, dVar.f24265a) && q.b(this.f24266b, dVar.f24266b) && q.b(this.f24267c, dVar.f24267c) && q.b(this.f24268d, dVar.f24268d) && q.b(this.f24269e, dVar.f24269e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f24265a.hashCode() * 31) + this.f24266b.hashCode()) * 31) + this.f24267c.hashCode()) * 31;
        Context context = this.f24268d;
        int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
        Function0 function0 = this.f24269e;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "OtelPlatformProviderConfig(crashStoragePath=" + this.f24265a + ", appPackageId=" + this.f24266b + ", appVersion=" + this.f24267c + ", context=" + this.f24268d + ", getIsInForeground=" + this.f24269e + ')';
    }

    public /* synthetic */ d(String str, String str2, String str3, Context context, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : context, (i10 & 16) != 0 ? null : function0);
    }
}
