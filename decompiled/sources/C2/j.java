package C2;

import S2.k;
import S2.l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S2.h f1320a = new S2.h(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L.e f1321b = T2.a.d(10, new a());

    class a implements T2.a.d {
        a() {
        }

        @Override // T2.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private static final class b implements T2.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f1323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T2.c f1324b = T2.c.a();

        b(MessageDigest messageDigest) {
            this.f1323a = messageDigest;
        }

        @Override // T2.a.f
        public T2.c b() {
            return this.f1324b;
        }
    }

    private String a(p323y2.f fVar) {
        b bVar = (b) k.d(this.f1321b.acquire());
        try {
            fVar.updateDiskCacheKey(bVar.f1323a);
            return l.x(bVar.f1323a.digest());
        } finally {
            this.f1321b.release(bVar);
        }
    }

    public String b(p323y2.f fVar) {
        String strA;
        synchronized (this.f1320a) {
            strA = (String) this.f1320a.g(fVar);
        }
        if (strA == null) {
            strA = a(fVar);
        }
        synchronized (this.f1320a) {
            this.f1320a.k(fVar, strA);
        }
        return strA;
    }
}
