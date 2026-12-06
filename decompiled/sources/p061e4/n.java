package p061e4;

import p285v3.k;
import p324y3.c;

/* JADX INFO: loaded from: classes.dex */
public interface n extends x, c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f27627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p337z3.a f27628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27629c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f27630d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27631e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27632f;

        private a(Object obj, p337z3.a aVar, b bVar, int i10) {
            this.f27627a = k.g(obj);
            this.f27628b = (p337z3.a) k.g(p337z3.a.k(aVar));
            this.f27632f = i10;
        }

        public static a a(Object obj, p337z3.a aVar, int i10, b bVar) {
            return new a(obj, aVar, bVar, i10);
        }

        public static a b(Object obj, p337z3.a aVar, b bVar) {
            return a(obj, aVar, -1, bVar);
        }
    }

    public interface b {
    }
}
