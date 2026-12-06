package P2;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends k implements Q2.d.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animatable f5653h;

    public f(ImageView imageView) {
        super(imageView);
    }

    private void n(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f5653h = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f5653h = animatable;
        animatable.start();
    }

    private void p(Object obj) {
        o(obj);
        n(obj);
    }

    @Override // Q2.d.a
    public Drawable b() {
        return ((ImageView) this.f5658a).getDrawable();
    }

    @Override // P2.k, P2.a, P2.j
    public void c(Drawable drawable) {
        super.c(drawable);
        p(null);
        setDrawable(drawable);
    }

    @Override // P2.k, P2.a, P2.j
    public void d(Drawable drawable) {
        super.d(drawable);
        Animatable animatable = this.f5653h;
        if (animatable != null) {
            animatable.stop();
        }
        p(null);
        setDrawable(drawable);
    }

    @Override // P2.a, P2.j
    public void g(Drawable drawable) {
        super.g(drawable);
        p(null);
        setDrawable(drawable);
    }

    @Override // P2.j
    public void h(Object obj, Q2.d dVar) {
        if (dVar == null || !dVar.a(obj, this)) {
            p(obj);
        } else {
            n(obj);
        }
    }

    protected abstract void o(Object obj);

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
        Animatable animatable = this.f5653h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
        Animatable animatable = this.f5653h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // Q2.d.a
    public void setDrawable(Drawable drawable) {
        ((ImageView) this.f5658a).setImageDrawable(drawable);
    }
}
