package p183n5;

import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    static class a extends IOException {
        a() {
            super("WebP Format error");
        }
    }

    public static boolean a(Reader reader) {
        p196o5.a aVar = reader instanceof p196o5.a ? (p196o5.a) reader : new p196o5.a(reader);
        try {
            if (!aVar.f("RIFF")) {
                return false;
            }
            aVar.skip(4L);
            if (!aVar.f("WEBP")) {
                return false;
            }
            while (aVar.available() > 0) {
                e eVarC = c(aVar);
                if (eVarC instanceof k) {
                    return ((k) eVarC).e();
                }
            }
        } catch (IOException e10) {
            if (!(e10 instanceof a)) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static List b(p196o5.a aVar) throws a {
        if (!aVar.f("RIFF")) {
            throw new a();
        }
        aVar.skip(4L);
        if (!aVar.f("WEBP")) {
            throw new a();
        }
        ArrayList arrayList = new ArrayList();
        while (aVar.available() > 0) {
            arrayList.add(c(aVar));
        }
        return arrayList;
    }

    static e c(p196o5.a aVar) {
        e fVar;
        int iPosition = aVar.position();
        int iB = aVar.b();
        int iE = aVar.e();
        if (k.f32577g == iB) {
            fVar = new k();
        } else if (b.f32550f == iB) {
            fVar = new b();
        } else if (c.f32553m == iB) {
            fVar = new c();
        } else if (p183n5.a.f32549d == iB) {
            fVar = new p183n5.a();
        } else if (i.f32575d == iB) {
            fVar = new i();
        } else if (j.f32576d == iB) {
            fVar = new j();
        } else if (g.f32574d == iB) {
            fVar = new g();
        } else if (n.f32589d == iB) {
            fVar = new n();
        } else {
            fVar = f.f32573d == iB ? new f() : new e();
        }
        fVar.f32570a = iB;
        fVar.f32571b = iE;
        fVar.f32572c = iPosition;
        fVar.c(aVar);
        return fVar;
    }
}
