package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.I;
import androidx.lifecycle.L;
import androidx.lifecycle.v;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f11899a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.biometric.f f11900b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f11902b;

        a(int i10, CharSequence charSequence) {
            this.f11901a = i10;
            this.f11902b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f11900b.m().onAuthenticationError(this.f11901a, this.f11902b);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f11900b.m().onAuthenticationFailed();
        }
    }

    class c implements v {
        c() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(BiometricPrompt.b bVar) {
            if (bVar != null) {
                d.this.O(bVar);
                d.this.f11900b.M(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.d$d, reason: collision with other inner class name */
    class C0225d implements v {
        C0225d() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.biometric.c cVar) {
            if (cVar != null) {
                d.this.L(cVar.b(), cVar.c());
                d.this.f11900b.J(null);
            }
        }
    }

    class e implements v {
        e() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CharSequence charSequence) {
            if (charSequence != null) {
                d.this.N(charSequence);
                d.this.f11900b.J(null);
            }
        }
    }

    class f implements v {
        f() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.M();
                d.this.f11900b.K(false);
            }
        }
    }

    class g implements v {
        g() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                if (d.this.H()) {
                    d.this.Q();
                } else {
                    d.this.P();
                }
                d.this.f11900b.a0(false);
            }
        }
    }

    class h implements v {
        h() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                d.this.y(1);
                d.this.dismiss();
                d.this.f11900b.U(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f11900b.V(false);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f11913b;

        j(int i10, CharSequence charSequence) {
            this.f11912a = i10;
            this.f11913b = charSequence;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.R(this.f11912a, this.f11913b);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f11915a;

        k(BiometricPrompt.b bVar) {
            this.f11915a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f11900b.m().onAuthenticationSucceeded(this.f11915a);
        }
    }

    private static class l {
        static Intent a(KeyguardManager keyguardManager, CharSequence charSequence, CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    private static class m {
        static void a(android.hardware.biometrics.BiometricPrompt biometricPrompt, android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        static void b(android.hardware.biometrics.BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
        }

        static android.hardware.biometrics.BiometricPrompt c(android.hardware.biometrics.BiometricPrompt.Builder builder) {
            return builder.build();
        }

        static android.hardware.biometrics.BiometricPrompt.Builder d(Context context) {
            return new android.hardware.biometrics.BiometricPrompt.Builder(context);
        }

        static void e(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void f(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
            builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void h(android.hardware.biometrics.BiometricPrompt.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class n {
        static void a(android.hardware.biometrics.BiometricPrompt.Builder builder, boolean z10) {
            builder.setConfirmationRequired(z10);
        }

        static void b(android.hardware.biometrics.BiometricPrompt.Builder builder, boolean z10) {
            builder.setDeviceCredentialAllowed(z10);
        }
    }

    private static class o {
        static void a(android.hardware.biometrics.BiometricPrompt.Builder builder, int i10) {
            builder.setAllowedAuthenticators(i10);
        }
    }

    private static class p implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11917a = new Handler(Looper.getMainLooper());

        p() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f11917a.post(runnable);
        }
    }

    private static class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11918a;

        q(d dVar) {
            this.f11918a = new WeakReference(dVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11918a.get() != null) {
                ((d) this.f11918a.get()).Z();
            }
        }
    }

    private static class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11919a;

        r(androidx.biometric.f fVar) {
            this.f11919a = new WeakReference(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11919a.get() != null) {
                ((androidx.biometric.f) this.f11919a.get()).T(false);
            }
        }
    }

    private static class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11920a;

        s(androidx.biometric.f fVar) {
            this.f11920a = new WeakReference(fVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f11920a.get() != null) {
                ((androidx.biometric.f) this.f11920a.get()).Z(false);
            }
        }
    }

    private void A() {
        if (getActivity() == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new L(getActivity()).a(androidx.biometric.f.class);
        this.f11900b = fVar;
        fVar.j().h(this, new c());
        this.f11900b.h().h(this, new C0225d());
        this.f11900b.i().h(this, new e());
        this.f11900b.y().h(this, new f());
        this.f11900b.G().h(this, new g());
        this.f11900b.D().h(this, new h());
    }

    private void B() {
        this.f11900b.d0(false);
        if (isAdded()) {
            I parentFragmentManager = getParentFragmentManager();
            androidx.biometric.k kVar = (androidx.biometric.k) parentFragmentManager.n0("androidx.biometric.FingerprintDialogFragment");
            if (kVar != null) {
                if (kVar.isAdded()) {
                    kVar.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.r().m(kVar).h();
                }
            }
        }
    }

    private int C() {
        Context context = getContext();
        return (context == null || !androidx.biometric.i.f(context, Build.MODEL)) ? 2000 : 0;
    }

    private void D(int i10) {
        if (i10 == -1) {
            U(new BiometricPrompt.b(null, 1));
        } else {
            R(10, getString(t.f11993l));
        }
    }

    private boolean E() {
        AbstractActivityC1191u activity = getActivity();
        return activity != null && activity.isChangingConfigurations();
    }

    private boolean F() {
        AbstractActivityC1191u activity = getActivity();
        return (activity == null || this.f11900b.o() == null || !androidx.biometric.i.g(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean G() {
        return Build.VERSION.SDK_INT == 28 && !androidx.biometric.m.a(getContext());
    }

    private boolean I() {
        return Build.VERSION.SDK_INT < 28 || F() || G();
    }

    private void J() {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerA = androidx.biometric.l.a(activity);
        if (keyguardManagerA == null) {
            R(12, getString(t.f11992k));
            return;
        }
        CharSequence charSequenceX = this.f11900b.x();
        CharSequence charSequenceW = this.f11900b.w();
        CharSequence charSequenceP = this.f11900b.p();
        if (charSequenceW == null) {
            charSequenceW = charSequenceP;
        }
        Intent intentA = l.a(keyguardManagerA, charSequenceX, charSequenceW);
        if (intentA == null) {
            R(14, getString(t.f11991j));
            return;
        }
        this.f11900b.R(true);
        if (I()) {
            B();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    static d K() {
        return new d();
    }

    private void S(int i10, CharSequence charSequence) {
        if (this.f11900b.B()) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f11900b.z()) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f11900b.N(false);
            this.f11900b.n().execute(new a(i10, charSequence));
        }
    }

    private void T() {
        if (this.f11900b.z()) {
            this.f11900b.n().execute(new b());
        } else {
            Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
        }
    }

    private void U(BiometricPrompt.b bVar) {
        V(bVar);
        dismiss();
    }

    private void V(BiometricPrompt.b bVar) {
        if (!this.f11900b.z()) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            this.f11900b.N(false);
            this.f11900b.n().execute(new k(bVar));
        }
    }

    private void W() {
        android.hardware.biometrics.BiometricPrompt.Builder builderD = m.d(requireContext().getApplicationContext());
        CharSequence charSequenceX = this.f11900b.x();
        CharSequence charSequenceW = this.f11900b.w();
        CharSequence charSequenceP = this.f11900b.p();
        if (charSequenceX != null) {
            m.h(builderD, charSequenceX);
        }
        if (charSequenceW != null) {
            m.g(builderD, charSequenceW);
        }
        if (charSequenceP != null) {
            m.e(builderD, charSequenceP);
        }
        CharSequence charSequenceV = this.f11900b.v();
        if (!TextUtils.isEmpty(charSequenceV)) {
            m.f(builderD, charSequenceV, this.f11900b.n(), this.f11900b.u());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(builderD, this.f11900b.A());
        }
        int iF = this.f11900b.f();
        if (i10 >= 30) {
            o.a(builderD, iF);
        } else if (i10 >= 29) {
            n.b(builderD, androidx.biometric.b.c(iF));
        }
        w(m.c(builderD), getContext());
    }

    private void X() {
        Context applicationContext = requireContext().getApplicationContext();
        E.a aVarC = E.a.c(applicationContext);
        int iZ = z(aVarC);
        if (iZ != 0) {
            R(iZ, androidx.biometric.j.a(applicationContext, iZ));
            return;
        }
        if (isAdded()) {
            this.f11900b.V(true);
            if (!androidx.biometric.i.f(applicationContext, Build.MODEL)) {
                this.f11899a.postDelayed(new i(), 500L);
                androidx.biometric.k.A().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            }
            this.f11900b.O(0);
            x(aVarC, applicationContext);
        }
    }

    private void Y(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(t.f11983b);
        }
        this.f11900b.Y(2);
        this.f11900b.W(charSequence);
    }

    private static int z(E.a aVar) {
        if (aVar.f()) {
            return !aVar.e() ? 11 : 0;
        }
        return 12;
    }

    boolean H() {
        return Build.VERSION.SDK_INT <= 28 && androidx.biometric.b.c(this.f11900b.f());
    }

    void L(int i10, CharSequence charSequence) {
        if (!androidx.biometric.j.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && androidx.biometric.j.c(i10) && context != null && androidx.biometric.l.b(context) && androidx.biometric.b.c(this.f11900b.f())) {
            J();
            return;
        }
        if (!I()) {
            if (charSequence == null) {
                charSequence = getString(t.f11983b) + " " + i10;
            }
            R(i10, charSequence);
            return;
        }
        if (charSequence == null) {
            charSequence = androidx.biometric.j.a(getContext(), i10);
        }
        if (i10 == 5) {
            int iK = this.f11900b.k();
            if (iK == 0 || iK == 3) {
                S(i10, charSequence);
            }
            dismiss();
            return;
        }
        if (this.f11900b.E()) {
            R(i10, charSequence);
        } else {
            Y(charSequence);
            this.f11899a.postDelayed(new j(i10, charSequence), C());
        }
        this.f11900b.V(true);
    }

    void M() {
        if (I()) {
            Y(getString(t.f11990i));
        }
        T();
    }

    void N(CharSequence charSequence) {
        if (I()) {
            Y(charSequence);
        }
    }

    void O(BiometricPrompt.b bVar) {
        U(bVar);
    }

    void P() {
        CharSequence charSequenceV = this.f11900b.v();
        if (charSequenceV == null) {
            charSequenceV = getString(t.f11983b);
        }
        R(13, charSequenceV);
        y(2);
    }

    void Q() {
        J();
    }

    void R(int i10, CharSequence charSequence) {
        S(i10, charSequence);
        dismiss();
    }

    void Z() {
        if (this.f11900b.H()) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f11900b.d0(true);
        this.f11900b.N(true);
        if (I()) {
            X();
        } else {
            W();
        }
    }

    void dismiss() {
        this.f11900b.d0(false);
        B();
        if (!this.f11900b.B() && isAdded()) {
            getParentFragmentManager().r().m(this).h();
        }
        Context context = getContext();
        if (context == null || !androidx.biometric.i.e(context, Build.MODEL)) {
            return;
        }
        this.f11900b.T(true);
        this.f11899a.postDelayed(new r(this.f11900b), 600L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f11900b.R(false);
            D(i11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        A();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && androidx.biometric.b.c(this.f11900b.f())) {
            this.f11900b.Z(true);
            this.f11899a.postDelayed(new s(this.f11900b), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.f11900b.B() || E()) {
            return;
        }
        y(0);
    }

    void v(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        this.f11900b.c0(dVar);
        int iB = androidx.biometric.b.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && iB == 15 && cVar == null) {
            this.f11900b.S(androidx.biometric.h.a());
        } else {
            this.f11900b.S(cVar);
        }
        if (H()) {
            this.f11900b.b0(getString(t.f11982a));
        } else {
            this.f11900b.b0(null);
        }
        if (H() && androidx.biometric.e.g(activity).a(SetSpanOperation.SPAN_MAX_PRIORITY) != 0) {
            this.f11900b.N(true);
            J();
        } else if (this.f11900b.C()) {
            this.f11899a.postDelayed(new q(this), 600L);
        } else {
            Z();
        }
    }

    void w(android.hardware.biometrics.BiometricPrompt biometricPrompt, Context context) {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectD = androidx.biometric.h.d(this.f11900b.o());
        CancellationSignal cancellationSignalB = this.f11900b.l().b();
        p pVar = new p();
        BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallbackA = this.f11900b.g().a();
        try {
            if (cryptoObjectD == null) {
                m.b(biometricPrompt, cancellationSignalB, pVar, biometricPrompt$AuthenticationCallbackA);
            } else {
                m.a(biometricPrompt, cryptoObjectD, cancellationSignalB, pVar, biometricPrompt$AuthenticationCallbackA);
            }
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e10);
            R(1, context != null ? context.getString(t.f11983b) : "");
        }
    }

    void x(E.a aVar, Context context) {
        try {
            aVar.a(androidx.biometric.h.e(this.f11900b.o()), 0, this.f11900b.l().c(), this.f11900b.g().b(), null);
        } catch (NullPointerException e10) {
            Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e10);
            R(1, androidx.biometric.j.a(context, 1));
        }
    }

    void y(int i10) {
        if (i10 == 3 || !this.f11900b.F()) {
            if (I()) {
                this.f11900b.O(i10);
                if (i10 == 1) {
                    S(10, androidx.biometric.j.a(getContext(), 10));
                }
            }
            this.f11900b.l().a();
        }
    }
}
