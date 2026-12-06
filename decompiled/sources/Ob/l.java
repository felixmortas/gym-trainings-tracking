package Ob;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
abstract class l {
    public static final void a(boolean z10, Number step) {
        q.g(step, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + com.amazon.a.a.o.c.a.b.f17916a);
    }
}
