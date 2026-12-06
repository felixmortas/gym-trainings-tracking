package p024b9;

import com.onesignal.user.internal.identity.b;
import com.onesignal.user.internal.subscriptions.d;
import com.onesignal.user.internal.subscriptions.e;
import com.onesignal.user.internal.subscriptions.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends V7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16951e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f16953d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002f  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:17:0x0039  */
        public final q a(d model) {
            f status;
            f fVar;
            boolean z10;
            kotlin.jvm.internal.q.g(model, "model");
            if (model.isDisabledInternally()) {
                return new q(Boolean.FALSE, f.UNSUBSCRIBE);
            }
            if (model.getOptedIn()) {
                f status2 = model.getStatus();
                fVar = f.SUBSCRIBED;
                if (status2 != fVar || model.getAddress().length() <= 0) {
                    if (model.getOptedIn()) {
                        status = model.getStatus();
                    } else {
                        status = f.UNSUBSCRIBE;
                    }
                    fVar = status;
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                if (model.getOptedIn()) {
                    status = f.UNSUBSCRIBE;
                } else {
                    status = model.getStatus();
                }
                fVar = status;
                z10 = false;
            }
            return new q(Boolean.valueOf(z10), fVar);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e store, U7.e opRepo, b _identityModelStore, com.onesignal.core.internal.config.b _configModelStore) {
        super(store, opRepo);
        kotlin.jvm.internal.q.g(store, "store");
        kotlin.jvm.internal.q.g(opRepo, "opRepo");
        kotlin.jvm.internal.q.g(_identityModelStore, "_identityModelStore");
        kotlin.jvm.internal.q.g(_configModelStore, "_configModelStore");
        this.f16952c = _identityModelStore;
        this.f16953d = _configModelStore;
    }

    @Override // V7.a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public U7.f b(d model) {
        kotlin.jvm.internal.q.g(model, "model");
        return new p010a9.c(((com.onesignal.core.internal.config.a) this.f16953d.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getExternalId(), model.getId());
    }

    @Override // V7.a
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public U7.f k(d model, String path, String property, Object obj, Object obj2) {
        kotlin.jvm.internal.q.g(model, "model");
        kotlin.jvm.internal.q.g(path, "path");
        kotlin.jvm.internal.q.g(property, "property");
        q qVarA = f16951e.a(model);
        return new p010a9.q(((com.onesignal.core.internal.config.a) this.f16953d.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getExternalId(), model.getId(), model.getType(), ((Boolean) qVarA.c()).booleanValue(), model.getAddress(), (f) qVarA.d());
    }

    @Override // V7.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public U7.f a(d model) {
        kotlin.jvm.internal.q.g(model, "model");
        q qVarA = f16951e.a(model);
        return new p010a9.a(((com.onesignal.core.internal.config.a) this.f16953d.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f16952c.a()).getExternalId(), model.getId(), model.getType(), ((Boolean) qVarA.c()).booleanValue(), model.getAddress(), (f) qVarA.d());
    }
}
