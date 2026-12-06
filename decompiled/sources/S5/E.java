package S5;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class E extends G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7058c;

    E(Intent intent, Activity activity, int i10) {
        this.f7056a = intent;
        this.f7057b = activity;
        this.f7058c = i10;
    }

    @Override // S5.G
    public final void a() {
        Intent intent = this.f7056a;
        if (intent != null) {
            this.f7057b.startActivityForResult(intent, this.f7058c);
        }
    }
}
