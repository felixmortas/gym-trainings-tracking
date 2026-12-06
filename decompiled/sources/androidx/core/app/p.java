package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.revenuecat.purchases.common.Constants;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f12823d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f12826g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f12828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f12822c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set f12824e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f12825f = new Object();

    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    static class b {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        static void c(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        static void d(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        static String e(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static NotificationChannel f(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static List g(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        static List h(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    static class c {
        static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    private static class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f12829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f12830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f12831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f12832d;

        d(String str, int i10, String str2, Notification notification) {
            this.f12829a = str;
            this.f12830b = i10;
            this.f12831c = str2;
            this.f12832d = notification;
        }

        @Override // androidx.core.app.p.g
        public void a(p028c.a aVar) {
            aVar.g0(this.f12829a, this.f12830b, this.f12831c, this.f12832d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f12829a + ", id:" + this.f12830b + ", tag:" + this.f12831c + "]";
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f12833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f12834b;

        e(ComponentName componentName, IBinder iBinder) {
            this.f12833a = componentName;
            this.f12834b = iBinder;
        }
    }

    private static class f implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f12835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f12836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f12837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f12838d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set f12839e = new HashSet();

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f12840a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            p028c.a f12842c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f12841b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque f12843d = new ArrayDeque();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f12844e = 0;

            a(ComponentName componentName) {
                this.f12840a = componentName;
            }
        }

        f(Context context) {
            this.f12835a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f12836b = handlerThread;
            handlerThread.start();
            this.f12837c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f12841b) {
                return true;
            }
            boolean zBindService = this.f12835a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f12840a), this, 33);
            aVar.f12841b = zBindService;
            if (zBindService) {
                aVar.f12844e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f12840a);
                this.f12835a.unbindService(this);
            }
            return aVar.f12841b;
        }

        private void b(a aVar) {
            if (aVar.f12841b) {
                this.f12835a.unbindService(this);
                aVar.f12841b = false;
            }
            aVar.f12842c = null;
        }

        private void c(g gVar) {
            j();
            for (a aVar : this.f12838d.values()) {
                aVar.f12843d.add(gVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f12838d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f12838d.get(componentName);
            if (aVar != null) {
                aVar.f12842c = p028c.a.AbstractBinderC0310a.a(iBinder);
                aVar.f12844e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f12838d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f12840a + ", " + aVar.f12843d.size() + " queued tasks");
            }
            if (aVar.f12843d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f12842c == null) {
                i(aVar);
                return;
            }
            while (true) {
                g gVar = (g) aVar.f12843d.peek();
                if (gVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + gVar);
                    }
                    gVar.a(aVar.f12842c);
                    aVar.f12843d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f12840a);
                    }
                } catch (RemoteException e10) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f12840a, e10);
                }
            }
            if (aVar.f12843d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f12837c.hasMessages(3, aVar.f12840a)) {
                return;
            }
            int i10 = aVar.f12844e;
            int i11 = i10 + 1;
            aVar.f12844e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i12 + " ms");
                }
                this.f12837c.sendMessageDelayed(this.f12837c.obtainMessage(3, aVar.f12840a), i12);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f12843d.size() + " tasks to " + aVar.f12840a + " after " + aVar.f12844e + " retries");
            aVar.f12843d.clear();
        }

        private void j() {
            Set setJ = p.j(this.f12835a);
            if (setJ.equals(this.f12839e)) {
                return;
            }
            this.f12839e = setJ;
            List<ResolveInfo> listQueryIntentServices = this.f12835a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setJ.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f12838d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f12838d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f12838d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    b((a) entry.getValue());
                    it.remove();
                }
            }
        }

        public void h(g gVar) {
            this.f12837c.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((g) message.obj);
                return true;
            }
            if (i10 == 1) {
                e eVar = (e) message.obj;
                e(eVar.f12833a, eVar.f12834b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f12837c.obtainMessage(1, new e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f12837c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface g {
        void a(p028c.a aVar);
    }

    private p(Context context) {
        this.f12827a = context;
        this.f12828b = (NotificationManager) context.getSystemService("notification");
    }

    public static p i(Context context) {
        return new p(context);
    }

    public static Set j(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f12822c) {
            if (string != null) {
                try {
                    if (!string.equals(f12823d)) {
                        String[] strArrSplit = string.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR, -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f12824e = hashSet;
                        f12823d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f12824e;
        }
        return set;
    }

    private void q(g gVar) {
        synchronized (f12825f) {
            try {
                if (f12826g == null) {
                    f12826g = new f(this.f12827a.getApplicationContext());
                }
                f12826g.h(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean r(Notification notification) {
        Bundle bundleA = l.a(notification);
        return bundleA != null && bundleA.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        return a.a(this.f12828b);
    }

    public void b(int i10) {
        c(null, i10);
    }

    public void c(String str, int i10) {
        this.f12828b.cancel(str, i10);
    }

    public void d() {
        this.f12828b.cancelAll();
    }

    public void e(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(this.f12828b, notificationChannel);
        }
    }

    public void f(NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.b(this.f12828b, notificationChannelGroup);
        }
    }

    public void g(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.c(this.f12828b, str);
        }
    }

    public void h(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.d(this.f12828b, str);
        }
    }

    public NotificationChannel k(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return b.f(this.f12828b, str);
        }
        return null;
    }

    public NotificationChannelGroup l(String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return c.a(this.f12828b, str);
        }
        if (i10 >= 26) {
            Iterator it = m().iterator();
            while (it.hasNext()) {
                NotificationChannelGroup notificationChannelGroupA = o.a(it.next());
                if (b.e(notificationChannelGroupA).equals(str)) {
                    return notificationChannelGroupA;
                }
            }
        }
        return null;
    }

    public List m() {
        return Build.VERSION.SDK_INT >= 26 ? b.g(this.f12828b) : Collections.EMPTY_LIST;
    }

    public List n() {
        return Build.VERSION.SDK_INT >= 26 ? b.h(this.f12828b) : Collections.EMPTY_LIST;
    }

    public void o(int i10, Notification notification) {
        p(null, i10, notification);
    }

    public void p(String str, int i10, Notification notification) {
        if (!r(notification)) {
            this.f12828b.notify(str, i10, notification);
        } else {
            q(new d(this.f12827a.getPackageName(), i10, str, notification));
            this.f12828b.cancel(str, i10);
        }
    }
}
