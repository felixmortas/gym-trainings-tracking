package io.invertase.notifee;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import app.notifee.core.EventSubscriber;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.facebook.react.jstasks.HeadlessJsTaskEventListener;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.invertase.notifee.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2065b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f29809f = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f29810a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f29811b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f29812c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f29813d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f29814e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: io.invertase.notifee.b$a */
    class a implements HeadlessJsTaskEventListener {
        a() {
        }

        @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
        public void onHeadlessJsTaskFinish(int i10) {
            e eVar;
            synchronized (C2065b.this.f29810a) {
                try {
                    if (C2065b.this.f29810a.isEmpty()) {
                        return;
                    }
                    Iterator it = C2065b.this.f29810a.iterator();
                    do {
                        if (!it.hasNext()) {
                            eVar = null;
                            break;
                        }
                        eVar = (e) it.next();
                    } while (eVar.c() != i10);
                    if (eVar != null) {
                        Log.d("NotifeeHeadlessJS", "taskId: " + eVar.e());
                        C2065b.this.f29810a.remove(eVar);
                        if (eVar.b() != null) {
                            eVar.b().call();
                        }
                    } else {
                        Log.w("NotifeeHeadlessJS", "Failed to find taskId: " + i10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
        public void onHeadlessJsTaskStart(int i10) {
        }
    }

    /* JADX INFO: renamed from: io.invertase.notifee.b$b, reason: collision with other inner class name */
    class C0561b implements ReactInstanceEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f29816a;

        C0561b(Object obj) {
            this.f29816a = obj;
        }

        @Override // com.facebook.react.ReactInstanceEventListener
        public void onReactContextInitialized(ReactContext reactContext) {
            C2065b.this.f29811b.set(true);
            C2065b.this.f(reactContext);
            try {
                this.f29816a.getClass().getMethod("removeReactInstanceEventListener", ReactInstanceEventListener.class).invoke(this.f29816a, this);
            } catch (Exception e10) {
                Log.e("NotifeeHeadlessJS", "reflection error A: " + e10, e10);
            }
        }
    }

    /* JADX INFO: renamed from: io.invertase.notifee.b$c */
    class c implements ReactInstanceEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ReactInstanceManager f29818a;

        c(ReactInstanceManager reactInstanceManager) {
            this.f29818a = reactInstanceManager;
        }

        @Override // com.facebook.react.ReactInstanceEventListener
        public void onReactContextInitialized(ReactContext reactContext) {
            C2065b.this.f29811b.set(true);
            C2065b.this.f(reactContext);
            this.f29818a.removeReactInstanceEventListener(this);
        }
    }

    /* JADX INFO: renamed from: io.invertase.notifee.b$d */
    public interface d {
        void call();
    }

    /* JADX INFO: renamed from: io.invertase.notifee.b$e */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f29821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f29822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f29823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f29824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WritableMap f29825f;

        public e(String str, long j10, WritableMap writableMap, d dVar) {
            this.f29820a = str;
            this.f29821b = j10;
            this.f29822c = dVar;
            int iG = C2065b.g();
            this.f29823d = iG;
            writableMap.putInt("taskId", iG);
            this.f29825f = writableMap;
        }

        public d b() {
            return this.f29822c;
        }

        public int c() {
            return this.f29824e;
        }

        public HeadlessJsTaskConfig d() {
            return new HeadlessJsTaskConfig(this.f29820a, this.f29825f, this.f29821b, true);
        }

        public int e() {
            return this.f29823d;
        }

        public void f(int i10) {
            this.f29824e = i10;
        }
    }

    private void e(Context context) {
        ReactContext reactContextH = h(context);
        if (reactContextH != null && !this.f29813d.get()) {
            this.f29811b.set(true);
            f(reactContextH);
            return;
        }
        if (this.f29813d.compareAndSet(false, true)) {
            Log.d("NotifeeHeadlessJS", "initialize ReactContext");
            Object objI = i(context);
            if (!l()) {
                ReactInstanceManager reactInstanceManager = j(context).getReactInstanceManager();
                reactInstanceManager.addReactInstanceEventListener(new c(reactInstanceManager));
                reactInstanceManager.createReactContextInBackground();
                return;
            }
            try {
                objI.getClass().getMethod("addReactInstanceEventListener", ReactInstanceEventListener.class).invoke(objI, new C0561b(objI));
                objI.getClass().getMethod(ViewProps.START, new Class[0]).invoke(objI, new Object[0]);
            } catch (Exception e10) {
                Log.e("NotifeeHeadlessJS", "reflection error ReactHost start: " + e10.getMessage(), e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final ReactContext reactContext) {
        if (this.f29812c.compareAndSet(false, true)) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: io.invertase.notifee.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29807a.m(reactContext);
                }
            }, 500L);
        }
    }

    static synchronized int g() {
        return f29809f.incrementAndGet();
    }

    public static ReactContext h(Context context) {
        if (l()) {
            Object objI = i(context);
            p273u4.a.d(objI, "getReactHost() is null in New Architecture");
            try {
                return (ReactContext) objI.getClass().getMethod("getCurrentReactContext", new Class[0]).invoke(objI, new Object[0]);
            } catch (Exception e10) {
                Log.e("NotifeeHeadlessJS", "Reflection error getCurrentReactContext: " + e10.getMessage(), e10);
            }
        }
        return j(context).getReactInstanceManager().getCurrentReactContext();
    }

    public static Object i(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            return applicationContext.getClass().getMethod("getReactHost", new Class[0]).invoke(applicationContext, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static ReactNativeHost j(Context context) {
        return ((ReactApplication) context.getApplicationContext()).getReactNativeHost();
    }

    private synchronized void k(ReactContext reactContext, e eVar) {
        try {
            if (eVar.f29824e > 0) {
                Log.w("NotifeeHeadlessJS", "Task already invoked <IGNORED>: " + this);
                return;
            }
            HeadlessJsTaskContext headlessJsTaskContext = HeadlessJsTaskContext.getInstance(reactContext);
            try {
                if (this.f29814e.compareAndSet(false, true)) {
                    headlessJsTaskContext.addTaskEventListener(new a());
                }
                int iStartTask = headlessJsTaskContext.startTask(eVar.d());
                eVar.f(iStartTask);
                Log.d("NotifeeHeadlessJS", "taskId: " + iStartTask);
            } catch (IllegalStateException e10) {
                Log.e("NotifeeHeadlessJS", e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean l() {
        try {
            DefaultNewArchitectureEntryPoint defaultNewArchitectureEntryPoint = DefaultNewArchitectureEntryPoint.INSTANCE;
            return DefaultNewArchitectureEntryPoint.class.getMethod("getBridgelessEnabled", new Class[0]).invoke(null, new Object[0]) == Boolean.TRUE;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(ReactContext reactContext) {
        synchronized (this.f29810a) {
            try {
                Iterator it = this.f29810a.iterator();
                while (it.hasNext()) {
                    k(reactContext, (e) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(int i10) {
        e eVar;
        if (!this.f29811b.get()) {
            Log.w("NotifeeHeadlessJS", i10 + " found no ReactContext");
            return;
        }
        ReactContext reactContextH = h(EventSubscriber.getContext());
        if (reactContextH == null) {
            Log.w("NotifeeHeadlessJS", "Failed to finishHeadlessTask: " + i10 + " -- HeadlessTask onFinishHeadlessTask failed to find a ReactContext.  This is unexpected");
            return;
        }
        synchronized (this.f29810a) {
            try {
                Iterator it = this.f29810a.iterator();
                do {
                    if (!it.hasNext()) {
                        eVar = null;
                        break;
                    }
                    eVar = (e) it.next();
                } while (eVar.e() != i10);
                if (eVar != null) {
                    HeadlessJsTaskContext.getInstance(reactContextH).lambda$scheduleTaskTimeout$0(eVar.c());
                } else {
                    Log.w("NotifeeHeadlessJS", "Failed to find task: " + i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(Context context, e eVar) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.f29810a) {
            this.f29810a.add(eVar);
        }
        if (this.f29811b.get()) {
            k(h(context), eVar);
        } else {
            e(context);
        }
    }

    public void p() {
        Iterator it = this.f29810a.iterator();
        while (it.hasNext()) {
            n(((e) it.next()).e());
        }
    }
}
