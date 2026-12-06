package com.reactnativevolumemanager;

import android.media.AudioManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26360a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(AudioManager audioManager) {
            q.g(audioManager, "audioManager");
            int ringerMode = audioManager.getRingerMode();
            if (ringerMode == 0) {
                return new i(true, com.reactnativevolumemanager.a.SILENT);
            }
            if (ringerMode == 1) {
                return new i(true, com.reactnativevolumemanager.a.VIBRATE);
            }
            if (ringerMode != 2) {
                return new i(false, com.reactnativevolumemanager.a.NORMAL);
            }
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            return ((double) 1) - (Math.log((double) (streamMaxVolume - streamVolume)) / Math.log((double) streamMaxVolume)) > 0.0d ? new i(false, com.reactnativevolumemanager.a.NORMAL) : new i(true, com.reactnativevolumemanager.a.MUTED);
        }

        public final void b(ReactContext reactContext, String eventName, WritableMap params) {
            q.g(reactContext, "reactContext");
            q.g(eventName, "eventName");
            q.g(params, "params");
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, params);
        }

        private a() {
        }
    }
}
