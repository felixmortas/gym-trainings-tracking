package Y4;

import U2.g;
import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import com.bumptech.glide.j;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class c extends N2.c {
    @Override // N2.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        jVar.t(g.class, PictureDrawable.class, new b()).b(InputStream.class, g.class, new a());
    }
}
