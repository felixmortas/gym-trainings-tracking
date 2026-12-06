package p012ab;

import X9.e;
import X9.g;
import X9.h;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: ab.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1055c extends HashMap implements g {
    private static final long serialVersionUID = -5072696312123632376L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10362c = 0;

    private C1055c(long j10, int i10) {
        this.f10360a = j10;
        this.f10361b = i10;
    }

    public static C1055c f(long j10, int i10) {
        return new C1055c(j10, i10);
    }

    @Override // X9.g
    public h c() {
        return g.a().c(this);
    }

    @Override // java.util.HashMap, java.util.Map, X9.g
    public void forEach(BiConsumer biConsumer) {
        super.forEach(biConsumer);
    }

    public int h() {
        return this.f10362c;
    }

    public g j() {
        return g.a().c(this).a();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Object put(e eVar, Object obj) {
        if (obj == null) {
            return null;
        }
        this.f10362c++;
        if (size() < this.f10360a || containsKey(eVar)) {
            return super.put(eVar, AbstractC1054b.a(obj, this.f10361b));
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return "AttributesMap{data=" + super.toString() + ", capacity=" + this.f10360a + ", totalAddedValues=" + this.f10362c + '}';
    }
}
