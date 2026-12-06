package L5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Bundle bundleA = null;
        int iO = 0;
        int iO2 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                iO2 = T5.b.o(parcel, iM);
            } else if (iJ != 3) {
                T5.b.s(parcel, iM);
            } else {
                bundleA = T5.b.a(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new a(iO, iO2, bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
