package P5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        long jP = -1;
        int iO = 0;
        String strE = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                strE = T5.b.e(parcel, iM);
            } else if (iJ == 2) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ != 3) {
                T5.b.s(parcel, iM);
            } else {
                jP = T5.b.p(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new C0840d(strE, iO, jP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0840d[i10];
    }
}
