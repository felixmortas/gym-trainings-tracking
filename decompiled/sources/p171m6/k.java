package p171m6;

import S5.T;
import T5.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        T t10 = null;
        int iO = 0;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            int iJ = b.j(iM);
            if (iJ == 1) {
                iO = b.o(parcel, iM);
            } else if (iJ != 2) {
                b.s(parcel, iM);
            } else {
                t10 = (T) b.d(parcel, iM, T.CREATOR);
            }
        }
        b.i(parcel, iT);
        return new j(iO, t10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new j[i10];
    }
}
