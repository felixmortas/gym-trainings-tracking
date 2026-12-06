package p284v2;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.j;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class c extends N2.c {
    @Override // N2.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        b bVar = new b(cVar.h());
        jVar.o(ByteBuffer.class, Bitmap.class, bVar);
        jVar.o(InputStream.class, Bitmap.class, new d(jVar.g(), bVar, cVar.g()));
    }
}
