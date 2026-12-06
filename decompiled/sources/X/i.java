package X;

import Jb.n;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f9277a = new LinkedHashSet();

    static final class a extends l implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9280c;

        a(Ab.d dVar) {
            super(3, dVar);
        }

        @Override // Jb.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(W.c cVar, Y.f fVar, Ab.d dVar) {
            a aVar = new a(dVar);
            aVar.f9279b = cVar;
            aVar.f9280c = fVar;
            return aVar.invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f9278a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            W.c cVar = (W.c) this.f9279b;
            Y.f fVar = (Y.f) this.f9280c;
            Set setKeySet = fVar.a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Y.f.a) it.next()).a());
            }
            Map mapA = cVar.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapA.entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Y.c cVarC = fVar.c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    cVarC.i(Y.h.a(str), value);
                } else if (value instanceof Float) {
                    cVarC.i(Y.h.d(str), value);
                } else if (value instanceof Integer) {
                    cVarC.i(Y.h.e(str), value);
                } else if (value instanceof Long) {
                    cVarC.i(Y.h.f(str), value);
                } else if (value instanceof String) {
                    cVarC.i(Y.h.g(str), value);
                } else if (value instanceof Set) {
                    Y.f.a aVarH = Y.h.h(str);
                    q.e(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    cVarC.i(aVarH, (Set) value);
                }
            }
            return cVarC.d();
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Set f9283c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, Ab.d dVar) {
            super(2, dVar);
            this.f9283c = set;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Y.f fVar, Ab.d dVar) {
            return ((b) create(fVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            b bVar = new b(this.f9283c, dVar);
            bVar.f9282b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f9281a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Set setKeySet = ((Y.f) this.f9282b).a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Y.f.a) it.next()).a());
            }
            boolean z10 = true;
            if (this.f9283c != i.c()) {
                Set set = this.f9283c;
                if (set == null || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }
    }

    public static final W.a a(Context context, String sharedPreferencesName, Set keysToMigrate) {
        q.g(context, "context");
        q.g(sharedPreferencesName, "sharedPreferencesName");
        q.g(keysToMigrate, "keysToMigrate");
        if (keysToMigrate != f9277a) {
            return new W.a(context, sharedPreferencesName, keysToMigrate, e(keysToMigrate), d());
        }
        return new W.a(context, sharedPreferencesName, null, e(keysToMigrate), d(), 4, null);
    }

    public static /* synthetic */ W.a b(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f9277a;
        }
        return a(context, str, set);
    }

    public static final Set c() {
        return f9277a;
    }

    private static final n d() {
        return new a(null);
    }

    private static final Function2 e(Set set) {
        return new b(set, null);
    }
}
