package com.onesignal.rnonesignalandroid;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeOneSignalSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "OneSignal";

    public NativeOneSignalSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addAlias(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void addAliases(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void addEmail(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void addInAppMessageClickListener();

    @DoNotStrip
    @ReactMethod
    public abstract void addInAppMessagesLifecycleListener();

    @DoNotStrip
    @ReactMethod
    public abstract void addNotificationClickListener();

    @DoNotStrip
    @ReactMethod
    public abstract void addNotificationForegroundLifecycleListener();

    @DoNotStrip
    @ReactMethod
    public abstract void addOutcome(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void addOutcomeWithValue(String str, double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void addPermissionObserver();

    @DoNotStrip
    @ReactMethod
    public abstract void addPushSubscriptionObserver();

    @DoNotStrip
    @ReactMethod
    public abstract void addSms(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void addTag(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void addTags(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void addTrigger(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void addTriggers(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void addUniqueOutcome(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void addUserStateObserver();

    @DoNotStrip
    @ReactMethod
    public abstract void canRequestNotificationPermission(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void clearAllNotifications();

    @DoNotStrip
    @ReactMethod
    public abstract void clearTriggers();

    @DoNotStrip
    @ReactMethod
    public abstract void displayNotification(String str);

    protected final void emitOnInAppMessageClicked(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageClicked", readableMap);
    }

    protected final void emitOnInAppMessageDidDismiss(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageDidDismiss", readableMap);
    }

    protected final void emitOnInAppMessageDidDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageDidDisplay", readableMap);
    }

    protected final void emitOnInAppMessageWillDismiss(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageWillDismiss", readableMap);
    }

    protected final void emitOnInAppMessageWillDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageWillDisplay", readableMap);
    }

    protected final void emitOnNotificationClicked(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onNotificationClicked", readableMap);
    }

    protected final void emitOnNotificationWillDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onNotificationWillDisplay", readableMap);
    }

    protected final void emitOnPermissionChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onPermissionChanged", readableMap);
    }

    protected final void emitOnSubscriptionChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSubscriptionChanged", readableMap);
    }

    protected final void emitOnUserStateChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onUserStateChanged", readableMap);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void enterLiveActivity(String str, String str2, Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void exitLiveActivity(String str, Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void getExternalId(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OneSignal";
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getOnesignalId(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getOptedIn(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getPaused(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getPushSubscriptionId(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getPushSubscriptionToken(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void getTags(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void hasNotificationPermission(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void initialize(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void isLocationShared(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void login(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void logout();

    @DoNotStrip
    @ReactMethod
    public abstract void optIn();

    @DoNotStrip
    @ReactMethod
    public abstract void optOut();

    @DoNotStrip
    @ReactMethod
    public abstract void paused(boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void permissionNative(Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void preventDefault(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void registerForProvisionalAuthorization(Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void removeAlias(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeAliases(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void removeEmail(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeGroupedNotifications(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeNotification(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void removePushToStartToken(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeSms(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeTag(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeTags(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void removeTrigger(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void removeTriggers(ReadableArray readableArray);

    @DoNotStrip
    @ReactMethod
    public abstract void requestLocationPermission();

    @DoNotStrip
    @ReactMethod
    public abstract void requestNotificationPermission(boolean z10, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void setAlertLevel(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void setLanguage(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void setLocationShared(boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setLogLevel(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void setPrivacyConsentGiven(boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setPrivacyConsentRequired(boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setPushToStartToken(String str, String str2);

    @DoNotStrip
    @ReactMethod
    public abstract void setupDefaultLiveActivity(ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void startDefaultLiveActivity(String str, ReadableMap readableMap, ReadableMap readableMap2);

    @DoNotStrip
    @ReactMethod
    public abstract void trackEvent(String str, ReadableMap readableMap);
}
