package com.onesignal.common.threading;

import Tb.AbstractC0928g;
import Tb.G0;
import Tb.InterfaceC0956u0;
import Tb.J;
import Tb.Y;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23759b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, Ab.d dVar) {
            super(1, dVar);
            this.f23759b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new a(this.f23759b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23758a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    Function1 function1 = this.f23759b;
                    this.f23758a = 1;
                    if (function1.invoke(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception e10) {
                com.onesignal.debug.internal.logging.a.e("Exception in launchOnIO", e10);
            }
            return H.f36859a;
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f23761b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0 function0, Ab.d dVar) {
            super(1, dVar);
            this.f23761b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new b(this.f23761b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f23760a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            this.f23761b.invoke();
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.threading.c$c, reason: collision with other inner class name */
    static final class C0397c extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23763b;

        /* JADX INFO: renamed from: com.onesignal.common.threading.c$c$a */
        static final class a extends l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23764a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1 f23765b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function1 function1, Ab.d dVar) {
                super(2, dVar);
                this.f23765b = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new a(this.f23765b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(J j10, Ab.d dVar) {
                return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f23764a;
                if (i10 == 0) {
                    s.b(obj);
                    Function1 function1 = this.f23765b;
                    this.f23764a = 1;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0397c(Function1 function1, Ab.d dVar) {
            super(1, dVar);
            this.f23763b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new C0397c(this.f23763b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((C0397c) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23762a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    G0 g0C = Y.c();
                    a aVar = new a(this.f23763b, null);
                    this.f23762a = 1;
                    if (AbstractC0928g.g(g0C, aVar, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception e10) {
                com.onesignal.debug.internal.logging.a.e("Exception in suspendifyOnMain", e10);
            }
            return H.f36859a;
        }
    }

    static final class d extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23767b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Function1 function1, Ab.d dVar) {
            super(1, dVar);
            this.f23767b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new d(this.f23767b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((d) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23766a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    Function1 function1 = this.f23767b;
                    this.f23766a = 1;
                    if (function1.invoke(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Exception e10) {
                com.onesignal.debug.internal.logging.a.e("Exception in suspendifyOnSerialIO", e10);
            }
            return H.f36859a;
        }
    }

    static final class e extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0 f23770c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1, Function0 function0, Ab.d dVar) {
            super(1, dVar);
            this.f23769b = function1;
            this.f23770c = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new e(this.f23769b, this.f23770c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((e) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23768a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    Function1 function1 = this.f23769b;
                    this.f23768a = 1;
                    if (function1.invoke(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                Function0 function0 = this.f23770c;
                if (function0 != null) {
                    function0.invoke();
                }
            } catch (Exception e10) {
                com.onesignal.debug.internal.logging.a.e("Exception in suspendifyWithCompletion", e10);
            }
            return H.f36859a;
        }
    }

    /* synthetic */ class f extends AbstractC2192n implements Function1 {
        f(Object obj) {
            super(1, obj, com.onesignal.common.threading.b.class, "launchOnIO", "launchOnIO(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0956u0 invoke(Function1 p10) {
            q.g(p10, "p0");
            return ((com.onesignal.common.threading.b) this.receiver).d(p10);
        }
    }

    /* synthetic */ class g extends AbstractC2192n implements Function1 {
        g(Object obj) {
            super(1, obj, com.onesignal.common.threading.b.class, "launchOnDefault", "launchOnDefault(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0956u0 invoke(Function1 p10) {
            q.g(p10, "p0");
            return ((com.onesignal.common.threading.b) this.receiver).c(p10);
        }
    }

    static final class h extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f23772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0 f23773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1 f23774d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Function1 function1, Function0 function0, Function1 function2, Ab.d dVar) {
            super(1, dVar);
            this.f23772b = function1;
            this.f23773c = function0;
            this.f23774d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new h(this.f23772b, this.f23773c, this.f23774d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((h) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23771a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    Function1 function1 = this.f23772b;
                    this.f23771a = 1;
                    if (function1.invoke(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                Function0 function0 = this.f23773c;
                if (function0 != null) {
                    function0.invoke();
                }
            } catch (Exception e10) {
                com.onesignal.debug.internal.logging.a.e("Exception in suspendifyWithErrorHandling", e10);
                Function1 function2 = this.f23774d;
                if (function2 != null) {
                    function2.invoke(e10);
                }
            }
            return H.f36859a;
        }
    }

    /* synthetic */ class i extends AbstractC2192n implements Function1 {
        i(Object obj) {
            super(1, obj, com.onesignal.common.threading.b.class, "launchOnIO", "launchOnIO(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0956u0 invoke(Function1 p10) {
            q.g(p10, "p0");
            return ((com.onesignal.common.threading.b) this.receiver).d(p10);
        }
    }

    /* synthetic */ class j extends AbstractC2192n implements Function1 {
        j(Object obj) {
            super(1, obj, com.onesignal.common.threading.b.class, "launchOnDefault", "launchOnDefault(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0956u0 invoke(Function1 p10) {
            q.g(p10, "p0");
            return ((com.onesignal.common.threading.b) this.receiver).c(p10);
        }
    }

    public static final InterfaceC0956u0 a(Function1 block) {
        q.g(block, "block");
        return com.onesignal.common.threading.b.f23724a.d(new a(block, null));
    }

    public static final void b(Function0 block) {
        q.g(block, "block");
        f(new b(block, null));
    }

    public static final void c(Function1 block) {
        q.g(block, "block");
        g(false, block, null);
    }

    public static final void d(Function1 block) {
        q.g(block, "block");
        g(true, block, null);
    }

    public static final void e(Function1 block) {
        q.g(block, "block");
        com.onesignal.common.threading.b.f23724a.d(new C0397c(block, null));
    }

    public static final void f(Function1 block) {
        q.g(block, "block");
        com.onesignal.common.threading.b.f23724a.e(new d(block, null));
    }

    public static final void g(boolean z10, Function1 block, Function0 function0) {
        q.g(block, "block");
        (z10 ? new f(com.onesignal.common.threading.b.f23724a) : new g(com.onesignal.common.threading.b.f23724a)).invoke(new e(block, function0, null));
    }

    public static final void h(boolean z10, Function1 block, Function1 function1, Function0 function0) {
        q.g(block, "block");
        (z10 ? new i(com.onesignal.common.threading.b.f23724a) : new j(com.onesignal.common.threading.b.f23724a)).invoke(new h(block, function0, function1, null));
    }

    public static /* synthetic */ void i(boolean z10, Function1 function1, Function1 function2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            function2 = null;
        }
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        h(z10, function1, function2, function0);
    }
}
