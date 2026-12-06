package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.manager.o;
import com.dylanvann.fastimage.GlideRequests;

/* JADX INFO: loaded from: classes.dex */
final class a implements com.bumptech.glide.manager.n.b {
    a() {
    }

    @Override // com.bumptech.glide.manager.n.b
    public m a(c cVar, com.bumptech.glide.manager.j jVar, o oVar, Context context) {
        return new GlideRequests(cVar, jVar, oVar, context);
    }
}
