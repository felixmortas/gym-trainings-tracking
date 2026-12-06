package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1559h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        int iO = 0;
        String strE = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ != 2) {
                T5.b.s(parcel, iM);
            } else {
                strE = T5.b.e(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new C1556g(iO, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1556g[i10];
    }
}
