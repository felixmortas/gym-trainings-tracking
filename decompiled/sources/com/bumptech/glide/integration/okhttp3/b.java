package com.bumptech.glide.integration.okhttp3;

import E2.h;
import E2.n;
import E2.o;
import E2.r;
import nc.InterfaceC2235e;
import nc.z;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2235e.a f18999a;

    public static class a implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile InterfaceC2235e.a f19000b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC2235e.a f19001a;

        public a() {
            this(a());
        }

        private static InterfaceC2235e.a a() {
            if (f19000b == null) {
                synchronized (a.class) {
                    try {
                        if (f19000b == null) {
                            f19000b = new z();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f19000b;
        }

        @Override // E2.o
        public void d() {
        }

        @Override // E2.o
        public n e(r rVar) {
            return new b(this.f19001a);
        }

        public a(InterfaceC2235e.a aVar) {
            this.f19001a = aVar;
        }
    }

    public b(InterfaceC2235e.a aVar) {
        this.f18999a = aVar;
    }

    @Override // E2.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(h hVar, int i10, int i11, i iVar) {
        return new n.a(hVar, new p297w2.a(this.f18999a, hVar));
    }

    @Override // E2.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(h hVar) {
        return true;
    }
}
