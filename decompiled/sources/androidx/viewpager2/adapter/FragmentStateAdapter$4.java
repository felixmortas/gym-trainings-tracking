package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$4 implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f16363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f16364b;

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
        if (aVar == AbstractC1203g.a.ON_DESTROY) {
            this.f16363a.removeCallbacks(this.f16364b);
            interfaceC1211o.getLifecycle().d(this);
        }
    }
}
