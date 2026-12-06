package M5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Bundle bundleA = null;
        ArrayList arrayListH = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            int iJ = T5.b.j(iM);
            if (iJ == 1) {
                bundleA = T5.b.a(parcel, iM);
            } else if (iJ != 2) {
                T5.b.s(parcel, iM);
            } else {
                arrayListH = T5.b.h(parcel, iM, e.a.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new e(bundleA, arrayListH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new e[i10];
    }
}
