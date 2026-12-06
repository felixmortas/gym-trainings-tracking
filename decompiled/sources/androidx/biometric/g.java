package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11953a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f11954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private I.e f11955c;

    class a implements c {
        a() {
        }

        @Override // androidx.biometric.g.c
        public I.e a() {
            return new I.e();
        }

        @Override // androidx.biometric.g.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    interface c {
        I.e a();

        CancellationSignal b();
    }

    g() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f11954b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f11954b = null;
        }
        I.e eVar = this.f11955c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f11955c = null;
        }
    }

    CancellationSignal b() {
        if (this.f11954b == null) {
            this.f11954b = this.f11953a.b();
        }
        return this.f11954b;
    }

    I.e c() {
        if (this.f11955c == null) {
            this.f11955c = this.f11953a.a();
        }
        return this.f11955c;
    }
}
