package p031c2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.e;
import app.notifee.core.Logger;
import app.notifee.core.NotificationAlarmReceiver;
import app.notifee.core.model.NotificationModel;
import com.google.common.util.concurrent.d;
import com.google.common.util.concurrent.j;
import com.google.common.util.concurrent.p;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.s;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mc.b;
import mc.f;
import mc.h;
import mc.q;
import mc.v;
import p045d2.i;

/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f17132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f17133b;

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        f17132a = executorServiceNewCachedThreadPool;
        f17133b = s.b(executorServiceNewCachedThreadPool);
    }

    public static PendingIntent a(String str) {
        try {
            Context context = f.f32281a;
            Intent intent = new Intent(context, (Class<?>) NotificationAlarmReceiver.class);
            intent.putExtra("notificationId", str);
            return PendingIntent.getBroadcast(context, str.hashCode(), intent, 167772160);
        } catch (Exception e10) {
            Logger.e("NotifeeAlarmManager", "Unable to create AlarmManager intent", e10);
            return null;
        }
    }

    public static p b() {
        return new h(i.j(f.f32281a).i(Boolean.TRUE)).a(new d() { // from class: c2.f0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return g0.e((List) obj);
            }
        }, f17133b);
    }

    public static p c(Bundle bundle, NotificationModel notificationModel, String str, v vVar, Void r10) {
        if (!bundle.containsKey("repeatFrequency") || q.a(bundle.get("repeatFrequency")) == -1) {
            i.j(f.f32281a).l(str);
        } else {
            p059e2.d dVar = new p059e2.d(bundle);
            dVar.a();
            g(notificationModel, dVar);
            i.j(f.f32281a).y(new v(str, vVar.f32304b, q.c(bundle), Boolean.TRUE));
        }
        return j.c(null);
    }

    public static p d(final String str, final v vVar) {
        byte[] bArr;
        if (vVar == null || vVar.f32304b == null || (bArr = vVar.f32305c) == null) {
            Logger.w("NotifeeAlarmManager", "Attempted to handle doScheduledWork but no notification data was found.");
            return j.c(null);
        }
        final Bundle bundleB = q.b(bArr);
        final NotificationModel notificationModel = new NotificationModel(q.b(vVar.f32304b));
        return new h(E0.y(notificationModel, bundleB)).a(new d() { // from class: c2.e0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return g0.c(bundleB, notificationModel, str, vVar, (Void) obj);
            }
        }, f17132a);
    }

    public static p e(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PendingIntent pendingIntentA = a(((v) it.next()).f32303a);
                AlarmManager alarmManagerA = mc.a.a();
                if (pendingIntentA != null) {
                    alarmManagerA.cancel(pendingIntentA);
                }
            }
        }
        return j.c(null);
    }

    public static void f(Bundle bundle) {
        final String string;
        if (bundle == null || (string = bundle.getString("notificationId")) == null) {
            return;
        }
        h hVar = new h(new i(f.f32281a).p(string));
        d dVar = new d() { // from class: c2.c0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return g0.d(string, (v) obj);
            }
        };
        ExecutorService executorService = f17132a;
        hVar.a(dVar, executorService).c(new b() { // from class: c2.d0
            @Override // mc.b
            public final void a(Exception exc, Object obj) {
                g0.h(exc, obj);
            }
        }, executorService);
    }

    public static void g(NotificationModel notificationModel, p059e2.d dVar) {
        PendingIntent pendingIntentA = a(notificationModel.c());
        AlarmManager alarmManagerA = mc.a.a();
        e2.d.a aVar = dVar.f27570e;
        if (Build.VERSION.SDK_INT >= 31 && Arrays.asList(e2.d.a.SET_EXACT, e2.d.a.SET_EXACT_AND_ALLOW_WHILE_IDLE, e2.d.a.SET_ALARM_CLOCK).contains(aVar) && !alarmManagerA.canScheduleExactAlarms()) {
            System.err.println("Missing SCHEDULE_EXACT_ALARM permission. Trigger not scheduled. See: https://notifee.app/react-native/docs/triggers#android-12-limitations");
            return;
        }
        dVar.a();
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            alarmManagerA.set(1, dVar.f27572g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 1) {
            e.b(alarmManagerA, 0, dVar.f27572g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 2) {
            e.c(alarmManagerA, 0, dVar.f27572g.longValue(), pendingIntentA);
            return;
        }
        if (iOrdinal == 3) {
            e.d(alarmManagerA, 0, dVar.f27572g.longValue(), pendingIntentA);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            Context context = f.f32281a;
            e.a(alarmManagerA, dVar.f27572g.longValue(), PendingIntent.getActivity(context, notificationModel.c().hashCode(), context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), 201326592), pendingIntentA);
        }
    }

    public static /* synthetic */ void h(Exception exc, Object obj) {
        if (exc != null) {
            Logger.e("NotifeeAlarmManager", "Failed to display notification", exc);
        }
    }

    public void i() {
        Logger.d("NotifeeAlarmManager", "Reschedule Notifications on reboot");
        j.a(new i(f.f32281a).i(Boolean.TRUE), new a(), f17133b);
    }

    public class a implements com.google.common.util.concurrent.i {
        public a() {
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            byte[] bArr;
            for (v vVar : (List) obj) {
                g0.this.getClass();
                byte[] bArr2 = vVar.f32304b;
                if (bArr2 != null && (bArr = vVar.f32305c) != null) {
                    Bundle bundleB = q.b(bArr);
                    NotificationModel notificationModel = new NotificationModel(q.b(bArr2));
                    if (q.a(bundleB.get("type")) == 0) {
                        p059e2.d dVar = new p059e2.d(bundleB);
                        if (dVar.f27569d.booleanValue()) {
                            g0.g(notificationModel, dVar);
                        }
                    }
                }
            }
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
        }
    }
}
