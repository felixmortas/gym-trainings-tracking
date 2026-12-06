package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        String strE4 = null;
        Uri uri = null;
        String strE5 = null;
        String strE6 = null;
        ArrayList arrayListH = null;
        String strE7 = null;
        String strE8 = null;
        long jP = 0;
        int iO = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            switch (T5.b.j(iM)) {
                case 1:
                    iO = T5.b.o(parcel, iM);
                    break;
                case 2:
                    strE = T5.b.e(parcel, iM);
                    break;
                case 3:
                    strE2 = T5.b.e(parcel, iM);
                    break;
                case 4:
                    strE3 = T5.b.e(parcel, iM);
                    break;
                case 5:
                    strE4 = T5.b.e(parcel, iM);
                    break;
                case 6:
                    uri = (Uri) T5.b.d(parcel, iM, Uri.CREATOR);
                    break;
                case 7:
                    strE5 = T5.b.e(parcel, iM);
                    break;
                case 8:
                    jP = T5.b.p(parcel, iM);
                    break;
                case Spacing.BLOCK /* 9 */:
                    strE6 = T5.b.e(parcel, iM);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    arrayListH = T5.b.h(parcel, iM, Scope.CREATOR);
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    strE7 = T5.b.e(parcel, iM);
                    break;
                case 12:
                    strE8 = T5.b.e(parcel, iM);
                    break;
                default:
                    T5.b.s(parcel, iM);
                    break;
            }
        }
        T5.b.i(parcel, iT);
        return new GoogleSignInAccount(iO, strE, strE2, strE3, strE4, uri, strE5, jP, strE6, arrayListH, strE7, strE8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
