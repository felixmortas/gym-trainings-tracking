package com.onesignal.rnonesignalandroid;

import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.onesignal.notifications.d;
import com.onesignal.notifications.e;
import com.onesignal.notifications.g;
import com.onesignal.notifications.j;
import com.onesignal.notifications.l;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.json.JSONException;
import p023b8.f;
import p023b8.h;
import p023b8.i;

/* JADX INFO: loaded from: classes2.dex */
public class RNOneSignal extends NativeOneSignalSpec implements p080f9.c, l, p066e9.a, LifecycleEventListener, g {
    public static final String NAME = "OneSignal";
    private static RNOneSignal currentInstance;
    private boolean hasAddedInAppMessageClickListener;
    private boolean hasAddedInAppMessageLifecycleListener;
    private boolean hasAddedNotificationClickListener;
    private boolean hasAddedNotificationForegroundListener;
    private boolean hasSetPermissionObserver;
    private boolean hasSetPushSubscriptionObserver;
    private boolean hasSetUserStateObserver;
    private final HashMap<String, j> notificationWillDisplayCache;
    private boolean oneSignalInitDone;
    private final HashMap<String, j> preventDefaultCache;
    private final p023b8.c rnInAppClickListener;
    private final p023b8.g rnInAppLifecycleListener;
    private final e rnNotificationClickListener;

    class a implements p023b8.c {
        a() {
        }

