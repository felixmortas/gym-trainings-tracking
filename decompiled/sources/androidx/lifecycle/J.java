package androidx.lifecycle;

import Tb.R0;
import Tb.Y;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {
    public static final Tb.J a(I i10) {
        kotlin.jvm.internal.q.g(i10, "<this>");
        Tb.J j10 = (Tb.J) i10.c("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (j10 != null) {
            return j10;
        }
        Object objE = i10.e("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new C1199c(R0.b(null, 1, null).i0(Y.c().s1())));
        kotlin.jvm.internal.q.f(objE, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (Tb.J) objE;
    }
}
