package S5;

import P5.C0838b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        int iO = 0;
        boolean zK = false;
        boolean zK2 = false;
        IBinder iBinderN = null;
        C0838b c0838b = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                iBinderN = T5.b.n(parcel, iM);
            } else if (iJ == 3) {
                c0838b = (C0838b) T5.b.d(parcel, iM, C0838b.CREATOR);
            } else if (iJ == 4) {
                zK = T5.b.k(parcel, iM);
            } else if (iJ != 5) {
                T5.b.s(parcel, iM);
            } else {
                zK2 = T5.b.k(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new V(iO, iBinderN, c0838b, zK, zK2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new V[i10];
    }
}
