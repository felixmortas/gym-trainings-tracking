package com.amazon.device.drm.a;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.amazon.device.drm.LicensingListener;
import com.amazon.device.drm.model.AppstoreSDKModes;
import com.amazon.device.drm.model.RequestId;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f18170a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f18171b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f18172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f18173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LicensingListener f18174e;

    private d() {
    }

    public static d d() {
        return f18171b;
    }

    private void f() {
        if (this.f18174e == null) {
            throw new IllegalStateException("You must register a PurchasingListener before invoking this operation");
        }
    }

    private void g() {
        if (this.f18173d == null) {
            throw new IllegalStateException("You must register a ApplicationContext before invoking this operation");
        }
    }

    public void a(Context context, LicensingListener licensingListener) {
        if (licensingListener == null || context == null) {
            throw new IllegalArgumentException("LicensingManager/Context cannot be null");
        }
        com.amazon.device.drm.a.e.b.a(f18170a, "LicensingListener registered: " + licensingListener);
        com.amazon.device.drm.a.e.b.a(f18170a, "LicensingListener Context: " + context);
        this.f18173d = context.getApplicationContext();
        this.f18174e = licensingListener;
        c cVarA = a.a().a(this.f18173d);
        this.f18172c = cVarA;
        if (cVarA == null) {
            com.amazon.device.drm.a.e.b.a(f18170a, "requestHandler is null");
        }
    }

    public LicensingListener b() {
        return this.f18174e;
    }

    public Context c() {
        return this.f18173d;
    }

    public RequestId e() {
        f();
        RequestId requestId = new RequestId();
        this.f18172c.a(requestId);
        return requestId;
    }

    public String a() {
        try {
            g();
            if (com.amazon.a.a.a((Application) this.f18173d.getApplicationContext())) {
                return AppstoreSDKModes.SANDBOX.name();
            }
            return AppstoreSDKModes.PRODUCTION.name();
        } catch (IllegalStateException unused) {
            return AppstoreSDKModes.UNKNOWN.name();
        }
    }

    public void a(Context context, Intent intent) {
        try {
            this.f18172c.a(context, intent);
        } catch (Exception e10) {
            com.amazon.device.drm.a.e.b.b(f18170a, "Error in onReceive: " + e10);
        }
    }
}
