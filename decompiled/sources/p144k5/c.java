package p144k5;

import A2.v;
import B2.d;
import H2.C0778g;
import M2.e;
import com.github.penfeizhou.animation.decode.b;
import java.io.IOException;
import p323y2.i;

/* JADX INFO: loaded from: classes2.dex */
class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f30799a;

    c(d dVar) {
        this.f30799a = dVar;
    }

    @Override // M2.e
    public v a(v vVar, i iVar) {
        try {
            return C0778g.d(((b) vVar.get()).v(0), this.f30799a);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
