package p310x2;

import A2.v;
import G2.n;
import L2.b;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.integration.webp.c;
import java.nio.ByteBuffer;
import p323y2.h;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class d implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f38102d = h.f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.d f38104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f38105c;

    public d(Context context, B2.b bVar, B2.d dVar) {
        this.f38103a = context.getApplicationContext();
        this.f38104b = dVar;
        this.f38105c = new b(dVar, bVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        i iVar2 = new i(this.f38105c, webpImageCreate, byteBuffer, h.a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i10, i11), (o) iVar.a(p.f38159s));
        iVar2.b();
        Bitmap bitmapA = iVar2.a();
        if (bitmapA == null) {
            return null;
        }
        return new n(new l(this.f38103a, iVar2, this.f38104b, n.a(), i10, i11, bitmapA));
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, i iVar) {
        if (((Boolean) iVar.a(f38102d)).booleanValue()) {
            return false;
        }
        return c.e(c.c(byteBuffer));
    }
}
