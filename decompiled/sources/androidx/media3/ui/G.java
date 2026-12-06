package androidx.media3.ui;

/* JADX INFO: loaded from: classes.dex */
public interface G {

    public interface a {
        void D(G g10, long j10);

        void G(G g10, long j10, boolean z10);

        void k(G g10, long j10);
    }

    void a(a aVar);

    void b(long[] jArr, boolean[] zArr, int i10);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j10);

    void setDuration(long j10);

    void setEnabled(boolean z10);

    void setPosition(long j10);
}
