package W1;

import T1.l;
import Y1.u;
import android.os.Build;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(X1.h tracker) {
        super(tracker);
        q.g(tracker, "tracker");
    }

    @Override // W1.c
    public boolean b(u workSpec) {
        q.g(workSpec, "workSpec");
        l lVarD = workSpec.f9717j.d();
        if (lVarD != l.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && lVarD == l.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // W1.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(V1.b value) {
        q.g(value, "value");
        return !value.a() || value.b();
    }
}
