package L5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.react.uimanager.ReactStage;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends p035c6.a implements IInterface {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void m0(v vVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelI0 = i0();
        p035c6.d.d(parcelI0, vVar);
        p035c6.d.c(parcelI0, googleSignInOptions);
        l0(103, parcelI0);
    }

    public final void n0(v vVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelI0 = i0();
        p035c6.d.d(parcelI0, vVar);
        p035c6.d.c(parcelI0, googleSignInOptions);
        l0(102, parcelI0);
    }

    public final void o0(v vVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelI0 = i0();
        p035c6.d.d(parcelI0, vVar);
        p035c6.d.c(parcelI0, googleSignInOptions);
        l0(ReactStage.ON_ATTACH_TO_INSTANCE, parcelI0);
    }
}
