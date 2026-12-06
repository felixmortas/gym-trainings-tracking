package kc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2177y.a f30874a = new C2177y.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2177y.a f30875b = new C2177y.a();

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p097gc.e f30876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jc.b f30877b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p097gc.e eVar, jc.b bVar) {
            super(0);
            this.f30876a = eVar;
            this.f30877b = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map invoke() {
            return G.b(this.f30876a, this.f30877b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map b(p097gc.e eVar, jc.b bVar) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(bVar, eVar);
        l(eVar, bVar);
        int iE = eVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            List listG = eVar.g(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof jc.r) {
                    arrayList.add(obj);
                }
            }
            jc.r rVar = (jc.r) AbstractC2399p.v0(arrayList);
            if (rVar != null && (strArrNames = rVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.q.f(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, eVar, lowerCase2, i10);
                }
            }
            if (zD) {
                lowerCase = eVar.f(i10).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.q.f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, eVar, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? p306wb.L.h() : linkedHashMap;
    }

    private static final void c(Map map, p097gc.e eVar, String str, int i10) {
        String str2 = kotlin.jvm.internal.q.b(eVar.d(), gc.i.b.f28835a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new E("The suggested name '" + str + "' for " + str2 + ' ' + eVar.f(i10) + " is already one of the names for " + str2 + ' ' + eVar.f(((Number) p306wb.L.i(map, str)).intValue()) + " in " + eVar);
    }

    private static final boolean d(jc.b bVar, p097gc.e eVar) {
        return bVar.f().g() && kotlin.jvm.internal.q.b(eVar.d(), gc.i.b.f28835a);
    }

    public static final Map e(jc.b bVar, p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(bVar, "<this>");
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return (Map) jc.A.a(bVar).b(descriptor, f30874a, new a(descriptor, bVar));
    }

    public static final C2177y.a f() {
        return f30874a;
    }

    public static final String g(p097gc.e eVar, jc.b json, int i10) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(json, "json");
        l(eVar, json);
        return eVar.f(i10);
    }

    public static final int h(p097gc.e eVar, jc.b json, String name) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(name, "name");
        if (d(json, eVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.q.f(lowerCase, "toLowerCase(...)");
            return k(eVar, json, lowerCase);
        }
        l(eVar, json);
        int iC = eVar.c(name);
        return (iC == -3 && json.f().n()) ? k(eVar, json, name) : iC;
    }

    public static final int i(p097gc.e eVar, jc.b json, String name, String suffix) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        int iH = h(eVar, json, name);
        if (iH != -3) {
            return iH;
        }
        throw new p069ec.g(eVar.i() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static /* synthetic */ int j(p097gc.e eVar, jc.b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return i(eVar, bVar, str, str2);
    }

    private static final int k(p097gc.e eVar, jc.b bVar, String str) {
        Integer num = (Integer) e(bVar, eVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final jc.s l(p097gc.e eVar, jc.b json) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(json, "json");
        if (kotlin.jvm.internal.q.b(eVar.d(), gc.j.a.f28836a)) {
            json.f().k();
        }
        return null;
    }
}
