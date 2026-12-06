package jc;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f30605a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30606b = p097gc.h.c("kotlinx.serialization.json.JsonElement", gc.c.a.f28803a, new p097gc.e[0], a.f30607a);

    static final class a extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30607a = new a();

        /* JADX INFO: renamed from: jc.k$a$a, reason: collision with other inner class name */
        static final class C0567a extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0567a f30608a = new C0567a();

            C0567a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p097gc.e invoke() {
                return z.f30632a.getDescriptor();
            }
        }

        static final class b extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f30609a = new b();

            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p097gc.e invoke() {
                return u.f30622a.getDescriptor();
            }
        }

        static final class c extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f30610a = new c();

            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p097gc.e invoke() {
                return q.f30617a.getDescriptor();
            }
        }

        static final class d extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f30611a = new d();

            d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p097gc.e invoke() {
                return x.f30627a.getDescriptor();
            }
        }

        static final class e extends kotlin.jvm.internal.r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f30612a = new e();

            e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p097gc.e invoke() {
                return jc.d.f30568a.getDescriptor();
            }
        }

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((p097gc.a) obj);
            return H.f36859a;
        }

        public final void invoke(p097gc.a buildSerialDescriptor) {
            kotlin.jvm.internal.q.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
            p097gc.a.b(buildSerialDescriptor, "JsonPrimitive", l.f(C0567a.f30608a), null, false, 12, null);
            p097gc.a.b(buildSerialDescriptor, "JsonNull", l.f(b.f30609a), null, false, 12, null);
            p097gc.a.b(buildSerialDescriptor, "JsonLiteral", l.f(c.f30610a), null, false, 12, null);
            p097gc.a.b(buildSerialDescriptor, "JsonObject", l.f(d.f30611a), null, false, 12, null);
            p097gc.a.b(buildSerialDescriptor, "JsonArray", l.f(e.f30612a), null, false, 12, null);
        }
    }

    private k() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return l.d(decoder).g();
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, i value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        if (value instanceof y) {
            encoder.r(z.f30632a, value);
        } else if (value instanceof v) {
            encoder.r(x.f30627a, value);
        } else if (value instanceof c) {
            encoder.r(d.f30568a, value);
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30606b;
    }
}
