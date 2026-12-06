package S5;

import P5.C0838b;
import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: renamed from: S5.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0889a0 extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f7093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7094f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC0889a0(AbstractC0891c abstractC0891c, int i10, Bundle bundle) {
        super(abstractC0891c, Boolean.TRUE);
        this.f7094f = abstractC0891c;
        this.f7092d = i10;
        this.f7093e = bundle;
    }

    @Override // S5.i0
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f7092d != 0) {
            this.f7094f.j0(1, null);
            Bundle bundle = this.f7093e;
            f(new C0838b(this.f7092d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f7094f.j0(1, null);
            f(new C0838b(8, null));
        }
    }

    protected abstract void f(C0838b c0838b);

    protected abstract boolean g();

    @Override // S5.i0
    protected final void b() {
    }
}
