package p061e4;

import com.facebook.imagepipeline.image.d;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class l implements InterfaceC1982a {

    class a implements D {
        a() {
        }

        @Override // p061e4.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(d dVar) {
            return dVar.getSizeInBytes();
        }
    }

    @Override // p061e4.InterfaceC1982a
    public n a(n nVar, p324y3.d dVar, x.a aVar, boolean z10, boolean z11, n.b bVar) {
        w wVar = new w(new a(), aVar, nVar, bVar, z10, z11);
        dVar.a(wVar);
        return wVar;
    }
}
