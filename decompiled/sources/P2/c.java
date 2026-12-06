package P2;

import S2.l;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.request.d f5640c;

    public c() {
        this(androidx.customview.widget.a.INVALID_ID, androidx.customview.widget.a.INVALID_ID);
    }

    @Override // P2.j
    public final void e(i iVar) {
        iVar.d(this.f5638a, this.f5639b);
    }

    @Override // P2.j
    public final void f(com.bumptech.glide.request.d dVar) {
        this.f5640c = dVar;
    }

    @Override // P2.j
    public final com.bumptech.glide.request.d getRequest() {
        return this.f5640c;
    }

    public c(int i10, int i11) {
        if (l.u(i10, i11)) {
            this.f5638a = i10;
            this.f5639b = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // P2.j
    public final void a(i iVar) {
    }

    @Override // P2.j
    public void c(Drawable drawable) {
    }

    @Override // P2.j
    public void g(Drawable drawable) {
    }
}
