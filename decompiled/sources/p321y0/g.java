package p321y0;

import O0.n;
import android.net.Uri;
import java.util.Map;
import p230r0.k;
import p334z0.b;
import p334z0.c;
import p334z0.d;
import p334z0.i;
import p334z0.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static k a(j jVar, String str, i iVar, int i10, Map map) {
        return new k.b().i(iVar.b(str)).h(iVar.f39014a).g(iVar.f39015b).f(c(jVar, iVar)).b(i10).e(map).a();
    }

    public static c b(p230r0.g gVar, Uri uri) {
        return (c) n.f(gVar, new d(), uri, 4);
    }

    public static String c(j jVar, i iVar) {
        String strK = jVar.k();
        return strK != null ? strK : iVar.b(((b) jVar.f39020c.get(0)).f38965a).toString();
    }
}
