package M5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        boolean zK = false;
        ArrayList arrayListF = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                arrayListF = T5.b.f(parcel, iM);
            } else if (iJ != 2) {
                T5.b.s(parcel, iM);
            } else {
                zK = T5.b.k(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new c(arrayListF, zK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
