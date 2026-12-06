package com.onesignal.common.threading;

import Tb.AbstractC0932i;
import Tb.AbstractC0941m0;
import Tb.G;
import Tb.InterfaceC0956u0;
import Tb.J;
import Tb.K;
import Tb.R0;
import Tb.Y;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.k;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f23726c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23724a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C0395b f23725b = new C0395b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f23727d = new Object();

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$b, reason: collision with other inner class name */
    private static final class C0395b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f23731a = k.a(f.f23745a);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f23732b = k.a(h.f23747a);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lazy f23733c = k.a(d.f23743a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Lazy f23734d = k.a(new C0396b());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Lazy f23735e = k.a(new a());

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Lazy f23736f = k.a(new c());

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Lazy f23737g = k.a(new g());

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Lazy f23738h = k.a(new e());

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Lazy f23739i = k.a(new i());

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$a */
        static final class a extends r implements Function0 {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final G invoke() {
                try {
                    return AbstractC0941m0.b(C0395b.this.b());
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Using fallback Dispatchers.Default dispatcher: " + e10.getMessage(), null, 2, null);
                    return Y.a();
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$b, reason: collision with other inner class name */
        static final class C0396b extends r implements Function0 {
            C0396b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final G invoke() {
                try {
                    return AbstractC0941m0.b(C0395b.this.f());
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Using fallback Dispatchers.IO dispatcher: " + e10.getMessage(), null, 2, null);
                    return Y.b();
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$c */
        static final class c extends r implements Function0 {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final G invoke() {
                try {
                    return AbstractC0941m0.b(C0395b.this.h());
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Using fallback serialized Dispatchers.IO: " + e10.getMessage(), null, 2, null);
                    return Y.b().r1(1);
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$d */
        static final class d extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f23743a = new d();

            d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ThreadPoolExecutor invoke() throws Exception {
                try {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new a("OneSignal-Default", 0, 2, null));
                    threadPoolExecutor.allowCoreThreadTimeOut(false);
                    return threadPoolExecutor;
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Failed to create Default executor: " + e10.getMessage(), null, 2, null);
                    throw e10;
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$e */
        static final class e extends r implements Function0 {
            e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final J invoke() {
                return K.a(R0.b(null, 1, null).i0(C0395b.this.a()));
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$f */
        static final class f extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f23745a = new f();

            f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ThreadPoolExecutor invoke() throws Exception {
                try {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new a("OneSignal-IO", 4));
                    threadPoolExecutor.allowCoreThreadTimeOut(false);
                    return threadPoolExecutor;
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Failed to create IO executor: " + e10.getMessage(), null, 2, null);
                    throw e10;
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$g */
        static final class g extends r implements Function0 {
            g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final J invoke() {
                return K.a(R0.b(null, 1, null).i0(C0395b.this.d()));
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$h */
        static final class h extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f23747a = new h();

            h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() throws Exception {
                try {
                    return Executors.newSingleThreadExecutor(new a("OneSignal-SerialIO", 4));
                } catch (Exception e10) {
                    com.onesignal.debug.internal.logging.a.f("OneSignalDispatchers: Failed to create SerialIO executor: " + e10.getMessage(), null, 2, null);
                    throw e10;
                }
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$i */
        static final class i extends r implements Function0 {
            i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final J invoke() {
                return K.a(R0.b(null, 1, null).i0(C0395b.this.g()));
            }
        }

        public final G a() {
            return (G) this.f23735e.getValue();
        }

        public final ThreadPoolExecutor b() {
            return (ThreadPoolExecutor) this.f23733c.getValue();
        }

        public final J c() {
            return (J) this.f23738h.getValue();
        }

        public final G d() {
            return (G) this.f23734d.getValue();
        }

        public final J e() {
            return (J) this.f23737g.getValue();
        }

        public final ThreadPoolExecutor f() {
            return (ThreadPoolExecutor) this.f23731a.getValue();
        }

        public final G g() {
            return (G) this.f23736f.getValue();
        }

        public final ExecutorService h() {
            Object value = this.f23732b.getValue();
            q.f(value, "<get-value>(...)");
            return (ExecutorService) value;
        }

        public final J i() {
            return (J) this.f23739i.getValue();
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23750b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function1 function1, Ab.d dVar) {
            super(2, dVar);
            this.f23750b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new c(this.f23750b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23749a;
            if (i10 == 0) {
                s.b(obj);
                Function1 function1 = this.f23750b;
                this.f23749a = 1;
                if (function1.invoke(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class d extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23752b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function1 function1, Ab.d dVar) {
            super(2, dVar);
            this.f23752b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new d(this.f23752b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23751a;
            if (i10 == 0) {
                s.b(obj);
                Function1 function1 = this.f23752b;
                this.f23751a = 1;
                if (function1.invoke(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class e extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23754b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1, Ab.d dVar) {
            super(2, dVar);
            this.f23754b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new e(this.f23754b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23753a;
            if (i10 == 0) {
                s.b(obj);
                Function1 function1 = this.f23754b;
                this.f23753a = 1;
                if (function1.invoke(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class f extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23755a;

        f(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new f(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((f) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f23755a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return H.f36859a;
        }
    }

    static final class g extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23756a;

        g(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new g(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((g) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f23756a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return H.f36859a;
        }
    }

    static final class h extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23757a;

        h(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new h(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((h) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f23757a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return H.f36859a;
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
        try {
            b bVar = f23724a;
            bVar.d(new f(null));
            bVar.c(new g(null));
            bVar.e(new h(null));
        } catch (Throwable th) {
            synchronized (f23727d) {
                f23726c = false;
                H h10 = H.f36859a;
                com.onesignal.debug.internal.logging.a.w("OneSignalDispatchers.prewarm failed: " + th.getMessage(), th);
            }
        }
    }

    public final G b() {
        return f23725b.d();
    }

    public final InterfaceC0956u0 c(Function1 block) {
        q.g(block, "block");
        return AbstractC0932i.d(f23725b.c(), null, null, new c(block, null), 3, null);
    }

    public final InterfaceC0956u0 d(Function1 block) {
        q.g(block, "block");
        return AbstractC0932i.d(f23725b.e(), null, null, new d(block, null), 3, null);
    }

    public final InterfaceC0956u0 e(Function1 block) {
        q.g(block, "block");
        return AbstractC0932i.d(f23725b.i(), null, null, new e(block, null), 3, null);
    }

    public final void f() {
        if (f23726c) {
            return;
        }
        synchronized (f23727d) {
            if (f23726c) {
                return;
            }
            f23726c = true;
            H h10 = H.f36859a;
            try {
                Thread thread = new Thread(new Runnable() { // from class: com.onesignal.common.threading.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.g();
                    }
                }, "OneSignal-prewarm");
                thread.setDaemon(true);
                thread.setPriority(3);
                thread.start();
            } catch (Throwable th) {
                synchronized (f23727d) {
                    f23726c = false;
                    H h11 = H.f36859a;
                    com.onesignal.debug.internal.logging.a.w("OneSignalDispatchers.prewarm failed to start daemon: " + th.getMessage(), th);
                }
            }
        }
    }

    private static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f23730c;

        public a(String namePrefix, int i10) {
            q.g(namePrefix, "namePrefix");
            this.f23728a = namePrefix;
            this.f23729b = i10;
            this.f23730c = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            q.g(r10, "r");
            Thread thread = new Thread(r10, this.f23728a + '-' + this.f23730c.getAndIncrement());
            thread.setDaemon(true);
            thread.setPriority(this.f23729b);
            return thread;
        }

        public /* synthetic */ a(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? 5 : i10);
        }
    }
}
