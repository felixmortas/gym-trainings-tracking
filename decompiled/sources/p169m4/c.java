package p169m4;

import com.facebook.imagepipeline.request.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32236a;

    public c(Set set) {
        this.f32236a = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar != null) {
                this.f32236a.add(eVar);
            }
        }
    }

    private void a(String str, Throwable th) {
        a.n("ForwardingRequestListener", str, th);
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerEvent(String str, String str2, String str3) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onProducerEvent(str, str2, str3);
            } catch (Exception e10) {
                a("InternalListener exception in onIntermediateChunkStart", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithCancellation(String str, String str2, Map map) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onProducerFinishWithCancellation(str, str2, map);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithCancellation", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithFailure(String str, String str2, Throwable th, Map map) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onProducerFinishWithFailure(str, str2, th, map);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithFailure", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithSuccess(String str, String str2, Map map) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onProducerFinishWithSuccess(str, str2, map);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerStart(String str, String str2) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onProducerStart(str, str2);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerStart", e10);
            }
        }
    }

    @Override // p169m4.e
    public void onRequestCancellation(String str) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onRequestCancellation(str);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestCancellation", e10);
            }
        }
    }

    @Override // p169m4.e
    public void onRequestFailure(b bVar, String str, Throwable th, boolean z10) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onRequestFailure(bVar, str, th, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestFailure", e10);
            }
        }
    }

    @Override // p169m4.e
    public void onRequestStart(b bVar, Object obj, String str, boolean z10) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onRequestStart(bVar, obj, str, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestStart", e10);
            }
        }
    }

    @Override // p169m4.e
    public void onRequestSuccess(b bVar, String str, boolean z10) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onRequestSuccess(bVar, str, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onRequestSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onUltimateProducerReached(String str, String str2, boolean z10) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((e) this.f32236a.get(i10)).onUltimateProducerReached(str, str2, z10);
            } catch (Exception e10) {
                a("InternalListener exception in onProducerFinishWithSuccess", e10);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public boolean requiresExtraMap(String str) {
        int size = this.f32236a.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((e) this.f32236a.get(i10)).requiresExtraMap(str)) {
                return true;
            }
        }
        return false;
    }

    public c(e... eVarArr) {
        this.f32236a = new ArrayList(eVarArr.length);
        for (e eVar : eVarArr) {
            if (eVar != null) {
                this.f32236a.add(eVar);
            }
        }
    }
}
