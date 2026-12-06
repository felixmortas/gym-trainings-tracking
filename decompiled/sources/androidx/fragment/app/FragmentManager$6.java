package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;

/* JADX INFO: loaded from: classes.dex */
class FragmentManager$6 implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f13680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC1203g f13681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ I f13682c;

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
        if (aVar == AbstractC1203g.a.ON_START && ((Bundle) this.f13682c.f13719m.get(this.f13680a)) != null) {
            throw null;
        }
        if (aVar == AbstractC1203g.a.ON_DESTROY) {
            this.f13681b.d(this);
            this.f13682c.f13720n.remove(this.f13680a);
        }
    }
}
