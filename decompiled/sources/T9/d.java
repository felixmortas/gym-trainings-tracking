package T9;

import Rb.m;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.SparseArray;
import androidx.core.app.p;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import com.reactcommunity.rndatetimepicker.RNConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f7653b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f7652a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f7654c = L.k(w.a("android.permission.ACCEPT_HANDOVER", 28), w.a("android.permission.ACCESS_BACKGROUND_LOCATION", 29), w.a("android.permission.ACCESS_MEDIA_LOCATION", 29), w.a("android.permission.ACTIVITY_RECOGNITION", 29), w.a("android.permission.ANSWER_PHONE_CALLS", 26), w.a("android.permission.BLUETOOTH_ADVERTISE", 31), w.a("android.permission.BLUETOOTH_CONNECT", 31), w.a("android.permission.BLUETOOTH_SCAN", 31), w.a("android.permission.BODY_SENSORS_BACKGROUND", 33), w.a("android.permission.NEARBY_WIFI_DEVICES", 33), w.a("android.permission.READ_MEDIA_AUDIO", 33), w.a("android.permission.READ_MEDIA_IMAGES", 33), w.a("android.permission.READ_MEDIA_VIDEO", 33), w.a("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", 34), w.a("android.permission.READ_PHONE_NUMBERS", 26), w.a("android.permission.UWB_RANGING", 31));

    private d() {
    }

    private final PermissionAwareActivity i(ReactApplicationContext reactApplicationContext) {
        ComponentCallbacks2 currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof PermissionAwareActivity) {
            return (PermissionAwareActivity) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    private final boolean j(String str) {
        int i10 = Build.VERSION.SDK_INT;
        Integer num = (Integer) f7654c.get(str);
        return i10 >= (num != null ? num.intValue() : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Promise promise, String str, Object[] args) {
        String str2;
        q.g(args, "args");
        Object obj = args[0];
        q.e(obj, "null cannot be cast to non-null type kotlin.IntArray");
        Object obj2 = args[1];
        q.e(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        PermissionAwareActivity permissionAwareActivity = (PermissionAwareActivity) obj2;
        Integer numI = AbstractC2392i.I((int[]) obj, 0);
        if (numI != null && numI.intValue() == 0) {
            str2 = "granted";
        } else {
            str2 = permissionAwareActivity.shouldShowRequestPermissionRationale(str) ? "denied" : "blocked";
        }
        promise.resolve(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ArrayList arrayList, Promise promise, WritableMap writableMap, Object[] args) {
        q.g(args, "args");
        int i10 = 0;
        Object obj = args[0];
        q.e(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        Object obj2 = args[1];
        q.e(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        PermissionAwareActivity permissionAwareActivity = (PermissionAwareActivity) obj2;
        for (Object obj3 : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            String str = (String) obj3;
            Integer numI = AbstractC2392i.I(iArr, i10);
            writableMap.putString(str, (numI != null && numI.intValue() == 0) ? "granted" : permissionAwareActivity.shouldShowRequestPermissionRationale(str) ? "denied" : "blocked");
            i10 = i11;
        }
        promise.resolve(writableMap);
    }

    public final void c(ReactApplicationContext reactContext, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        if (Build.VERSION.SDK_INT < 31) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Object systemService = reactContext.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        promise.resolve(Boolean.valueOf(alarmManager != null ? alarmManager.canScheduleExactAlarms() : false));
    }

    public final void d(ReactApplicationContext reactContext, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        if (Build.VERSION.SDK_INT < 34) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Object systemService = reactContext.getSystemService("notification");
        q.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        promise.resolve(Boolean.valueOf(((NotificationManager) systemService).canUseFullScreenIntent()));
    }

    public final void e(ReactApplicationContext reactContext, String permission, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(permission, "permission");
        q.g(promise, "promise");
        if (!j(permission)) {
            promise.resolve("unavailable");
        } else if (reactContext.getBaseContext().checkSelfPermission(permission) == 0) {
            promise.resolve("granted");
        } else {
            promise.resolve("denied");
        }
    }

    public final void f(Promise promise) {
        q.g(promise, "promise");
        promise.reject("Permissions:checkLocationAccuracy", "checkLocationAccuracy is not supported on Android");
    }

    public final void g(ReactApplicationContext reactContext, ReadableArray permissions, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(permissions, "permissions");
        q.g(promise, "promise");
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Context baseContext = reactContext.getBaseContext();
        int size = permissions.size();
        for (int i10 = 0; i10 < size; i10++) {
            String string = permissions.getString(i10);
            if (string != null && !m.b0(string)) {
                writableNativeMap.putString(string, j(string) ? baseContext.checkSelfPermission(string) == 0 ? "granted" : "denied" : "unavailable");
            }
        }
        promise.resolve(writableNativeMap);
    }

    public final void h(ReactApplicationContext reactContext, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        boolean zA = p.i(reactContext).a();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", zA ? "granted" : "denied");
        writableMapCreateMap.putMap("settings", Arguments.createMap());
        promise.resolve(writableMapCreateMap);
    }

    public final boolean k(ReactApplicationContext reactContext, SparseArray callbacks, int i10, int[] grantResults) {
        q.g(reactContext, "reactContext");
        q.g(callbacks, "callbacks");
        q.g(grantResults, "grantResults");
        try {
            Callback callback = (Callback) callbacks.get(i10);
            if (callback != null) {
                callback.invoke(grantResults, i(reactContext));
                callbacks.remove(i10);
            } else {
                p298w3.a.K("PermissionsModule", "Unable to find callback with requestCode %d", Integer.valueOf(i10));
            }
            return callbacks.size() == 0;
        } catch (IllegalStateException e10) {
            p298w3.a.p("PermissionsModule", e10, "Unexpected invocation of `onRequestPermissionsResult`", new Object[0]);
            return false;
        }
    }

    public final void l(Promise promise) {
        q.g(promise, "promise");
        promise.reject("Permissions:openPhotoPicker", "openPhotoPicker is not supported on Android");
    }

    public final void m(ReactApplicationContext reactContext, String str, Promise promise) {
        Intent intent;
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        try {
            String packageName = reactContext.getPackageName();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31 && q.b(str, "alarms")) {
                intent = new Intent();
                intent.setAction("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + packageName));
            } else if (i10 >= 34 && q.b(str, RNConstants.ARG_FULLSCREEN)) {
                intent = new Intent();
                intent.setAction("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent.setData(Uri.parse("package:" + packageName));
            } else if (i10 < 26 || !q.b(str, "notifications")) {
                intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + packageName));
            } else {
                intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
            }
            intent.addFlags(268435456);
            reactContext.startActivity(intent);
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public final void n(ReactApplicationContext reactContext, PermissionListener listener, SparseArray callbacks, final String permission, final Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(listener, "listener");
        q.g(callbacks, "callbacks");
        q.g(permission, "permission");
        q.g(promise, "promise");
        if (!j(permission)) {
            promise.resolve("unavailable");
            return;
        }
        if (reactContext.getBaseContext().checkSelfPermission(permission) == 0) {
            promise.resolve("granted");
            return;
        }
        try {
            PermissionAwareActivity permissionAwareActivityI = i(reactContext);
            callbacks.put(f7653b, new Callback() { // from class: T9.b
                @Override // com.facebook.react.bridge.Callback
                public final void invoke(Object[] objArr) {
                    d.o(promise, permission, objArr);
                }
            });
            permissionAwareActivityI.requestPermissions(new String[]{permission}, f7653b, listener);
            f7653b++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public final void p(Promise promise) {
        q.g(promise, "promise");
        promise.reject("Permissions:requestLocationAccuracy", "requestLocationAccuracy is not supported on Android");
    }

    public final void q(ReactApplicationContext reactContext, PermissionListener listener, SparseArray callbacks, ReadableArray permissions, final Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(listener, "listener");
        q.g(callbacks, "callbacks");
        q.g(permissions, "permissions");
        q.g(promise, "promise");
        final WritableNativeMap writableNativeMap = new WritableNativeMap();
        final ArrayList arrayList = new ArrayList();
        Context baseContext = reactContext.getBaseContext();
        int size = permissions.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            String string = permissions.getString(i11);
            if (string != null && !m.b0(string)) {
                if (!j(string)) {
                    writableNativeMap.putString(string, "unavailable");
                } else if (baseContext.checkSelfPermission(string) == 0) {
                    writableNativeMap.putString(string, "granted");
                } else {
                    arrayList.add(string);
                }
                i10++;
            }
        }
        if (permissions.size() == i10) {
            promise.resolve(writableNativeMap);
            return;
        }
        try {
            PermissionAwareActivity permissionAwareActivityI = i(reactContext);
            callbacks.put(f7653b, new Callback() { // from class: T9.c
                @Override // com.facebook.react.bridge.Callback
                public final void invoke(Object[] objArr) {
                    d.r(arrayList, promise, writableNativeMap, objArr);
                }
            });
            permissionAwareActivityI.requestPermissions((String[]) arrayList.toArray(new String[0]), f7653b, listener);
            f7653b++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public final void s(ReactApplicationContext reactContext, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        boolean zA = p.i(reactContext).a();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", zA ? "granted" : "blocked");
        writableMapCreateMap.putMap("settings", Arguments.createMap());
        promise.resolve(writableMapCreateMap);
    }

    public final void t(ReactApplicationContext reactContext, String permission, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(permission, "permission");
        q.g(promise, "promise");
        try {
            promise.resolve(Boolean.valueOf(i(reactContext).shouldShowRequestPermissionRationale(permission)));
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }
}
