package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes2.dex */
public final class Y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Scope[] scopeArr = null;
        int iO = 0;
        int iO2 = 0;
        int iO3 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                iO2 = T5.b.o(parcel, iM);
            } else if (iJ == 3) {
                iO3 = T5.b.o(parcel, iM);
            } else if (iJ != 4) {
                T5.b.s(parcel, iM);
            } else {
                scopeArr = (Scope[]) T5.b.g(parcel, iM, Scope.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new X(iO, iO2, iO3, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new X[i10];
    }
}
