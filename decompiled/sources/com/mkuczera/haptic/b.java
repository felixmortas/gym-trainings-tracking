package com.mkuczera.haptic;

import E7.i;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Vibrator;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import io.sentry.ProfilingTraceData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f23629a;

    static {
        HashMap map = new HashMap();
        f23629a = map;
        map.put("clockTick", 4);
        map.put("contextClick", 6);
        map.put("keyboardPress", 3);
        map.put("keyboardRelease", 7);
        map.put("keyboardTap", 3);
        map.put("longPress", 0);
        map.put("textHandleMove", 9);
        map.put("virtualKey", 1);
        map.put("virtualKeyRelease", 8);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            map.put("confirm", 16);
            map.put("reject", 17);
            map.put("gestureStart", 12);
            map.put("gestureEnd", 13);
            map.put("segmentTick", 26);
            map.put("segmentFrequentTick", 27);
        }
        if (i10 >= 34) {
            map.put("toggleOn", 21);
            map.put("toggleOff", 22);
            map.put("dragStart", 25);
            map.put("gestureThresholdActivate", 23);
            map.put("gestureThresholdDeactivate", 24);
            map.put("noHaptics", -1);
        }
    }

    public static void b(ReactApplicationContext reactApplicationContext, Promise promise) {
        String str;
        try {
            AudioManager audioManager = (AudioManager) reactApplicationContext.getSystemService("audio");
            Vibrator vibrator = (Vibrator) reactApplicationContext.getSystemService("vibrator");
            boolean z10 = false;
            boolean z11 = vibrator != null && vibrator.hasVibrator();
            int ringerMode = audioManager.getRingerMode();
            if (ringerMode != 0) {
                str = ringerMode != 1 ? ProfilingTraceData.TRUNCATION_REASON_NORMAL : "vibrate";
                z10 = z11;
            } else {
                str = "silent";
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("vibrationEnabled", z10);
            writableMapCreateMap.putString("ringerMode", str);
            promise.resolve(writableMapCreateMap);
        } catch (Exception e10) {
            promise.reject("getSystemHapticStatus", e10.getMessage());
        }
    }

    public static boolean c(ReactApplicationContext reactApplicationContext) {
        Vibrator vibrator = (Vibrator) reactApplicationContext.getSystemService("vibrator");
        return vibrator != null && vibrator.hasVibrator();
    }

    public static boolean d(Context context) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return (vibrator != null && vibrator.hasVibrator()) && ((audioManager.getRingerMode() != 0) || (audioManager.getRingerMode() == 1));
    }

    public static void e(ReactApplicationContext reactApplicationContext) {
        Vibrator vibrator = (Vibrator) reactApplicationContext.getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.cancel();
        }
    }

    public static void f(ReactApplicationContext reactApplicationContext, String str, ReadableMap readableMap) {
        Activity currentActivity;
        boolean z10 = readableMap.getBoolean("ignoreAndroidSystemSettings");
        if (z10 || d(reactApplicationContext)) {
            final Integer num = (Integer) f23629a.get(str);
            if (!z10 && num != null && (currentActivity = reactApplicationContext.getCurrentActivity()) != null) {
                final View decorView = currentActivity.getWindow().getDecorView();
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mkuczera.haptic.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        decorView.performHapticFeedback(num.intValue());
                    }
                });
                return;
            }
            Vibrator vibrator = (Vibrator) reactApplicationContext.getSystemService("vibrator");
            E7.a aVarB = i.b(str);
            if (vibrator == null || aVarB == null) {
                return;
            }
            aVarB.a(vibrator);
        }
    }

    public static void g(ReactApplicationContext reactApplicationContext, ReadableArray readableArray, ReadableMap readableMap) {
        Vibrator vibrator;
        boolean z10 = readableMap != null && readableMap.hasKey("ignoreAndroidSystemSettings") && readableMap.getBoolean("ignoreAndroidSystemSettings");
        boolean zD = d(reactApplicationContext);
        if ((z10 || zD) && (vibrator = (Vibrator) reactApplicationContext.getSystemService("vibrator")) != null && vibrator.hasVibrator()) {
            i.c(vibrator, readableArray);
        }
    }
}
