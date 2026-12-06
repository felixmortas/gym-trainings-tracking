package S5;

import R5.InterfaceC0854g;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class F extends G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f7059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ InterfaceC0854g f7060b;

    F(Intent intent, InterfaceC0854g interfaceC0854g, int i10) {
        this.f7059a = intent;
        this.f7060b = interfaceC0854g;
    }

    @Override // S5.G
    public final void a() {
        Intent intent = this.f7059a;
        if (intent != null) {
            this.f7060b.startActivityForResult(intent, 2);
        }
    }
}
