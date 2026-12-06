package p171m6;

import L5.c;
import P5.C0838b;
import Q5.f;
import S5.AbstractC0891c;
import S5.AbstractC0896h;
import S5.AbstractC0905q;
import S5.C0893e;
import S5.InterfaceC0899k;
import S5.T;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import p158l6.e;

/* JADX INFO: loaded from: classes2.dex */
public class a extends AbstractC0896h implements e {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f32237T = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f32238I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final C0893e f32239Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Bundle f32240R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Integer f32241S;

    public a(Context context, Looper looper, boolean z10, C0893e c0893e, Bundle bundle, f.b bVar, f.c cVar) {
        super(context, looper, 44, c0893e, bVar, cVar);
        this.f32238I = true;
        this.f32239Q = c0893e;
        this.f32240R = bundle;
        this.f32241S = c0893e.i();
    }

    public static Bundle n0(C0893e c0893e) {
        c0893e.h();
        Integer numI = c0893e.i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c0893e.a());
        if (numI != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numI.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // S5.AbstractC0891c
    protected final Bundle C() {
        if (!A().getPackageName().equals(this.f32239Q.f())) {
            this.f32240R.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f32239Q.f());
        }
        return this.f32240R;
    }

    @Override // S5.AbstractC0891c
    protected final String G() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // S5.AbstractC0891c
    protected final String H() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p158l6.e
    public final void a() {
        h(new AbstractC0891c.d());
    }

    @Override // p158l6.e
    public final void f(f fVar) {
        AbstractC0905q.m(fVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountC = this.f32239Q.c();
            ((g) F()).q0(new j(1, new T(accountC, ((Integer) AbstractC0905q.l(this.f32241S)).intValue(), "<<default account>>".equals(accountC.name) ? c.b(A()).c() : null)), fVar);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fVar.c0(new l(1, new C0838b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // p158l6.e
    public final void i() {
        try {
            ((g) F()).o0(((Integer) AbstractC0905q.l(this.f32241S)).intValue());
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
        }
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final boolean j() {
        return this.f32238I;
    }

    @Override // p158l6.e
    public final void l(InterfaceC0899k interfaceC0899k, boolean z10) {
        try {
            ((g) F()).p0(interfaceC0899k, ((Integer) AbstractC0905q.l(this.f32241S)).intValue(), z10);
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
        }
    }

    @Override // S5.AbstractC0891c, Q5.a.f
    public final int n() {
        return 12451000;
    }

    @Override // S5.AbstractC0891c
    protected final /* synthetic */ IInterface u(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }
}
