package P5;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class s extends p063e6.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ h f5779c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h hVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f5779c = hVar;
        this.f5778b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        h hVar = this.f5779c;
        int iH = hVar.h(this.f5778b);
        if (hVar.l(iH)) {
            this.f5779c.r(this.f5778b, iH);
        }
    }
}
