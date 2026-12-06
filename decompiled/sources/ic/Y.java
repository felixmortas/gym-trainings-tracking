package ic;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class Y implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f29690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f29691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f29692c;

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f29693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y f29694b;

        /* JADX INFO: renamed from: ic.Y$a$a, reason: collision with other inner class name */
        static final class C0560a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Y f29695a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0560a(Y y10) {
                super(1);
                this.f29695a = y10;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p097gc.a) obj);
                return p293vb.H.f36859a;
            }

            public final void invoke(p097gc.a buildSerialDescriptor) {
                kotlin.jvm.internal.q.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.h(this.f29695a.f29691b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Y y10) {
            super(0);
            this.f29693a = str;
            this.f29694b = y10;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p097gc.e invoke() {
            return p097gc.h.c(this.f29693a, gc.j.d.f28839a, new p097gc.e[0], new C0560a(this.f29694b));
        }
    }

    public Y(String serialName, Object objectInstance) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(objectInstance, "objectInstance");
        this.f29690a = objectInstance;
        this.f29691b = AbstractC2399p.k();
        this.f29692c = p293vb.k.b(p293vb.n.PUBLICATION, new a(serialName, this));
    }

    @Override // p069ec.a
    public Object deserialize(p111hc.e decoder) {
        int iQ;
        kotlin.jvm.internal.q.g(decoder, "decoder");
        p097gc.e descriptor = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor);
        if (cVarB.o() || (iQ = cVarB.q(getDescriptor())) == -1) {
            p293vb.H h10 = p293vb.H.f36859a;
            cVarB.c(descriptor);
            return this.f29690a;
        }
        throw new p069ec.g("Unexpected index " + iQ);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return (p097gc.e) this.f29692c.getValue();
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, Object value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        encoder.b(getDescriptor()).c(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y(String serialName, Object objectInstance, Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(objectInstance, "objectInstance");
        kotlin.jvm.internal.q.g(classAnnotations, "classAnnotations");
        this.f29691b = AbstractC2392i.d(classAnnotations);
    }
}
