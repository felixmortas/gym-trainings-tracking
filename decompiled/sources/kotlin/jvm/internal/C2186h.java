package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: kotlin.jvm.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2186h implements Pb.c, InterfaceC2185g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f31005b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f31006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f31007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f31008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f31009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f31010g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f31011a;

    /* JADX INFO: renamed from: kotlin.jvm.internal.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Class jClass) {
            String str;
            q.g(jClass, "jClass");
            String str2 = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String str3 = (String) C2186h.f31009f.get(jClass.getName());
                return str3 == null ? jClass.getCanonicalName() : str3;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) C2186h.f31009f.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        public final String b(Class jClass) {
            String str;
            q.g(jClass, "jClass");
            String str2 = null;
            if (jClass.isAnonymousClass()) {
                return null;
            }
            if (!jClass.isLocalClass()) {
                if (!jClass.isArray()) {
                    String str3 = (String) C2186h.f31010g.get(jClass.getName());
                    return str3 == null ? jClass.getSimpleName() : str3;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) C2186h.f31010g.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                return str2 == null ? "Array" : str2;
            }
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                q.d(simpleName);
                String strK0 = Rb.m.K0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strK0 != null) {
                    return strK0;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                q.d(simpleName);
                return Rb.m.J0(simpleName, '$', null, 2, null);
            }
            q.d(simpleName);
            return Rb.m.K0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        public final boolean c(Object obj, Class jClass) {
            q.g(jClass, "jClass");
            Map map = C2186h.f31006c;
            q.e(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(jClass);
            if (num != null) {
                return O.k(obj, num.intValue());
            }
            if (jClass.isPrimitive()) {
                jClass = Ib.a.b(Ib.a.c(jClass));
            }
            return jClass.isInstance(obj);
        }

        private a() {
        }
    }

    static {
        List listN = AbstractC2399p.n(Function0.class, Function1.class, Function2.class, Jb.n.class, Jb.o.class, Jb.p.class, Jb.q.class, Jb.r.class, Jb.s.class, Jb.t.class, Jb.a.class, Jb.b.class, Jb.c.class, Jb.d.class, Jb.e.class, Jb.f.class, Jb.g.class, Jb.h.class, Jb.i.class, Jb.j.class, Jb.k.class, Jb.l.class, Jb.m.class);
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(listN, 10));
        int i10 = 0;
        for (Object obj : listN) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            arrayList.add(p293vb.w.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f31006c = p306wb.L.v(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f31007d = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f31008e = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        q.f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("kotlin.jvm.internal.");
            q.d(str);
            sb2.append(Rb.m.M0(str, com.amazon.a.a.o.c.a.b.f17916a, null, 2, null));
            sb2.append("CompanionObject");
            p293vb.q qVarA = p293vb.w.a(sb2.toString(), str + ".Companion");
            map3.put(qVarA.c(), qVarA.d());
        }
        for (Map.Entry entry : f31006c.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f31009f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p306wb.L.e(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), Rb.m.M0((String) entry2.getValue(), com.amazon.a.a.o.c.a.b.f17916a, null, 2, null));
        }
        f31010g = linkedHashMap;
    }

    public C2186h(Class jClass) {
        q.g(jClass, "jClass");
        this.f31011a = jClass;
    }

    @Override // Pb.c
    public boolean a(Object obj) {
        return f31005b.c(obj, b());
    }

    @Override // kotlin.jvm.internal.InterfaceC2185g
    public Class b() {
        return this.f31011a;
    }

    @Override // Pb.c
    public String c() {
        return f31005b.a(b());
    }

    @Override // Pb.c
    public String d() {
        return f31005b.b(b());
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2186h) && q.b(Ib.a.b(this), Ib.a.b((Pb.c) obj));
    }

    public int hashCode() {
        return Ib.a.b(this).hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
