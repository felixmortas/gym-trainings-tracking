package W1;

import T1.l;
import Y1.u;
import android.os.Build;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(X1.h tracker) {
        super(tracker);
        q.g(tracker, "tracker");
    }

    @Override // W1.c
    public boolean b(u workSpec) {
        q.g(workSpec, "workSpec");
        return workSpec.f9717j.d() == l.CONNECTED;
    }

    @Override // W1.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(V1.b value) {
        q.g(value, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (value.a() && value.d()) ? false : true;
        }
        return !value.a();
    }
}
