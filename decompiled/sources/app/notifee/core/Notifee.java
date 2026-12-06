package app.notifee.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import androidx.core.app.p;
import app.notifee.core.Notifee;
import app.notifee.core.interfaces.EventListener;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.s;
import io.sentry.ProfileChunk;
import io.sentry.protocol.Device;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p031c2.AbstractC1283b0;
import p031c2.E0;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class Notifee {

    @KeepForSdk
    public static final int REQUEST_CODE_NOTIFICATION_PERMISSION = 11111;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Notifee f16769b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f16770c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f16771d = s.b(Executors.newCachedThreadPool());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodCallResult f16772a;

    public class a implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16773a;

        public a(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16773a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16773a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16773a.onComplete(null, (List) obj);
        }
    }

    public class b implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16774a;

        public b(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16774a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16774a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16774a.onComplete(null, (Bundle) obj);
        }
    }

    public class c implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16775a;

        public c(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16775a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16775a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16775a.onComplete(null, (List) obj);
        }
    }

    public class d implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16776a;

        public d(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16776a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16776a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16776a.onComplete(null, (Bundle) obj);
        }
    }

    public class e implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16777a;

        public e(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16777a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16777a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16777a.onComplete(null, (Boolean) obj);
        }
    }

    public class f implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16778a;

        public f(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16778a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16778a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16778a.onComplete(null, (Boolean) obj);
        }
    }

    public class g implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16779a;

        public g(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16779a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16779a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16779a.onComplete(null, (Void) obj);
        }
    }

    public class h implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16780a;

        public h(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16780a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16780a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16780a.onComplete(null, (Void) obj);
        }
    }

    public class i implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16781a;

        public i(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16781a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16781a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16781a.onComplete(null, (Void) obj);
        }
    }

    public class j implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16782a;

        public j(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16782a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16782a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16782a.onComplete(null, (Void) obj);
        }
    }

    public class k implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16783a;

        public k(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16783a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16783a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16783a.onComplete(null, (Void) obj);
        }
    }

    public class l implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16784a;

        public l(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16784a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16784a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16784a.onComplete(null, (Void) obj);
        }
    }

    public class m implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16785a;

        public m(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16785a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            Exception exc = new Exception(th);
            Logger.e("API", "displayNotification", exc);
            this.f16785a.onComplete(exc, null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16785a.onComplete(null, (Void) obj);
        }
    }

    public class n implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16786a;

        public n(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16786a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            Exception exc = new Exception(th);
            Logger.e("API", "createTriggerNotification", exc);
            this.f16786a.onComplete(exc, null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16786a.onComplete(null, (Void) obj);
        }
    }

    public class o implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCallResult f16787a;

        public o(Notifee notifee, MethodCallResult methodCallResult) {
            this.f16787a = methodCallResult;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f16787a.onComplete(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f16787a.onComplete(null, (List) obj);
        }
    }

    @KeepForSdk
    public static Context getContext() {
        return mc.f.f32281a;
    }

    @KeepForSdk
    public static Notifee getInstance() {
        if (!f16770c) {
            Logger.w("API", "getInstance() accessed before event listener is initialized");
            f16769b = new Notifee();
        }
        return f16769b;
    }

    @KeepForSdk
    public static r getListeningExecutorService() {
        return f16771d;
    }

    @KeepForSdk
    public static void initialize(EventListener eventListener) {
        synchronized (Notifee.class) {
            try {
                if (f16770c) {
                    return;
                }
                if (f16769b == null) {
                    f16769b = new Notifee();
                }
                if (eventListener != null) {
                    EventSubscriber.register(eventListener);
                }
                f16770c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @KeepForSdk
    public void cancelAllNotifications(int i10, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(E0.e(i10), new g(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void cancelAllNotificationsWithIds(int i10, List<String> list, String str, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(E0.h(i10, list, str), new h(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannel(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.g(new mc.d(bundle)), new i(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannelGroup(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.f(new mc.c(bundle)), new k(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannelGroups(List<Bundle> list, MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new mc.c(it.next()));
        }
        com.google.common.util.concurrent.j.a(AbstractC1283b0.e(arrayList), new l(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createChannels(List<Bundle> list, MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new mc.d(it.next()));
        }
        com.google.common.util.concurrent.j.a(AbstractC1283b0.j(arrayList), new j(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void createTriggerNotification(Bundle bundle, Bundle bundle2, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(E0.m(new NotificationModel(bundle), bundle2), new n(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void deleteChannel(String str, MethodCallResult<Void> methodCallResult) {
        p.i(mc.f.f32281a).g(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void deleteChannelGroup(String str, MethodCallResult<Void> methodCallResult) {
        p.i(mc.f.f32281a).h(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void displayNotification(Bundle bundle, MethodCallResult<Void> methodCallResult) {
        com.google.common.util.concurrent.j.a(E0.y(new NotificationModel(bundle), null), new m(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannel(String str, MethodCallResult<Bundle> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.d(str), new b(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannelGroup(String str, MethodCallResult<Bundle> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.i(str), new d(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannelGroups(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.c(), new c(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getChannels(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.h(), new a(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getDisplayedNotifications(MethodCallResult<List<Bundle>> methodCallResult) {
        com.google.common.util.concurrent.j.a(E0.d(), new o(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void getInitialNotification(Activity activity, MethodCallResult<Bundle> methodCallResult) {
        mc.i iVar = (mc.i) mc.g.f32282b.f32283a.q(mc.i.class);
        Bundle bundle = new Bundle();
        if (iVar != null) {
            bundle.putAll(iVar.f32287b);
            bundle.putBundle("notification", iVar.f32286a.toBundle());
            methodCallResult.onComplete(null, bundle);
            return;
        }
        if (activity != null) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null && intent.getExtras() != null && intent.hasExtra("notification")) {
                    bundle.putBundle("notification", intent.getBundleExtra("notification"));
                    methodCallResult.onComplete(null, bundle);
                    return;
                }
            } catch (Exception e10) {
                Logger.e("API", "getInitialNotification", e10);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public String getMainComponent(String str) {
        mc.l lVar = (mc.l) mc.g.f32282b.f32283a.q(mc.l.class);
        return lVar == null ? str : lVar.f32290a;
    }

    @KeepForSdk
    public void getNotificationSettings(MethodCallResult<Bundle> methodCallResult) {
        boolean zA = p.i(mc.f.f32281a).a();
        Bundle bundle = new Bundle();
        if (zA) {
            bundle.putInt("authorizationStatus", 1);
        } else {
            bundle.putInt("authorizationStatus", 0);
        }
        boolean zCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? mc.a.a().canScheduleExactAlarms() : true;
        Bundle bundle2 = new Bundle();
        if (zCanScheduleExactAlarms) {
            bundle2.putInt("alarm", 1);
        } else {
            bundle2.putInt("alarm", 0);
        }
        bundle.putBundle(ProfileChunk.PLATFORM_ANDROID, bundle2);
        methodCallResult.onComplete(null, bundle);
    }

    @KeepForSdk
    public void getPowerManagerInfo(MethodCallResult<Bundle> methodCallResult) {
        String strB = mc.k.b(mc.r.a(mc.f.f32281a));
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        Bundle bundle = new Bundle();
        bundle.putString(Device.JsonKeys.MANUFACTURER, str);
        bundle.putString(Device.JsonKeys.MODEL, str2);
        bundle.putString("version", str3);
        bundle.putString("activity", strB);
        methodCallResult.onComplete(null, bundle);
    }

    @KeepForSdk
    public void getTriggerNotificationIds(MethodCallResult<List<String>> methodCallResult) {
        ExecutorService executorService = E0.f17109a;
        com.google.common.util.concurrent.j.a(new p045d2.i(mc.f.f32281a).o(), new mc.n(methodCallResult), E0.f17110b);
    }

    @KeepForSdk
    public void getTriggerNotifications(MethodCallResult<List<Bundle>> methodCallResult) {
        ExecutorService executorService = E0.f17109a;
        com.google.common.util.concurrent.j.a(new p045d2.i(mc.f.f32281a).o(), new mc.m(new ArrayList(), methodCallResult), E0.f17110b);
    }

    @KeepForSdk
    public void isBatteryOptimizationEnabled(MethodCallResult<Boolean> methodCallResult) {
        Context context = mc.f.f32281a;
        methodCallResult.onComplete(null, Boolean.valueOf(!((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName())));
    }

    @KeepForSdk
    public void isChannelBlocked(String str, MethodCallResult<Boolean> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.m(str), new f(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public void isChannelCreated(String str, MethodCallResult<Boolean> methodCallResult) {
        com.google.common.util.concurrent.j.a(AbstractC1283b0.p(str), new e(this, methodCallResult), getListeningExecutorService());
    }

    @KeepForSdk
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        MethodCallResult<Bundle> methodCallResult;
        if (i10 != 11111 || (methodCallResult = this.f16772a) == null) {
            return false;
        }
        getNotificationSettings(methodCallResult);
        return true;
    }

    @KeepForSdk
    public void openAlarmPermissionSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setAction("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + mc.f.f32281a.getPackageName()));
                mc.k.c(activity, intent);
            } catch (Exception e10) {
                Logger.e("AlarmUtils", "An error occurred whilst trying to open alarm permission settings", e10);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openBatteryOptimizationSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            intent.setFlags(268435456);
            if (activity != null) {
                if (mc.k.d(mc.f.f32281a, intent)) {
                    mc.k.c(activity, intent);
                } else {
                    Logger.d("PowerManagerUtils", "battery optimization settings is not available on device");
                }
            }
        } catch (Exception e10) {
            Logger.e("PowerManagerUtils", "An error occurred whilst trying to open battery optimization settings", e10);
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openNotificationSettings(String str, Activity activity, MethodCallResult<Void> methodCallResult) {
        final Intent intent;
        if (getContext() == null || activity == null) {
            Logger.d("openNotificationSettings", "attempted to start activity but no current activity or context was available.");
            methodCallResult.onComplete(null, null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (str != null) {
                intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.CHANNEL_ID", str);
            } else {
                intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            }
            intent.putExtra("android.provider.extra.APP_PACKAGE", getContext().getPackageName());
        } else {
            intent = new Intent("android.settings.APPLICATION_SETTINGS");
        }
        intent.setFlags(268435456);
        activity.runOnUiThread(new Runnable() { // from class: c2.g
            @Override // java.lang.Runnable
            public final void run() {
                Notifee.getContext().startActivity(intent);
            }
        });
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openPowerManagerSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        Intent intentA;
        synchronized (mc.r.class) {
            intentA = mc.r.f32294a;
        }
        if (intentA == null) {
            intentA = mc.r.a(mc.f.f32281a);
        }
        if (intentA != null) {
            try {
                intentA.setFlags(268435456);
                mc.k.c(activity, intentA);
            } catch (Exception e10) {
                Logger.e("PowerManagerUtils", "Unable to start activity: " + mc.k.b(intentA), e10);
            }
        } else {
            Logger.w("PowerManagerUtils", "Unable to find an activity to open the device's power manager");
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void setRequestPermissionCallback(MethodCallResult<Bundle> methodCallResult) {
        this.f16772a = methodCallResult;
    }

    @KeepForSdk
    public void stopForegroundService(MethodCallResult<Void> methodCallResult) {
        String str = ForegroundService.f16767a;
        Intent intent = new Intent(mc.f.f32281a, (Class<?>) ForegroundService.class);
        intent.setAction("app.notifee.core.ForegroundService.STOP");
        try {
            mc.f.f32281a.startService(intent);
        } catch (IllegalStateException unused) {
            mc.f.f32281a.stopService(intent);
        } catch (Exception e10) {
            Logger.e("ForegroundService", "Unable to stop foreground service", e10);
        }
        methodCallResult.onComplete(null, null);
    }
}
