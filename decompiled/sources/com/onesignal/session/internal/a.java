package com.onesignal.session.internal;

import Ab.d;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Q8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T8.a f25755a;

    /* JADX INFO: renamed from: com.onesignal.session.internal.a$a, reason: collision with other inner class name */
    static final class C0466a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25756a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25758c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0466a(String str, d dVar) {
            super(1, dVar);
            this.f25758c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new C0466a(this.f25758c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((C0466a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25756a;
            if (i10 == 0) {
                s.b(obj);
                T8.a aVar = a.this.f25755a;
                String str = this.f25758c;
                this.f25756a = 1;
                if (aVar.c(str, this) == objE) {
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

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25759a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f25762d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, float f10, d dVar) {
            super(1, dVar);
            this.f25761c = str;
            this.f25762d = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new b(this.f25761c, this.f25762d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25759a;
            if (i10 == 0) {
                s.b(obj);
                T8.a aVar = a.this.f25755a;
                String str = this.f25761c;
                float f10 = this.f25762d;
                this.f25759a = 1;
                if (aVar.d(str, f10, this) == objE) {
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

    static final class c extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25763a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25765c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, d dVar) {
            super(1, dVar);
            this.f25765c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new c(this.f25765c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((c) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25763a;
            if (i10 == 0) {
                s.b(obj);
                T8.a aVar = a.this.f25755a;
                String str = this.f25765c;
                this.f25763a = 1;
                if (aVar.a(str, this) == objE) {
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

    public a(T8.a _outcomeController) {
        q.g(_outcomeController, "_outcomeController");
        this.f25755a = _outcomeController;
    }

    @Override // Q8.a
    public void a(String name) {
        q.g(name, "name");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "sendOutcome(name: " + name + ')');
        com.onesignal.common.threading.c.d(new C0466a(name, null));
    }

    @Override // Q8.a
    public void b(String name, float f10) {
        q.g(name, "name");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "sendOutcomeWithValue(name: " + name + ", value: " + f10 + ')');
        com.onesignal.common.threading.c.d(new b(name, f10, null));
    }

    @Override // Q8.a
    public void c(String name) {
        q.g(name, "name");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "sendUniqueOutcome(name: " + name + ')');
        com.onesignal.common.threading.c.d(new c(name, null));
    }
}
