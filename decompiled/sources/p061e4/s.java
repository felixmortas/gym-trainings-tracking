package p061e4;

import p194o3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f27637a;

        a(t tVar) {
            this.f27637a = tVar;
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(d dVar) {
            this.f27637a.k(dVar);
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(d dVar) {
            this.f27637a.e(dVar);
        }

        @Override // p061e4.z
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(d dVar) {
            this.f27637a.i(dVar);
        }
    }

    public static u a(x xVar, t tVar) {
        tVar.g(xVar);
        return new u(xVar, new a(tVar));
    }
}
