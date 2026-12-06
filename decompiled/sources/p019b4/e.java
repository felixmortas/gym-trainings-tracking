package p019b4;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p285v3.p;
import p293vb.k;
import p293vb.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16865d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Lazy f16866e = k.b(n.SYNCHRONIZED, new Function0() { // from class: b4.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return e.f();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f16868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p019b4.a f16869c = new p019b4.a();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int e(int i10, InputStream inputStream, byte[] bArr) throws IOException {
            if (bArr.length < i10) {
                throw new IllegalStateException("Check failed.");
            }
            if (!inputStream.markSupported()) {
                return p285v3.a.b(inputStream, bArr, 0, i10);
            }
            try {
                inputStream.mark(i10);
                return p285v3.a.b(inputStream, bArr, 0, i10);
            } finally {
                inputStream.reset();
            }
        }

        public final c b(InputStream is) {
            q.g(is, "is");
            return d().c(is);
        }

        public final c c(InputStream is) {
            q.g(is, "is");
            try {
                return b(is);
            } catch (IOException e10) {
                throw p.a(e10);
            }
        }

        public final e d() {
            return (e) e.f16866e.getValue();
        }

        private a() {
        }
    }

    private e() {
        h();
    }

    public static final c d(InputStream inputStream) {
        return f16865d.c(inputStream);
    }

    public static final e e() {
        return f16865d.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e f() {
        return new e();
    }

    private final void h() {
        this.f16867a = this.f16869c.getHeaderSize();
        List list = this.f16868b;
        if (list != null) {
            q.d(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f16867a = Math.max(this.f16867a, ((c.b) it.next()).getHeaderSize());
            }
        }
    }

    public final c c(InputStream is) throws IOException {
        q.g(is, "is");
        int i10 = this.f16867a;
        byte[] bArr = new byte[i10];
        int iE = f16865d.e(i10, is, bArr);
        c cVarDetermineFormat = this.f16869c.determineFormat(bArr, iE);
        if (cVarDetermineFormat != c.f16862d) {
            return cVarDetermineFormat;
        }
        List list = this.f16868b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVarDetermineFormat2 = ((c.b) it.next()).determineFormat(bArr, iE);
                if (cVarDetermineFormat2 != c.f16862d) {
                    return cVarDetermineFormat2;
                }
            }
        }
        return c.f16862d;
    }

    public final void g(List list) {
        this.f16868b = list;
        h();
    }
}
