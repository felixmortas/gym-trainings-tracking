package p052d9;

import L7.f;
import U7.e;
import com.onesignal.common.c;
import com.onesignal.core.internal.startup.b;
import kotlin.jvm.internal.q;
import p010a9.h;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b, com.onesignal.session.internal.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f27509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f27510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f27511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f27512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f27513e;

    public a(f _applicationService, com.onesignal.session.internal.session.b _sessionService, e _operationRepo, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.identity.b _identityModelStore) {
        q.g(_applicationService, "_applicationService");
        q.g(_sessionService, "_sessionService");
        q.g(_operationRepo, "_operationRepo");
        q.g(_configModelStore, "_configModelStore");
        q.g(_identityModelStore, "_identityModelStore");
        this.f27509a = _applicationService;
        this.f27510b = _sessionService;
        this.f27511c = _operationRepo;
        this.f27512d = _configModelStore;
        this.f27513e = _identityModelStore;
    }

    private final void a() {
        if (c.f23648a.b(((com.onesignal.user.internal.identity.a) this.f27513e.a()).getOnesignalId()) || !this.f27509a.a()) {
            return;
        }
        e.a.a(this.f27511c, new h(((com.onesignal.core.internal.config.a) this.f27512d.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f27513e.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f27513e.a()).getExternalId()), false, 2, null);
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f27510b.B(this);
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        a();
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
    }
}
