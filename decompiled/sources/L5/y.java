package L5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        String strE = null;
        GoogleSignInOptions googleSignInOptions = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 2) {
                strE = T5.b.e(parcel, iM);
            } else if (iJ != 5) {
                T5.b.s(parcel, iM);
            } else {
                googleSignInOptions = (GoogleSignInOptions) T5.b.d(parcel, iM, GoogleSignInOptions.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new SignInConfiguration(strE, googleSignInOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInConfiguration[i10];
    }
}
