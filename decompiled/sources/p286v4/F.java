package p286v4;

import Rb.m;
import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.facebook.M;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f36453a = new F();

    public interface a {
        void a(String str);
    }

    public static final class b implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstallReferrerClient f36454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f36455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f36456c;

        b(InstallReferrerClient installReferrerClient, a aVar, CountDownLatch countDownLatch) {
            this.f36454a = installReferrerClient;
            this.f36455b = aVar;
            this.f36456c = countDownLatch;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void a(int i10) {
            CountDownLatch countDownLatch;
            if (A4.a.c(this)) {
                return;
            }
            try {
                try {
                    if (i10 == 0) {
                        try {
                            ReferrerDetails referrerDetailsB = this.f36454a.b();
                            q.f(referrerDetailsB, "{\n                      …r\n                      }");
                            String strA = referrerDetailsB.a();
                            if (strA != null && (m.N(strA, "fb", false, 2, null) || m.N(strA, "facebook", false, 2, null))) {
                                this.f36455b.a(strA);
                            }
                            F.f36453a.g();
                        } catch (RemoteException unused) {
                            countDownLatch = this.f36456c;
                            if (countDownLatch == null) {
                                return;
                            }
                        }
                    } else if (i10 == 2) {
                        F.f36453a.g();
                    }
                    try {
                        this.f36454a.a();
                    } catch (Exception unused2) {
                    }
                    countDownLatch = this.f36456c;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.countDown();
                } catch (Throwable th) {
                    CountDownLatch countDownLatch2 = this.f36456c;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                A4.a.b(th2, this);
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void b() {
            CountDownLatch countDownLatch = this.f36456c;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private F() {
    }

    private final boolean b() {
        return M.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private final void c(a aVar, CountDownLatch countDownLatch) {
        InstallReferrerClient installReferrerClientA = InstallReferrerClient.c(M.m()).a();
        try {
            installReferrerClientA.d(new b(installReferrerClientA, aVar, countDownLatch));
        } catch (Exception unused) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    static /* synthetic */ void d(F f10, a aVar, CountDownLatch countDownLatch, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            countDownLatch = null;
        }
        f10.c(aVar, countDownLatch);
    }

    public static final void e(a callback) {
        q.g(callback, "callback");
        F f10 = f36453a;
        if (f10.b()) {
            return;
        }
        d(f10, callback, null, 2, null);
    }

    public static final void f(a callback) {
        q.g(callback, "callback");
        F f10 = f36453a;
        if (f10.b()) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        f10.c(callback, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        M.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
