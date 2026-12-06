package S5;

import P5.C0838b;
import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class h0 extends p091g6.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7174b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AbstractC0891c abstractC0891c, Looper looper) {
        super(looper);
        this.f7174b = abstractC0891c;
    }

    private static final void a(Message message) {
        i0 i0Var = (i0) message.obj;
        i0Var.b();
        i0Var.e();
    }

    private static final boolean b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f7174b.f7099C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !this.f7174b.v()) || message.what == 5)) && !this.f7174b.d()) {
            a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            this.f7174b.f7125z = new C0838b(message.arg2);
            if (AbstractC0891c.i0(this.f7174b)) {
                AbstractC0891c abstractC0891c = this.f7174b;
                if (!abstractC0891c.f7097A) {
                    abstractC0891c.j0(3, null);
                    return;
                }
            }
            AbstractC0891c abstractC0891c2 = this.f7174b;
            C0838b c0838b = abstractC0891c2.f7125z != null ? abstractC0891c2.f7125z : new C0838b(8);
            this.f7174b.f7115p.c(c0838b);
            this.f7174b.N(c0838b);
            return;
        }
        if (i11 == 5) {
            AbstractC0891c abstractC0891c3 = this.f7174b;
            C0838b c0838b2 = abstractC0891c3.f7125z != null ? abstractC0891c3.f7125z : new C0838b(8);
            this.f7174b.f7115p.c(c0838b2);
            this.f7174b.N(c0838b2);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            C0838b c0838b3 = new C0838b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f7174b.f7115p.c(c0838b3);
            this.f7174b.N(c0838b3);
            return;
        }
        if (i11 == 6) {
            this.f7174b.j0(5, null);
            AbstractC0891c abstractC0891c4 = this.f7174b;
            if (abstractC0891c4.f7120u != null) {
                abstractC0891c4.f7120u.c(message.arg2);
            }
            this.f7174b.O(message.arg2);
            AbstractC0891c.h0(this.f7174b, 5, 1, null);
            return;
        }
        if (i11 == 2 && !this.f7174b.isConnected()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((i0) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
