package p310x2;

import A2.v;
import B2.b;
import B2.d;
import H2.C0778g;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.integration.webp.c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p323y2.h;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f38096d = h.f("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f38097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f38098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L2.b f38099c;

    public a(b bVar, d dVar) {
        this.f38097a = bVar;
        this.f38098b = dVar;
        this.f38099c = new L2.b(dVar, bVar);
    }

    public v a(InputStream inputStream, int i10, int i11, i iVar) {
        byte[] bArrB = h.b(inputStream);
        if (bArrB == null) {
            return null;
        }
        return b(ByteBuffer.wrap(bArrB), i10, i11, iVar);
    }

    public v b(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        i iVar2 = new i(this.f38099c, webpImageCreate, byteBuffer, h.a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i10, i11));
        try {
            iVar2.b();
            return C0778g.d(iVar2.a(), this.f38098b);
        } finally {
            iVar2.clear();
        }
    }

    public boolean c(InputStream inputStream, i iVar) {
        if (((Boolean) iVar.a(f38096d)).booleanValue()) {
            return false;
        }
        return c.e(c.b(inputStream, this.f38097a));
    }

    public boolean d(ByteBuffer byteBuffer, i iVar) {
        if (((Boolean) iVar.a(f38096d)).booleanValue()) {
            return false;
        }
        return c.e(c.c(byteBuffer));
    }
}
