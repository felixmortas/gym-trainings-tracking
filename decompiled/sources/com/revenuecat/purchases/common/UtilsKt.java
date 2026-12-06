package com.revenuecat.purchases.common;

import Rb.C0867d;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class UtilsKt {
    public static final boolean getCanUsePaywallUI() {
        try {
            Class.forName("com.revenuecat.purchases.ui.revenuecatui.PaywallKt");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static final Locale getLocale(Context context) {
        q.g(context, "<this>");
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static final String getPlayServicesVersionName(Context context) {
        q.g(context, "<this>");
        return packageVersionName(context, "com.google.android.gms");
    }

    public static final String getPlayStoreVersionName(Context context) {
        q.g(context, "<this>");
        return packageVersionName(context, BillingConstants.VENDING_PACKAGE);
    }

    public static final String getVersionName(Context context) {
        q.g(context, "<this>");
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
    }

    public static final boolean isDeviceProtectedStorageCompat(Context context) {
        q.g(context, "<this>");
        return context.isDeviceProtectedStorage();
    }

    private static final String packageVersionName(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @InternalRevenueCatAPI
    public static final String sha1(String str) throws NoSuchAlgorithmException {
        q.g(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        Charset charset = C0867d.f6524b;
        byte[] bytes = str.getBytes(charset);
        q.f(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(messageDigest.digest(bytes), 2);
        q.f(bArrEncode, "encode(it, Base64.NO_WRAP)");
        return new String(bArrEncode, charset);
    }

    @InternalRevenueCatAPI
    public static final String sha256(String str) throws NoSuchAlgorithmException {
        q.g(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = C0867d.f6524b;
        byte[] bytes = str.getBytes(charset);
        q.f(bytes, "getBytes(...)");
        byte[] bArrEncode = Base64.encode(messageDigest.digest(bytes), 2);
        q.f(bArrEncode, "encode(it, Base64.NO_WRAP)");
        return new String(bArrEncode, charset);
    }
}
