package G5;

import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.internal.auth.AbstractBinderC1569k0;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f3048b;

    g(String str, Bundle bundle) {
        this.f3047a = str;
        this.f3048b = bundle;
    }

    @Override // G5.h
    public final /* bridge */ /* synthetic */ Object a(IBinder iBinder) throws a, IOException {
        Bundle bundleC = AbstractBinderC1569k0.b(iBinder).C(this.f3047a, this.f3048b);
        i.f(bundleC);
        String string = bundleC.getString("Error");
        if (bundleC.getBoolean("booleanResult")) {
            return null;
        }
        throw new a(string);
    }
}
