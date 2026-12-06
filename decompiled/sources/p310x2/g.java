package p310x2;

import A2.v;
import B2.b;
import com.bumptech.glide.integration.webp.c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p323y2.h;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class g implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f38109c = h.f("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f38110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38111b;

    public g(k kVar, b bVar) {
        this.f38110a = kVar;
        this.f38111b = bVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) {
        byte[] bArrB = h.b(inputStream);
        if (bArrB == null) {
            return null;
        }
        return this.f38110a.b(ByteBuffer.wrap(bArrB), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        if (((Boolean) iVar.a(f38109c)).booleanValue()) {
            return false;
        }
        return c.e(c.b(inputStream, this.f38111b));
    }
}
