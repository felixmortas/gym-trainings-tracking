package p020b5;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static class a extends IOException {
        a() {
            super("APNG Format error");
        }
    }

    public static boolean a(Reader reader) {
        p034c5.a aVar = reader instanceof p034c5.a ? (p034c5.a) reader : new p034c5.a(reader);
        try {
            if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
                throw new a();
            }
            while (aVar.available() > 0) {
                if (c(aVar) instanceof p020b5.a) {
                    return true;
                }
            }
            return false;
        } catch (IOException e10) {
            if (e10 instanceof a) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public static List b(p034c5.a aVar) throws a {
        if (!aVar.a("\u0089PNG") || !aVar.a("\r\n\u001a\n")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    private static e c(p034c5.a aVar) throws IOException {
        e jVar;
        int iPosition = aVar.position();
        int iC = aVar.c();
        int iB = aVar.b();
        if (iB == p020b5.a.f16871g) {
            jVar = new p020b5.a();
        } else if (iB == f.f16894n) {
            jVar = new f();
        } else if (iB == g.f16904f) {
            jVar = new g();
        } else if (iB == h.f16906e) {
            jVar = new h();
        } else if (iB == i.f16907e) {
            jVar = new i();
        } else {
            jVar = iB == j.f16908h ? new j() : new e();
        }
        jVar.f16893d = iPosition;
        jVar.f16891b = iB;
        jVar.f16890a = iC;
        jVar.c(aVar);
        jVar.f16892c = aVar.c();
        return jVar;
    }
}
