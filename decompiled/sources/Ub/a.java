package Ub;

import Tb.G0;
import Yb.t;
import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements t {
    @Override // Yb.t
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // Yb.t
    public G0 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new d(f.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // Yb.t
    public int c() {
        return 1073741823;
    }
}
