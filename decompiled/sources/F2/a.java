package F2;

import E2.m;
import E2.n;
import E2.o;
import E2.r;
import com.bumptech.glide.load.data.j;
import p323y2.h;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f2242b = h.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f2243a;

    public a(m mVar) {
        this.f2243a = mVar;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(E2.h hVar, int i10, int i11, i iVar) {
        m mVar = this.f2243a;
        if (mVar != null) {
            E2.h hVar2 = (E2.h) mVar.a(hVar, 0, 0);
            if (hVar2 == null) {
                this.f2243a.b(hVar, 0, 0, hVar);
            } else {
                hVar = hVar2;
            }
        }
        return new n.a(hVar, new j(hVar, ((Integer) iVar.a(f2242b)).intValue()));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(E2.h hVar) {
        return true;
    }

    /* JADX INFO: renamed from: F2.a$a, reason: collision with other inner class name */
    public static class C0053a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f2244a = new m(500);

        @Override // E2.o
        public n e(r rVar) {
            return new a(this.f2244a);
        }

        @Override // E2.o
        public void d() {
        }
    }
}
