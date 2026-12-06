package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        String strE = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strE2 = "";
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 4) {
                strE = T5.b.e(parcel, iM);
            } else if (iJ == 7) {
                googleSignInAccount = (GoogleSignInAccount) T5.b.d(parcel, iM, GoogleSignInAccount.CREATOR);
            } else if (iJ != 8) {
                T5.b.s(parcel, iM);
            } else {
                strE2 = T5.b.e(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new SignInAccount(strE, googleSignInAccount, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
