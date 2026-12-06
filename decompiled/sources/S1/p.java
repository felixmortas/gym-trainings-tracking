package S1;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebSettingsBoundaryInterface f6804a;

    public p(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f6804a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f6804a.setForceDark(i10);
    }

    public void b(int i10) {
        this.f6804a.setForceDarkBehavior(i10);
    }

    public void c(boolean z10) {
        this.f6804a.setPaymentRequestEnabled(z10);
    }
}
