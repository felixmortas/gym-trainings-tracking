package Y4;

import A2.v;
import G2.m;
import U2.g;
import U2.j;
import java.io.IOException;
import java.io.InputStream;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes2.dex */
public class a implements k {
    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) throws IOException {
        try {
            g gVarH = g.h(inputStream);
            if (i10 != Integer.MIN_VALUE) {
                gVarH.q(i10);
            }
            if (i11 != Integer.MIN_VALUE) {
                gVarH.p(i11);
            }
            return new m(gVarH);
        } catch (j e10) {
            throw new IOException("Cannot load SVG from stream", e10);
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        return true;
    }
}
