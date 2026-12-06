package Bb;

import Ab.g;
import Jb.n;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import p293vb.s;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    public static final class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f777c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ab.d dVar, Function2 function2, Object obj) {
            super(dVar);
            this.f776b = function2;
            this.f777c = obj;
            q.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f775a;
            if (i10 == 0) {
                this.f775a = 1;
                s.b(obj);
                q.e(this.f776b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) O.e(this.f776b, 2)).invoke(this.f777c, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f775a = 2;
            s.b(obj);
            return obj;
        }
    }

    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f780c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ab.d dVar, g gVar, Function2 function2, Object obj) {
            super(dVar, gVar);
            this.f779b = function2;
            this.f780c = obj;
            q.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f778a;
            if (i10 == 0) {
                this.f778a = 1;
                s.b(obj);
                q.e(this.f779b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((Function2) O.e(this.f779b, 2)).invoke(this.f780c, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f778a = 2;
            s.b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: Bb.c$c, reason: collision with other inner class name */
    public static final class C0017c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0017c(Ab.d dVar) {
            super(dVar);
            q.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            s.b(obj);
            return obj;
        }
    }

    public static final class d extends kotlin.coroutines.jvm.internal.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ab.d dVar, g gVar) {
            super(dVar, gVar);
            q.e(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            s.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Ab.d a(Function2 function2, Object obj, Ab.d completion) {
        q.g(function2, "<this>");
        q.g(completion, "completion");
        Ab.d dVarA = h.a(completion);
        if (function2 instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) function2).create(obj, dVarA);
        }
        g context = dVarA.getContext();
        return context == Ab.h.f580a ? new a(dVarA, function2, obj) : new b(dVarA, context, function2, obj);
    }

    private static final Ab.d b(Ab.d dVar) {
        g context = dVar.getContext();
        return context == Ab.h.f580a ? new C0017c(dVar) : new d(dVar, context);
    }

    public static Ab.d c(Ab.d dVar) {
        Ab.d dVarIntercepted;
        q.g(dVar, "<this>");
        kotlin.coroutines.jvm.internal.d dVar2 = dVar instanceof kotlin.coroutines.jvm.internal.d ? (kotlin.coroutines.jvm.internal.d) dVar : null;
        return (dVar2 == null || (dVarIntercepted = dVar2.intercepted()) == null) ? dVar : dVarIntercepted;
    }

    public static Object d(n nVar, Object obj, Object obj2, Ab.d completion) {
        q.g(nVar, "<this>");
        q.g(completion, "completion");
        return ((n) O.e(nVar, 3)).invoke(obj, obj2, b(h.a(completion)));
    }
}
