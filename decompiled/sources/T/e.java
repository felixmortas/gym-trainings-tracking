package T;

/* JADX INFO: loaded from: classes.dex */
public final class e extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7319c;

    public e(Object obj, int i10, int i11) {
        super(i11, null);
        this.f7318b = obj;
        this.f7319c = i10;
    }

    public final void b() {
        Object obj = this.f7318b;
        if ((obj != null ? obj.hashCode() : 0) != this.f7319c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f7318b;
    }
}
