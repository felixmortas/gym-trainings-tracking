package R5;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: R5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0852e extends IInterface {

    /* JADX INFO: renamed from: R5.e$a */
    public static abstract class a extends p063e6.b implements InterfaceC0852e {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // p063e6.b
        protected final boolean l0(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 != 1) {
                return false;
            }
            Status status = (Status) p063e6.c.a(parcel, Status.CREATOR);
            p063e6.c.b(parcel);
            O(status);
            return true;
        }
    }

    void O(Status status);
}
