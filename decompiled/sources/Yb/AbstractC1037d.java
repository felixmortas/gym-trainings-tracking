package Yb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Yb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1037d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f9914a = new F("CLOSED");

    public static final AbstractC1038e b(AbstractC1038e abstractC1038e) {
        while (true) {
            Object objF = abstractC1038e.f();
            if (objF == f9914a) {
                return abstractC1038e;
            }
            AbstractC1038e abstractC1038e2 = (AbstractC1038e) objF;
            if (abstractC1038e2 != null) {
                abstractC1038e = abstractC1038e2;
            } else if (abstractC1038e.j()) {
                return abstractC1038e;
            }
        }
    }

    public static final Object c(C c10, long j10, Function2 function2) {
        while (true) {
            if (c10.f9892c >= j10 && !c10.h()) {
                return D.a(c10);
            }
            Object objF = c10.f();
            if (objF == f9914a) {
                return D.a(f9914a);
            }
            C c11 = (C) ((AbstractC1038e) objF);
            if (c11 == null) {
                c11 = (C) function2.invoke(Long.valueOf(c10.f9892c + 1), c10);
                if (c10.l(c11)) {
                    if (c10.h()) {
                        c10.k();
                    }
                }
            }
            c10 = c11;
        }
    }
}
