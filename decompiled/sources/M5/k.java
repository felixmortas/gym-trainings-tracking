package M5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        String strE = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
        boolean zK = false;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                bArrB = T5.b.b(parcel, iM);
            } else if (iJ == 2) {
                zK = T5.b.k(parcel, iM);
            } else if (iJ != 3) {
                T5.b.s(parcel, iM);
            } else {
                strE = T5.b.e(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new f(bArrB, zK, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f[i10];
    }
}
