package com.onesignal.otel;

import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends h implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f25737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Lazy f25738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Lazy f25739h;

    static final class a extends r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map invoke() {
            return L.f(w.a("SDK-Version", "onesignal/" + k.this.f25737f.g() + '/' + k.this.f25737f.q()));
        }
    }

    static final class b extends r implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p068eb.f invoke() {
            return P8.c.C0127c.f5836a.a(k.this.m(), k.this.l(), k.this.k(), k.this.f25737f.h());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g platformProvider, com.onesignal.otel.attributes.b osTopLevelFields, com.onesignal.otel.attributes.a osPerEventFields) {
        super(osTopLevelFields, osPerEventFields);
        q.g(platformProvider, "platformProvider");
        q.g(osTopLevelFields, "osTopLevelFields");
        q.g(osPerEventFields, "osPerEventFields");
        this.f25737f = platformProvider;
        this.f25738g = p293vb.k.a(new a());
        this.f25739h = p293vb.k.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String k() {
        return this.f25737f.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String l() {
        return this.f25737f.b();
    }

    @Override // com.onesignal.otel.f
    public p068eb.f b() {
        return (p068eb.f) this.f25739h.getValue();
    }

    @Override // com.onesignal.otel.h
    protected Xa.a g(Map attributes) {
        q.g(attributes, "attributes");
        Xa.a aVarA = Xa.a.d().b(P8.c.e.f5838a.a(P8.h.f5843a.a(attributes), m(), l(), k(), this.f25737f.h())).a();
        q.f(aVarA, "build(...)");
        return aVarA;
    }

    public final Map m() {
        return (Map) this.f25738g.getValue();
    }
}
