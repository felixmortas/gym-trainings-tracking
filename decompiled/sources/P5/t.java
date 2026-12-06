package P5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        PendingIntent pendingIntent = null;
        int iO = 0;
        int iO2 = 0;
        String strE = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                iO = T5.b.o(parcel, iM);
            } else if (iJ == 2) {
                iO2 = T5.b.o(parcel, iM);
            } else if (iJ == 3) {
                pendingIntent = (PendingIntent) T5.b.d(parcel, iM, PendingIntent.CREATOR);
            } else if (iJ != 4) {
                T5.b.s(parcel, iM);
            } else {
                strE = T5.b.e(parcel, iM);
            }
        }
        T5.b.i(parcel, iT);
        return new C0838b(iO, iO2, pendingIntent, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0838b[i10];
    }
}
