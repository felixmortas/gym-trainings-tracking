package L5;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends p035c6.b implements t {
    public s() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // p035c6.b
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            p();
        } else {
            if (i10 != 2) {
                return false;
            }
            m();
        }
        return true;
    }
}
