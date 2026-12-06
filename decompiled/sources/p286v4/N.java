package p286v4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class N implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f36491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f36492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f36494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f36497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f36498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f36499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f36500k;

    public static final class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                if (A4.a.c(this)) {
                    return;
                }
                try {
                    q.g(message, "message");
                    N.this.c(message);
                } catch (Throwable th) {
                    A4.a.b(th, this);
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }
    }

    public interface b {
        void a(Bundle bundle);
    }

    public N(Context context, int i10, int i11, int i12, String applicationId, String redirectURI, String str) {
        q.g(context, "context");
        q.g(applicationId, "applicationId");
        q.g(redirectURI, "redirectURI");
        Context applicationContext = context.getApplicationContext();
        this.f36490a = applicationContext != null ? applicationContext : context;
        this.f36495f = i10;
        this.f36496g = i11;
        this.f36497h = applicationId;
        this.f36498i = redirectURI;
        this.f36499j = i12;
        this.f36500k = str;
        this.f36491b = new a();
    }

    private final void a(Bundle bundle) {
        if (this.f36493d) {
            this.f36493d = false;
            b bVar = this.f36492c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private final void e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f36497h);
        String str = this.f36500k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        String str2 = this.f36498i;
        if (str2 != null) {
            bundle.putString("com.facebook.platform.extra.REDIRECT_URI", str2);
        }
        d(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f36495f);
        messageObtain.arg1 = this.f36499j;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f36491b);
        try {
            Messenger messenger = this.f36494e;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public final void b() {
        this.f36493d = false;
    }

    protected final void c(Message message) {
        q.g(message, "message");
        if (message.what == this.f36496g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f36490a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(Bundle bundle);

    public final void f(b bVar) {
        this.f36492c = bVar;
    }

    public final boolean g() {
        synchronized (this) {
            boolean z10 = false;
            if (this.f36493d) {
                return false;
            }
            if (M.y(this.f36499j) == -1) {
                return false;
            }
            Intent intentO = M.o(this.f36490a);
            if (intentO != null) {
                z10 = true;
                this.f36493d = true;
                this.f36490a.bindService(intentO, this, 1);
            }
            return z10;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        q.g(name, "name");
        q.g(service, "service");
        this.f36494e = new Messenger(service);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        q.g(name, "name");
        this.f36494e = null;
        try {
            this.f36490a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
