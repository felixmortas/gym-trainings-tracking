package E0;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
class I implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f1701a;

    public I(MediaCodec mediaCodec) {
        this.f1701a = mediaCodec;
    }

    @Override // E0.k
    public void a(int i10, int i11, int i12, long j10, int i13) {
        this.f1701a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // E0.k
    public void b(Bundle bundle) {
        this.f1701a.setParameters(bundle);
    }

    @Override // E0.k
    public void c(int i10, int i11, p269u0.c cVar, long j10, int i12) {
        this.f1701a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // E0.k
    public void d() {
    }

    @Override // E0.k
    public void flush() {
    }

    @Override // E0.k
    public void shutdown() {
    }

    @Override // E0.k
    public void start() {
    }
}
