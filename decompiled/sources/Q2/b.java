package Q2;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6123b;

    public b(int i10, boolean z10) {
        this.f6122a = i10;
        this.f6123b = z10;
    }

    @Override // Q2.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableB = aVar.b();
        if (drawableB == null) {
            drawableB = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableB, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f6123b);
        transitionDrawable.startTransition(this.f6122a);
        aVar.setDrawable(transitionDrawable);
        return true;
    }
}
