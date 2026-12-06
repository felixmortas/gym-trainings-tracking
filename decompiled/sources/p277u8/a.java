package p277u8;

import L7.f;
import android.content.Context;
import android.os.Bundle;
import com.onesignal.core.internal.config.b;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p264t8.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0636a f36220i = new C0636a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Class f36221j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f36222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f36223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X7.a f36224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicLong f36225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicLong f36226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f36227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f36228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f36229h;

    /* JADX INFO: renamed from: u8.a$a, reason: collision with other inner class name */
    public static final class C0636a {
        public /* synthetic */ C0636a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method d(Class cls) {
            try {
                q.d(cls);
                return cls.getMethod("getInstance", Context.class);
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method e(Class cls) {
            try {
                q.d(cls);
                return cls.getMethod("logEvent", String.class, Bundle.class);
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public final boolean c() {
            try {
                a.f36221j = Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                return true;
            } catch (ClassNotFoundException unused) {
                return false;
            }
        }

        private C0636a() {
        }
    }

    public a(f _applicationService, b _configModelStore, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_configModelStore, "_configModelStore");
        q.g(_time, "_time");
        this.f36222a = _applicationService;
        this.f36223b = _configModelStore;
        this.f36224c = _time;
    }

    private final Object d() {
        if (this.f36229h == null) {
            Method methodD = f36220i.d(f36221j);
            try {
                q.d(methodD);
                this.f36229h = methodD.invoke(null, this.f36222a.g());
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return this.f36229h;
    }

    private final boolean e() {
        return ((com.onesignal.core.internal.config.a) this.f36223b.a()).getFirebaseAnalytics();
    }

    @Override // p264t8.a
    public void a(String notificationId, String campaign) {
        q.g(notificationId, "notificationId");
        q.g(campaign, "campaign");
        if (e()) {
            try {
                Object objD = d();
                Method methodE = f36220i.e(f36221j);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", notificationId);
                bundle.putString("campaign", campaign);
                q.d(methodE);
                methodE.invoke(objD, "os_notification_received", bundle);
                if (this.f36225d == null) {
                    this.f36225d = new AtomicLong();
                }
                AtomicLong atomicLong = this.f36225d;
                q.d(atomicLong);
                atomicLong.set(this.f36224c.getCurrentTimeMillis());
                this.f36227f = notificationId;
                this.f36228g = campaign;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // p264t8.a
    public void b(String notificationId, String campaign) {
        q.g(notificationId, "notificationId");
        q.g(campaign, "campaign");
        if (e()) {
            if (this.f36226e == null) {
                this.f36226e = new AtomicLong();
            }
            AtomicLong atomicLong = this.f36226e;
            q.d(atomicLong);
            atomicLong.set(this.f36224c.getCurrentTimeMillis());
            try {
                Object objD = d();
                Method methodE = f36220i.e(f36221j);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", notificationId);
                bundle.putString("campaign", campaign);
                q.d(methodE);
                methodE.invoke(objD, "os_notification_opened", bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
