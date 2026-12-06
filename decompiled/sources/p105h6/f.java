package p105h6;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends n implements g {
    public f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // p105h6.n
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Y((C2033b) v.b(parcel, C2033b.CREATOR));
        } else {
            if (i10 != 2) {
                return false;
            }
            j();
        }
        return true;
    }
}
