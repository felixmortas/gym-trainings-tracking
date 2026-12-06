package p214pa;

import Fa.b;
import X9.e;
import X9.g;
import X9.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f34553a = new a();

    private static void a(h hVar, String str, b bVar) {
        List list = bVar.f2899e;
        Fa.a aVar = (Fa.a) list.get(0);
        if (aVar.f2884e != null) {
            hVar.b(e.a(str), j(list));
            return;
        }
        if (aVar.f2885f != null) {
            hVar.b(e.e(str), g(list));
        } else if (aVar.f2886g != null) {
            hVar.b(e.g(str), i(list));
        } else {
            if (aVar.f2887h == null) {
                throw new UnsupportedOperationException();
            }
            hVar.b(e.f(str), h(list));
        }
    }

    private static void b(h hVar, String str, Fa.a aVar) {
        if (aVar.f2884e != null) {
            hVar.b(e.b(str), aVar.f2884e);
            return;
        }
        if (aVar.f2885f != null) {
            hVar.b(e.d(str), aVar.f2885f);
            return;
        }
        if (aVar.f2886g != null) {
            hVar.b(e.h(str), aVar.f2886g);
            return;
        }
        if (aVar.f2887h != null) {
            hVar.b(e.c(str), aVar.f2887h);
            return;
        }
        b bVar = aVar.f2888i;
        if (bVar != null) {
            a(hVar, str, bVar);
        } else {
            hVar.b(e.b(str), "");
        }
    }

    private static Boolean c(Fa.a aVar) {
        return aVar.f2885f;
    }

    private static Double d(Fa.a aVar) {
        return aVar.f2887h;
    }

    private static Long e(Fa.a aVar) {
        return aVar.f2886g;
    }

    private static String f(Fa.a aVar) {
        return aVar.f2884e;
    }

    private static List g(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c((Fa.a) it.next()));
        }
        return arrayList;
    }

    private static List h(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Fa.a) it.next()));
        }
        return arrayList;
    }

    private static List i(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(e((Fa.a) it.next()));
        }
        return arrayList;
    }

    private static List j(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f((Fa.a) it.next()));
        }
        return arrayList;
    }

    public static a k() {
        return f34553a;
    }

    public g l(List list) {
        h hVarA = g.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fa.e eVar = (Fa.e) it.next();
            b(hVarA, eVar.f2920e, eVar.f2921f);
        }
        return hVarA.a();
    }
}
