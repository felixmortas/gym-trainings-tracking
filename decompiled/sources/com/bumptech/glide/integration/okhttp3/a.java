package com.bumptech.glide.integration.okhttp3;

import E2.h;
import N2.c;
import android.content.Context;
import com.bumptech.glide.j;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {
    @Override // N2.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        jVar.u(h.class, InputStream.class, new b.a());
    }
}
