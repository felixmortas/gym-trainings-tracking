package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p015b0.b f13612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f13613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13614c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f13615d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f13616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h f13617b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray sparseArray = this.f13616a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        final h b() {
            return this.f13617b;
        }

        void c(h hVar, int i10, int i11) {
            a aVarA = a(hVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f13616a.put(hVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(hVar, i10 + 1, i11);
            } else {
                aVarA.f13617b = hVar;
            }
        }

        a(int i10) {
            this.f13616a = new SparseArray(i10);
        }
    }

    private n(Typeface typeface, p015b0.b bVar) {
        this.f13615d = typeface;
        this.f13612a = bVar;
        this.f13613b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(p015b0.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            h hVar = new h(this, i10);
            Character.toChars(hVar.f(), this.f13613b, i10 * 2);
            h(hVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            I.l.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            I.l.b();
        }
    }

    public char[] c() {
        return this.f13613b;
    }

    public p015b0.b d() {
        return this.f13612a;
    }

    int e() {
        return this.f13612a.l();
    }

    a f() {
        return this.f13614c;
    }

    Typeface g() {
        return this.f13615d;
    }

    void h(h hVar) {
        L.g.h(hVar, "emoji metadata cannot be null");
        L.g.b(hVar.c() > 0, "invalid metadata codepoint length");
        this.f13614c.c(hVar, 0, hVar.c() - 1);
    }
}
