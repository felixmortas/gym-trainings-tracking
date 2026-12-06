package fit.epilog.app;

import android.content.Context;
import android.util.Log;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.facebook.react.jstasks.HeadlessJsTaskEventListener;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogSyncFlushWorker extends Worker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f28126i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicBoolean f28127j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicBoolean f28128k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile CountDownLatch f28129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f28130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile p293vb.q f28131h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return EpilogSyncFlushWorker.f28127j.get() && EpilogSyncFlushWorker.f28128k.compareAndSet(false, true);
        }

        private a() {
        }
    }

    public static final class b implements HeadlessJsTaskEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.H f28132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HeadlessJsTaskContext f28133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f28134c;

        b(kotlin.jvm.internal.H h10, HeadlessJsTaskContext headlessJsTaskContext, CountDownLatch countDownLatch) {
            this.f28132a = h10;
            this.f28133b = headlessJsTaskContext;
            this.f28134c = countDownLatch;
        }

        @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
        public void onHeadlessJsTaskFinish(int i10) {
            if (i10 == this.f28132a.f30992a) {
                this.f28133b.removeTaskEventListener(this);
                this.f28134c.countDown();
            }
        }

        @Override // com.facebook.react.jstasks.HeadlessJsTaskEventListener
        public void onHeadlessJsTaskStart(int i10) {
        }
    }

    public static final class c implements ReactInstanceEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ H f28135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EpilogSyncFlushWorker f28136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f28137c;

        c(H h10, EpilogSyncFlushWorker epilogSyncFlushWorker, Function1 function1) {
            this.f28135a = h10;
            this.f28136b = epilogSyncFlushWorker;
            this.f28137c = function1;
        }

        @Override // com.facebook.react.ReactInstanceEventListener
        public void onReactContextInitialized(ReactContext context) {
            kotlin.jvm.internal.q.g(context, "context");
            this.f28135a.c().invoke(this);
            this.f28136b.f28131h = null;
            this.f28137c.invoke(context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogSyncFlushWorker(Context context, WorkerParameters params) {
        super(context, params);
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(params, "params");
        this.f28130g = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(EpilogSyncFlushWorker epilogSyncFlushWorker, String str, CountDownLatch countDownLatch) {
        epilogSyncFlushWorker.C(str, countDownLatch);
    }

    private final void B(ReactContext reactContext, String str, CountDownLatch countDownLatch) {
        HeadlessJsTaskContext headlessJsTaskContext = HeadlessJsTaskContext.getInstance(reactContext);
        kotlin.jvm.internal.H h10 = new kotlin.jvm.internal.H();
        h10.f30992a = -1;
        b bVar = new b(h10, headlessJsTaskContext, countDownLatch);
        try {
            headlessJsTaskContext.addTaskEventListener(bVar);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("runId", str);
            p293vb.H h11 = p293vb.H.f36859a;
            h10.f30992a = headlessJsTaskContext.startTask(new HeadlessJsTaskConfig("EpilogSyncQueueFlush", writableMapCreateMap, 170000L, true));
        } catch (Exception e10) {
            Log.e("EpilogSyncFlushWorker", "Could not start the headless task", e10);
            headlessJsTaskContext.removeTaskEventListener(bVar);
            countDownLatch.countDown();
        }
    }

    private final void C(final String str, final CountDownLatch countDownLatch) {
        try {
            Object objB = b();
            ReactApplication reactApplication = objB instanceof ReactApplication ? (ReactApplication) objB : null;
            if (reactApplication == null) {
                countDownLatch.countDown();
                return;
            }
            H hE = H.f28140e.e(reactApplication);
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Function1 function1 = new Function1() { // from class: fit.epilog.app.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EpilogSyncFlushWorker.D(this.f28187a, atomicBoolean, str, countDownLatch, (ReactContext) obj);
                }
            };
            c cVar = new c(hE, this, function1);
            if (this.f28130g.get()) {
                hE.a().invoke(cVar);
                this.f28131h = p293vb.w.a(hE, cVar);
                ReactContext reactContext = (ReactContext) hE.b().invoke();
                if (reactContext == null || !reactContext.hasActiveReactInstance()) {
                    hE.d().invoke();
                    return;
                }
                hE.c().invoke(cVar);
                this.f28131h = null;
                function1.invoke(reactContext);
            }
        } catch (Exception e10) {
            Log.e("EpilogSyncFlushWorker", "Could not start the React context", e10);
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p293vb.H D(EpilogSyncFlushWorker epilogSyncFlushWorker, AtomicBoolean atomicBoolean, String str, CountDownLatch countDownLatch, ReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        if (epilogSyncFlushWorker.f28130g.get() && atomicBoolean.compareAndSet(false, true)) {
            epilogSyncFlushWorker.B(context, str, countDownLatch);
        }
        return p293vb.H.f36859a;
    }

    private final void y() {
        final p293vb.q qVar = this.f28131h;
        if (qVar == null) {
            return;
        }
        this.f28131h = null;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.x
            @Override // java.lang.Runnable
            public final void run() {
                EpilogSyncFlushWorker.z(qVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(p293vb.q qVar) {
        ((H) qVar.c()).c().invoke(qVar.d());
    }

    @Override // androidx.work.c
    public void m() {
        this.f28130g.set(false);
        CountDownLatch countDownLatch = this.f28129f;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        y();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:7:0x0023, B:9:0x0059, B:12:0x0077, B:14:0x007f, B:21:0x0093, B:29:0x00ad, B:24:0x009c, B:27:0x00a5, B:30:0x00b7), top: B:35:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:7:0x0023, B:9:0x0059, B:12:0x0077, B:14:0x007f, B:21:0x0093, B:29:0x00ad, B:24:0x009c, B:27:0x00a5, B:30:0x00b7), top: B:35:0x0023 }] */
    @Override // androidx.work.Worker
    public androidx.work.c.a q() {
        androidx.work.c.a aVarB;
        if (h() >= 10) {
            androidx.work.c.a aVarA = androidx.work.c.a.a();
            kotlin.jvm.internal.q.f(aVarA, "failure(...)");
            return aVarA;
        }
        f28128k.set(false);
        f28127j.set(true);
        this.f28130g.set(true);
        try {
            final String str = f() + "-" + h();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f28129f = countDownLatch;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.y
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogSyncFlushWorker.A(this.f28184a, str, countDownLatch);
                }
            });
            if (!countDownLatch.await(240000L, TimeUnit.MILLISECONDS)) {
                Log.w("EpilogSyncFlushWorker", "Headless task " + str + " did not finish in time");
            }
            String strA = EpilogBackgroundSyncModule.Companion.a(str);
            if (strA == null) {
                aVarB = androidx.work.c.a.b();
                kotlin.jvm.internal.q.f(aVarB, "retry(...)");
            } else {
                int iHashCode = strA.hashCode();
                if (iHashCode != 3089282) {
                    if (iHashCode != 3227604) {
                        if (iHashCode == 1034103329 && strA.equals("no-account")) {
                            aVarB = androidx.work.c.a.c();
                            kotlin.jvm.internal.q.f(aVarB, "success(...)");
                        } else {
                            aVarB = androidx.work.c.a.b();
                            kotlin.jvm.internal.q.f(aVarB, "retry(...)");
                        }
                    } else if (strA.equals("idle")) {
                        aVarB = androidx.work.c.a.c();
                        kotlin.jvm.internal.q.f(aVarB, "success(...)");
                    } else {
                        aVarB = androidx.work.c.a.b();
                        kotlin.jvm.internal.q.f(aVarB, "retry(...)");
                    }
                } else if (strA.equals("done")) {
                    aVarB = androidx.work.c.a.c();
                    kotlin.jvm.internal.q.f(aVarB, "success(...)");
                } else {
                    aVarB = androidx.work.c.a.b();
                    kotlin.jvm.internal.q.f(aVarB, "retry(...)");
                }
            }
            this.f28130g.set(false);
            y();
            return aVarB;
        } finally {
            this.f28130g.set(false);
            y();
            f28127j.set(false);
        }
    }
}
