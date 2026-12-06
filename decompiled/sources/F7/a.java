package F7;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements H7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0060a f2638b = new C0060a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2639a;

    /* JADX INFO: renamed from: F7.a$a, reason: collision with other inner class name */
    public static final class C0060a {
        public /* synthetic */ C0060a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0060a() {
        }
    }

    public a(String key) {
        q.g(key, "key");
        this.f2639a = key;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // H7.a
    public b a(Map indexedTokens) {
        q.g(indexedTokens, "indexedTokens");
        Map map = (Map) indexedTokens.get(this.f2639a);
        Object next = null;
        if (map == null) {
            return null;
        }
        Iterator it = AbstractC2399p.o(map.get(G7.a.USER), map.get(G7.a.SUBSCRIPTION)).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String strB = ((b) next).b();
                if (strB == null) {
                    strB = "";
                }
                do {
                    Object next2 = it.next();
                    String strB2 = ((b) next2).b();
                    if (strB2 == null) {
                        strB2 = "";
                    }
                    if (strB.compareTo(strB2) < 0) {
                        next = next2;
                        strB = strB2;
                    }
                } while (it.hasNext());
            }
        }
        return (b) next;
    }

    @Override // H7.a
    public boolean b(Map indexedTokens) {
        q.g(indexedTokens, "indexedTokens");
        Map map = (Map) indexedTokens.get(this.f2639a);
        return (map == null || map.get(G7.a.USER) == null) ? false : true;
    }

    @Override // H7.a
    public String getId() {
        return "IamFetchReadyCondition";
    }
}
