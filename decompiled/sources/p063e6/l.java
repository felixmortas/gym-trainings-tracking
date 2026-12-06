package p063e6;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class l extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f27671a;

    public l(Looper looper) {
        super(looper);
        this.f27671a = Looper.getMainLooper();
    }

    public l(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f27671a = Looper.getMainLooper();
    }
}
