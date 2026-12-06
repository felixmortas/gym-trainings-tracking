package O5;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import app.notifee.core.event.LogEvent;
import com.revenuecat.purchases.common.Constants;
import io.sentry.protocol.App;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2255a;
import p197o6.InterfaceC2258d;
import p197o6.InterfaceC2262h;

/* JADX INFO: renamed from: O5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0826c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f5455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static PendingIntent f5456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f5457j = new Executor() { // from class: O5.G
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f5458k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E f5461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f5462d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f5464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f5465g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p242s.k f5459a = new p242s.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Messenger f5463e = new Messenger(new i(this, Looper.getMainLooper()));

    public C0826c(Context context) {
        this.f5460b = context;
        this.f5461c = new E(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f5462d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC2263i e(Bundle bundle) {
        return m(bundle) ? p197o6.l.e(null) : p197o6.l.e(bundle);
    }

    static /* bridge */ /* synthetic */ void g(C0826c c0826c, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof l) {
                        c0826c.f5465g = (l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        c0826c.f5464f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f5458k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        c0826c.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra(LogEvent.LEVEL_ERROR);
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith(com.amazon.a.a.o.b.f.f17906c)) {
                    synchronized (c0826c.f5459a) {
                        for (int i10 = 0; i10 < c0826c.f5459a.size(); i10++) {
                            try {
                                c0826c.l((String) c0826c.f5459a.f(i10), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR)) {
                    strSubstring = strSubstring.substring(1);
                }
                c0826c.l(str, intent2.putExtra(LogEvent.LEVEL_ERROR, strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    private final AbstractC2263i i(Bundle bundle) {
        final String strJ = j();
        final p197o6.j jVar = new p197o6.j();
        synchronized (this.f5459a) {
            this.f5459a.put(strJ, jVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f5461c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f5460b, intent);
        intent.putExtra("kid", "|ID|" + strJ + com.amazon.a.a.o.b.f.f17906c);
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f5463e);
        if (this.f5464f != null || this.f5465g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f5464f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f5465g.j(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f5461c.b() == 2) {
                    this.f5460b.sendBroadcast(intent);
                } else {
                    this.f5460b.startService(intent);
                }
            }
        } else if (this.f5461c.b() == 2) {
            this.f5460b.sendBroadcast(intent);
        } else {
            this.f5460b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f5462d.schedule(new Runnable() { // from class: O5.g
            @Override // java.lang.Runnable
            public final void run() {
                if (jVar.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        jVar.a().b(f5457j, new InterfaceC2258d() { // from class: O5.h
            @Override // p197o6.InterfaceC2258d
            public final void a(AbstractC2263i abstractC2263i) {
                this.f5469a.h(strJ, scheduledFutureSchedule, abstractC2263i);
            }
        });
        return jVar.a();
    }

    private static synchronized String j() {
        int i10;
        i10 = f5455h;
        f5455h = i10 + 1;
        return Integer.toString(i10);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (f5456i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f5456i = PendingIntent.getBroadcast(context, 0, intent2, p077f6.a.f28071a);
            }
            intent.putExtra(App.TYPE, f5456i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f5459a) {
            try {
                p197o6.j jVar = (p197o6.j) this.f5459a.remove(str);
                if (jVar != null) {
                    jVar.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public AbstractC2263i a() {
        return this.f5461c.a() >= 241100000 ? D.b(this.f5460b).d(5, Bundle.EMPTY).h(f5457j, new InterfaceC2255a() { // from class: O5.f
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i) {
                Intent intent = (Intent) ((Bundle) abstractC2263i.k()).getParcelable("notification_data");
                if (intent != null) {
                    return new C0824a(intent);
                }
                return null;
            }
        }) : p197o6.l.d(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public AbstractC2263i b(C0824a c0824a) {
        if (this.f5461c.a() < 233700000) {
            return p197o6.l.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", c0824a.j());
        Integer numO = c0824a.o();
        if (numO != null) {
            bundle.putInt("google.product_id", numO.intValue());
        }
        return D.b(this.f5460b).c(3, bundle);
    }

    public AbstractC2263i c(final Bundle bundle) {
        if (this.f5461c.a() < 12000000) {
            return this.f5461c.b() != 0 ? i(bundle).i(f5457j, new InterfaceC2255a() { // from class: O5.H
                @Override // p197o6.InterfaceC2255a
                public final Object a(AbstractC2263i abstractC2263i) {
                    return this.f5450a.f(bundle, abstractC2263i);
                }
            }) : p197o6.l.d(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return D.b(this.f5460b).d(1, bundle).h(f5457j, new InterfaceC2255a() { // from class: O5.e
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i) throws IOException {
                if (abstractC2263i.o()) {
                    return (Bundle) abstractC2263i.k();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC2263i.j())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC2263i.j());
            }
        });
    }

    public AbstractC2263i d(boolean z10) {
        if (this.f5461c.a() < 241100000) {
            return p197o6.l.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        return D.b(this.f5460b).c(4, bundle);
    }

    final /* synthetic */ AbstractC2263i f(Bundle bundle, AbstractC2263i abstractC2263i) {
        return (abstractC2263i.o() && m((Bundle) abstractC2263i.k())) ? i(bundle).p(f5457j, new InterfaceC2262h() { // from class: O5.F
            @Override // p197o6.InterfaceC2262h
            public final AbstractC2263i a(Object obj) {
                return C0826c.e((Bundle) obj);
            }
        }) : abstractC2263i;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, AbstractC2263i abstractC2263i) {
        synchronized (this.f5459a) {
            this.f5459a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
