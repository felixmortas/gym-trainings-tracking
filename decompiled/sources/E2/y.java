package E2;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class y implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f1973b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f1974a;

    public y(n nVar) {
        this.f1974a = nVar;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, p323y2.i iVar) {
        return this.f1974a.b(new h(uri.toString()), i10, i11, iVar);
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f1973b.contains(uri.getScheme());
    }

    public static class a implements o {
        @Override // E2.o
        public n e(r rVar) {
            return new y(rVar.d(h.class, InputStream.class));
        }

        @Override // E2.o
        public void d() {
        }
    }
}
