package p171m6;

import T5.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        ArrayList arrayListF = null;
        String strE = null;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            int iJ = b.j(iM);
            if (iJ == 1) {
                arrayListF = b.f(parcel, iM);
            } else if (iJ != 2) {
                b.s(parcel, iM);
            } else {
                strE = b.e(parcel, iM);
            }
        }
        b.i(parcel, iT);
        return new h(arrayListF, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
