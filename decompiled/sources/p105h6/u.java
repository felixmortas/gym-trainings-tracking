package p105h6;

import S5.AbstractC0905q;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    public static Looper a() {
        AbstractC0905q.o(Looper.myLooper() != null, "Can't create handler inside thread that has not called Looper.prepare()");
        return Looper.myLooper();
    }
}
