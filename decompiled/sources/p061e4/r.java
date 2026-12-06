package p061e4;

import p285v3.n;
import p324y3.d;
import p324y3.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    class a implements D {
        a() {
        }

        @Override // p061e4.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(h hVar) {
            return hVar.size();
        }
    }

    public static n a(n nVar, d dVar, x.a aVar) {
        w wVar = new w(new a(), aVar, nVar, null, false, false);
        dVar.a(wVar);
        return wVar;
    }
}
