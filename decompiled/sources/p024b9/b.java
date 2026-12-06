package p024b9;

import Rb.m;
import U7.e;
import U7.f;
import com.onesignal.user.internal.properties.a;
import kotlin.jvm.internal.q;
import p010a9.d;
import p010a9.j;
import p010a9.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends V7.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f16949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f16950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.onesignal.user.internal.properties.b store, e opRepo, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.identity.b _identityModelStore) {
        super(store, opRepo);
        q.g(store, "store");
        q.g(opRepo, "opRepo");
        q.g(_configModelStore, "_configModelStore");
        q.g(_identityModelStore, "_identityModelStore");
        this.f16949c = _configModelStore;
        this.f16950d = _identityModelStore;
    }

    @Override // V7.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f a(a model) {
        q.g(model, "model");
        return null;
    }

    @Override // V7.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f b(a model, String path, String property, Object obj, Object obj2) {
        q.g(model, "model");
        q.g(path, "path");
        q.g(property, "property");
        if (m.I(path, "locationTimestamp", false, 2, null) || m.I(path, "locationBackground", false, 2, null) || m.I(path, "locationType", false, 2, null) || m.I(path, "locationAccuracy", false, 2, null)) {
            return null;
        }
        String externalId = ((com.onesignal.user.internal.identity.a) this.f16950d.a()).getExternalId();
        if (m.I(path, "tags", false, 2, null)) {
            return (obj2 == null || !(obj2 instanceof String)) ? new d(((com.onesignal.core.internal.config.a) this.f16949c.a()).getAppId(), model.getOnesignalId(), externalId, property) : new k(((com.onesignal.core.internal.config.a) this.f16949c.a()).getAppId(), model.getOnesignalId(), externalId, property, (String) obj2);
        }
        return new j(((com.onesignal.core.internal.config.a) this.f16949c.a()).getAppId(), model.getOnesignalId(), externalId, property, obj2);
    }
}