        @Override // p023b8.c
        public void a(p023b8.b bVar) {
            try {
                RNOneSignal.this.emitOnInAppMessageClicked(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.b(bVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onInAppMessageClicked", e10);
            }
        }
    }

    class b implements p023b8.g {
        b() {
        }

        @Override // p023b8.g
        public void a(i iVar) {
            try {
                RNOneSignal.this.emitOnInAppMessageWillDisplay(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.g(iVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onInAppMessageWillDisplay", e10);
            }
        }

        @Override // p023b8.g
        public void b(p023b8.e eVar) {
            try {
                RNOneSignal.this.emitOnInAppMessageDidDismiss(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.c(eVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onInAppMessageDidDismiss", e10);
            }
        }

        @Override // p023b8.g
        public void c(f fVar) {
            try {
                RNOneSignal.this.emitOnInAppMessageDidDisplay(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.d(fVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onInAppMessageDidDisplay", e10);
            }
        }

        @Override // p023b8.g
        public void d(h hVar) {
            try {
                RNOneSignal.this.emitOnInAppMessageWillDismiss(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.f(hVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onInAppMessageWillDismiss", e10);
            }
        }
    }

    class c implements e {
        c() {
        }

        @Override // com.onesignal.notifications.e
        public void a(d dVar) {
            try {
                RNOneSignal.this.emitOnNotificationClicked(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.k(dVar)));
            } catch (JSONException e10) {
                RNOneSignal.this.logJSONException("onNotificationClicked", e10);
            }
        }
    }

    public RNOneSignal(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.hasSetPermissionObserver = false;
        this.hasSetPushSubscriptionObserver = false;
        this.hasSetUserStateObserver = false;
        this.notificationWillDisplayCache = new HashMap<>();
        this.preventDefaultCache = new HashMap<>();
        this.hasAddedNotificationForegroundListener = false;
        this.hasAddedInAppMessageLifecycleListener = false;
        this.hasAddedNotificationClickListener = false;
        this.hasAddedInAppMessageClickListener = false;
        this.rnInAppClickListener = new a();
        this.rnInAppLifecycleListener = new b();
        this.rnNotificationClickListener = new c();
        reactApplicationContext.addLifecycleEventListener(this);
        RNOneSignal rNOneSignal = currentInstance;
        if (rNOneSignal != null && rNOneSignal != this) {
            rNOneSignal.removeObservers();
        }
        currentInstance = this;
    }

    public static /* synthetic */ void a(Promise promise, com.onesignal.b bVar) {
        if (bVar.c()) {
            promise.resolve(bVar.a());
        } else {
            promise.reject(bVar.b().getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logJSONException(String str, JSONException jSONException) {
        com.onesignal.debug.internal.logging.a.e("Failed to serialize payload for " + str, jSONException);
    }

    private void removeObservers() {
        if (!this.oneSignalInitDone) {
            com.onesignal.debug.internal.logging.a.c("OneSignal React-Native SDK not initialized yet. Could not remove observers.", null);
            return;
        }
        removePermissionObserver();
        removePushSubscriptionObserver();
        removeUserStateObserver();
        if (this.hasAddedInAppMessageClickListener) {
            com.onesignal.f.b().B(this.rnInAppClickListener);
            this.hasAddedInAppMessageClickListener = false;
        }
        if (this.hasAddedInAppMessageLifecycleListener) {
            com.onesignal.f.b().n(this.rnInAppLifecycleListener);
            this.hasAddedInAppMessageLifecycleListener = false;
        }
        if (this.hasAddedNotificationClickListener) {
            com.onesignal.f.d().c(this.rnNotificationClickListener);
            this.hasAddedNotificationClickListener = false;
        }
        if (this.hasAddedNotificationForegroundListener) {
            com.onesignal.f.d().h(this);
            this.hasAddedNotificationForegroundListener = false;
        }
    }

    private void removePermissionObserver() {
        if (this.hasSetPermissionObserver) {
            com.onesignal.f.d().g(this);
            this.hasSetPermissionObserver = false;
        }
    }

    private void removePushSubscriptionObserver() {
        if (this.hasSetPushSubscriptionObserver) {
            com.onesignal.f.h().i().f(this);
            this.hasSetPushSubscriptionObserver = false;
        }
    }

    private void removeUserStateObserver() {
        if (this.hasSetUserStateObserver) {
            com.onesignal.f.h().r(this);
            this.hasSetUserStateObserver = false;
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addAlias(String str, String str2) {
        com.onesignal.f.h().k(str, str2);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addAliases(ReadableMap readableMap) {
        com.onesignal.f.h().p(com.onesignal.rnonesignalandroid.b.q(readableMap));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addEmail(String str) {
        com.onesignal.f.h().s(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addInAppMessageClickListener() {
        if (this.hasAddedInAppMessageClickListener) {
            return;
        }
        com.onesignal.f.b().C(this.rnInAppClickListener);
        this.hasAddedInAppMessageClickListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addInAppMessagesLifecycleListener() {
        if (this.hasAddedInAppMessageLifecycleListener) {
            return;
        }
        com.onesignal.f.b().b(this.rnInAppLifecycleListener);
        this.hasAddedInAppMessageLifecycleListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addNotificationClickListener() {
        if (this.hasAddedNotificationClickListener) {
            return;
        }
        com.onesignal.f.d().e(this.rnNotificationClickListener);
        this.hasAddedNotificationClickListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addNotificationForegroundLifecycleListener() {
        if (this.hasAddedNotificationForegroundListener) {
            return;
        }
        com.onesignal.f.d().n(this);
        this.hasAddedNotificationForegroundListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addOutcome(String str) {
        com.onesignal.f.g().a(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addOutcomeWithValue(String str, double d10) {
        com.onesignal.f.g().b(str, (float) d10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addPermissionObserver() {
        if (this.hasSetPermissionObserver) {
            return;
        }
        com.onesignal.f.d().a(this);
        this.hasSetPermissionObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addPushSubscriptionObserver() {
        if (this.hasSetPushSubscriptionObserver) {
            return;
        }
        com.onesignal.f.h().i().e(this);
        this.hasSetPushSubscriptionObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addSms(String str) {
        com.onesignal.f.h().e(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTag(String str, String str2) {
        com.onesignal.f.h().g(str, str2);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTags(ReadableMap readableMap) {
        com.onesignal.f.h().c(com.onesignal.rnonesignalandroid.b.q(readableMap));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTrigger(String str, String str2) {
        com.onesignal.f.b().g(str, str2);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTriggers(ReadableMap readableMap) {
        com.onesignal.f.b().a(com.onesignal.rnonesignalandroid.b.q(readableMap));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addUniqueOutcome(String str) {
        com.onesignal.f.g().c(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addUserStateObserver() {
        if (this.hasSetUserStateObserver) {
            return;
        }
        com.onesignal.f.h().h(this);
        this.hasSetUserStateObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void canRequestNotificationPermission(Promise promise) {
        promise.resolve(Boolean.valueOf(com.onesignal.f.d().b()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void clearAllNotifications() {
        com.onesignal.f.d().d();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void clearTriggers() {
        com.onesignal.f.b().o();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void displayNotification(String str) {
        j jVar = this.notificationWillDisplayCache.get(str);
        if (jVar != null) {
            jVar.a().o();
            return;
        }
        com.onesignal.debug.internal.logging.a.e("Could not find onWillDisplayNotification event for notification with id: " + str, null);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void enterLiveActivity(String str, String str2, Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void exitLiveActivity(String str, Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getExternalId(Promise promise) {
        String strF = com.onesignal.f.h().f();
        if (strF == null || strF.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(strF);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OneSignal";
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getOnesignalId(Promise promise) {
        String strA = com.onesignal.f.h().a();
        if (strA == null || strA.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(strA);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getOptedIn(Promise promise) {
        promise.resolve(Boolean.valueOf(com.onesignal.f.h().i().b()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPaused(Promise promise) {
        promise.resolve(Boolean.valueOf(com.onesignal.f.b().G()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPushSubscriptionId(Promise promise) {
        String id = com.onesignal.f.h().i().getId();
        if (id == null || id.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(id);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPushSubscriptionToken(Promise promise) {
        String strC = com.onesignal.f.h().i().c();
        if (strC == null || strC.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(strC);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getTags(Promise promise) {
        Map tags = com.onesignal.f.h().getTags();
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : tags.entrySet()) {
            writableMapCreateMap.putString((String) entry.getKey(), (String) entry.getValue());
        }
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void hasNotificationPermission(Promise promise) {
        promise.resolve(Boolean.valueOf(com.onesignal.f.d().k()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void initialize(String str) {
        com.onesignal.common.h.c("reactnative");
        com.onesignal.common.h.d("050213");
        if (this.oneSignalInitDone) {
            com.onesignal.debug.internal.logging.a.c("Already initialized the OneSignal React-Native SDK", null);
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        Context currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = reactApplicationContext.getApplicationContext();
        }
        com.onesignal.f.j(currentActivity, str);
        this.oneSignalInitDone = true;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        removeObservers();
        super.invalidate();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void isLocationShared(Promise promise) {
        promise.resolve(Boolean.valueOf(com.onesignal.f.c().d()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void login(String str) {
        com.onesignal.f.k(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void logout() {
        com.onesignal.f.l();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        removeObservers();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.onesignal.notifications.l
    public void onNotificationPermissionChange(boolean z10) {
        try {
            emitOnPermissionChanged(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.m(z10)));
            com.onesignal.debug.internal.logging.a.c("Sending permission change event", null);
        } catch (JSONException e10) {
            logJSONException("onPermissionChanged", e10);
        }
    }

    @Override // p080f9.c
    public void onPushSubscriptionChange(p080f9.f fVar) {
        try {
            emitOnSubscriptionChanged(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.n(fVar)));
            com.onesignal.debug.internal.logging.a.c("Sending subscription change event", null);
        } catch (JSONException e10) {
            logJSONException("onSubscriptionChanged", e10);
        }
    }

    @Override // p066e9.a
    public void onUserStateChange(p066e9.b bVar) {
        try {
            emitOnUserStateChanged(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.r(bVar)));
            com.onesignal.debug.internal.logging.a.c("Sending user state change event", null);
        } catch (JSONException e10) {
            logJSONException("onUserStateChanged", e10);
        }
    }

    @Override // com.onesignal.notifications.g
    public void onWillDisplay(j jVar) {
        if (!this.hasAddedNotificationForegroundListener) {
            jVar.a().o();
        }
        com.onesignal.notifications.b bVarA = jVar.a();
        String strM = bVarA.m();
        this.notificationWillDisplayCache.put(strM, jVar);
        jVar.b();
        try {
            emitOnNotificationWillDisplay(com.onesignal.rnonesignalandroid.b.a(com.onesignal.rnonesignalandroid.b.l(bVarA)));
            try {
                synchronized (jVar) {
                    while (this.preventDefaultCache.containsKey(strM)) {
                        try {
                            jVar.wait();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (InterruptedException e10) {
                com.onesignal.debug.internal.logging.a.e("InterruptedException: " + e10.toString(), null);
            }
        } catch (JSONException e11) {
            logJSONException("onNotificationWillDisplay", e11);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void optIn() {
        com.onesignal.f.h().i().a();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void optOut() {
        com.onesignal.f.h().i().d();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void paused(boolean z10) {
        com.onesignal.f.b().l(z10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void permissionNative(Promise promise) {
        if (com.onesignal.f.d().k()) {
            promise.resolve(2);
        } else {
            promise.resolve(1);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void preventDefault(String str) {
        j jVar = this.notificationWillDisplayCache.get(str);
        if (jVar != null) {
            jVar.b();
            this.preventDefaultCache.put(str, jVar);
        } else {
            com.onesignal.debug.internal.logging.a.e("Could not find onWillDisplayNotification event for notification with id: " + str, null);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void registerForProvisionalAuthorization(Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeAlias(String str) {
        com.onesignal.f.h().q(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeAliases(ReadableArray readableArray) {
        com.onesignal.f.h().o(com.onesignal.rnonesignalandroid.b.p(readableArray));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeEmail(String str) {
        com.onesignal.f.h().j(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeGroupedNotifications(String str) {
        com.onesignal.f.d().l(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeNotification(double d10) {
        com.onesignal.f.d().m((int) d10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removePushToStartToken(String str) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeSms(String str) {
        com.onesignal.f.h().n(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTag(String str) {
        com.onesignal.f.h().removeTag(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTags(ReadableArray readableArray) {
        com.onesignal.f.h().l(com.onesignal.rnonesignalandroid.b.p(readableArray));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTrigger(String str) {
        com.onesignal.f.b().x(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTriggers(ReadableArray readableArray) {
        com.onesignal.f.b().r(com.onesignal.rnonesignalandroid.b.p(readableArray));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void requestLocationPermission() {
        com.onesignal.f.c().c(com.onesignal.a.a());
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void requestNotificationPermission(boolean z10, final Promise promise) {
        if (com.onesignal.f.d().k()) {
            promise.resolve(Boolean.TRUE);
        } else {
            com.onesignal.f.d().f(z10, com.onesignal.a.b(new Consumer() { // from class: com.onesignal.rnonesignalandroid.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    RNOneSignal.a(promise, (com.onesignal.b) obj);
                }
            }));
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setAlertLevel(double d10) {
        com.onesignal.f.a().a(Z7.b.b((int) d10));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLanguage(String str) {
        com.onesignal.f.h().b(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLocationShared(boolean z10) {
        com.onesignal.f.c().a(z10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLogLevel(double d10) {
        com.onesignal.f.a().b(Z7.b.b((int) d10));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPrivacyConsentGiven(boolean z10) {
        com.onesignal.f.m(z10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPrivacyConsentRequired(boolean z10) {
        com.onesignal.f.n(z10);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPushToStartToken(String str, String str2) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setupDefaultLiveActivity(ReadableMap readableMap) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void startDefaultLiveActivity(String str, ReadableMap readableMap, ReadableMap readableMap2) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void trackEvent(String str, ReadableMap readableMap) {
        com.onesignal.f.h().m(str, readableMap != null ? readableMap.toHashMap() : new HashMap<>());
    }
}
