package p282v0;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f36322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f36323l;

    private void b(long j10, int i10) {
        this.f36322k += j10;
        this.f36323l += i10;
    }

    public void a(long j10) {
        b(j10, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return N.H("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f36312a), Integer.valueOf(this.f36313b), Integer.valueOf(this.f36314c), Integer.valueOf(this.f36315d), Integer.valueOf(this.f36316e), Integer.valueOf(this.f36317f), Integer.valueOf(this.f36318g), Integer.valueOf(this.f36319h), Integer.valueOf(this.f36320i), Integer.valueOf(this.f36321j), Long.valueOf(this.f36322k), Integer.valueOf(this.f36323l));
    }
}
