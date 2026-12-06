package O5;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class C extends A {
    C(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // O5.A
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // O5.A
    final boolean b() {
        return false;
    }
}
