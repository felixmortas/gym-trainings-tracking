package p161l9;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final double a(float f10) {
        return f10 / Resources.getSystem().getDisplayMetrics().density;
    }

    public static final double b(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }
}
