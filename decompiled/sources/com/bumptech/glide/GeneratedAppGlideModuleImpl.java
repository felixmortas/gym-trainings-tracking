package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.dylanvann.fastimage.FastImageGlideModule;
import com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FastImageGlideModule f18944a = new FastImageGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.dylanvann.fastimage.FastImageGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.avif.AvifGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.webp.WebpGlideLibraryModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.fastimage.svg.SvgModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.github.penfeizhou.animation.glide.GlideAnimationModule");
        }
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public Set a() {
        return Collections.EMPTY_SET;
    }

    @Override // N2.a
    public void applyOptions(Context context, d dVar) {
        this.f18944a.applyOptions(context, dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a();
    }

    @Override // N2.a
    public boolean isManifestParsingEnabled() {
        return this.f18944a.isManifestParsingEnabled();
    }

    @Override // N2.c
    public void registerComponents(Context context, c cVar, j jVar) {
        new p284v2.c().registerComponents(context, cVar, jVar);
        new com.bumptech.glide.integration.okhttp3.a().registerComponents(context, cVar, jVar);
        new com.bumptech.glide.integration.webp.b().registerComponents(context, cVar, jVar);
        new FastImageOkHttpProgressGlideModule().registerComponents(context, cVar, jVar);
        new Y4.c().registerComponents(context, cVar, jVar);
        new p144k5.e().registerComponents(context, cVar, jVar);
        this.f18944a.registerComponents(context, cVar, jVar);
    }
}
