package P2;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f5654e = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f5655d;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((h) message.obj).b();
            return true;
        }
    }

    private h(m mVar, int i10, int i11) {
        super(i10, i11);
        this.f5655d = mVar;
    }

    public static h i(m mVar, int i10, int i11) {
        return new h(mVar, i10, i11);
    }

    void b() {
        this.f5655d.clear(this);
    }

    @Override // P2.j
    public void h(Object obj, Q2.d dVar) {
        com.bumptech.glide.request.d request = getRequest();
        if (request == null || !request.g()) {
            return;
        }
        f5654e.obtainMessage(1, this).sendToTarget();
    }

    @Override // P2.j
    public void d(Drawable drawable) {
    }
}
