package S5;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: S5.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0899k extends IInterface {

    /* JADX INFO: renamed from: S5.k$a */
    public static abstract class a extends p091g6.b implements InterfaceC0899k {
        public static InterfaceC0899k b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC0899k ? (InterfaceC0899k) iInterfaceQueryLocalInterface : new z0(iBinder);
        }
    }

    Account k();
}
