package ic;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E {

    public static final class a implements C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p069ec.b f29661a;

        a(p069ec.b bVar) {
            this.f29661a = bVar;
        }

        @Override // ic.C
        public p069ec.b[] childSerializers() {
            return new p069ec.b[]{this.f29661a};
        }

        @Override // p069ec.a
        public Object deserialize(p111hc.e decoder) {
            kotlin.jvm.internal.q.g(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // p069ec.b, p069ec.h, p069ec.a
        public p097gc.e getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // p069ec.h
        public void serialize(p111hc.f encoder, Object obj) {
            kotlin.jvm.internal.q.g(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // ic.C
        public p069ec.b[] typeParametersSerializers() {
            return C.a.a(this);
        }
    }

    public static final p097gc.e a(String name, p069ec.b primitiveSerializer) {
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(primitiveSerializer, "primitiveSerializer");
        return new D(name, new a(primitiveSerializer));
    }
}
