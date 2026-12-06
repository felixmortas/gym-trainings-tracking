package p234r4;

import kotlin.jvm.internal.q;
import p019b4.c;
import p089g4.y;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f35120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f35121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f35122e;

    public f(int i10, boolean z10, d dVar, Integer num, boolean z11) {
        this.f35118a = i10;
        this.f35119b = z10;
        this.f35120c = dVar;
        this.f35121d = num;
        this.f35122e = z11;
    }

    private final c a(c cVar, boolean z10) {
        d dVar = this.f35120c;
        if (dVar != null) {
            return dVar.createImageTranscoder(cVar, z10);
        }
        return null;
    }

    private final c b(c cVar, boolean z10) {
        Integer num = this.f35121d;
        if (num == null) {
            return null;
        }
        if (num != null && num.intValue() == 0) {
            return c(cVar, z10);
        }
        if (num == null || num.intValue() != 1) {
            throw new IllegalArgumentException("Invalid ImageTranscoderType");
        }
        return d(cVar, z10);
    }

    private final c c(c cVar, boolean z10) {
        return com.facebook.imagepipeline.nativecode.c.a(this.f35118a, this.f35119b, this.f35122e).createImageTranscoder(cVar, z10);
    }

    private final c d(c cVar, boolean z10) {
        c cVarCreateImageTranscoder = new h(this.f35118a).createImageTranscoder(cVar, z10);
        q.f(cVarCreateImageTranscoder, "createImageTranscoder(...)");
        return cVarCreateImageTranscoder;
    }

    @Override // p234r4.d
    public c createImageTranscoder(c imageFormat, boolean z10) {
        q.g(imageFormat, "imageFormat");
        c cVarA = a(imageFormat, z10);
        if (cVarA == null) {
            cVarA = b(imageFormat, z10);
        }
        if (cVarA == null && y.a()) {
            cVarA = c(imageFormat, z10);
        }
        return cVarA == null ? d(imageFormat, z10) : cVarA;
    }
}
