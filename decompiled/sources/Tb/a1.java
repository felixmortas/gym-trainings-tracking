package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a1 {

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f7722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f7724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f7725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7726e;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7725d = obj;
            this.f7726e |= androidx.customview.widget.a.INVALID_ID;
            return a1.d(0L, null, this);
        }
    }

    public static final Y0 a(long j10, T t10, InterfaceC0956u0 interfaceC0956u0) {
        return new Y0("Timed out waiting for " + j10 + " ms", interfaceC0956u0);
    }

    private static final Object b(Z0 z10, Function2 function2) {
        AbstractC0964y0.f(z10, U.b(z10.f9890d.getContext()).j(z10.f7720e, z10, z10.getContext()));
        return Zb.b.c(z10, z10, function2);
    }

    public static final Object c(long j10, Function2 function2, Ab.d dVar) {
        if (j10 <= 0) {
            throw new Y0("Timed out immediately");
        }
        Object objB = b(new Z0(j10, dVar), function2);
        if (objB == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(long j10, Function2 function2, Ab.d dVar) {
        a aVar;
        kotlin.jvm.internal.J j11;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f7726e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f7726e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f7725d;
        Object objE = Bb.b.e();
        int i11 = aVar.f7726e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            if (j10 <= 0) {
                return null;
            }
            kotlin.jvm.internal.J j12 = new kotlin.jvm.internal.J();
            try {
                aVar.f7723b = function2;
                aVar.f7724c = j12;
                aVar.f7722a = j10;
                aVar.f7726e = 1;
                Z0 z10 = new Z0(j10, aVar);
                j12.f30994a = z10;
                Object objB = b(z10, function2);
                if (objB == Bb.b.e()) {
                    kotlin.coroutines.jvm.internal.h.c(aVar);
                }
                return objB == objE ? objE : objB;
            } catch (Y0 e10) {
                e = e10;
                j11 = j12;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = (kotlin.jvm.internal.J) aVar.f7724c;
            try {
                p293vb.s.b(obj);
                return obj;
            } catch (Y0 e11) {
                e = e11;
            }
        }
        if (e.f7718a == j11.f30994a) {
            return null;
        }
        throw e;
    }
}
