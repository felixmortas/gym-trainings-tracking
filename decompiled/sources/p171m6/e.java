package p171m6;

import android.os.Parcel;
import com.facebook.react.uimanager.Spacing;
import p063e6.b;
import p063e6.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // p063e6.b
    protected final boolean l0(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                c.b(parcel);
                break;
            case 4:
                c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                c.b(parcel);
                break;
            case 7:
                c.b(parcel);
                break;
            case 8:
                l lVar = (l) c.a(parcel, l.CREATOR);
                c.b(parcel);
                c0(lVar);
                break;
            case Spacing.BLOCK /* 9 */:
                c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
