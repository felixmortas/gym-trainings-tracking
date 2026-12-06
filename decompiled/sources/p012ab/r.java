package p012ab;

import Y9.e;
import Y9.g;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends HashMap implements g {
    private static final long serialVersionUID = -2674974862318200501L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10395c = 0;

    private r(long j10, int i10) {
        this.f10393a = j10;
        this.f10394b = i10;
    }

    public static r c(long j10, int i10) {
        return new r(j10, i10);
    }

    public int e() {
        return this.f10395c;
    }

    @Override // Y9.g
    public X9.g f() {
        return g().f();
    }

    @Override // java.util.HashMap, java.util.Map, Y9.g
    public void forEach(BiConsumer biConsumer) {
        super.forEach(biConsumer);
    }

    public g g() {
        return g.a().f(this).a();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object put(e eVar, Object obj) {
        if (obj == null) {
            return null;
        }
        this.f10395c++;
        if (size() < this.f10393a || containsKey(eVar)) {
            return super.put(eVar, AbstractC1054b.a(obj, this.f10394b));
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return "ExtendedAttributesMap{data=" + super.toString() + ", capacity=" + this.f10393a + ", totalAddedValues=" + this.f10395c + '}';
    }
}
