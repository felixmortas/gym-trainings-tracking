package p222q5;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34713a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f34713a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f34713a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f34713a.equals(((c) obj).f34713a);
        }
        return false;
    }

    public int hashCode() {
        return this.f34713a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f34713a + "\"}";
    }
}
