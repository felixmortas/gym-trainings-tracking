package W1;

import Y1.u;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(X1.c tracker) {
        super(tracker);
        q.g(tracker, "tracker");
    }

    @Override // W1.c
    public boolean b(u workSpec) {
        q.g(workSpec, "workSpec");
        return workSpec.f9717j.f();
    }

    @Override // W1.c
    public /* bridge */ /* synthetic */ boolean c(Object obj) {
        return i(((Boolean) obj).booleanValue());
    }

    public boolean i(boolean z10) {
        return !z10;
    }
}
