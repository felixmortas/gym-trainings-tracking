package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BiometricPrompt$AuthenticationCallback f11892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E.a.c f11893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f11894c;

    /* JADX INFO: renamed from: androidx.biometric.a$a, reason: collision with other inner class name */
    class C0223a extends E.a.c {
        C0223a() {
        }

        @Override // E.a.c
        public void a(int i10, CharSequence charSequence) {
            a.this.f11894c.a(i10, charSequence);
        }

        @Override // E.a.c
        public void b() {
            a.this.f11894c.b();
        }

        @Override // E.a.c
        public void c(int i10, CharSequence charSequence) {
            a.this.f11894c.c(charSequence);
        }

        @Override // E.a.c
        public void d(E.a.d dVar) {
            a.this.f11894c.d(new BiometricPrompt.b(dVar != null ? h.c(dVar.a()) : null, 2));
        }
    }

    private static class b {

        /* JADX INFO: renamed from: androidx.biometric.a$b$a, reason: collision with other inner class name */
        class C0224a extends BiometricPrompt$AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f11896a;

            C0224a(d dVar) {
                this.f11896a = dVar;
            }

            public void onAuthenticationError(int i10, CharSequence charSequence) {
                this.f11896a.a(i10, charSequence);
            }

            public void onAuthenticationFailed() {
                this.f11896a.b();
            }

            public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            }

            public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.c cVarB = authenticationResult != null ? h.b(authenticationResult.getCryptoObject()) : null;
                int i10 = Build.VERSION.SDK_INT;
                int iA = -1;
                if (i10 >= 30) {
                    if (authenticationResult != null) {
                        iA = c.a(authenticationResult);
                    }
                } else if (i10 != 29) {
                    iA = 2;
                }
                this.f11896a.d(new BiometricPrompt.b(cVarB, iA));
            }
        }

        static BiometricPrompt$AuthenticationCallback a(d dVar) {
            return new C0224a(dVar);
        }
    }

    private static class c {
        static int a(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    static class d {
        d() {
        }

        abstract void a(int i10, CharSequence charSequence);

        abstract void b();

        abstract void c(CharSequence charSequence);

        abstract void d(BiometricPrompt.b bVar);
    }

    a(d dVar) {
        this.f11894c = dVar;
    }

    BiometricPrompt$AuthenticationCallback a() {
        if (this.f11892a == null) {
            this.f11892a = b.a(this.f11894c);
        }
        return this.f11892a;
    }

    E.a.c b() {
        if (this.f11893b == null) {
            this.f11893b = new C0223a();
        }
        return this.f11893b;
    }
}
