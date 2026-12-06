package p105h6;

import android.location.Location;
import com.google.android.gms.common.api.internal.C1516d;
import p145k6.j;

/* JADX INFO: loaded from: classes2.dex */
final class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1516d f29375a;

    k(C1516d c1516d) {
        this.f29375a = c1516d;
    }

    @Override // p145k6.k
    public final synchronized void f(Location location) {
        this.f29375a.c(new j(this, location));
    }

    public final synchronized void j() {
        this.f29375a.a();
    }
}
