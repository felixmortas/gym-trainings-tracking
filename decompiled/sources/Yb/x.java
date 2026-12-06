package Yb;

import kotlin.jvm.functions.Function1;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x {

    static final class a extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f9953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f9954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ab.g f9955c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, Object obj, Ab.g gVar) {
            super(1);
            this.f9953a = function1;
            this.f9954b = obj;
            this.f9955c = gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return p293vb.H.f36859a;
        }

        public final void invoke(Throwable th) {
            x.b(this.f9953a, this.f9954b, this.f9955c);
        }
    }

    public static final Function1 a(Function1 function1, Object obj, Ab.g gVar) {
        return new a(function1, obj, gVar);
    }

    public static final void b(Function1 function1, Object obj, Ab.g gVar) {
        O oC = c(function1, obj, null);
        if (oC != null) {
            Tb.I.a(gVar, oC);
        }
    }

    public static final O c(Function1 function1, Object obj, O o10) {
        try {
            function1.invoke(obj);
            return o10;
        } catch (Throwable th) {
            if (o10 != null && o10.getCause() != th) {
                AbstractC2327e.a(o10, th);
                return o10;
            }
            return new O("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ O d(Function1 function1, Object obj, O o10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            o10 = null;
        }
        return c(function1, obj, o10);
    }
}
