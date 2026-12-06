package p031c2;

import K.b;
import T1.e;
import T1.m;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import androidx.concurrent.futures.c;
import androidx.core.app.l;
import androidx.core.app.u;
import androidx.core.graphics.drawable.IconCompat;
import app.notifee.core.ForegroundService;
import app.notifee.core.Logger;
import app.notifee.core.ReceiverService;
import app.notifee.core.Worker;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.model.NotificationAndroidActionModel;
import app.notifee.core.model.NotificationAndroidModel;
import app.notifee.core.model.NotificationAndroidPressActionModel;
import app.notifee.core.model.NotificationAndroidStyleModel;
import app.notifee.core.model.NotificationModel;
import com.google.common.util.concurrent.d;
import com.google.common.util.concurrent.j;
import com.google.common.util.concurrent.p;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.s;
import io.sentry.ProfileChunk;
import io.sentry.SentryLogEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import mc.a;
import mc.f;
import mc.g;
import mc.h;
import mc.k;
import mc.o;
import mc.q;
import mc.v;
import p045d2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f17109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f17110b;

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        f17109a = executorServiceNewCachedThreadPool;
        f17110b = s.b(executorServiceNewCachedThreadPool);
    }

    public static List A() {
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : ((NotificationManager) f.f32281a.getSystemService("notification")).getActiveNotifications()) {
            Notification notification = statusBarNotification.getNotification();
            Bundle bundle = notification.extras;
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = bundle.getBundle("notifee.notification");
            Bundle bundle4 = bundle.getBundle("notifee.trigger");
            if (bundle3 == null) {
                bundle3 = new Bundle();
                bundle3.putString("id", "" + statusBarNotification.getId());
                Object obj = bundle.get("android.title");
                if (obj != null) {
                    bundle3.putString("title", obj.toString());
                }
                Object obj2 = bundle.get("android.text");
                if (obj2 != null) {
                    bundle3.putString(SentryLogEvent.JsonKeys.BODY, obj2.toString());
                }
                Object obj3 = bundle.get("android.subText");
                if (obj3 != null) {
                    bundle3.putString("subtitle", obj3.toString());
                }
                Bundle bundle5 = new Bundle();
                if (Build.VERSION.SDK_INT >= 26) {
                    bundle5.putString("channelId", notification.getChannelId());
                }
                bundle5.putString("tag", statusBarNotification.getTag());
                bundle5.putString("group", notification.getGroup());
                bundle3.putBundle(ProfileChunk.PLATFORM_ANDROID, bundle5);
                bundle2.putString("id", "" + statusBarNotification.getId());
            } else {
                bundle2.putString("id", "" + bundle3.get("id"));
            }
            if (bundle4 != null) {
                bundle2.putBundle("trigger", bundle4);
            }
            bundle2.putBundle("notification", bundle3);
            bundle2.putString("date", "" + statusBarNotification.getPostTime());
            arrayList.add(bundle2);
        }
        return arrayList;
    }

    public static l.e a(l.e eVar, NotificationAndroidModel notificationAndroidModel) {
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        Rect rect;
        float f10;
        Rect rect2;
        if (notificationAndroidModel.hasLargeIcon().booleanValue()) {
            String largeIcon = notificationAndroidModel.getLargeIcon();
            try {
                bitmap = (Bitmap) mc.s.b(largeIcon).get(10L, TimeUnit.SECONDS);
            } catch (TimeoutException e10) {
                Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve a largeIcon image: " + largeIcon, (Exception) e10);
                bitmap = null;
            } catch (Exception e11) {
                Logger.e("NotificationManager", "An error occurred whilst trying to retrieve a largeIcon image: " + largeIcon, e11);
                bitmap = null;
            }
            if (bitmap != null) {
                if (notificationAndroidModel.getCircularLargeIcon().booleanValue()) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > height) {
                        bitmapCreateBitmap = Bitmap.createBitmap(height, height, Bitmap.Config.ARGB_8888);
                        int i10 = (width - height) / 2;
                        rect = new Rect(i10, 0, i10 + height, height);
                        rect2 = new Rect(0, 0, height, height);
                        f10 = height / 2;
                    } else {
                        bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                        int i11 = (height - width) / 2;
                        rect = new Rect(0, i11, width, i11 + width);
                        f10 = width / 2;
                        rect2 = new Rect(0, 0, width, width);
                    }
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    canvas.drawARGB(0, 0, 0, 0);
                    paint.setColor(-65536);
                    canvas.drawCircle(f10, f10, f10, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, rect, rect2, paint);
                    bitmap = bitmapCreateBitmap;
                }
                eVar.A(bitmap);
            }
        }
        return eVar;
    }

    public static l.e b(l.e eVar, NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        if (notificationAndroidModel.hasFullScreenAction().booleanValue()) {
            NotificationAndroidPressActionModel fullScreenAction = notificationAndroidModel.getFullScreenAction();
            String launchActivity = fullScreenAction.getLaunchActivity();
            Class clsA = k.a(launchActivity);
            if (clsA == null) {
                Logger.e("NotificationManager", String.format("Launch Activity for full-screen action does not exist ('%s').", launchActivity));
                return eVar;
            }
            Intent intent = new Intent(f.f32281a, (Class<?>) clsA);
            if (fullScreenAction.getLaunchActivityFlags() != -1) {
                intent.addFlags(fullScreenAction.getLaunchActivityFlags());
            }
            if (fullScreenAction.getMainComponent() != null) {
                intent.putExtra("mainComponent", fullScreenAction.getMainComponent());
                intent.putExtra("notification", notificationModel.toBundle());
                g.b(new mc.l(fullScreenAction.getMainComponent()));
            }
            eVar.w(PendingIntent.getActivity(f.f32281a, notificationModel.b().intValue(), intent, 167772160), true);
        }
        return eVar;
    }

    public static l.e c(NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        Boolean bool = Boolean.FALSE;
        l.e eVar = new l.e(f.f32281a, notificationAndroidModel.getChannelId());
        Bundle bundle = notificationModel.f16813a.getBundle("data");
        eVar.u(bundle != null ? (Bundle) bundle.clone() : new Bundle());
        eVar.t(ReceiverService.a("app.notifee.core.ReceiverService.DELETE_INTENT", new String[]{"notification"}, notificationModel.toBundle()));
        if (f.f32281a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) {
            eVar.p(ReceiverService.a("app.notifee.core.ReceiverService.PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        } else {
            eVar.p(o.a(notificationModel.b().intValue(), notificationAndroidModel.getPressAction(), 1, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        }
        if (notificationModel.f16813a.getString("title") != null) {
            eVar.r(b.a(notificationModel.f16813a.getString("title"), 0));
        }
        if (notificationModel.f16813a.getString("subtitle") != null) {
            eVar.Q(b.a(notificationModel.f16813a.getString("subtitle"), 0));
        }
        if (notificationModel.f16813a.getString(SentryLogEvent.JsonKeys.BODY) != null) {
            eVar.q(b.a(notificationModel.f16813a.getString(SentryLogEvent.JsonKeys.BODY), 0));
        }
        if (notificationAndroidModel.getBadgeIconType() != null) {
            eVar.i(notificationAndroidModel.getBadgeIconType().intValue());
        }
        if (notificationAndroidModel.getCategory() != null) {
            eVar.j(notificationAndroidModel.getCategory());
        }
        if (notificationAndroidModel.getColor() != null) {
            eVar.m(notificationAndroidModel.getColor().intValue());
        }
        eVar.n(notificationAndroidModel.getColorized().booleanValue());
        eVar.l(notificationAndroidModel.getChronometerCountDown().booleanValue());
        if (notificationAndroidModel.getGroup() != null) {
            eVar.x(notificationAndroidModel.getGroup());
        }
        eVar.y(notificationAndroidModel.getGroupAlertBehaviour());
        eVar.z(notificationAndroidModel.getGroupSummary().booleanValue());
        if (notificationAndroidModel.getInputHistory() != null) {
            eVar.I(notificationAndroidModel.getInputHistory());
        }
        if (notificationAndroidModel.getLights() != null) {
            ArrayList<Integer> lights = notificationAndroidModel.getLights();
            eVar.B(lights.get(0).intValue(), lights.get(1).intValue(), lights.get(2).intValue());
        }
        eVar.C(notificationAndroidModel.getLocalOnly().booleanValue());
        if (notificationAndroidModel.getNumber() != null) {
            eVar.D(notificationAndroidModel.getNumber().intValue());
        }
        if (notificationAndroidModel.getSound() != null) {
            Uri uriE = mc.s.e(notificationAndroidModel.getSound());
            if (uriE != null) {
                bool = Boolean.TRUE;
                eVar.O(uriE);
            } else {
                Logger.w("NotificationManager", "Unable to retrieve sound for notification, sound was specified as: " + notificationAndroidModel.getSound());
            }
        }
        eVar.s(notificationAndroidModel.getDefaults(bool).intValue());
        eVar.E(notificationAndroidModel.getOngoing().booleanValue());
        eVar.F(notificationAndroidModel.getOnlyAlertOnce().booleanValue());
        eVar.G(notificationAndroidModel.getPriority());
        NotificationAndroidModel.a progress = notificationAndroidModel.getProgress();
        if (progress != null) {
            eVar.H(progress.f16810a, progress.f16811b, progress.f16812c);
        }
        if (notificationAndroidModel.getShortcutId() != null) {
            eVar.J(notificationAndroidModel.getShortcutId());
        }
        eVar.K(notificationAndroidModel.getShowTimestamp().booleanValue());
        Integer smallIcon = notificationAndroidModel.getSmallIcon();
        if (smallIcon != null) {
            Integer smallIconLevel = notificationAndroidModel.getSmallIconLevel();
            if (smallIconLevel != null) {
                eVar.M(smallIcon.intValue(), smallIconLevel.intValue());
            } else {
                eVar.L(smallIcon.intValue());
            }
        }
        if (notificationAndroidModel.getSortKey() != null) {
            eVar.N(notificationAndroidModel.getSortKey());
        }
        if (notificationAndroidModel.getTicker() != null) {
            eVar.R(notificationAndroidModel.getTicker());
        }
        if (notificationAndroidModel.getTimeoutAfter() != null) {
            eVar.S(notificationAndroidModel.getTimeoutAfter().longValue());
        }
        eVar.T(notificationAndroidModel.getShowChronometer().booleanValue());
        long[] vibrationPattern = notificationAndroidModel.getVibrationPattern();
        if (vibrationPattern.length > 0) {
            eVar.U(vibrationPattern);
        }
        eVar.V(notificationAndroidModel.getVisibility());
        long timestamp = notificationAndroidModel.getTimestamp();
        if (timestamp > -1) {
            eVar.W(timestamp);
        }
        eVar.h(notificationAndroidModel.getAutoCancel().booleanValue());
        return eVar;
    }

    public static p d() {
        return f17110b.submit(new Callable() { // from class: c2.z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E0.A();
            }
        });
    }

    public static p e(final int i10) {
        r rVar = f17110b;
        return new h(rVar.submit(new Callable() { // from class: c2.x0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E0.z(i10);
            }
        })).a(new d() { // from class: c2.y0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f(i10, obj);
            }
        }, rVar);
    }

    public static /* synthetic */ p f(int i10, Object obj) {
        return (i10 == 2 || i10 == 0) ? new h(g0.b()).c(new mc.b() { // from class: c2.n0
            @Override // mc.b
            public final void a(Exception exc, Object obj2) {
                E0.u(exc, (Void) obj2);
            }
        }, f17110b) : j.c(null);
    }

    public static p g(int i10, List list, Object obj) {
        if (i10 != 1) {
            i.j(f.f32281a).m(list);
        }
        return j.c(null);
    }

    public static p h(final int i10, final List list, final String str) {
        r rVar = f17110b;
        return new h(rVar.submit(new Callable() { // from class: c2.A0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E0.p(list, i10, str);
            }
        })).a(new d() { // from class: c2.B0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.g(i10, list, obj);
            }
        }, rVar);
    }

    public static p l(final NotificationModel notificationModel) {
        final NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        Callable callable = new Callable() { // from class: c2.D0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E0.c(notificationAndroidModelA, notificationModel);
            }
        };
        d dVar = new d() { // from class: c2.j0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f17110b.submit(new Callable() { // from class: c2.p0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return E0.a(eVar, notificationAndroidModel);
                    }
                });
            }
        };
        d dVar2 = new d() { // from class: c2.k0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f17110b.submit(new Callable() { // from class: c2.q0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return E0.b(eVar, notificationAndroidModel, notificationModel);
                    }
                });
            }
        };
        d dVar3 = new d() { // from class: c2.l0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f17110b.submit(new Callable() { // from class: c2.o0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return E0.v(eVar, notificationAndroidModel, notificationModel);
                    }
                });
            }
        };
        d dVar4 = new d() { // from class: c2.m0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f17110b.submit(new Callable() { // from class: c2.r0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return E0.w(notificationAndroidModel, eVar);
                    }
                });
            }
        };
        r rVar = f17110b;
        return new h(rVar.submit(callable)).a(dVar, rVar).a(dVar3, rVar).a(dVar4, rVar).a(dVar2, rVar);
    }

    public static p m(final NotificationModel notificationModel, final Bundle bundle) {
        return f17110b.submit(new Callable() { // from class: c2.w0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return E0.q(bundle, notificationModel);
            }
        });
    }

    public static p n(NotificationModel notificationModel, Bundle bundle, l.e eVar) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("notifee.notification", notificationModel.toBundle());
        if (bundle != null) {
            bundle2.putBundle("notifee.trigger", bundle);
        }
        eVar.c(bundle2);
        Notification notificationD = eVar.d();
        int iIntValue = notificationModel.b().intValue();
        NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        if (notificationAndroidModelA.getLoopSound().booleanValue()) {
            notificationD.flags |= 4;
        }
        if (notificationAndroidModelA.getFlags() != null && notificationAndroidModelA.getFlags().length > 0) {
            for (int i10 : notificationAndroidModelA.getFlags()) {
                notificationD.flags = i10 | notificationD.flags;
            }
        }
        if (notificationAndroidModelA.getLightUpScreen().booleanValue()) {
            PowerManager powerManager = (PowerManager) f.f32281a.getSystemService("power");
            if (!powerManager.isInteractive()) {
                powerManager.newWakeLock(805306394, "Notifee:lock").acquire();
                powerManager.newWakeLock(1, "Notifee:cpuLock").acquire();
            }
        }
        if (notificationAndroidModelA.getAsForegroundService().booleanValue()) {
            Bundle bundle3 = notificationModel.toBundle();
            String str = ForegroundService.f16767a;
            Intent intent = new Intent(f.f32281a, (Class<?>) ForegroundService.class);
            intent.setAction("app.notifee.core.ForegroundService.START");
            intent.putExtra("hashCode", iIntValue);
            intent.putExtra("notification", notificationD);
            intent.putExtra("notificationBundle", bundle3);
            if (Build.VERSION.SDK_INT >= 26) {
                f.f32281a.startForegroundService(intent);
            } else {
                f.f32281a.startService(intent);
            }
        } else {
            androidx.core.app.p.i(f.f32281a).p(notificationAndroidModelA.getTag(), iIntValue, notificationD);
        }
        g.a(new NotificationEvent(3, notificationModel));
        return j.c(null);
    }

    public static p o(v vVar, androidx.work.b bVar, c.a aVar) {
        byte[] bArrJ;
        if (vVar == null || (bArrJ = vVar.f32304b) == null) {
            bArrJ = bVar.j("notification");
            if (bArrJ == null) {
                Logger.w("NotificationManager", "Attempted to handle doScheduledWork but no notification data was found.");
                aVar.b(androidx.work.c.a.c());
                return j.c(null);
            }
            Logger.w("NotificationManager", "The trigger notification was created using an older version, please consider recreating the notification.");
        }
        NotificationModel notificationModel = new NotificationModel(q.b(bArrJ));
        byte[] bArr = vVar.f32305c;
        return y(notificationModel, bArr != null ? q.b(bArr) : null);
    }

    public static Object p(List list, int i10, String str) {
        T1.v vVarH = T1.v.h(f.f32281a);
        androidx.core.app.p pVarI = androidx.core.app.p.i(f.f32281a);
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            String str2 = (String) it.next();
            Logger.i("NotificationManager", "Removing notification with id " + str2);
            if (i10 != 2) {
                if (str != null && str2.equals("0")) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(str2));
                    } catch (Exception unused) {
                        Logger.e("NotificationManager", "cancelAllNotificationsWithIds -> Failed to parse id as integer  " + str2);
                    }
                    if (numValueOf != null) {
                        pVarI.c(str, numValueOf.intValue());
                    }
                }
                pVarI.c(str, str2.hashCode());
            }
            if (i10 != 1) {
                Logger.i("NotificationManager", "Removing notification with id " + str2);
                vVarH.b("trigger:" + str2);
                vVarH.j();
                PendingIntent pendingIntentA = g0.a(str2);
                AlarmManager alarmManagerA = a.a();
                if (pendingIntentA != null) {
                    alarmManagerA.cancel(pendingIntentA);
                }
            }
        }
    }

    public static Void q(Bundle bundle, NotificationModel notificationModel) {
        int iA = q.a(bundle.get("type"));
        if (iA == 0) {
            p059e2.d dVar = new p059e2.d(bundle);
            String str = "trigger:" + notificationModel.c();
            long jRound = 0;
            if (dVar.f27566a.containsKey("timestamp")) {
                long jD = q.d(dVar.f27566a.get("timestamp"));
                if (jD > 0) {
                    jRound = Math.round((jD - System.currentTimeMillis()) / 1000);
                }
            }
            int i10 = dVar.f27567b;
            androidx.work.b.a aVarH = new androidx.work.b.a().h("workType", "app.notifee.core.NotificationManager.TRIGGER").h("id", notificationModel.c());
            Boolean bool = dVar.f27569d;
            i.j(f.f32281a);
            i.f27444b.n(new v(notificationModel.c(), q.c(notificationModel.toBundle()), q.c(bundle), bool));
            if (bool.booleanValue()) {
                g0.g(notificationModel, dVar);
            } else {
                T1.v vVarH = T1.v.h(f.f32281a);
                if (i10 == -1) {
                    m.a aVar = new m.a(Worker.class);
                    aVar.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar.a(str);
                    aVarH.h("workRequestType", "OneTime");
                    aVar.m(aVarH.a());
                    aVar.l(jRound, TimeUnit.SECONDS);
                    vVarH.f(str, e.REPLACE, (m) aVar.b());
                } else {
                    T1.p.a aVar2 = new T1.p.a(Worker.class, dVar.f27567b, dVar.f27568c);
                    aVar2.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar2.a(str);
                    aVar2.l(jRound, TimeUnit.SECONDS);
                    aVarH.h("workRequestType", "Periodic");
                    aVar2.m(aVarH.a());
                    vVarH.e(str, T1.d.UPDATE, (T1.p) aVar2.b());
                }
            }
        } else if (iA == 1) {
            String str2 = "trigger:" + notificationModel.c();
            T1.v vVarH2 = T1.v.h(f.f32281a);
            androidx.work.b.a aVarH2 = new androidx.work.b.a().h("workType", "app.notifee.core.NotificationManager.TRIGGER").h("workRequestType", "Periodic").h("id", notificationModel.c());
            i.j(f.f32281a);
            i.f27444b.n(new v(notificationModel.c(), q.c(notificationModel.toBundle()), q.c(bundle), Boolean.FALSE));
            long jA = bundle.containsKey("interval") ? q.a(bundle.get("interval")) : -1;
            TimeUnit timeUnitValueOf = TimeUnit.SECONDS;
            if (bundle.containsKey("timeUnit")) {
                String string = bundle.getString("timeUnit");
                try {
                    timeUnitValueOf = TimeUnit.valueOf(string);
                } catch (IllegalArgumentException e10) {
                    Logger.e("IntervalTriggerModel", "An error occurred whilst trying to convert interval time unit: " + string, (Exception) e10);
                }
            }
            T1.p.a aVar3 = new T1.p.a(Worker.class, jA, timeUnitValueOf);
            TimeUnit timeUnitValueOf2 = TimeUnit.SECONDS;
            if (bundle.containsKey("timeUnit")) {
                String string2 = bundle.getString("timeUnit");
                try {
                    timeUnitValueOf2 = TimeUnit.valueOf(string2);
                } catch (IllegalArgumentException e11) {
                    Logger.e("IntervalTriggerModel", "An error occurred whilst trying to convert interval time unit: " + string2, (Exception) e11);
                }
            }
            T1.p.a aVar4 = (T1.p.a) aVar3.l(jA, timeUnitValueOf2);
            aVar4.a("app.notifee.core.NotificationManager.TRIGGER");
            aVar4.a(str2);
            aVar4.m(aVarH2.a());
            vVarH2.e(str2, T1.d.UPDATE, (T1.p) aVar4.b());
        }
        g.a(new NotificationEvent(7, notificationModel));
        return null;
    }

    public static /* synthetic */ void r(final c.a aVar, final androidx.work.b bVar, final String str, Exception exc, p pVar) {
        if (exc == null) {
            new h(pVar).c(new mc.b() { // from class: c2.u0
                @Override // mc.b
                public final void a(Exception exc2, Object obj) {
                    E0.s(aVar, bVar, str, exc2, (Void) obj);
                }
            }, f17110b);
        } else {
            aVar.b(androidx.work.c.a.c());
            Logger.e("NotificationManager", "Failed to display notification", exc);
        }
    }

    public static void s(c.a aVar, androidx.work.b bVar, String str, Exception exc, Void r10) {
        aVar.b(androidx.work.c.a.c());
        if (exc != null) {
            Logger.e("NotificationManager", "Failed to display notification", exc);
            return;
        }
        String strN = bVar.n("workRequestType");
        if (strN == null || !strN.equals("OneTime")) {
            return;
        }
        i.j(f.f32281a).l(str);
    }

    public static void t(final androidx.work.b bVar, final c.a aVar) {
        final String strN = bVar.n("id");
        i iVar = new i(f.f32281a);
        d dVar = new d() { // from class: c2.s0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.f17110b.submit(new Callable() { // from class: c2.v0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return E0.o(vVar, bVar, aVar);
                    }
                });
            }
        };
        h hVar = new h(iVar.p(strN));
        r rVar = f17110b;
        hVar.a(dVar, rVar).c(new mc.b() { // from class: c2.t0
            @Override // mc.b
            public final void a(Exception exc, Object obj) {
                E0.r(aVar, bVar, strN, exc, (p) obj);
            }
        }, rVar);
    }

    public static void u(Exception exc, Void r10) {
        if (exc == null) {
            i.j(f.f32281a).k();
        }
    }

    public static l.e v(l.e eVar, NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) {
        Bitmap bitmap;
        ArrayList<NotificationAndroidActionModel> actions = notificationAndroidModel.getActions();
        if (actions != null) {
            for (NotificationAndroidActionModel notificationAndroidActionModel : actions) {
                PendingIntent pendingIntentA = (f.f32281a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) ? ReceiverService.a("app.notifee.core.ReceiverService.ACTION_PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle()) : o.a(notificationModel.b().intValue(), notificationAndroidActionModel.getPressAction().toBundle(), 2, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle());
                String icon = notificationAndroidActionModel.getIcon();
                if (icon != null) {
                    try {
                        bitmap = (Bitmap) mc.s.b(notificationAndroidActionModel.getIcon()).get(10L, TimeUnit.SECONDS);
                    } catch (TimeoutException e10) {
                        Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve an action icon: " + icon, (Exception) e10);
                        bitmap = null;
                    } catch (Exception e11) {
                        Logger.e("NotificationManager", "An error occurred whilst trying to retrieve an action icon: " + icon, e11);
                        bitmap = null;
                    }
                } else {
                    bitmap = null;
                }
                l.a.C0234a c0234a = new l.a.C0234a(bitmap != null ? IconCompat.b(bitmap) : null, b.a(notificationAndroidActionModel.getTitle(), 0), pendingIntentA);
                u remoteInput = notificationAndroidActionModel.getRemoteInput(c0234a);
                if (remoteInput != null) {
                    c0234a.a(remoteInput);
                }
                eVar.b(c0234a.b());
            }
        }
        return eVar;
    }

    public static /* synthetic */ l.e w(NotificationAndroidModel notificationAndroidModel, l.e eVar) {
        p styleTask;
        l.i iVar;
        NotificationAndroidStyleModel style = notificationAndroidModel.getStyle();
        if (style != null && (styleTask = style.getStyleTask(f17110b)) != null && (iVar = (l.i) styleTask.get()) != null) {
            eVar.P(iVar);
        }
        return eVar;
    }

    public static p y(final NotificationModel notificationModel, final Bundle bundle) {
        return new h(l(notificationModel)).a(new d() { // from class: c2.C0
            @Override // com.google.common.util.concurrent.d
            public final p apply(Object obj) {
                return E0.n(notificationModel, bundle, (l.e) obj);
            }
        }, f17109a);
    }

    public static Object z(int i10) {
        androidx.core.app.p pVarI = androidx.core.app.p.i(f.f32281a);
        if (i10 == 1 || i10 == 0) {
            pVarI.d();
        }
        if (i10 != 2 && i10 != 0) {
            return null;
        }
        T1.v vVarH = T1.v.h(f.f32281a);
        vVarH.a("app.notifee.core.NotificationManager.TRIGGER");
        vVarH.j();
        return null;
    }
}
