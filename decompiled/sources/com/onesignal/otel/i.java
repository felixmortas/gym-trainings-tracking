package com.onesignal.otel;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends h implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f25736f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g platformProvider, com.onesignal.otel.attributes.b osTopLevelFields, com.onesignal.otel.attributes.a osPerEventFields) {
        super(osTopLevelFields, osPerEventFields);
        q.g(platformProvider, "platformProvider");
        q.g(osTopLevelFields, "osTopLevelFields");
        q.g(osPerEventFields, "osPerEventFields");
        this.f25736f = platformProvider;
    }

    @Override // com.onesignal.otel.h
    protected Xa.a g(Map attributes) {
        q.g(attributes, "attributes");
        Xa.a aVarA = Xa.a.d().b(P8.b.f5832a.a(P8.h.f5843a.a(attributes), this.f25736f.f(), this.f25736f.v())).a();
        q.f(aVarA, "build(...)");
        return aVarA;
    }
}
