package P9;

import Cc.H;
import Cc.InterfaceC0716g;
import Cc.V;
import M9.k;
import N9.b;
import O9.c;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import nc.B;
import nc.D;
import nc.z;

/* JADX INFO: loaded from: classes2.dex */
public class a extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f5845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f5846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f5849f;

    public a(Context context, Uri uri, Uri uri2, int i10, int i11, b bVar) {
        this.f5844a = context;
        this.f5845b = uri;
        this.f5846c = uri2;
        this.f5847d = i10;
        this.f5848e = i11;
        this.f5849f = bVar;
    }

    private boolean a(Bitmap bitmap, BitmapFactory.Options options) {
        if ((bitmap != null ? bitmap.getByteCount() : 0) <= 104857600) {
            return false;
        }
        options.inSampleSize *= 2;
        return true;
    }

    private void b(Uri uri, Uri uri2) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
        try {
            inputStreamOpenInputStream = this.f5844a.getContentResolver().openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    throw new NullPointerException("InputStream for given input Uri is null");
                }
                OutputStream outputStreamOpenOutputStream = e(uri2) ? this.f5844a.getContentResolver().openOutputStream(uri2) : new FileOutputStream(new File(uri2.getPath()));
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStreamOpenInputStream.read(bArr);
                    if (i10 <= 0) {
                        Q9.a.c(outputStreamOpenOutputStream);
                        Q9.a.c(inputStreamOpenInputStream);
                        this.f5845b = this.f5846c;
                        return;
                    }
                    outputStreamOpenOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th) {
                th = th;
                Q9.a.c(null);
                Q9.a.c(inputStreamOpenInputStream);
                this.f5845b = this.f5846c;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenInputStream = null;
        }
    }

    private void d(Uri uri, Uri uri2) throws Throwable {
        Closeable closeable;
        D d10;
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        z zVarA = k.f4868b.a();
        InterfaceC0716g interfaceC0716g = null;
        try {
            D dExecute = zVarA.a(new B.a().m(uri.toString()).b()).execute();
            try {
                InterfaceC0716g interfaceC0716gSource = dExecute.a().source();
                try {
                    OutputStream outputStreamOpenOutputStream = e(this.f5846c) ? this.f5844a.getContentResolver().openOutputStream(uri2) : new FileOutputStream(new File(uri2.getPath()));
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    V vH = H.h(outputStreamOpenOutputStream);
                    interfaceC0716gSource.W(vH);
                    Q9.a.c(interfaceC0716gSource);
                    Q9.a.c(vH);
                    Q9.a.c(dExecute.a());
                    zVarA.p().a();
                    this.f5845b = this.f5846c;
                } catch (Throwable th) {
                    th = th;
                    d10 = dExecute;
                    closeable = null;
                    interfaceC0716g = interfaceC0716gSource;
                    Q9.a.c(interfaceC0716g);
                    Q9.a.c(closeable);
                    if (d10 != null) {
                        Q9.a.c(d10.a());
                    }
                    zVarA.p().a();
                    this.f5845b = this.f5846c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                d10 = dExecute;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            d10 = null;
        }
    }

    private boolean e(Uri uri) {
        return uri.getScheme().equals("content");
    }

    private boolean f(Uri uri) {
        String scheme = uri.getScheme();
        return scheme.equals("http") || scheme.equals("https");
    }

    private boolean g(Uri uri) {
        return uri.getScheme().equals("file");
    }

    private void i() {
        Log.d("BitmapWorkerTask", "Uri scheme: " + this.f5845b.getScheme());
        if (f(this.f5845b)) {
            try {
                d(this.f5845b, this.f5846c);
                return;
            } catch (IOException | NullPointerException e10) {
                Log.e("BitmapWorkerTask", "Downloading failed", e10);
                throw e10;
            }
        }
        if (e(this.f5845b)) {
            try {
                b(this.f5845b, this.f5846c);
                return;
            } catch (IOException | NullPointerException e11) {
                Log.e("BitmapWorkerTask", "Copying failed", e11);
                throw e11;
            }
        }
        if (g(this.f5845b)) {
            return;
        }
        String scheme = this.f5845b.getScheme();
        Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
        throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0128a doInBackground(Void... voidArr) {
        if (this.f5845b == null) {
            return new C0128a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            i();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inSampleSize = Q9.a.a(options, this.f5847d, this.f5848e);
            boolean z10 = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z10) {
                try {
                    InputStream inputStreamOpenInputStream = this.f5844a.getContentResolver().openInputStream(this.f5845b);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        if (options.outWidth == -1 || options.outHeight == -1) {
                            return new C0128a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f5845b + "]"));
                        }
                        Q9.a.c(inputStreamOpenInputStream);
                        if (!a(bitmapDecodeStream, options)) {
                            z10 = true;
                        }
                    } finally {
                        Q9.a.c(inputStreamOpenInputStream);
                    }
                } catch (IOException e10) {
                    Log.e("BitmapWorkerTask", "doInBackground: ImageDecoder.createSource: ", e10);
                    return new C0128a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f5845b + "]", e10));
                } catch (OutOfMemoryError e11) {
                    Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e11);
                    options.inSampleSize *= 2;
                }
            }
            if (bitmapDecodeStream == null) {
                return new C0128a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f5845b + "]"));
            }
            int iG = Q9.a.g(this.f5844a, this.f5845b);
            int iE = Q9.a.e(iG);
            int iF = Q9.a.f(iG);
            c cVar = new c(iG, iE, iF);
            Matrix matrix = new Matrix();
            if (iE != 0) {
                matrix.preRotate(iE);
            }
            if (iF != 1) {
                matrix.postScale(iF, 1.0f);
            }
            return !matrix.isIdentity() ? new C0128a(Q9.a.h(bitmapDecodeStream, matrix), cVar) : new C0128a(bitmapDecodeStream, cVar);
        } catch (IOException | NullPointerException e12) {
            return new C0128a(e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C0128a c0128a) {
        Exception exc = c0128a.f5852c;
        if (exc != null) {
            this.f5849f.onFailure(exc);
            return;
        }
        b bVar = this.f5849f;
        Bitmap bitmap = c0128a.f5850a;
        c cVar = c0128a.f5851b;
        String path = this.f5845b.getPath();
        Uri uri = this.f5846c;
        bVar.a(bitmap, cVar, path, uri == null ? null : uri.getPath());
    }

    /* JADX INFO: renamed from: P9.a$a, reason: collision with other inner class name */
    public static class C0128a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bitmap f5850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f5851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Exception f5852c;

        public C0128a(Bitmap bitmap, c cVar) {
            this.f5850a = bitmap;
            this.f5851b = cVar;
        }

        public C0128a(Exception exc) {
            this.f5852c = exc;
        }
    }
}
