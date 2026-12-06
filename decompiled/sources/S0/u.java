package S0;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f6771a = new u() { // from class: S0.t
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return u.d();
        }
    };

    static /* synthetic */ InterfaceC0884p[] d() {
        return new InterfaceC0884p[0];
    }

    default InterfaceC0884p[] c(Uri uri, Map map) {
        return e();
    }

    InterfaceC0884p[] e();

    default u a(p1.s.a aVar) {
        return this;
    }

    default u b(boolean z10) {
        return this;
    }
}
