package p171m6;

import P5.C0838b;
import S5.V;
import T5.b;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        C0838b c0838b = null;
        int iO = 0;
        V v10 = null;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            int iJ = b.j(iM);
            if (iJ == 1) {
                iO = b.o(parcel, iM);
            } else if (iJ == 2) {
                c0838b = (C0838b) b.d(parcel, iM, C0838b.CREATOR);
            } else if (iJ != 3) {
                b.s(parcel, iM);
            } else {
                v10 = (V) b.d(parcel, iM, V.CREATOR);
            }
        }
        b.i(parcel, iT);
        return new l(iO, c0838b, v10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
