package X9;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
final class r implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9522a;

    private r(List list) {
        this.f9522a = list;
    }

    static p h(List list) {
        return new r(Collections.unmodifiableList(list));
    }

    @Override // X9.p
    public String asString() {
        return (String) this.f9522a.stream().map(new Function() { // from class: X9.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((p) obj).asString();
            }
        }).collect(Collectors.joining(", ", "[", "]"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Objects.equals(this.f9522a, ((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.ARRAY;
    }

    public int hashCode() {
        return this.f9522a.hashCode();
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public List getValue() {
        return this.f9522a;
    }

    public String toString() {
        return "ValueArray{" + asString() + "}";
    }
}
