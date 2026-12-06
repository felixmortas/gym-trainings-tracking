package M;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: M.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0809a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f4650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4651c;

    public C0809a(int i10, A a10, int i11) {
        this.f4649a = i10;
        this.f4650b = a10;
        this.f4651c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f4649a);
        this.f4650b.h0(this.f4651c, bundle);
    }
}
