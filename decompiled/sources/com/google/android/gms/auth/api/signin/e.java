package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        ArrayList arrayListH = null;
        Account account = null;
        String strE = null;
        String strE2 = null;
        ArrayList arrayListH2 = null;
        String strE3 = null;
        int iO = 0;
        boolean zK = false;
        boolean zK2 = false;
        boolean zK3 = false;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            switch (T5.b.j(iM)) {
                case 1:
                    iO = T5.b.o(parcel, iM);
                    break;
                case 2:
                    arrayListH = T5.b.h(parcel, iM, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) T5.b.d(parcel, iM, Account.CREATOR);
                    break;
                case 4:
                    zK = T5.b.k(parcel, iM);
                    break;
                case 5:
                    zK2 = T5.b.k(parcel, iM);
                    break;
                case 6:
                    zK3 = T5.b.k(parcel, iM);
                    break;
                case 7:
                    strE = T5.b.e(parcel, iM);
                    break;
                case 8:
                    strE2 = T5.b.e(parcel, iM);
                    break;
                case Spacing.BLOCK /* 9 */:
                    arrayListH2 = T5.b.h(parcel, iM, L5.a.CREATOR);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    strE3 = T5.b.e(parcel, iM);
                    break;
                default:
                    T5.b.s(parcel, iM);
                    break;
            }
        }
        T5.b.i(parcel, iT);
        return new GoogleSignInOptions(iO, arrayListH, account, zK, zK2, zK3, strE, strE2, arrayListH2, strE3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
