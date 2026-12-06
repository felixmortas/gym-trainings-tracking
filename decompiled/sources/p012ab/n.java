package p012ab;

import X9.g;
import Ya.f;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10378a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f10379b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f10380c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f10381d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f10382e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f10383f = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function f10384g;

    public n(Function function) {
        this.f10384g = function;
    }

    public static /* synthetic */ Object a(n nVar, String str, String str2, g gVar, String str3) {
        nVar.getClass();
        return nVar.i(f.a(str).d(str2).c(str3).b(gVar).a());
    }

    public static /* synthetic */ Map b(String str) {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Map c(String str) {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Object d(n nVar, g gVar, String str) {
        nVar.getClass();
        return nVar.i(f.a(str).b(gVar).a());
    }

    public static /* synthetic */ Object e(n nVar, String str, g gVar, String str2) {
        nVar.getClass();
        return nVar.i(f.a(str).d(str2).b(gVar).a());
    }

    public static /* synthetic */ Map f(String str) {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Map g(String str) {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Object h(n nVar, String str, g gVar, String str2) {
        nVar.getClass();
        return nVar.i(f.a(str).c(str2).b(gVar).a());
    }

    private Object i(f fVar) {
        Object objApply = this.f10384g.apply(fVar);
        synchronized (this.f10382e) {
            this.f10383f.add(objApply);
        }
        return objApply;
    }

    public Object j(final String str, final String str2, String str3, final g gVar) {
        if (str2 != null && str3 != null) {
            return ((Map) ((Map) this.f10381d.computeIfAbsent(str, new Function() { // from class: ab.f
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return n.g((String) obj);
                }
            })).computeIfAbsent(str2, new Function() { // from class: ab.g
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return n.f((String) obj);
                }
            })).computeIfAbsent(str3, new Function() { // from class: ab.h
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return n.a(this.f10366a, str, str2, gVar, (String) obj);
                }
            });
        }
        if (str2 != null) {
            return ((Map) this.f10379b.computeIfAbsent(str, new Function() { // from class: ab.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return n.b((String) obj);
                }
            })).computeIfAbsent(str2, new Function() { // from class: ab.j
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return n.e(this.f10370a, str, gVar, (String) obj);
                }
            });
        }
        return str3 != null ? ((Map) this.f10380c.computeIfAbsent(str, new Function() { // from class: ab.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return n.c((String) obj);
            }
        })).computeIfAbsent(str3, new Function() { // from class: ab.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return n.h(this.f10373a, str, gVar, (String) obj);
            }
        }) : this.f10378a.computeIfAbsent(str, new Function() { // from class: ab.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return n.d(this.f10376a, gVar, (String) obj);
            }
        });
    }
}
