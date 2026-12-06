package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.I;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1210n;
import androidx.lifecycle.L;
import androidx.lifecycle.w;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public class BiometricPrompt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private I f11870a;

    private static class ResetCallbackObserver implements InterfaceC1210n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11871a;

        @w(AbstractC1203g.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f11871a.get() != null) {
                ((f) this.f11871a.get()).I();
            }
        }
    }

    public static abstract class a {
        public void onAuthenticationError(int i10, CharSequence charSequence) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationSucceeded(b bVar) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f11872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11873b;

        b(c cVar, int i10) {
            this.f11872a = cVar;
            this.f11873b = i10;
        }

        public int a() {
            return this.f11873b;
        }

        public c b() {
            return this.f11872a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f11878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f11879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f11880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f11881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f11882e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f11883f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f11884g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f11885a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f11886b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f11887c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f11888d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f11889e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f11890f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f11891g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f11885a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.b.e(this.f11891g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.f11891g));
                }
                int i10 = this.f11891g;
                boolean zC = i10 != 0 ? androidx.biometric.b.c(i10) : this.f11890f;
                if (TextUtils.isEmpty(this.f11888d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f11888d) || !zC) {
                    return new d(this.f11885a, this.f11886b, this.f11887c, this.f11888d, this.f11889e, this.f11890f, this.f11891g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(int i10) {
                this.f11891g = i10;
                return this;
            }

            public a c(boolean z10) {
                this.f11889e = z10;
                return this;
            }

            public a d(CharSequence charSequence) {
                this.f11887c = charSequence;
                return this;
            }

            public a e(CharSequence charSequence) {
                this.f11888d = charSequence;
                return this;
            }

            public a f(CharSequence charSequence) {
                this.f11886b = charSequence;
                return this;
            }

            public a g(CharSequence charSequence) {
                this.f11885a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f11878a = charSequence;
            this.f11879b = charSequence2;
            this.f11880c = charSequence3;
            this.f11881d = charSequence4;
            this.f11882e = z10;
            this.f11883f = z11;
            this.f11884g = i10;
        }

        public int a() {
            return this.f11884g;
        }

        public CharSequence b() {
            return this.f11880c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f11881d;
            return charSequence != null ? charSequence : "";
        }

        public CharSequence d() {
            return this.f11879b;
        }

        public CharSequence e() {
            return this.f11878a;
        }

        public boolean f() {
            return this.f11882e;
        }

        public boolean g() {
            return this.f11883f;
        }
    }

    public BiometricPrompt(AbstractActivityC1191u abstractActivityC1191u, Executor executor, a aVar) {
        if (abstractActivityC1191u == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        g(abstractActivityC1191u.getSupportFragmentManager(), f(abstractActivityC1191u), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        I i10 = this.f11870a;
        if (i10 == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (i10.U0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            e(this.f11870a).v(dVar, cVar);
        }
    }

    private static androidx.biometric.d d(I i10) {
        return (androidx.biometric.d) i10.n0("androidx.biometric.BiometricFragment");
    }

    private static androidx.biometric.d e(I i10) {
        androidx.biometric.d dVarD = d(i10);
        if (dVarD != null) {
            return dVarD;
        }
        androidx.biometric.d dVarK = androidx.biometric.d.K();
        i10.r().e(dVarK, "androidx.biometric.BiometricFragment").h();
        i10.i0();
        return dVarK;
    }

    private static f f(AbstractActivityC1191u abstractActivityC1191u) {
        if (abstractActivityC1191u != null) {
            return (f) new L(abstractActivityC1191u).a(f.class);
        }
        return null;
    }

    private void g(I i10, f fVar, Executor executor, a aVar) {
        this.f11870a = i10;
        if (fVar != null) {
            if (executor != null) {
                fVar.Q(executor);
            }
            fVar.P(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        b(dVar, null);
    }

    public void c() {
        I i10 = this.f11870a;
        if (i10 == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        androidx.biometric.d dVarD = d(i10);
        if (dVarD == null) {
            Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            dVarD.y(3);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f11874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f11875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f11876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f11877d;

        public c(Signature signature) {
            this.f11874a = signature;
            this.f11875b = null;
            this.f11876c = null;
            this.f11877d = null;
        }

        public Cipher a() {
            return this.f11875b;
        }

        public IdentityCredential b() {
            return this.f11877d;
        }

        public Mac c() {
            return this.f11876c;
        }

        public Signature d() {
            return this.f11874a;
        }

        public c(Cipher cipher) {
            this.f11874a = null;
            this.f11875b = cipher;
            this.f11876c = null;
            this.f11877d = null;
        }

        public c(Mac mac) {
            this.f11874a = null;
            this.f11875b = null;
            this.f11876c = mac;
            this.f11877d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f11874a = null;
            this.f11875b = null;
            this.f11876c = null;
            this.f11877d = identityCredential;
        }
    }
}
