package S5;

import P5.C0838b;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends AbstractC0889a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7191g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AbstractC0891c abstractC0891c, int i10, Bundle bundle) {
        super(abstractC0891c, i10, null);
        this.f7191g = abstractC0891c;
    }

    @Override // S5.AbstractC0889a0
    protected final void f(C0838b c0838b) {
        if (this.f7191g.v() && AbstractC0891c.i0(this.f7191g)) {
            AbstractC0891c.e0(this.f7191g, 16);
        } else {
            this.f7191g.f7115p.c(c0838b);
            this.f7191g.N(c0838b);
        }
    }

    @Override // S5.AbstractC0889a0
    protected final boolean g() {
        this.f7191g.f7115p.c(C0838b.f5742e);
        return true;
    }
}
