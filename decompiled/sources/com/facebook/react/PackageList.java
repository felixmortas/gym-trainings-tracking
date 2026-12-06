package com.facebook.react;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.dylanvann.fastimage.FastImageViewPackage;
import com.facebook.react.shell.MainPackageConfig;
import com.facebook.react.shell.MainReactPackage;
import com.horcrux.svg.SvgPackage;
import com.lugg.RNCConfig.RNCConfigPackage;
import com.oblador.keychain.KeychainPackage;
import com.reactcommunity.rndatetimepicker.RNDateTimePickerPackage;
import com.reactnativecommunity.asyncstorage.AsyncStoragePackage;
import com.reactnativecommunity.webview.RNCWebViewPackage;
import com.revenuecat.purchases.react.RNPurchasesPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.rnscreens.C1970q;
import com.zoontek.rnlocalize.RNLocalizePackage;
import io.invertase.notifee.NotifeePackage;
import io.sentry.react.RNSentryPackage;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PackageList {
    private Application application;
    private MainPackageConfig mConfig;
    private ReactNativeHost reactNativeHost;

    public PackageList(ReactNativeHost reactNativeHost) {
        this(reactNativeHost, (MainPackageConfig) null);
    }

    private Application getApplication() {
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        return reactNativeHost == null ? this.application : reactNativeHost.getApplication();
    }

    private Context getApplicationContext() {
        return getApplication().getApplicationContext();
    }

    private ReactNativeHost getReactNativeHost() {
        return this.reactNativeHost;
    }

    private Resources getResources() {
        return getApplication().getResources();
    }

    public ArrayList<ReactPackage> getPackages() {
        return new ArrayList<>(Arrays.asList(new MainReactPackage(this.mConfig), new FastImageViewPackage(), new p101h2.a(), new NotifeePackage(), new AsyncStoragePackage(), new com.reactnativecommunity.blurview.b(), new RNDateTimePickerPackage(), new com.reactnativecommunity.netinfo.h(), new com.reactnativegooglesignin.m(), new B9.b(), new RNSentryPackage(), new com.airbnb.android.react.lottie.i(), new RNCConfigPackage(), new com.learnium.RNDeviceInfo.b(), new com.facebook.reactnative.androidsdk.b(), new com.rnfs.f(), new E9.e(), new com.mkuczera.haptic.c(), new p108h9.c(), new com.reactnativekeyboardcontroller.b(), new KeychainPackage(), new com.BV.LinearGradient.a(), new RNLocalizePackage(), new p330y9.a(), new p094g9.a(), new com.onesignal.rnonesignalandroid.c(), new com.reactnativepagerview.c(), new T9.f(), new RNPurchasesPackage(), new ReanimatedPackage(), new A9.b(), new com.th3rdwave.safeareacontext.e(), new C1970q(), new cl.json.c(), new R9.c(), new SvgPackage(), new p232r2.d(), new V9.c(), new com.reactnativevolumemanager.h(), new RNCWebViewPackage()));
    }

    public PackageList(Application application) {
        this(application, (MainPackageConfig) null);
    }

    public PackageList(ReactNativeHost reactNativeHost, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = reactNativeHost;
        this.mConfig = mainPackageConfig;
    }

    public PackageList(Application application, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = null;
        this.application = application;
        this.mConfig = mainPackageConfig;
    }
}
