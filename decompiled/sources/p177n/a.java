package p177n;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f32307e = new HashMap();

    @Override // p177n.b
    protected b.c c(Object obj) {
        return (b.c) this.f32307e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f32307e.containsKey(obj);
    }

    @Override // p177n.b
    public Object h(Object obj, Object obj2) {
        b.c cVarC = c(obj);
        if (cVarC != null) {
            return cVarC.f32313b;
        }
        this.f32307e.put(obj, g(obj, obj2));
        return null;
    }

    @Override // p177n.b
    public Object i(Object obj) {
        Object objI = super.i(obj);
        this.f32307e.remove(obj);
        return objI;
    }

    public Map.Entry l(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f32307e.get(obj)).f32315d;
        }
        return null;
    }
}
