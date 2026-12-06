package p184n6;

import S5.AbstractC0905q;
import X5.e;
import X5.f;
import X5.m;
import X5.o;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p119i6.b;
import p119i6.h;
import p119i6.i;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f32590r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f32591s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f32592t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f32593u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f32594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f32595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future f32597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f32598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f32599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b f32602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f32603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f32604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f32605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f32606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f32607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f32608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f32609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f32610q;

    public a(Context context, int i10, String str) {
        String packageName = context.getPackageName();
        this.f32594a = new Object();
        this.f32596c = 0;
        this.f32599f = new HashSet();
        this.f32600g = true;
        this.f32603j = f.b();
        this.f32608o = new HashMap();
        this.f32609p = new AtomicInteger(0);
        AbstractC0905q.m(context, "WakeLock: context must not be null");
        AbstractC0905q.g(str, "WakeLock: wakeLockName must not be empty");
        this.f32607n = context.getApplicationContext();
        this.f32606m = str;
        this.f32602i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f32605l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f32605l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb2.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i10, str);
        this.f32595b = wakeLockNewWakeLock;
        if (o.c(context)) {
            WorkSource workSourceB = o.b(context, m.a(packageName) ? context.getPackageName() : packageName);
            this.f32604k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f32591s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f32592t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f32591s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f32591s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f32610q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f32594a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f32605l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f32596c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f32600g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f32599f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f32599f);
        this.f32599f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i10) {
        synchronized (this.f32594a) {
            try {
                if (b()) {
                    if (this.f32600g) {
                        int i11 = this.f32596c - 1;
                        this.f32596c = i11;
                        if (i11 > 0) {
                            return;
                        }
                    } else {
                        this.f32596c = 0;
                    }
                    g();
                    Iterator it = this.f32608o.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f32612a = 0;
                    }
                    this.f32608o.clear();
                    Future future = this.f32597d;
                    if (future != null) {
                        future.cancel(false);
                        this.f32597d = null;
                        this.f32598e = 0L;
                    }
                    this.f32601h = 0;
                    if (this.f32595b.isHeld()) {
                        try {
                            try {
                                this.f32595b.release();
                                if (this.f32602i != null) {
                                    this.f32602i = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f32605l).concat(" failed to release!"), e10);
                                if (this.f32602i != null) {
                                    this.f32602i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f32602i != null) {
                                this.f32602i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f32605l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
            Log.wtf("WakeLock", e10.toString());
        }
    }

    public void a(long j10) {
        this.f32609p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f32590r), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f32594a) {
            try {
                if (!b()) {
                    this.f32602i = b.a(false, null);
                    this.f32595b.acquire();
                    this.f32603j.c();
                }
                this.f32596c++;
                this.f32601h++;
                f(null);
                d dVar = (d) this.f32608o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f32608o.put(null, dVar);
                }
                dVar.f32612a++;
                long jC = this.f32603j.c();
                long j11 = Long.MAX_VALUE - jC > jMax ? jC + jMax : Long.MAX_VALUE;
                if (j11 > this.f32598e) {
                    this.f32598e = j11;
                    Future future = this.f32597d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f32597d = this.f32610q.schedule(new Runnable() { // from class: n6.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f32611a);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z10;
        synchronized (this.f32594a) {
            z10 = this.f32596c > 0;
        }
        return z10;
    }

    public void c() {
        if (this.f32609p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f32605l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f32594a) {
            try {
                f(null);
                if (this.f32608o.containsKey(null)) {
                    d dVar = (d) this.f32608o.get(null);
                    if (dVar != null) {
                        int i10 = dVar.f32612a - 1;
                        dVar.f32612a = i10;
                        if (i10 == 0) {
                            this.f32608o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f32605l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z10) {
        synchronized (this.f32594a) {
            this.f32600g = z10;
        }
    }
}
