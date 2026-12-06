package lc;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: lc.a$a, reason: collision with other inner class name */
    public static final class C0581a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p069ec.b f31926a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0581a(p069ec.b serializer) {
            super(null);
            q.g(serializer, "serializer");
            this.f31926a = serializer;
        }

        @Override // lc.a
        public p069ec.b a(List typeArgumentsSerializers) {
            q.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f31926a;
        }

        public final p069ec.b b() {
            return this.f31926a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C0581a) && q.b(((C0581a) obj).f31926a, this.f31926a);
        }

        public int hashCode() {
            return this.f31926a.hashCode();
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function1 f31927a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 provider) {
            super(null);
            q.g(provider, "provider");
            this.f31927a = provider;
        }

        @Override // lc.a
        public p069ec.b a(List typeArgumentsSerializers) {
            q.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return (p069ec.b) this.f31927a.invoke(typeArgumentsSerializers);
        }

        public final Function1 b() {
            return this.f31927a;
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract p069ec.b a(List list);

    private a() {
    }
}
