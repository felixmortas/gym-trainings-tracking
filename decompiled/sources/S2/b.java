package S2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p242s.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6890g;

    @Override // p242s.k, java.util.Map
    public void clear() {
        this.f6890g = 0;
        super.clear();
    }

    @Override // p242s.k
    public void g(p242s.k kVar) {
        this.f6890g = 0;
        super.g(kVar);
    }

    @Override // p242s.k
    public Object h(int i10) {
        this.f6890g = 0;
        return super.h(i10);
    }

    @Override // p242s.k, java.util.Map
    public int hashCode() {
        if (this.f6890g == 0) {
            this.f6890g = super.hashCode();
        }
        return this.f6890g;
    }

    @Override // p242s.k
    public Object i(int i10, Object obj) {
        this.f6890g = 0;
        return super.i(i10, obj);
    }

    @Override // p242s.k, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f6890g = 0;
        return super.put(obj, obj2);
    }
}
