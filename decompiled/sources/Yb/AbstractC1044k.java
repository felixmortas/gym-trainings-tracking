package Yb;

import Tb.AbstractC0925e0;
import Tb.InterfaceC0956u0;
import Tb.T0;
import Tb.c1;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Yb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1044k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f9925a = new F("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F f9926b = new F("REUSABLE_CLAIMED");

    public static final void b(Ab.d dVar, Object obj, Function1 function1) {
        if (!(dVar instanceof C1043j)) {
            dVar.resumeWith(obj);
            return;
        }
        C1043j c1043j = (C1043j) dVar;
        Object objC = Tb.E.c(obj, function1);
        if (c1043j.f9921d.q1(c1043j.getContext())) {
            c1043j.f9923f = objC;
            c1043j.f7710c = 1;
            c1043j.f9921d.o1(c1043j.getContext(), c1043j);
            return;
        }
        AbstractC0925e0 abstractC0925e0B = T0.f7707a.b();
        if (abstractC0925e0B.z1()) {
            c1043j.f9923f = objC;
            c1043j.f7710c = 1;
            abstractC0925e0B.v1(c1043j);
            return;
        }
        abstractC0925e0B.x1(true);
        try {
            InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) c1043j.getContext().d(InterfaceC0956u0.f7773N);
            if (interfaceC0956u0 == null || interfaceC0956u0.b()) {
                Ab.d dVar2 = c1043j.f9922e;
                Object obj2 = c1043j.f9924g;
                Ab.g context = dVar2.getContext();
                Object objC2 = J.c(context, obj2);
                c1 c1VarG = objC2 != J.f9898a ? Tb.F.g(dVar2, context, objC2) : null;
                try {
                    c1043j.f9922e.resumeWith(obj);
                    p293vb.H h10 = p293vb.H.f36859a;
                    if (c1VarG == null || c1VarG.L0()) {
                        J.a(context, objC2);
                    }
                } catch (Throwable th) {
                    if (c1VarG == null || c1VarG.L0()) {
                        J.a(context, objC2);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionO = interfaceC0956u0.o();
                c1043j.a(objC, cancellationExceptionO);
                vb.r.a aVar = p293vb.r.f36884b;
                c1043j.resumeWith(p293vb.r.b(p293vb.s.a(cancellationExceptionO)));
            }
            while (abstractC0925e0B.C1()) {
            }
        } catch (Throwable th2) {
            try {
                c1043j.j(th2, null);
            } finally {
                abstractC0925e0B.s1(true);
            }
        }
    }

    public static /* synthetic */ void c(Ab.d dVar, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        b(dVar, obj, function1);
    }

    public static final boolean d(C1043j c1043j) {
        p293vb.H h10 = p293vb.H.f36859a;
        AbstractC0925e0 abstractC0925e0B = T0.f7707a.b();
        if (abstractC0925e0B.A1()) {
            return false;
        }
        if (abstractC0925e0B.z1()) {
            c1043j.f9923f = h10;
            c1043j.f7710c = 1;
            abstractC0925e0B.v1(c1043j);
            return true;
        }
        abstractC0925e0B.x1(true);
        try {
            c1043j.run();
            do {
            } while (abstractC0925e0B.C1());
        } catch (Throwable th) {
            try {
                c1043j.j(th, null);
            } finally {
                abstractC0925e0B.s1(true);
            }
        }
        return false;
    }
}
