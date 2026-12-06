package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.google.history.BillingConstants;
import io.sentry.SentryLockReason;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a extends InstallReferrerClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18764a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f18765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E5.a f18766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f18767d;

    private final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InstallReferrerStateListener f18768a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            p180n2.a.a("InstallReferrerClient", "Install Referrer service connected.");
            a.this.f18766c = E5.a.AbstractBinderC0040a.a(iBinder);
            a.this.f18764a = 2;
            this.f18768a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            p180n2.a.b("InstallReferrerClient", "Install Referrer service disconnected.");
            a.this.f18766c = null;
            a.this.f18764a = 0;
            this.f18768a.b();
        }

        private b(InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f18768a = installReferrerStateListener;
        }
    }

    public a(Context context) {
        this.f18765b = context.getApplicationContext();
    }

    private boolean g() {
        try {
            return this.f18765b.getPackageManager().getPackageInfo(BillingConstants.VENDING_PACKAGE, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).versionCode >= 80837300;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void a() {
        this.f18764a = 3;
        if (this.f18767d != null) {
            p180n2.a.a("InstallReferrerClient", "Unbinding from service.");
            this.f18765b.unbindService(this.f18767d);
            this.f18767d = null;
        }
        this.f18766c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails b() throws RemoteException {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString(SentryLockReason.JsonKeys.PACKAGE_NAME, this.f18765b.getPackageName());
        try {
            return new ReferrerDetails(this.f18766c.r(bundle));
        } catch (RemoteException e10) {
            p180n2.a.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f18764a = 0;
            throw e10;
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void d(InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (h()) {
            p180n2.a.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.a(0);
            return;
        }
        int i10 = this.f18764a;
        if (i10 == 1) {
            p180n2.a.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            installReferrerStateListener.a(3);
            return;
        }
        if (i10 == 3) {
            p180n2.a.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.a(3);
            return;
        }
        p180n2.a.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName(BillingConstants.VENDING_PACKAGE, "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.f18765b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f18764a = 0;
            p180n2.a.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            installReferrerStateListener.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!BillingConstants.VENDING_PACKAGE.equals(str) || str2 == null || !g()) {
            p180n2.a.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f18764a = 0;
            installReferrerStateListener.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(installReferrerStateListener);
        this.f18767d = bVar;
        try {
            if (this.f18765b.bindService(intent2, bVar, 1)) {
                p180n2.a.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            p180n2.a.b("InstallReferrerClient", "Connection to service is blocked.");
            this.f18764a = 0;
            installReferrerStateListener.a(1);
        } catch (SecurityException unused) {
            p180n2.a.b("InstallReferrerClient", "No permission to connect to service.");
            this.f18764a = 0;
            installReferrerStateListener.a(4);
        }
    }

    public boolean h() {
        return (this.f18764a != 2 || this.f18766c == null || this.f18767d == null) ? false : true;
    }
}
