package p205p1;

import K6.f;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2242c;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public e a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new e(AbstractC2242c.a(new f() { // from class: p1.a
            @Override // K6.f
            public final Object apply(Object obj) {
                return p178n0.a.b((Bundle) obj);
            }
        }, (ArrayList) AbstractC2240a.e(bundle.getParcelableArrayList("c"))), j10, bundle.getLong("d"));
    }
}
