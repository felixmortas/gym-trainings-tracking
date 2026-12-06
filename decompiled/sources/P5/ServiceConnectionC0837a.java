package P5;

import S5.AbstractC0905q;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: P5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceConnectionC0837a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f5740a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f5741b = new LinkedBlockingQueue();

    public IBinder a() {
        AbstractC0905q.k("BlockingServiceConnection.getService() called on main thread");
        if (this.f5740a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f5740a = true;
        return (IBinder) this.f5741b.take();
    }

    public IBinder b(long j10, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0905q.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f5740a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f5740a = true;
        IBinder iBinder = (IBinder) this.f5741b.poll(j10, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f5741b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
