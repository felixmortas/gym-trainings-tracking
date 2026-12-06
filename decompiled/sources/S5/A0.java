package S5;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A0 extends p091g6.b implements b0 {
    public A0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // p091g6.b
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            p007a6.a aVarL = l();
            parcel2.writeNoException();
            p091g6.c.c(parcel2, aVarL);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iJ = j();
            parcel2.writeNoException();
            parcel2.writeInt(iJ);
        }
        return true;
    }
}
