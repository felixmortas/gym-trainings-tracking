package p069ec;

import Pb.c;
import ic.AbstractC2037b;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p097gc.h;
import p097gc.i;
import p111hc.f;
import p293vb.H;
import p293vb.k;
import p293vb.n;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.E;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends AbstractC2037b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f27743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f27744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f27745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f27746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f27747e;

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f27749b;

        /* JADX INFO: renamed from: ec.e$a$a, reason: collision with other inner class name */
        static final class C0529a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e f27750a;

            /* JADX INFO: renamed from: ec.e$a$a$a, reason: collision with other inner class name */
            static final class C0530a extends r implements Function1 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f27751a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0530a(e eVar) {
                    super(1);
                    this.f27751a = eVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((p097gc.a) obj);
                    return H.f36859a;
                }

                public final void invoke(p097gc.a buildSerialDescriptor) {
                    q.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                    for (Map.Entry entry : this.f27751a.f27747e.entrySet()) {
                        p097gc.a.b(buildSerialDescriptor, (String) entry.getKey(), ((p069ec.b) entry.getValue()).getDescriptor(), null, false, 12, null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0529a(e eVar) {
                super(1);
                this.f27750a = eVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p097gc.a) obj);
                return H.f36859a;
            }

            public final void invoke(p097gc.a buildSerialDescriptor) {
                q.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                p097gc.a.b(buildSerialDescriptor, "type", p083fc.a.z(N.f30998a).getDescriptor(), null, false, 12, null);
                p097gc.a.b(buildSerialDescriptor, "value", h.c("kotlinx.serialization.Sealed<" + this.f27750a.e().d() + '>', i.a.f28834a, new p097gc.e[0], new C0530a(this.f27750a)), null, false, 12, null);
                buildSerialDescriptor.h(this.f27750a.f27744b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, e eVar) {
            super(0);
            this.f27748a = str;
            this.f27749b = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p097gc.e invoke() {
            return h.c(this.f27748a, gc.c.a.f28803a, new p097gc.e[0], new C0529a(this.f27749b));
        }
    }

    public static final class b implements E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f27752a;

        public b(Iterable iterable) {
            this.f27752a = iterable;
        }

        @Override // p306wb.E
        public Object a(Object obj) {
            return ((p069ec.b) ((Map.Entry) obj).getValue()).getDescriptor().i();
        }

        @Override // p306wb.E
        public Iterator b() {
            return this.f27752a.iterator();
        }
    }

    public e(String serialName, c baseClass, c[] subclasses, p069ec.b[] subclassSerializers) {
        q.g(serialName, "serialName");
        q.g(baseClass, "baseClass");
        q.g(subclasses, "subclasses");
        q.g(subclassSerializers, "subclassSerializers");
        this.f27743a = baseClass;
        this.f27744b = AbstractC2399p.k();
        this.f27745c = k.b(n.PUBLICATION, new a(serialName, this));
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + e().d() + " should be marked @Serializable");
        }
        Map mapV = L.v(AbstractC2392i.j0(subclasses, subclassSerializers));
        this.f27746d = mapV;
        b bVar = new b(mapV.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = bVar.b();
        while (itB.hasNext()) {
            Object next = itB.next();
            Object objA = bVar.a(next);
            Object obj = linkedHashMap.get(objA);
            if (obj == null) {
                linkedHashMap.containsKey(objA);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objA;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + e() + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(L.e(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (p069ec.b) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f27747e = linkedHashMap2;
    }

    @Override // ic.AbstractC2037b
    public p069ec.a c(p111hc.c decoder, String str) {
        q.g(decoder, "decoder");
        p069ec.b bVar = (p069ec.b) this.f27747e.get(str);
        return bVar != null ? bVar : super.c(decoder, str);
    }

    @Override // ic.AbstractC2037b
    public h d(f encoder, Object value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        h hVarD = (p069ec.b) this.f27746d.get(K.b(value.getClass()));
        if (hVarD == null) {
            hVarD = super.d(encoder, value);
        }
        if (hVarD != null) {
            return hVarD;
        }
        return null;
    }

    @Override // ic.AbstractC2037b
    public c e() {
        return this.f27743a;
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return (p097gc.e) this.f27745c.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(String serialName, c baseClass, c[] subclasses, p069ec.b[] subclassSerializers, Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        q.g(serialName, "serialName");
        q.g(baseClass, "baseClass");
        q.g(subclasses, "subclasses");
        q.g(subclassSerializers, "subclassSerializers");
        q.g(classAnnotations, "classAnnotations");
        this.f27744b = AbstractC2392i.d(classAnnotations);
    }
}
