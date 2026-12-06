package Y;

import Ob.k;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9616b;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9617a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(Map.Entry entry) {
            q.g(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((f.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? AbstractC2392i.V((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ c(Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @Override // Y.f
    public Map a() {
        p293vb.q qVar;
        Set<Map.Entry> setEntrySet = this.f9615a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.d(L.e(AbstractC2399p.u(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                q.f(bArrCopyOf, "copyOf(this, size)");
                qVar = new p293vb.q(key, bArrCopyOf);
            } else {
                qVar = new p293vb.q(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(qVar.c(), qVar.d());
        }
        return Y.a.b(linkedHashMap);
    }

    @Override // Y.f
    public Object b(f.a key) {
        q.g(key, "key");
        Object obj = this.f9615a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        q.f(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public final void e() {
        if (this.f9616b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zB;
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Map map = cVar.f9615a;
        if (map == this.f9615a) {
            return true;
        }
        if (map.size() != this.f9615a.size()) {
            return false;
        }
        Map map2 = cVar.f9615a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object obj2 = this.f9615a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zB = q.b(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zB = true;
                } else {
                    zB = false;
                }
            } else {
                zB = false;
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        this.f9616b.b(true);
    }

    public final void g(f.b... pairs) {
        q.g(pairs, "pairs");
        e();
        if (pairs.length <= 0) {
            return;
        }
        f.b bVar = pairs[0];
        throw null;
    }

    public final Object h(f.a key) {
        q.g(key, "key");
        e();
        return this.f9615a.remove(key);
    }

    public int hashCode() {
        Iterator it = this.f9615a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final void i(f.a key, Object obj) {
        q.g(key, "key");
        j(key, obj);
    }

    public final void j(f.a key, Object obj) {
        q.g(key, "key");
        e();
        if (obj == null) {
            h(key);
            return;
        }
        if (obj instanceof Set) {
            this.f9615a.put(key, Y.a.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f9615a.put(key, obj);
            return;
        }
        Map map = this.f9615a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        q.f(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    public String toString() {
        return AbstractC2399p.k0(this.f9615a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f9617a, 24, null);
    }

    public c(Map preferencesMap, boolean z10) {
        q.g(preferencesMap, "preferencesMap");
        this.f9615a = preferencesMap;
        this.f9616b = new b(z10);
    }
}
