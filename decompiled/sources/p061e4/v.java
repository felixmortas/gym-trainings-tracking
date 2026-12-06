package p061e4;

import p194o3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f27640a;

        a(t tVar) {
            this.f27640a = tVar;
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(d dVar) {
            this.f27640a.c(dVar);
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(d dVar) {
            this.f27640a.m(dVar);
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(d dVar) {
            this.f27640a.n(dVar);
        }
    }

    public static u a(x xVar, t tVar) {
        tVar.h(xVar);
        return new u(xVar, new a(tVar));
    }
}
