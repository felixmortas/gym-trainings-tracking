package com.bumptech.glide.integration.okhttp3;

import E2.h;
import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.bumptech.glide.j;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OkHttpGlideModule implements N2.b {
    @Override // N2.b
    public void a(Context context, d dVar) {
    }

    @Override // N2.b
    public void b(Context context, c cVar, j jVar) {
        jVar.u(h.class, InputStream.class, new b.a());
    }
}
