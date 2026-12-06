package O5;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: O5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0827d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            if (T5.b.j(iM) != 1) {
                T5.b.s(parcel, iM);
            } else {
                intent = (Intent) T5.b.d(parcel, iM, Intent.CREATOR);
            }
        }
        T5.b.i(parcel, iT);
        return new C0824a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0824a[i10];
    }
}
