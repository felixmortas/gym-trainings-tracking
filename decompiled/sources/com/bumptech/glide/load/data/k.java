package com.bumptech.glide.load.data;

import H2.F;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f19079a;

    public static final class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B2.b f19080a;

        public a(B2.b bVar) {
            this.f19080a = bVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e b(InputStream inputStream) {
            return new k(inputStream, this.f19080a);
        }
    }

    public k(InputStream inputStream, B2.b bVar) {
        F f10 = new F(inputStream, bVar);
        this.f19079a = f10;
        f10.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.f19079a.d();
    }

    public void c() {
        this.f19079a.b();
    }

    @Override // com.bumptech.glide.load.data.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f19079a.reset();
        return this.f19079a;
    }
}
