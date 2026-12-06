package p103h4;

import F3.c;
import android.graphics.Bitmap;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends F3.b {
    @Override // F3.b
    public void onNewResultImpl(c cVar) {
        if (cVar.isFinished()) {
            a aVar = (a) cVar.getResult();
            try {
                onNewResultImpl((aVar == null || !(aVar.v() instanceof com.facebook.imagepipeline.image.c)) ? null : ((com.facebook.imagepipeline.image.c) aVar.v()).Y0());
            } finally {
                a.o(aVar);
            }
        }
    }

    protected abstract void onNewResultImpl(Bitmap bitmap);
}
