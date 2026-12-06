package com.onesignal.core.internal.application.impl;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.onesignal.common.AndroidUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements L7.f, Application.ActivityLifecycleCallbacks, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f23807m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile c f23808n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.common.events.b f23809a = new com.onesignal.common.events.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.common.events.b f23810b = new com.onesignal.common.events.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.common.events.b f23811c = new com.onesignal.common.events.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private L7.b f23812d = L7.b.APP_CLOSE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f23813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f23814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f23818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f23820l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            c cVar;
            c cVar2 = c.f23808n;
            if (cVar2 != null) {
                return cVar2;
            }
            synchronized (this) {
                cVar = c.f23808n;
                if (cVar == null) {
                    cVar = new c();
                    c.f23808n = cVar;
                }
            }
            return cVar;
        }

        public final c b() {
            return c.f23808n;
        }

        private a() {
        }
    }

    public static final class b implements ComponentCallbacks {
        b() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            q.g(newConfig, "newConfig");
            if (c.this.b() != null) {
                AndroidUtils androidUtils = AndroidUtils.f23642a;
                Activity activityB = c.this.b();
                q.d(activityB);
                if (androidUtils.m(activityB, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH)) {
                    c cVar = c.this;
                    int i10 = newConfig.orientation;
                    Activity activityB2 = cVar.b();
                    q.d(activityB2);
                    cVar.x(i10, activityB2);
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.application.impl.c$c, reason: collision with other inner class name */
    static final class C0398c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23822a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0398c(Activity activity) {
            super(1);
            this.f23822a = activity;
        }

        public final void a(L7.d it) {
            q.g(it, "it");
            it.a(this.f23822a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.d) obj);
            return H.f36859a;
        }
    }

    public static final class d extends L7.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f23824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f23825c;

        d(Runnable runnable, c cVar) {
            this.f23824b = runnable;
            this.f23825c = cVar;
        }

        @Override // L7.a, L7.d
        public void a(Activity currentActivity) {
            q.g(currentActivity, "currentActivity");
            c.this.i(this);
            if (AndroidUtils.f23642a.p(currentActivity)) {
                this.f23824b.run();
            } else {
                this.f23825c.r(currentActivity, this.f23824b);
            }
        }
    }

    static final class e extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f23826a = new e();

        e() {
            super(1);
        }

        public final void a(L7.e it) {
            q.g(it, "it");
            it.v(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.e) obj);
            return H.f36859a;
        }
    }

    static final class f extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f23827a = new f();

        f() {
            super(1);
        }

        public final void a(L7.e it) {
            q.g(it, "it");
            it.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.e) obj);
            return H.f36859a;
        }
    }

    static final class g extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23828a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Activity activity) {
            super(1);
            this.f23828a = activity;
        }

        public final void a(L7.d it) {
            q.g(it, "it");
            it.onActivityStopped(this.f23828a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.d) obj);
            return H.f36859a;
        }
    }

    static final class h extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f23829a = new h();

        h() {
            super(1);
        }

        public final void a(com.onesignal.core.internal.application.impl.d it) {
            q.g(it, "it");
            it.a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.core.internal.application.impl.d) obj);
            return H.f36859a;
        }
    }

    static final class i extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23830a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Activity activity) {
            super(1);
            this.f23830a = activity;
        }

        public final void a(L7.d it) {
            q.g(it, "it");
            it.onActivityStopped(this.f23830a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.d) obj);
            return H.f36859a;
        }
    }

    static final class j extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23831a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Activity activity) {
            super(1);
            this.f23831a = activity;
        }

        public final void a(L7.d it) {
            q.g(it, "it");
            it.a(this.f23831a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((L7.d) obj);
            return H.f36859a;
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f23832a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23834c;

        k(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23832a = obj;
            this.f23834c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.c(this);
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f23838d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f23840f;

        l(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23838d = obj;
            this.f23840f |= androidx.customview.widget.a.INVALID_ID;
            return c.this.h(this);
        }
    }

    public static final class m extends I.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ I f23841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.common.threading.d f23842b;

        m(I i10, com.onesignal.common.threading.d dVar) {
            this.f23841a = i10;
            this.f23842b = dVar;
        }

        @Override // androidx.fragment.app.I.k
        public void onFragmentDetached(I fm, Fragment fragmentDetached) throws Exception {
            q.g(fm, "fm");
            q.g(fragmentDetached, "fragmentDetached");
            super.onFragmentDetached(fm, fragmentDetached);
            if (fragmentDetached instanceof DialogInterfaceOnCancelListenerC1186o) {
                this.f23841a.z1(this);
                this.f23842b.b();
            }
        }
    }

    public static final class n implements com.onesignal.core.internal.application.impl.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.common.threading.d f23844b;

        n(com.onesignal.common.threading.d dVar) {
            this.f23844b = dVar;
        }

        @Override // com.onesignal.core.internal.application.impl.d
        public void a() throws Exception {
            if (com.onesignal.common.b.f23646a.c(new WeakReference(c.this.b()))) {
                return;
            }
            this.f23844b.b();
        }
    }

    public c() {
        Set setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        q.f(setSynchronizedSet, "synchronizedSet(...)");
        this.f23818j = setSynchronizedSet;
        this.f23820l = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(com.onesignal.common.threading.d waiter) throws Exception {
        q.g(waiter, "$waiter");
        waiter.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(c self, Runnable runnable, c this$0) {
        q.g(self, "$self");
        q.g(runnable, "$runnable");
        q.g(this$0, "this$0");
        self.k(self.new d(runnable, this$0));
    }

    private final void t(Activity activity, boolean z10) {
        if (this.f23818j.remove(activity)) {
            int i10 = this.f23816h - 1;
            this.f23816h = i10;
            if (i10 <= 0) {
                this.f23816h = 0;
                if (z10 && b() == null) {
                    y(z10);
                    return;
                } else {
                    A(null);
                    w();
                    return;
                }
            }
        }
        y(z10);
    }

    private final boolean u() {
        return !a() || this.f23815g;
    }

    private final void v() {
        if (!u()) {
            com.onesignal.debug.internal.logging.a.d("ApplicationService.handleFocus: application never lost focus", null, 2, null);
            return;
        }
        com.onesignal.debug.internal.logging.a.d("ApplicationService.handleFocus: application is now in focus, nextResumeIsFirstActivity=" + this.f23815g, null, 2, null);
        this.f23815g = false;
        if (f() != L7.b.NOTIFICATION_CLICK) {
            d(L7.b.APP_OPEN);
        }
        this.f23810b.d(e.f23826a);
    }

    private final void w() {
        if (!a()) {
            com.onesignal.debug.internal.logging.a.d("ApplicationService.handleLostFocus: application already out of focus", null, 2, null);
            return;
        }
        com.onesignal.debug.internal.logging.a.d("ApplicationService.handleLostFocus: application is now out of focus", null, 2, null);
        d(L7.b.APP_CLOSE);
        this.f23810b.d(f.f23827a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i10, Activity activity) {
        if (i10 == 1) {
            com.onesignal.debug.internal.logging.a.d("ApplicationService.onOrientationChanged: Configuration Orientation Change: PORTRAIT (" + i10 + ") on activity: " + activity, null, 2, null);
        } else if (i10 == 2) {
            com.onesignal.debug.internal.logging.a.d("ApplicationService.onOrientationChanged: Configuration Orientation Change: LANDSCAPE (" + i10 + ") on activity: " + activity, null, 2, null);
        }
        w();
        this.f23809a.d(new i(activity));
        this.f23809a.d(new j(activity));
        activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
        v();
    }

    private final void y(boolean z10) {
        if (z10 && b() == null && f() == L7.b.NOTIFICATION_CLICK) {
            d(L7.b.APP_CLOSE);
        }
    }

    private final void z(Context context) {
        boolean z10 = context instanceof Activity;
        boolean z11 = b() == null;
        if (z11 && !z10) {
            this.f23815g = true;
            d(L7.b.APP_CLOSE);
            return;
        }
        d(L7.b.APP_OPEN);
        if (z11 && z10) {
            q.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            A(activity);
            this.f23818j.add(activity);
            this.f23816h = 1;
            this.f23815g = false;
        }
    }

    public void A(Activity activity) {
        this.f23814f = activity;
        com.onesignal.debug.internal.logging.a.d("ApplicationService: current activity=" + b(), null, 2, null);
        if (activity != null) {
            this.f23809a.d(new C0398c(activity));
            try {
                activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
            } catch (RuntimeException e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void B(Context context) {
        q.g(context, "context");
        boolean z10 = this.f23819k;
        this.f23813e = context;
        Context applicationContext = context.getApplicationContext();
        q.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        q((Application) applicationContext);
        if (!z10) {
            z(context);
        }
        com.onesignal.debug.internal.logging.a.d("ApplicationService.init: entryState=" + f(), null, 2, null);
    }

    @Override // L7.f
    public boolean a() {
        return f().c() || f().e();
    }

    @Override // L7.f
    public Activity b() {
        return this.f23814f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // L7.f
    public Object c(Ab.d dVar) {
        k kVar;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i10 = kVar.f23834c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                kVar.f23834c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                kVar = new k(dVar);
            }
        } else {
            kVar = new k(dVar);
        }
        Object obj = kVar.f23832a;
        Object objE = Bb.b.e();
        int i11 = kVar.f23834c;
        if (i11 == 0) {
            s.b(obj);
            Activity activityB = b();
            if (activityB == null) {
                return kotlin.coroutines.jvm.internal.b.a(false);
            }
            final com.onesignal.common.threading.d dVar2 = new com.onesignal.common.threading.d();
            r(activityB, new Runnable() { // from class: com.onesignal.core.internal.application.impl.a
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    c.C(dVar2);
                }
            });
            kVar.f23834c = 1;
            if (dVar2.a(kVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(true);
    }

    @Override // L7.f
    public void d(L7.b bVar) {
        q.g(bVar, "<set-?>");
        this.f23812d = bVar;
    }

    @Override // L7.f
    public void e(L7.e handler) {
        q.g(handler, "handler");
        this.f23810b.k(handler);
    }

    @Override // L7.f
    public L7.b f() {
        return this.f23812d;
    }

    @Override // L7.f
    public Context g() {
        Context context = this.f23813e;
        q.d(context);
        return context;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e A[Catch: NoClassDefFoundError -> 0x00e3, TryCatch #0 {NoClassDefFoundError -> 0x00e3, blocks: (B:37:0x009a, B:39:0x009e, B:41:0x00bb, B:43:0x00c1, B:45:0x00c5), top: B:63:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (Tb.U.a(100, r0) == r1) goto L58;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0091 -> B:22:0x005d). Please report as a decompilation issue!!! */
    @Override // L7.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(Ab.d r13) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.application.impl.c.h(Ab.d):java.lang.Object");
    }

    @Override // L7.f
    public void i(L7.d handler) {
        q.g(handler, "handler");
        this.f23809a.k(handler);
    }

    @Override // L7.f
    public void j(L7.e handler) {
        q.g(handler, "handler");
        this.f23810b.B(handler);
        if (b() != null) {
            handler.v(true);
        }
    }

    @Override // L7.f
    public void k(L7.d handler) {
        q.g(handler, "handler");
        this.f23809a.B(handler);
        if (b() != null) {
            Activity activityB = b();
            q.d(activityB);
            handler.a(activityB);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityCreated(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityDestroyed(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityPaused(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityResumed(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
        if (activity instanceof L7.g) {
            return;
        }
        if (!q.b(b(), activity)) {
            A(activity);
        }
        if (!u() || this.f23817i) {
            return;
        }
        this.f23818j.clear();
        this.f23818j.add(activity);
        this.f23816h = 1;
        v();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity p10, Bundle p11) {
        q.g(p10, "p0");
        q.g(p11, "p1");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityStarted(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
        if (q.b(b(), activity) && this.f23818j.contains(activity)) {
            return;
        }
        boolean z10 = activity instanceof L7.g;
        boolean z11 = this.f23817i;
        if (!z10 && b() == null && !z11) {
            this.f23815g = true;
        }
        if (!z10 && !q.b(b(), activity)) {
            A(activity);
        }
        boolean zAdd = this.f23818j.add(activity);
        if (!z10 && u() && !this.f23817i) {
            this.f23818j.clear();
            this.f23818j.add(activity);
            this.f23816h = 1;
            v();
            return;
        }
        if (!z10 && z11) {
            this.f23817i = false;
        } else if (zAdd) {
            this.f23816h++;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d("ApplicationService.onActivityStopped(" + this.f23816h + ',' + f() + "): " + activity, null, 2, null);
        boolean z10 = activity instanceof L7.g;
        if (!z10) {
            this.f23817i = activity.isChangingConfigurations();
        }
        if (z10 || !this.f23817i) {
            t(activity, z10);
        }
        this.f23809a.d(new g(activity));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f23811c.d(h.f23829a);
    }

    public final void q(Application application) {
        q.g(application, "application");
        if (this.f23819k) {
            return;
        }
        this.f23819k = true;
        if (this.f23813e == null) {
            this.f23813e = application;
        }
        application.registerActivityLifecycleCallbacks(this);
        application.registerComponentCallbacks(this.f23820l);
    }

    public final void r(Activity activity, final Runnable runnable) {
        q.g(activity, "activity");
        q.g(runnable, "runnable");
        Objects.toString(runnable);
        activity.getWindow().getDecorView().post(new Runnable() { // from class: com.onesignal.core.internal.application.impl.b
            @Override // java.lang.Runnable
            public final void run() {
                c.s(this.f23804a, runnable, this);
            }
        });
    }
}
