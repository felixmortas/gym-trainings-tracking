package F2;

import E2.h;
import E2.n;
import E2.o;
import E2.r;
import java.io.InputStream;
import java.net.URL;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2266a;

    public g(n nVar) {
        this.f2266a = nVar;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(URL url, int i10, int i11, i iVar) {
        return this.f2266a.b(new h(url), i10, i11, iVar);
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(URL url) {
        return true;
    }

    public static class a implements o {
        @Override // E2.o
        public n e(r rVar) {
            return new g(rVar.d(h.class, InputStream.class));
        }

        @Override // E2.o
        public void d() {
        }
    }
}
