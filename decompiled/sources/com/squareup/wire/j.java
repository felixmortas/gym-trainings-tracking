package com.squareup.wire;

import Cc.C0714e;
import Cc.C0717h;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f26578d = new b(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient m f26579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient C0717h f26580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f26581c;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient C0717h f26582a = C0717h.f1453e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient C0714e f26583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient C f26584c;

        protected a() {
        }

        private final void d() {
            if (this.f26583b == null) {
                this.f26583b = new C0714e();
                C0714e c0714e = this.f26583b;
                kotlin.jvm.internal.q.d(c0714e);
                C c10 = new C(c0714e);
                this.f26584c = c10;
                kotlin.jvm.internal.q.d(c10);
                c10.a(this.f26582a);
                this.f26582a = C0717h.f1453e;
            }
        }

        public final a a(int i10, EnumC1949e fieldEncoding, Object obj) {
            kotlin.jvm.internal.q.g(fieldEncoding, "fieldEncoding");
            d();
            m mVarC = fieldEncoding.c();
            kotlin.jvm.internal.q.e(mVarC, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            C c10 = this.f26584c;
            kotlin.jvm.internal.q.d(c10);
            mVarC.j(c10, i10, obj);
            return this;
        }

        public final a b(C0717h unknownFields) {
            kotlin.jvm.internal.q.g(unknownFields, "unknownFields");
            if (unknownFields.H() > 0) {
                d();
                C c10 = this.f26584c;
                kotlin.jvm.internal.q.d(c10);
                c10.a(unknownFields);
            }
            return this;
        }

        public final C0717h c() {
            C0714e c0714e = this.f26583b;
            if (c0714e != null) {
                kotlin.jvm.internal.q.d(c0714e);
                this.f26582a = c0714e.U0();
                this.f26583b = null;
                this.f26584c = null;
            }
            return this.f26582a;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    protected j(m adapter, C0717h unknownFields) {
        kotlin.jvm.internal.q.g(adapter, "adapter");
        kotlin.jvm.internal.q.g(unknownFields, "unknownFields");
        this.f26579a = adapter;
        this.f26580b = unknownFields;
    }

    public final byte[] a() {
        m mVar = this.f26579a;
        kotlin.jvm.internal.q.e(this, "null cannot be cast to non-null type M of com.squareup.wire.Message");
        return mVar.i(this);
    }

    public C0717h b() {
        C0717h c0717h = this.f26580b;
        return c0717h == null ? C0717h.f1453e : c0717h;
    }

    protected final Object writeReplace() {
        byte[] bArrA = a();
        Class<?> cls = getClass();
        kotlin.jvm.internal.q.e(cls, "null cannot be cast to non-null type java.lang.Class<M of com.squareup.wire.Message>");
        return new k(bArrA, cls);
    }
}
