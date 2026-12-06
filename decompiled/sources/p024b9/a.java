package p024b9;

import U7.e;
import U7.f;
import V7.b;
import kotlin.jvm.internal.q;
import p010a9.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f16948c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.onesignal.user.internal.identity.b store, e opRepo, com.onesignal.core.internal.config.b _configModelStore) {
        super(store, opRepo);
        q.g(store, "store");
        q.g(opRepo, "opRepo");
        q.g(_configModelStore, "_configModelStore");
        this.f16948c = _configModelStore;
    }

    @Override // V7.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f a(com.onesignal.user.internal.identity.a model) {
        q.g(model, "model");
        return null;
    }

    @Override // V7.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f b(com.onesignal.user.internal.identity.a model, String path, String property, Object obj, Object obj2) {
        q.g(model, "model");
        q.g(path, "path");
        q.g(property, "property");
        return (obj2 == null || !(obj2 instanceof String)) ? new p010a9.b(((com.onesignal.core.internal.config.a) this.f16948c.a()).getAppId(), model.getOnesignalId(), model.getExternalId(), property) : new i(((com.onesignal.core.internal.config.a) this.f16948c.a()).getAppId(), model.getOnesignalId(), model.getExternalId(), property, (String) obj2);
    }
}
