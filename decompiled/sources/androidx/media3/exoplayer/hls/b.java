package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f14756a;

    class a extends LinkedHashMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f14757a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, float f10, boolean z10, int i11) {
            super(i10, f10, z10);
            this.f14757a = i11;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f14757a;
        }
    }

    public b(int i10) {
        this.f14756a = new a(i10 + 1, 1.0f, false, i10);
    }

    public byte[] a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.f14756a.get(uri);
    }

    public byte[] b(Uri uri, byte[] bArr) {
        return (byte[]) this.f14756a.put((Uri) AbstractC2240a.e(uri), (byte[]) AbstractC2240a.e(bArr));
    }

    public byte[] c(Uri uri) {
        return (byte[]) this.f14756a.remove(AbstractC2240a.e(uri));
    }
}
