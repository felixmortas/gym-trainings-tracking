package L3;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class a implements p143k4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f4480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p143k4.a f4481b;

    public a(Resources resources, p143k4.a aVar) {
        this.f4480a = resources;
        this.f4481b = aVar;
    }

    private static boolean a(com.facebook.imagepipeline.image.e eVar) {
        return (eVar.p0() == 1 || eVar.p0() == 0) ? false : true;
    }

    private static boolean b(com.facebook.imagepipeline.image.e eVar) {
        return (eVar.H0() == 0 || eVar.H0() == -1) ? false : true;
    }

    @Override // p143k4.a
    public Drawable createDrawable(com.facebook.imagepipeline.image.d dVar) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("DefaultDrawableFactory#createDrawable");
            }
            if (!(dVar instanceof com.facebook.imagepipeline.image.e)) {
                p143k4.a aVar = this.f4481b;
                if (aVar == null || !aVar.supportsImageType(dVar)) {
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                    return null;
                }
                Drawable drawableCreateDrawable = this.f4481b.createDrawable(dVar);
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                return drawableCreateDrawable;
            }
            com.facebook.imagepipeline.image.e eVar = (com.facebook.imagepipeline.image.e) dVar;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f4480a, eVar.Y0());
            if (!b(eVar) && !a(eVar)) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                return bitmapDrawable;
            }
            com.facebook.drawee.drawable.h hVar = new com.facebook.drawee.drawable.h(bitmapDrawable, eVar.H0(), eVar.p0());
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            return hVar;
        } catch (Throwable th) {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            throw th;
        }
    }

    @Override // p143k4.a
    public boolean supportsImageType(com.facebook.imagepipeline.image.d dVar) {
        return true;
    }
}
