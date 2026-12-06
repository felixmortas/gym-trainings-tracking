package p022b7;

import Y6.b;
import Y6.c;
import Y6.g;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16942a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16943b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f16944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f16945d;

    i(f fVar) {
        this.f16945d = fVar;
    }

    private void a() {
        if (this.f16942a) {
            throw new b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f16942a = true;
    }

    @Override // Y6.g
    public g b(String str) throws IOException {
        a();
        this.f16945d.g(this.f16944c, str, this.f16943b);
        return this;
    }

    void c(c cVar, boolean z10) {
        this.f16942a = false;
        this.f16944c = cVar;
        this.f16943b = z10;
    }

    @Override // Y6.g
    public g e(boolean z10) {
        a();
        this.f16945d.l(this.f16944c, z10, this.f16943b);
        return this;
    }
}
