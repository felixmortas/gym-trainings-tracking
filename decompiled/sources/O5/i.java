package O5;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
final class i extends p077f6.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0826c f5472b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(C0826c c0826c, Looper looper) {
        super(looper);
        this.f5472b = c0826c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C0826c.g(this.f5472b, message);
    }
}
