package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import p306wb.C2391h;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f10567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L.a f10568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2391h f10569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private F f10570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f10571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f10572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10574h;

    private final class LifecycleOnBackPressedCancellable implements InterfaceC1207k, InterfaceC1058c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1203g f10575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final F f10576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InterfaceC1058c f10577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f10578d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, AbstractC1203g lifecycle, F onBackPressedCallback) {
            kotlin.jvm.internal.q.g(lifecycle, "lifecycle");
            kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
            this.f10578d = onBackPressedDispatcher;
            this.f10575a = lifecycle;
            this.f10576b = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.lifecycle.InterfaceC1207k
        public void a(InterfaceC1211o source, AbstractC1203g.a event) {
            kotlin.jvm.internal.q.g(source, "source");
            kotlin.jvm.internal.q.g(event, "event");
            if (event == AbstractC1203g.a.ON_START) {
                this.f10577c = this.f10578d.i(this.f10576b);
                return;
            }
            if (event != AbstractC1203g.a.ON_STOP) {
                if (event == AbstractC1203g.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC1058c interfaceC1058c = this.f10577c;
                if (interfaceC1058c != null) {
                    interfaceC1058c.cancel();
                }
            }
        }

        @Override // androidx.activity.InterfaceC1058c
        public void cancel() {
            this.f10575a.d(this);
            this.f10576b.i(this);
            InterfaceC1058c interfaceC1058c = this.f10577c;
            if (interfaceC1058c != null) {
                interfaceC1058c.cancel();
            }
            this.f10577c = null;
        }
    }

    static final class a extends kotlin.jvm.internal.r implements Function1 {
        a() {
            super(1);
        }

        public final void a(C1057b backEvent) {
            kotlin.jvm.internal.q.g(backEvent, "backEvent");
            OnBackPressedDispatcher.this.m(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C1057b) obj);
            return p293vb.H.f36859a;
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {
        b() {
            super(1);
        }

        public final void a(C1057b backEvent) {
            kotlin.jvm.internal.q.g(backEvent, "backEvent");
            OnBackPressedDispatcher.this.l(backEvent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C1057b) obj);
            return p293vb.H.f36859a;
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m3invoke();
            return p293vb.H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m3invoke() {
            OnBackPressedDispatcher.this.k();
        }
    }

    static final class d extends kotlin.jvm.internal.r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m4invoke();
            return p293vb.H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4invoke() {
            OnBackPressedDispatcher.this.j();
        }
    }

    static final class e extends kotlin.jvm.internal.r implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m5invoke();
            return p293vb.H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m5invoke() {
            OnBackPressedDispatcher.this.k();
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10584a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            function0.invoke();
        }

        public final OnBackInvokedCallback b(final Function0 onBackInvoked) {
            kotlin.jvm.internal.q.g(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.G
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.f.c(onBackInvoked);
                }
            };
        }

        public final void d(Object dispatcher, int i10, Object callback) {
            kotlin.jvm.internal.q.g(dispatcher, "dispatcher");
            kotlin.jvm.internal.q.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            kotlin.jvm.internal.q.g(dispatcher, "dispatcher");
            kotlin.jvm.internal.q.g(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10585a = new g();

        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1 f10586a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1 f10587b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function0 f10588c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0 f10589d;

            a(Function1 function1, Function1 function2, Function0 function0, Function0 function3) {
                this.f10586a = function1;
                this.f10587b = function2;
                this.f10588c = function0;
                this.f10589d = function3;
            }

            public void onBackCancelled() {
                this.f10589d.invoke();
            }

            public void onBackInvoked() {
                this.f10588c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlin.jvm.internal.q.g(backEvent, "backEvent");
                this.f10587b.invoke(new C1057b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlin.jvm.internal.q.g(backEvent, "backEvent");
                this.f10586a.invoke(new C1057b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(Function1 onBackStarted, Function1 onBackProgressed, Function0 onBackInvoked, Function0 onBackCancelled) {
            kotlin.jvm.internal.q.g(onBackStarted, "onBackStarted");
            kotlin.jvm.internal.q.g(onBackProgressed, "onBackProgressed");
            kotlin.jvm.internal.q.g(onBackInvoked, "onBackInvoked");
            kotlin.jvm.internal.q.g(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    private final class h implements InterfaceC1058c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final F f10590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f10591b;

        public h(OnBackPressedDispatcher onBackPressedDispatcher, F onBackPressedCallback) {
            kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
            this.f10591b = onBackPressedDispatcher;
            this.f10590a = onBackPressedCallback;
        }

        @Override // androidx.activity.InterfaceC1058c
        public void cancel() {
            this.f10591b.f10569c.remove(this.f10590a);
            if (kotlin.jvm.internal.q.b(this.f10591b.f10570d, this.f10590a)) {
                this.f10590a.c();
                this.f10591b.f10570d = null;
            }
            this.f10590a.i(this);
            Function0 function0B = this.f10590a.b();
            if (function0B != null) {
                function0B.invoke();
            }
            this.f10590a.k(null);
        }
    }

    /* synthetic */ class i extends AbstractC2192n implements Function0 {
        i(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void b() {
            ((OnBackPressedDispatcher) this.receiver).p();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return p293vb.H.f36859a;
        }
    }

    /* synthetic */ class j extends AbstractC2192n implements Function0 {
        j(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void b() {
            ((OnBackPressedDispatcher) this.receiver).p();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return p293vb.H.f36859a;
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, L.a aVar) {
        this.f10567a = runnable;
        this.f10568b = aVar;
        this.f10569c = new C2391h();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f10571e = i10 >= 34 ? g.f10585a.a(new a(), new b(), new c(), new d()) : f.f10584a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object objPrevious;
        F f10 = this.f10570d;
        if (f10 == null) {
            C2391h c2391h = this.f10569c;
            ListIterator<E> listIterator = c2391h.listIterator(c2391h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((F) objPrevious).g());
            f10 = (F) objPrevious;
        }
        this.f10570d = null;
        if (f10 != null) {
            f10.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(C1057b c1057b) {
        Object objPrevious;
        F f10 = this.f10570d;
        if (f10 == null) {
            C2391h c2391h = this.f10569c;
            ListIterator<E> listIterator = c2391h.listIterator(c2391h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((F) objPrevious).g());
            f10 = (F) objPrevious;
        }
        if (f10 != null) {
            f10.e(c1057b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(C1057b c1057b) {
        Object objPrevious;
        C2391h c2391h = this.f10569c;
        ListIterator<E> listIterator = c2391h.listIterator(c2391h.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((F) objPrevious).g());
        F f10 = (F) objPrevious;
        if (this.f10570d != null) {
            j();
        }
        this.f10570d = f10;
        if (f10 != null) {
            f10.f(c1057b);
        }
    }

    private final void o(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f10572f;
        OnBackInvokedCallback onBackInvokedCallback = this.f10571e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f10573g) {
            f.f10584a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f10573g = true;
        } else {
            if (z10 || !this.f10573g) {
                return;
            }
            f.f10584a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f10573g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z10 = this.f10574h;
        C2391h c2391h = this.f10569c;
        boolean z11 = false;
        if (c2391h == null || !c2391h.isEmpty()) {
            Iterator<E> it = c2391h.iterator();
            while (it.hasNext()) {
                if (((F) it.next()).g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f10574h = z11;
        if (z11 != z10) {
            L.a aVar = this.f10568b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z11);
            }
        }
    }

    public final void h(InterfaceC1211o owner, F onBackPressedCallback) {
        kotlin.jvm.internal.q.g(owner, "owner");
        kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
        AbstractC1203g lifecycle = owner.getLifecycle();
        if (lifecycle.b() == AbstractC1203g.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.a(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        p();
        onBackPressedCallback.k(new i(this));
    }

    public final InterfaceC1058c i(F onBackPressedCallback) {
        kotlin.jvm.internal.q.g(onBackPressedCallback, "onBackPressedCallback");
        this.f10569c.add(onBackPressedCallback);
        h hVar = new h(this, onBackPressedCallback);
        onBackPressedCallback.a(hVar);
        p();
        onBackPressedCallback.k(new j(this));
        return hVar;
    }

    public final void k() {
        Object objPrevious;
        F f10 = this.f10570d;
        if (f10 == null) {
            C2391h c2391h = this.f10569c;
            ListIterator<E> listIterator = c2391h.listIterator(c2391h.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((F) objPrevious).g());
            f10 = (F) objPrevious;
        }
        this.f10570d = null;
        if (f10 != null) {
            f10.d();
            return;
        }
        Runnable runnable = this.f10567a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.q.g(invoker, "invoker");
        this.f10572f = invoker;
        o(this.f10574h);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
