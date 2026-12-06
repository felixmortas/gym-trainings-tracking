package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class X implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p069ec.b f29688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.e f29689b;

    public X(p069ec.b serializer) {
        kotlin.jvm.internal.q.g(serializer, "serializer");
        this.f29688a = serializer;
        this.f29689b = new j0(serializer.getDescriptor());
    }

    @Override // p069ec.a
    public Object deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return decoder.B() ? decoder.G(this.f29688a) : decoder.k();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && X.class == obj.getClass() && kotlin.jvm.internal.q.b(this.f29688a, ((X) obj).f29688a);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return this.f29689b;
    }

    public int hashCode() {
        return this.f29688a.hashCode();
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, Object obj) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        if (obj == null) {
            encoder.t();
        } else {
            encoder.z();
            encoder.r(this.f29688a, obj);
        }
    }
}
