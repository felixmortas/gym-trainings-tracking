package com.google.android.gms.internal.auth;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f21118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f21119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f21120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f21121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f21122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f21123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f21124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f21125h;

    private I(String str, Uri uri, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, Q q10) {
        this.f21118a = null;
        this.f21119b = uri;
        this.f21120c = "";
        this.f21121d = "";
        this.f21122e = z10;
        this.f21123f = false;
        this.f21124g = z12;
        this.f21125h = false;
    }

    public final I a() {
        return new I(null, this.f21119b, this.f21120c, this.f21121d, this.f21122e, false, true, false, null);
    }

    public final I b() {
        if (this.f21120c.isEmpty()) {
            return new I(null, this.f21119b, this.f21120c, this.f21121d, true, false, this.f21124g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final M c(String str, double d10) {
        return new G(this, str, Double.valueOf(0.0d), true);
    }

    public final M d(String str, long j10) {
        return new E(this, str, Long.valueOf(j10), true);
    }

    public final M e(String str, boolean z10) {
        return new F(this, str, Boolean.valueOf(z10), true);
    }

    public final M f(String str, Object obj, J1 j10) {
        return new H(this, "getTokenRefactor__blocked_packages", obj, true, j10, null);
    }

    public I(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
