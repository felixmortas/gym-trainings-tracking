package p047d4;

import android.graphics.Bitmap;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public a a(int i10, int i11) {
        return b(i10, i11, Bitmap.Config.ARGB_8888);
    }

    public a b(int i10, int i11, Bitmap.Config config) {
        return c(i10, i11, config, null);
    }

    public a c(int i10, int i11, Bitmap.Config config, Object obj) {
        return d(i10, i11, config);
    }

    public abstract a d(int i10, int i11, Bitmap.Config config);
}
