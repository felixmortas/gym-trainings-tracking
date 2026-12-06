package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        C0906s c0906s = null;
        int[] iArrC = null;
        int[] iArrC2 = null;
        boolean zK = false;
        boolean zK2 = false;
        int iO = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            switch (T5.b.j(iM)) {
                case 1:
                    c0906s = (C0906s) T5.b.d(parcel, iM, C0906s.CREATOR);
                    break;
                case 2:
                    zK = T5.b.k(parcel, iM);
                    break;
                case 3:
                    zK2 = T5.b.k(parcel, iM);
                    break;
                case 4:
                    iArrC = T5.b.c(parcel, iM);
                    break;
                case 5:
                    iO = T5.b.o(parcel, iM);
                    break;
                case 6:
                    iArrC2 = T5.b.c(parcel, iM);
                    break;
                default:
                    T5.b.s(parcel, iM);
                    break;
            }
        }
        T5.b.i(parcel, iT);
        return new C0894f(c0906s, zK, zK2, iArrC, iO, iArrC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0894f[i10];
    }
}
