package p171m6;

import T5.b;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        Intent intent = null;
        int iO = 0;
        int iO2 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            int iJ = b.j(iM);
            if (iJ == 1) {
                iO = b.o(parcel, iM);
            } else if (iJ == 2) {
                iO2 = b.o(parcel, iM);
            } else if (iJ != 3) {
                b.s(parcel, iM);
            } else {
                intent = (Intent) b.d(parcel, iM, Intent.CREATOR);
            }
        }
        b.i(parcel, iT);
        return new b(iO, iO2, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
