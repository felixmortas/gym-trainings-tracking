package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class d extends f.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayoutManager f16372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.k f16373b;

    d(LinearLayoutManager linearLayoutManager) {
        this.f16372a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.f.i
    public void a(int i10) {
    }

    @Override // androidx.viewpager2.widget.f.i
    public void b(int i10, float f10, int i11) {
        if (this.f16373b == null) {
            return;
        }
        float f11 = -f10;
        for (int i12 = 0; i12 < this.f16372a.O(); i12++) {
            View viewN = this.f16372a.N(i12);
            if (viewN == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i12), Integer.valueOf(this.f16372a.O())));
            }
            this.f16373b.a(viewN, (this.f16372a.l0(viewN) - i10) + f11);
        }
    }

    @Override // androidx.viewpager2.widget.f.i
    public void c(int i10) {
    }

    f.k d() {
        return this.f16373b;
    }

    void e(f.k kVar) {
        this.f16373b = kVar;
    }
}
