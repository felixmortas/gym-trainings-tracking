package com.google.android.gms.common.api;

import P5.C0838b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        String strE = null;
        C0838b c0838b = null;
        int iO = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                strE = T5.b.e(parcel, iM);
            } else if (iJ == 3) {
                pendingIntent = (PendingIntent) T5.b.d(parcel, iM, PendingIntent.CREATOR);
            } else if (iJ != 4) {
                T5.b.s(parcel, iM);
            } else {
                c0838b = (C0838b) T5.b.d(parcel, iM, C0838b.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new Status(iO, strE, pendingIntent, c0838b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
