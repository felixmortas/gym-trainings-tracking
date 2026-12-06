package p284v2;

import A2.v;
import B2.b;
import S2.a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f36416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f36417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f36418c;

    public d(List list, b bVar, b bVar2) {
        this.f36416a = list;
        this.f36417b = (b) S2.k.d(bVar);
        this.f36418c = (b) S2.k.d(bVar2);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) {
        return this.f36417b.b(a.b(inputStream), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        ImageHeaderParser.ImageType imageTypeF = com.bumptech.glide.load.a.f(this.f36416a, inputStream, this.f36418c);
        return imageTypeF.equals(ImageHeaderParser.ImageType.AVIF) || imageTypeF.equals(ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }
}
