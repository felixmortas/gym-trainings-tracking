package H2;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: H2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0774c implements p323y2.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p323y2.h f3404b = p323y2.h.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p323y2.h f3405c = p323y2.h.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.b f3406a;

    public C0774c(B2.b bVar) {
        this.f3406a = bVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, p323y2.i iVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.a(f3405c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // p323y2.l
    public p323y2.c b(p323y2.i iVar) {
        return p323y2.c.TRANSFORMED;
    }

    @Override // p323y2.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(A2.v vVar, File file, p323y2.i iVar) {
        boolean z10;
        Bitmap bitmap = (Bitmap) vVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, iVar);
        T2.b.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = S2.g.b();
            int iIntValue = ((Integer) iVar.a(f3404b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.f3406a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f3406a) : fileOutputStream;
                        bitmap.compress(compressFormatD, iIntValue, cVar);
                        cVar.close();
                        try {
                            cVar.close();
                        } catch (IOException unused) {
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        e = e10;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th) {
                        th = th;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + S2.l.i(bitmap) + " in " + S2.g.a(jB) + ", options format: " + iVar.a(f3405c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            T2.b.e();
            return z10;
        } catch (Throwable th3) {
            T2.b.e();
            throw th3;
        }
    }
}
