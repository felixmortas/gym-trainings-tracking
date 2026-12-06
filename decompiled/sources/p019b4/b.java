package p019b4;

import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16847a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f16848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f16849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f16850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f16851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f16852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f16853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f16854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f16855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f16856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f16857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f16858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f16859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List f16860n;

    static {
        c cVar = new c("JPEG", "jpeg");
        f16848b = cVar;
        c cVar2 = new c("PNG", "png");
        f16849c = cVar2;
        c cVar3 = new c("GIF", "gif");
        f16850d = cVar3;
        c cVar4 = new c("BMP", "bmp");
        f16851e = cVar4;
        c cVar5 = new c("ICO", "ico");
        f16852f = cVar5;
        c cVar6 = new c("WEBP_SIMPLE", "webp");
        f16853g = cVar6;
        c cVar7 = new c("WEBP_LOSSLESS", "webp");
        f16854h = cVar7;
        c cVar8 = new c("WEBP_EXTENDED", "webp");
        f16855i = cVar8;
        c cVar9 = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
        f16856j = cVar9;
        c cVar10 = new c("WEBP_ANIMATED", "webp");
        f16857k = cVar10;
        c cVar11 = new c("HEIF", "heif");
        f16858l = cVar11;
        f16859m = new c("DNG", "dng");
        f16860n = AbstractC2399p.n(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11);
    }

    private b() {
    }

    public static final boolean a(c imageFormat) {
        q.g(imageFormat, "imageFormat");
        return imageFormat == f16853g || imageFormat == f16854h || imageFormat == f16855i || imageFormat == f16856j;
    }

    public static final boolean b(c imageFormat) {
        q.g(imageFormat, "imageFormat");
        return a(imageFormat) || imageFormat == f16857k;
    }
}
