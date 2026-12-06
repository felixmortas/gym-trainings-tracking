package X9;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class y implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9527a;

    private y(String str) {
        this.f9527a = str;
    }

    static p h(String str) {
        Objects.requireNonNull(str, "value must not be null");
        return new y(str);
    }

    @Override // X9.p
    public String asString() {
        return this.f9527a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Objects.equals(this.f9527a, ((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.STRING;
    }

    public int hashCode() {
        return this.f9527a.hashCode();
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return this.f9527a;
    }

    public String toString() {
        return "ValueString{" + this.f9527a + "}";
    }
}
