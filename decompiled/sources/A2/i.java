package A2;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M2.e f334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L.e f335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f336e;

    interface a {
        v a(v vVar);
    }

    public i(Class cls, Class cls2, Class cls3, List list, M2.e eVar, L.e eVar2) {
        this.f332a = cls;
        this.f333b = list;
        this.f334c = eVar;
        this.f335d = eVar2;
        this.f336e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v b(com.bumptech.glide.load.data.e eVar, int i10, int i11, p323y2.i iVar) {
        List list = (List) S2.k.d(this.f335d.acquire());
        try {
            return c(eVar, i10, i11, iVar, list);
        } finally {
            this.f335d.release(list);
        }
    }

    private v c(com.bumptech.glide.load.data.e eVar, int i10, int i11, p323y2.i iVar, List list) throws q {
        int size = this.f333b.size();
        v vVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            p323y2.k kVar = (p323y2.k) this.f333b.get(i12);
            try {
                if (kVar.a(eVar.a(), iVar)) {
                    vVarB = kVar.b(eVar.a(), i10, i11, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e10);
                }
                list.add(e10);
            }
            if (vVarB != null) {
                break;
            }
        }
        if (vVarB != null) {
            return vVarB;
        }
        throw new q(this.f336e, new ArrayList(list));
    }

    public v a(com.bumptech.glide.load.data.e eVar, int i10, int i11, p323y2.i iVar, a aVar) {
        return this.f334c.a(aVar.a(b(eVar, i10, i11, iVar)), iVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f332a + ", decoders=" + this.f333b + ", transcoder=" + this.f334c + '}';
    }
}
