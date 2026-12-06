package B0;

import android.util.SparseArray;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f669a = new SparseArray();

    public H a(int i10) {
        H h10 = (H) this.f669a.get(i10);
        if (h10 != null) {
            return h10;
        }
        H h11 = new H(9223372036854775806L);
        this.f669a.put(i10, h11);
        return h11;
    }

    public void b() {
        this.f669a.clear();
    }
}
