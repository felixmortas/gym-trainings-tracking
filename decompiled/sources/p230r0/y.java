package p230r0;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class y implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f35008a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g.a f35009b = new g.a() { // from class: r0.x
        @Override // r0.g.a
        public final g a() {
            return y.o();
        }
    };

    private y() {
    }

    public static /* synthetic */ y o() {
        return new y();
    }

    @Override // p230r0.g
    public long a(k kVar) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // p230r0.g
    public Uri l() {
        return null;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // p230r0.g
    public void close() {
    }

    @Override // p230r0.g
    public void m(C c10) {
    }
}
