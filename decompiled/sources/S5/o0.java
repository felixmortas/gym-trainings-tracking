package S5;

import P5.C0840d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Bundle bundleA = null;
        C0894f c0894f = null;
        int iO = 0;
        C0840d[] c0840dArr = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                bundleA = T5.b.a(parcel, iM);
            } else if (iJ == 2) {
                c0840dArr = (C0840d[]) T5.b.g(parcel, iM, C0840d.CREATOR);
            } else if (iJ == 3) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ != 4) {
                T5.b.s(parcel, iM);
            } else {
                c0894f = (C0894f) T5.b.d(parcel, iM, C0894f.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new n0(bundleA, c0840dArr, iO, c0894f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new n0[i10];
    }
}
