package jc;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30568a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30569b = a.f30570b;

    private static final class a implements p097gc.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f30570b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f30571c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p097gc.e f30572a = p083fc.a.g(k.f30605a).getDescriptor();

        private a() {
        }

        @Override // p097gc.e
        public boolean b() {
            return this.f30572a.b();
        }

        @Override // p097gc.e
        public int c(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            return this.f30572a.c(name);
        }

        @Override // p097gc.e
        public p097gc.i d() {
            return this.f30572a.d();
        }

        @Override // p097gc.e
        public int e() {
            return this.f30572a.e();
        }

        @Override // p097gc.e
        public String f(int i10) {
            return this.f30572a.f(i10);
        }

        @Override // p097gc.e
        public List g(int i10) {
            return this.f30572a.g(i10);
        }

        @Override // p097gc.e
        public List getAnnotations() {
            return this.f30572a.getAnnotations();
        }

        @Override // p097gc.e
        public p097gc.e h(int i10) {
            return this.f30572a.h(i10);
        }

        @Override // p097gc.e
        public String i() {
            return f30571c;
        }

        @Override // p097gc.e
        public boolean isInline() {
            return this.f30572a.isInline();
        }

        @Override // p097gc.e
        public boolean j(int i10) {
            return this.f30572a.j(i10);
        }
    }

    private d() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        l.g(decoder);
        return new c((List) p083fc.a.g(k.f30605a).deserialize(decoder));
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, c value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        p083fc.a.g(k.f30605a).serialize(encoder, value);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30569b;
    }
}
