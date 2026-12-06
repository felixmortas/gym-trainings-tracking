package A2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L.e f429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f431d;

    public t(Class cls, Class cls2, Class cls3, List list, L.e eVar) {
        this.f428a = cls;
        this.f429b = eVar;
        this.f430c = (List) S2.k.c(list);
        this.f431d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v b(com.bumptech.glide.load.data.e eVar, p323y2.i iVar, int i10, int i11, i.a aVar, List list) throws q {
        int size = this.f430c.size();
        v vVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                vVarA = ((i) this.f430c.get(i12)).a(eVar, i10, i11, iVar, aVar);
            } catch (q e10) {
                list.add(e10);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.f431d, new ArrayList(list));
    }

    public v a(com.bumptech.glide.load.data.e eVar, p323y2.i iVar, int i10, int i11, i.a aVar) {
        List list = (List) S2.k.d(this.f429b.acquire());
        try {
            return b(eVar, iVar, i10, i11, aVar, list);
        } finally {
            this.f429b.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f430c.toArray()) + '}';
    }
}
