package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.revenuecat.purchases.common.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23442e = 0;

    I(Context context) {
        this.f23438a = context;
    }

    static String c(R6.e eVar) {
        String strD = eVar.m().d();
        if (strD != null) {
            return strD;
        }
        String strC = eVar.m().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f23438a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f23438a.getPackageName());
        if (packageInfoF != null) {
            this.f23439b = Integer.toString(packageInfoF.versionCode);
            this.f23440c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f23439b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23439b;
    }

    synchronized String b() {
        try {
            if (this.f23440c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23440c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f23441d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f23441d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23441d;
    }

    synchronized int e() {
        int i10 = this.f23442e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f23438a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!X5.j.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f23442e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f23442e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (X5.j.h()) {
            this.f23442e = 2;
        } else {
            this.f23442e = 1;
        }
        return this.f23442e;
    }

    boolean g() {
        return e() != 0;
    }
}
