package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f11921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiometricManager f11922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.a f11923c;

    private static class a {
        static int a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static BiometricManager b(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", android.hardware.biometrics.BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    private static class b {
        static int a(BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f11924a;

        c(Context context) {
            this.f11924a = context.getApplicationContext();
        }

        @Override // androidx.biometric.e.d
        public boolean a() {
            return l.a(this.f11924a) != null;
        }

        @Override // androidx.biometric.e.d
        public boolean b() {
            return l.b(this.f11924a);
        }

        @Override // androidx.biometric.e.d
        public boolean c() {
            return i.a(this.f11924a, Build.MODEL);
        }

        @Override // androidx.biometric.e.d
        public E.a d() {
            return E.a.c(this.f11924a);
        }

        @Override // androidx.biometric.e.d
        public BiometricManager e() {
            return a.b(this.f11924a);
        }

        @Override // androidx.biometric.e.d
        public boolean f() {
            return m.a(this.f11924a);
        }
    }

    interface d {
        boolean a();

        boolean b();

        boolean c();

        E.a d();

        BiometricManager e();

        boolean f();
    }

    e(d dVar) {
        this.f11921a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        this.f11922b = i10 >= 29 ? dVar.e() : null;
        this.f11923c = i10 <= 29 ? dVar.d() : null;
    }

    private int b(int i10) {
        if (!androidx.biometric.b.e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f11921a.a()) {
            return 12;
        }
        if (androidx.biometric.b.c(i10)) {
            return this.f11921a.b() ? 0 : 11;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 29) {
            return androidx.biometric.b.f(i10) ? f() : e();
        }
        if (i11 != 28) {
            return c();
        }
        if (this.f11921a.f()) {
            return d();
        }
        return 12;
    }

    private int c() {
        E.a aVar = this.f11923c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (aVar.f()) {
            return !this.f11923c.e() ? 11 : 0;
        }
        return 12;
    }

    private int d() {
        if (this.f11921a.b()) {
            return c() == 0 ? 0 : -1;
        }
        return c();
    }

    private int e() {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectD;
        Method methodC = a.c();
        if (methodC != null && (cryptoObjectD = h.d(h.a())) != null) {
            try {
                Object objInvoke = methodC.invoke(this.f11922b, cryptoObjectD);
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException e10) {
                e = e10;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
            } catch (IllegalArgumentException e11) {
                e = e11;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
            }
        }
        int iF = f();
        return (this.f11921a.c() || iF != 0) ? iF : d();
    }

    private int f() {
        BiometricManager biometricManager = this.f11922b;
        if (biometricManager != null) {
            return a.a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    public static e g(Context context) {
        return new e(new c(context));
    }

    public int a(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return b(i10);
        }
        BiometricManager biometricManager = this.f11922b;
        if (biometricManager != null) {
            return b.a(biometricManager, i10);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
