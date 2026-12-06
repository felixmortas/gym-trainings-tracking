package p191o0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class F implements InterfaceC2252m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f33096b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f33097a;

    private static final class b implements InterfaceC2252m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f33098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private F f33099b;

        private b() {
        }

        private void b() {
            this.f33098a = null;
            this.f33099b = null;
            F.o(this);
        }

        @Override // p191o0.InterfaceC2252m.a
        public void a() {
            ((Message) AbstractC2240a.e(this.f33098a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) AbstractC2240a.e(this.f33098a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, F f10) {
            this.f33098a = message;
            this.f33099b = f10;
            return this;
        }
    }

    public F(Handler handler) {
        this.f33097a = handler;
    }

    private static b n() {
        b bVar;
        List list = f33096b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(b bVar) {
        List list = f33096b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p191o0.InterfaceC2252m
    public InterfaceC2252m.a a(int i10) {
        return n().d(this.f33097a.obtainMessage(i10), this);
    }

    @Override // p191o0.InterfaceC2252m
    public boolean b(int i10) {
        AbstractC2240a.a(i10 != 0);
        return this.f33097a.hasMessages(i10);
    }

    @Override // p191o0.InterfaceC2252m
    public InterfaceC2252m.a c(int i10, int i11, int i12, Object obj) {
        return n().d(this.f33097a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // p191o0.InterfaceC2252m
    public InterfaceC2252m.a d(int i10, Object obj) {
        return n().d(this.f33097a.obtainMessage(i10, obj), this);
    }

    @Override // p191o0.InterfaceC2252m
    public void e(Object obj) {
        this.f33097a.removeCallbacksAndMessages(obj);
    }

    @Override // p191o0.InterfaceC2252m
    public Looper f() {
        return this.f33097a.getLooper();
    }

    @Override // p191o0.InterfaceC2252m
    public InterfaceC2252m.a g(int i10, int i11, int i12) {
        return n().d(this.f33097a.obtainMessage(i10, i11, i12), this);
    }

    @Override // p191o0.InterfaceC2252m
    public boolean h(InterfaceC2252m.a aVar) {
        return ((b) aVar).c(this.f33097a);
    }

    @Override // p191o0.InterfaceC2252m
    public boolean i(Runnable runnable) {
        return this.f33097a.post(runnable);
    }

    @Override // p191o0.InterfaceC2252m
    public boolean j(int i10) {
        return this.f33097a.sendEmptyMessage(i10);
    }

    @Override // p191o0.InterfaceC2252m
    public boolean k(int i10, long j10) {
        return this.f33097a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // p191o0.InterfaceC2252m
    public void l(int i10) {
        AbstractC2240a.a(i10 != 0);
        this.f33097a.removeMessages(i10);
    }
}
