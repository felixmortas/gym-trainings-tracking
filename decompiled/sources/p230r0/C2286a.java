package p230r0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2286a extends AbstractC2287b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AssetManager f34905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f34906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InputStream f34907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f34908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f34909i;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    public static final class C0617a extends h {
        public C0617a(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public C2286a(Context context) {
        super(false);
        this.f34905e = context.getAssets();
    }

    @Override // p230r0.g
    public long a(k kVar) throws C0617a {
        try {
            Uri uri = kVar.f34931a;
            this.f34906f = uri;
            String strSubstring = (String) AbstractC2240a.e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            q(kVar);
            InputStream inputStreamOpen = this.f34905e.open(strSubstring, 1);
            this.f34907g = inputStreamOpen;
            if (inputStreamOpen.skip(kVar.f34937g) < kVar.f34937g) {
                throw new C0617a(null, 2008);
            }
            long j10 = kVar.f34938h;
            if (j10 != -1) {
                this.f34908h = j10;
            } else {
                long jAvailable = this.f34907g.available();
                this.f34908h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f34908h = -1L;
                }
            }
            this.f34909i = true;
            r(kVar);
            return this.f34908h;
        } catch (C0617a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C0617a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p230r0.g
    public void close() {
        this.f34906f = null;
        try {
            try {
                InputStream inputStream = this.f34907g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f34907g = null;
                if (this.f34909i) {
                    this.f34909i = false;
                    p();
                }
            } catch (IOException e10) {
                throw new C0617a(e10, 2000);
            }
        } catch (Throwable th) {
            this.f34907g = null;
            if (this.f34909i) {
                this.f34909i = false;
                p();
            }
            throw th;
        }
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f34906f;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws C0617a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f34908h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new C0617a(e10, 2000);
            }
        }
        int i12 = ((InputStream) N.i(this.f34907g)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f34908h;
        if (j11 != -1) {
            this.f34908h = j11 - ((long) i12);
        }
        o(i12);
        return i12;
    }
}
