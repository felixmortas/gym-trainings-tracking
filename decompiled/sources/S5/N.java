package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        int iO = -1;
        int iO2 = 0;
        int iO3 = 0;
        int iO4 = 0;
        int iO5 = 0;
        String strE = null;
        String strE2 = null;
        long jP = 0;
        long jP2 = 0;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            switch (T5.b.j(iM)) {
                case 1:
                    iO2 = T5.b.o(parcel, iM);
                    break;
                case 2:
                    iO3 = T5.b.o(parcel, iM);
                    break;
                case 3:
                    iO4 = T5.b.o(parcel, iM);
                    break;
                case 4:
                    jP = T5.b.p(parcel, iM);
                    break;
                case 5:
                    jP2 = T5.b.p(parcel, iM);
                    break;
                case 6:
                    strE = T5.b.e(parcel, iM);
                    break;
                case 7:
                    strE2 = T5.b.e(parcel, iM);
                    break;
                case 8:
                    iO5 = T5.b.o(parcel, iM);
                    break;
                case Spacing.BLOCK /* 9 */:
                    iO = T5.b.o(parcel, iM);
                    break;
                default:
                    T5.b.s(parcel, iM);
                    break;
            }
        }
        T5.b.i(parcel, iT);
        return new C0902n(iO2, iO3, iO4, jP, jP2, strE, strE2, iO5, iO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0902n[i10];
    }
}
