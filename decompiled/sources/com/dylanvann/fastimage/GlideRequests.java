package com.dylanvann.fastimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.c;
import com.bumptech.glide.m;
import com.bumptech.glide.manager.j;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class GlideRequests extends m {
    public GlideRequests(c cVar, j jVar, o oVar, Context context) {
        super(cVar, jVar, oVar, context);
    }

    @Override // com.bumptech.glide.m
    protected void setRequestOptions(h hVar) {
        if (hVar instanceof GlideOptions) {
            super.setRequestOptions(hVar);
        } else {
            super.setRequestOptions(new GlideOptions().apply((com.bumptech.glide.request.a) hVar));
        }
    }

    @Override // com.bumptech.glide.m
    public GlideRequests addDefaultRequestListener(g gVar) {
        return (GlideRequests) super.addDefaultRequestListener(gVar);
    }

    @Override // com.bumptech.glide.m
    public synchronized GlideRequests applyDefaultRequestOptions(h hVar) {
        return (GlideRequests) super.applyDefaultRequestOptions(hVar);
    }

    @Override // com.bumptech.glide.m
    public <ResourceType> GlideRequest<ResourceType> as(Class<ResourceType> cls) {
        return new GlideRequest<>(this.glide, this, cls, this.context);
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<Bitmap> asBitmap() {
        return (GlideRequest) super.asBitmap();
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<Drawable> asDrawable() {
        return (GlideRequest) super.asDrawable();
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<File> asFile() {
        return (GlideRequest) super.asFile();
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<L2.c> asGif() {
        return (GlideRequest) super.asGif();
    }

    @Override // com.bumptech.glide.m
    public synchronized GlideRequests clearOnStop() {
        return (GlideRequests) super.clearOnStop();
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<File> download(Object obj) {
        return (GlideRequest) super.download(obj);
    }

    @Override // com.bumptech.glide.m
    public GlideRequest<File> downloadOnly() {
        return (GlideRequest) super.downloadOnly();
    }

    @Override // com.bumptech.glide.m
    public synchronized GlideRequests setDefaultRequestOptions(h hVar) {
        return (GlideRequests) super.setDefaultRequestOptions(hVar);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m20load(Bitmap bitmap) {
        return (GlideRequest) super.m20load(bitmap);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m21load(Drawable drawable) {
        return (GlideRequest) super.m21load(drawable);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m26load(String str) {
        return (GlideRequest) super.m26load(str);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m22load(Uri uri) {
        return (GlideRequest) super.m22load(uri);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m23load(File file) {
        return (GlideRequest) super.m23load(file);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m24load(Integer num) {
        return (GlideRequest) super.m24load(num);
    }

    @Override // com.bumptech.glide.m
    @Deprecated
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m27load(URL url) {
        return (GlideRequest) super.m27load(url);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m28load(byte[] bArr) {
        return (GlideRequest) super.m28load(bArr);
    }

    @Override // com.bumptech.glide.m
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public GlideRequest<Drawable> m25load(Object obj) {
        return (GlideRequest) super.m25load(obj);
    }
}
