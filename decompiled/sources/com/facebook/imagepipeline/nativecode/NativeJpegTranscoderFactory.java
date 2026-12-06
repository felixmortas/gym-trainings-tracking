package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
@p285v3.d
public class NativeJpegTranscoderFactory implements p234r4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19659c;

    @p285v3.d
    public NativeJpegTranscoderFactory(int i10, boolean z10, boolean z11) {
        this.f19657a = i10;
        this.f19658b = z10;
        this.f19659c = z11;
    }

    @Override // p234r4.d
    @p285v3.d
    public p234r4.c createImageTranscoder(p019b4.c cVar, boolean z10) {
        if (cVar != p019b4.b.f16848b) {
            return null;
        }
        return new NativeJpegTranscoder(z10, this.f19657a, this.f19658b, this.f19659c);
    }
}
