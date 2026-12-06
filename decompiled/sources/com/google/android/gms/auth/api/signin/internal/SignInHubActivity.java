package com.google.android.gms.auth.api.signin.internal;

import L5.r;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.AbstractActivityC1191u;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class SignInHubActivity extends AbstractActivityC1191u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f20833f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f20834a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SignInConfiguration f20835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Intent f20838e;

    private final void A(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.f20835b);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f20834a = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            z(17);
        }
    }

    private final void y() {
        getSupportLoaderManager().c(0, null, new a(this, null));
        f20833f = false;
    }

    private final void z(int i10) {
        Status status = new Status(i10);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f20833f = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, androidx.activity.ComponentActivity, android.app.Activity
    protected final void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f20834a) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.d() != null) {
                GoogleSignInAccount googleSignInAccountD = signInAccount.d();
                r rVarC = r.c(this);
                GoogleSignInOptions googleSignInOptionsD = this.f20835b.d();
                googleSignInAccountD.getClass();
                rVarC.e(googleSignInOptionsD, googleSignInAccountD);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountD);
                this.f20836c = true;
                this.f20837d = i11;
                this.f20838e = intent;
                y();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                z(intExtra);
                return;
            }
        }
        z(8);
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            z(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f20835b = signInConfiguration;
        if (bundle == null) {
            if (f20833f) {
                setResult(0);
                z(12502);
                return;
            } else {
                f20833f = true;
                A(action);
                return;
            }
        }
        boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
        this.f20836c = z10;
        if (z10) {
            this.f20837d = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            intent2.getClass();
            this.f20838e = intent2;
            y();
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f20833f = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f20836c);
        if (this.f20836c) {
            bundle.putInt("signInResultCode", this.f20837d);
            bundle.putParcelable("signInResultData", this.f20838e);
        }
    }
}
