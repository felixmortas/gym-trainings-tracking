package M2;

import A2.v;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p323y2.i;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f4681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4682b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // M2.e
    public v a(v vVar, i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) vVar.get()).compress(this.f4681a, this.f4682b, byteArrayOutputStream);
        vVar.recycle();
        return new I2.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f4681a = compressFormat;
        this.f4682b = i10;
    }
}
