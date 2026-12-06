package jc;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.N;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f30627a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30628b = a.f30629b;

    private static final class a implements p097gc.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f30629b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f30630c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ p097gc.e f30631a = p083fc.a.i(p083fc.a.z(N.f30998a), k.f30605a).getDescriptor();

        private a() {
        }

        @Override // p097gc.e
        public boolean b() {
            return this.f30631a.b();
        }

        @Override // p097gc.e
        public int c(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            return this.f30631a.c(name);
        }

        @Override // p097gc.e
        public p097gc.i d() {
            return this.f30631a.d();
        }

        @Override // p097gc.e
        public int e() {
            return this.f30631a.e();
        }

        @Override // p097gc.e
        public String f(int i10) {
            return this.f30631a.f(i10);
        }

        @Override // p097gc.e
        public List g(int i10) {
            return this.f30631a.g(i10);
        }

        @Override // p097gc.e
        public List getAnnotations() {
            return this.f30631a.getAnnotations();
        }

        @Override // p097gc.e
        public p097gc.e h(int i10) {
            return this.f30631a.h(i10);
        }

        @Override // p097gc.e
        public String i() {
            return f30630c;
        }

        @Override // p097gc.e
        public boolean isInline() {
            return this.f30631a.isInline();
        }

        @Override // p097gc.e
        public boolean j(int i10) {
            return this.f30631a.j(i10);
        }
    }

    private x() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public v deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        l.g(decoder);
        return new v((Map) p083fc.a.i(p083fc.a.z(N.f30998a), k.f30605a).deserialize(decoder));
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, v value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        p083fc.a.i(p083fc.a.z(N.f30998a), k.f30605a).serialize(encoder, value);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30628b;
    }
}
