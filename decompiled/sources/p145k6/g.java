package p145k6;

import android.os.IBinder;
import android.os.IInterface;
import p105h6.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends n implements h {
    public static h b(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new f(iBinder);
    }
}
