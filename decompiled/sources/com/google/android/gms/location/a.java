package com.google.android.gms.location;

import T5.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        int iO = 102;
        long jP = 3600000;
        long jP2 = 600000;
        boolean zK = false;
        boolean zK2 = false;
        long jP3 = Long.MAX_VALUE;
        int iO2 = Integer.MAX_VALUE;
        float fL = 0.0f;
        long jP4 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            switch (b.j(iM)) {
                case 1:
                    iO = b.o(parcel, iM);
                    break;
                case 2:
                    jP = b.p(parcel, iM);
                    break;
                case 3:
                    jP2 = b.p(parcel, iM);
                    break;
                case 4:
                    zK = b.k(parcel, iM);
                    break;
                case 5:
                    jP3 = b.p(parcel, iM);
                    break;
                case 6:
                    iO2 = b.o(parcel, iM);
                    break;
                case 7:
                    fL = b.l(parcel, iM);
                    break;
                case 8:
                    jP4 = b.p(parcel, iM);
                    break;
                case Spacing.BLOCK /* 9 */:
                    zK2 = b.k(parcel, iM);
                    break;
                default:
                    b.s(parcel, iM);
                    break;
            }
        }
        b.i(parcel, iT);
        return new LocationRequest(iO, jP, jP2, zK, jP3, iO2, fL, jP4, zK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
