package Xb;

import Wb.G;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes3.dex */
final class v extends Wb.w implements G {
    public v(int i10) {
        super(1, ViewDefaults.NUMBER_OF_LINES, Vb.a.DROP_OLDEST);
        c(Integer.valueOf(i10));
    }

    public final boolean a0(int i10) {
        boolean zC;
        synchronized (this) {
            zC = c(Integer.valueOf(((Number) N()).intValue() + i10));
        }
        return zC;
    }
}
