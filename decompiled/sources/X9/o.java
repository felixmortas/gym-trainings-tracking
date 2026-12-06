package X9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9521a;

    private o(List list) {
        this.f9521a = list;
    }

    public static /* synthetic */ String i(j jVar) {
        return jVar.getKey() + com.amazon.a.a.o.b.f.f17905b + jVar.getValue().asString();
    }

    public static /* synthetic */ j[] j(int i10) {
        return new j[i10];
    }

    static p k(j... jVarArr) {
        Objects.requireNonNull(jVarArr, "value must not be null");
        ArrayList arrayList = new ArrayList(jVarArr.length);
        arrayList.addAll(Arrays.asList(jVarArr));
        return new o(Collections.unmodifiableList(arrayList));
    }

    static p l(Map map) {
        Objects.requireNonNull(map, "value must not be null");
        return k((j[]) map.entrySet().stream().map(new Function() { // from class: X9.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                return j.a((String) entry.getKey(), (p) entry.getValue());
            }
        }).toArray(new IntFunction() { // from class: X9.m
            @Override // java.util.function.IntFunction
            public final Object apply(int i10) {
                return o.j(i10);
            }
        }));
    }

    @Override // X9.p
    public String asString() {
        return (String) this.f9521a.stream().map(new Function() { // from class: X9.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return o.i((j) obj);
            }
        }).collect(Collectors.joining(", ", "[", "]"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Objects.equals(this.f9521a, ((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.KEY_VALUE_LIST;
    }

    public int hashCode() {
        return this.f9521a.hashCode();
    }

    @Override // X9.p
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List getValue() {
        return this.f9521a;
    }

    public String toString() {
        return "KeyValueList{" + asString() + "}";
    }
}
