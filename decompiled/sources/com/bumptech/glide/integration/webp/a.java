package com.bumptech.glide.integration.webp;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19009h;

    a(int i10, WebpFrame webpFrame) {
        this.f19002a = i10;
        this.f19003b = webpFrame.getXOffest();
        this.f19004c = webpFrame.getYOffest();
        this.f19005d = webpFrame.getWidth();
        this.f19006e = webpFrame.getHeight();
        this.f19007f = webpFrame.getDurationMs();
        this.f19008g = webpFrame.isBlendWithPreviousFrame();
        this.f19009h = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.f19002a + ", xOffset=" + this.f19003b + ", yOffset=" + this.f19004c + ", width=" + this.f19005d + ", height=" + this.f19006e + ", duration=" + this.f19007f + ", blendPreviousFrame=" + this.f19008g + ", disposeBackgroundColor=" + this.f19009h;
    }
}
