package L5;

import android.os.Parcel;
import com.facebook.react.uimanager.ReactStage;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends p035c6.b implements v {
    public u() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // p035c6.b
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case ReactStage.ON_ATTACH_TO_INSTANCE /* 101 */:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) p035c6.d.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) p035c6.d.a(parcel, Status.CREATOR);
                p035c6.d.b(parcel);
                u(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) p035c6.d.a(parcel, Status.CREATOR);
                p035c6.d.b(parcel);
                X(status2);
                break;
            case 103:
                Status status3 = (Status) p035c6.d.a(parcel, Status.CREATOR);
                p035c6.d.b(parcel);
                V(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
