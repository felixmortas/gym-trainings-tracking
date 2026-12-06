package p007a6;

import android.os.IBinder;
import android.os.IInterface;
import p091g6.b;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: a6.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0212a extends b implements a {
        public AbstractBinderC0212a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static a b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new d(iBinder);
        }
    }
}
