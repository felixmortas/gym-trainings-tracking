package D0;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.u0;
import java.io.IOException;
import java.nio.ByteBuffer;
import p152l0.B;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;
import p230r0.AbstractC2288c;
import p269u0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements D0.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f1496o;

    /* JADX INFO: renamed from: D0.a$a, reason: collision with other inner class name */
    class C0026a extends e {
        C0026a() {
        }

        @Override // p269u0.g
        public void q() {
            a.this.t(this);
        }
    }

    public interface b {
        Bitmap a(byte[] bArr, int i10);
    }

    public static final class c implements D0.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f1498b = new b() { // from class: D0.b
            @Override // D0.a.b
            public final Bitmap a(byte[] bArr, int i10) {
                return a.C(bArr, i10);
            }
        };

        @Override // D0.c.a
        public int a(C2212t c2212t) {
            String str = c2212t.f31420n;
            if (str == null || !B.p(str)) {
                return u0.s(0);
            }
            return N.K0(c2212t.f31420n) ? u0.s(4) : u0.s(1);
        }

        @Override // D0.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this.f1498b, null);
        }
    }

    /* synthetic */ a(b bVar, C0026a c0026a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap C(byte[] bArr, int i10) throws d {
        try {
            return AbstractC2288c.a(bArr, i10, null);
        } catch (C e10) {
            throw new d("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i10 + ")", e10);
        } catch (IOException e11) {
            throw new d(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d k(Throwable th) {
        return new d("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public d l(p269u0.f fVar, e eVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(fVar.f36089d);
            AbstractC2240a.g(byteBuffer.hasArray());
            AbstractC2240a.a(byteBuffer.arrayOffset() == 0);
            eVar.f1500e = this.f1496o.a(byteBuffer.array(), byteBuffer.remaining());
            eVar.f36097b = fVar.f36091f;
            return null;
        } catch (d e10) {
            return e10;
        }
    }

    @Override // p269u0.h, p269u0.d, D0.c
    public /* bridge */ /* synthetic */ e a() {
        return (e) super.a();
    }

    @Override // p269u0.h
    protected p269u0.f i() {
        return new p269u0.f(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p269u0.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public e j() {
        return new C0026a();
    }

    private a(b bVar) {
        super(new p269u0.f[1], new e[1]);
        this.f1496o = bVar;
    }
}
