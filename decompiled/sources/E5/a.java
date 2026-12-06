package E5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p209p5.b;
import p209p5.c;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: E5.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0040a extends b implements a {

        /* JADX INFO: renamed from: E5.a$a$a, reason: collision with other inner class name */
        public static class C0041a extends p209p5.a implements a {
            C0041a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // E5.a
            public final Bundle r(Bundle bundle) {
                Parcel parcelI0 = i0();
                c.b(parcelI0, bundle);
                Parcel parcelL0 = l0(parcelI0);
                Bundle bundle2 = (Bundle) c.a(parcelL0, Bundle.CREATOR);
                parcelL0.recycle();
                return bundle2;
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0041a(iBinder);
        }
    }

    Bundle r(Bundle bundle);
}
