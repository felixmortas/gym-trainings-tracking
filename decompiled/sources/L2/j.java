package L2;

import A2.v;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f4478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B2.b f4479c;

    public j(List list, k kVar, B2.b bVar) {
        this.f4477a = list;
        this.f4478b = kVar;
        this.f4479c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, p323y2.i iVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f4478b.b(ByteBuffer.wrap(bArrE), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, p323y2.i iVar) {
        return !((Boolean) iVar.a(i.f4476b)).booleanValue() && com.bumptech.glide.load.a.f(this.f4477a, inputStream, this.f4479c) == ImageHeaderParser.ImageType.GIF;
    }
}
