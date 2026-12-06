package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        int iO = 0;
        boolean zK = false;
        boolean zK2 = false;
        int iO2 = 0;
        int iO3 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                zK = T5.b.k(parcel, iM);
            } else if (iJ == 3) {
                zK2 = T5.b.k(parcel, iM);
            } else if (iJ == 4) {
                iO2 = T5.b.o(parcel, iM);
            } else if (iJ != 5) {
                T5.b.s(parcel, iM);
            } else {
                iO3 = T5.b.o(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new C0906s(iO, zK, zK2, iO2, iO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0906s[i10];
    }
}
