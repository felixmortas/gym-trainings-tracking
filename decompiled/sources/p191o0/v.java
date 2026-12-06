package p191o0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static v f33198e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f33199a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f33200b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f33201c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33202d = 0;

    private static final class b {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final v f33203a;

            public a(v vVar) {
                this.f33203a = vVar;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f33203a.j(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, v vVar) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) AbstractC2240a.e((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(vVar);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                vVar.j(5);
            }
        }
    }

    public interface c {
        void a(int i10);
    }

    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iG = v.g(context);
            if (N.f33109a < 31 || iG != 5) {
                v.this.j(iG);
            } else {
                b.a(context, v.this);
            }
        }
    }

    private v(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    public static synchronized v d(Context context) {
        try {
            if (f33198e == null) {
                f33198e = new v(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f33198e;
    }

    private static int e(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
            case 12:
            case 14:
            case SentryLockReason.ANY /* 15 */:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return N.f33109a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    private void i() {
        for (WeakReference weakReference : this.f33200b) {
            if (weakReference.get() == null) {
                this.f33200b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i10) {
        synchronized (this.f33201c) {
            try {
                if (this.f33202d == i10) {
                    return;
                }
                this.f33202d = i10;
                for (WeakReference weakReference : this.f33200b) {
                    c cVar = (c) weakReference.get();
                    if (cVar != null) {
                        cVar.a(i10);
                    } else {
                        this.f33200b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int f() {
        int i10;
        synchronized (this.f33201c) {
            i10 = this.f33202d;
        }
        return i10;
    }

    public void h(final c cVar) {
        i();
        this.f33200b.add(new WeakReference(cVar));
        this.f33199a.post(new Runnable() { // from class: o0.u
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(this.f33196a.f());
            }
        });
    }
}
