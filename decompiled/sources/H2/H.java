package H2;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class H implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f3379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.b f3380b;

    static class a implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final F f3381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final S2.d f3382b;

        a(F f10, S2.d dVar) {
            this.f3381a = f10;
            this.f3382b = dVar;
        }

        @Override // H2.v.b
        public void a() {
            this.f3381a.b();
        }

        @Override // H2.v.b
        public void b(B2.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f3382b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }
    }

    public H(v vVar, B2.b bVar) {
        this.f3379a = vVar;
        this.f3380b = bVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(InputStream inputStream, int i10, int i11, p323y2.i iVar) {
        boolean z10;
        F f10;
        if (inputStream instanceof F) {
            f10 = (F) inputStream;
            z10 = false;
        } else {
            z10 = true;
            f10 = new F(inputStream, this.f3380b);
        }
        S2.d dVarB = S2.d.b(f10);
        try {
            return this.f3379a.f(new S2.i(dVarB), i10, i11, iVar, new a(f10, dVarB));
        } finally {
            dVarB.d();
            if (z10) {
                f10.d();
            }
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, p323y2.i iVar) {
        return this.f3379a.p(inputStream);
    }
}
