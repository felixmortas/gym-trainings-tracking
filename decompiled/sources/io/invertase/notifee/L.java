package io.invertase.notifee;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.ProcessLifecycleOwner;
import app.notifee.core.EventSubscriber;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2065b f29806a = new C2065b();

    static void a() {
        try {
            Object systemService = EventSubscriber.getContext().getSystemService("statusbar");
            Method method = Class.forName("android.app.StatusBarManager").getMethod("collapsePanels", new Class[0]);
            method.setAccessible(true);
            method.invoke(systemService, new Object[0]);
        } catch (Exception e10) {
            Log.e("HIDE_NOTIF_DRAWER", "", e10);
        }
    }

    static boolean b() {
        return ProcessLifecycleOwner.l().getLifecycle().b().b(AbstractC1203g.b.RESUMED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Promise promise, Exception exc, Boolean bool) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Promise promise, Exception exc) {
        if (exc != null) {
            promise.reject(exc);
        } else {
            promise.resolve(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(Promise promise, Exception exc, Bundle bundle) {
        if (exc != null) {
            promise.reject(exc);
        } else if (bundle != null) {
            promise.resolve(Arguments.fromBundle(bundle));
        } else {
            promise.resolve(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(Promise promise, Exception exc, List list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushMap(Arguments.fromBundle((Bundle) it.next()));
        }
        promise.resolve(writableArrayCreateArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Promise promise, Exception exc, List list) {
        if (exc != null) {
            promise.reject(exc);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString((String) it.next());
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void h(String str, WritableMap writableMap) {
        try {
            ReactContext reactContextH = C2065b.h(EventSubscriber.getContext());
            if (reactContextH != null && reactContextH.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextH.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
            }
        } catch (Exception e10) {
            Log.e("SEND_EVENT", "", e10);
        }
    }

    static void i(String str, WritableMap writableMap, long j10, C2065b.d dVar) {
        f29806a.o(EventSubscriber.getContext(), new C2065b.e(str, j10, writableMap, dVar));
    }
}
