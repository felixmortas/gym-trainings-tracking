package com.google.android.gms.auth;

import T5.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        int iO = 0;
        boolean zK = false;
        boolean zK2 = false;
        String strE = null;
        Long lQ = null;
        ArrayList arrayListF = null;
        String strE2 = null;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            switch (b.j(iM)) {
                case 1:
                    iO = b.o(parcel, iM);
                    break;
                case 2:
                    strE = b.e(parcel, iM);
                    break;
                case 3:
                    lQ = b.q(parcel, iM);
                    break;
                case 4:
                    zK = b.k(parcel, iM);
                    break;
                case 5:
                    zK2 = b.k(parcel, iM);
                    break;
                case 6:
                    arrayListF = b.f(parcel, iM);
                    break;
                case 7:
                    strE2 = b.e(parcel, iM);
                    break;
                default:
                    b.s(parcel, iM);
                    break;
            }
        }
        b.i(parcel, iT);
        return new TokenData(iO, strE, lQ, zK, zK2, arrayListF, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new TokenData[i10];
    }
}
