package p091g6;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f28673a;

    public e(Looper looper) {
        super(looper);
        this.f28673a = Looper.getMainLooper();
    }

    public e(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f28673a = Looper.getMainLooper();
    }
}
