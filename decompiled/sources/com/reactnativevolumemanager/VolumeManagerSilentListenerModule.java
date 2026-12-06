package com.reactnativevolumemanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = VolumeManagerSilentListenerModule.TAG)
public final class VolumeManagerSilentListenerModule extends ReactContextBaseJavaModule implements LifecycleEventListener {
    public static final a Companion = new a(null);
    public static final String TAG = "VolumeManagerSilentListener";
    private final AudioManager audioManager;
    private boolean isObserverRegistered;
    private boolean isSilentMonitoringEnabled;
    private final BroadcastReceiver receiver;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            q.g(context, "context");
            q.g(intent, "intent");
            if (q.b(intent.getAction(), "android.media.RINGER_MODE_CHANGED")) {
                com.reactnativevolumemanager.b.a aVar = com.reactnativevolumemanager.b.f26360a;
                i iVarA = aVar.a(VolumeManagerSilentListenerModule.this.audioManager);
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("status", iVarA.b());
                writableMapCreateMap.putString("mode", iVarA.a().name());
                ReactApplicationContext reactApplicationContext = VolumeManagerSilentListenerModule.this.getReactApplicationContext();
                q.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                q.d(writableMapCreateMap);
                aVar.b(reactApplicationContext, "RNVMSilentEvent", writableMapCreateMap);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeManagerSilentListenerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        Object systemService = reactContext.getSystemService("audio");
        q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.receiver = new b();
        reactContext.addLifecycleEventListener(this);
    }

    private final void safeRegisterObserver() {
        if (this.isObserverRegistered || !this.isSilentMonitoringEnabled) {
            return;
        }
        try {
            getReactApplicationContext().registerReceiver(this.receiver, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            this.isObserverRegistered = true;
        } catch (Exception unused) {
        }
    }

    private final void safeUnregisterObserver() {
        if (this.isObserverRegistered) {
            try {
                getReactApplicationContext().unregisterReceiver(this.receiver);
                this.isObserverRegistered = false;
            } catch (Exception unused) {
            }
        }
    }

    @ReactMethod
    public final void addListener(String str) {
        if (q.b(str, "RNVMSilentEvent")) {
            this.isSilentMonitoringEnabled = true;
            safeRegisterObserver();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @ReactMethod
    public final void isDeviceSilent(Promise promise) {
        q.g(promise, "promise");
        promise.resolve(Boolean.valueOf(com.reactnativevolumemanager.b.f26360a.a(this.audioManager).b()));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        safeUnregisterObserver();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        if (this.isSilentMonitoringEnabled) {
            safeUnregisterObserver();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (this.isSilentMonitoringEnabled) {
            safeRegisterObserver();
        }
    }

    @ReactMethod
    public final void registerObserver() {
        this.isSilentMonitoringEnabled = true;
        safeRegisterObserver();
    }

    @ReactMethod
    public final void removeListeners(int i10) {
        this.isSilentMonitoringEnabled = false;
        safeUnregisterObserver();
    }

    @ReactMethod
    public final void unregisterObserver() {
        this.isSilentMonitoringEnabled = false;
        safeUnregisterObserver();
    }
}
