package S5;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes2.dex */
public final class U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Account account = null;
        int iO = 0;
        int iO2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                account = (Account) T5.b.d(parcel, iM, Account.CREATOR);
            } else if (iJ == 3) {
                iO2 = T5.b.o(parcel, iM);
            } else if (iJ != 4) {
                T5.b.s(parcel, iM);
            } else {
                googleSignInAccount = (GoogleSignInAccount) T5.b.d(parcel, iM, GoogleSignInAccount.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new T(iO, account, iO2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new T[i10];
    }
}
