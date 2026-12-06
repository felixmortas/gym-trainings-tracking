package p230r0;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC2287b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f34992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f34993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34995h;

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static final class b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C f34996a;

        @Override // r0.g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p a() {
            p pVar = new p();
            C c10 = this.f34996a;
            if (c10 != null) {
                pVar.m(c10);
            }
            return pVar;
        }
    }

    public static class c extends h {
        public c(Throwable th, int i10) {
            super(th, i10);
        }

        public c(String str, Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public p() {
        super(false);
    }

    private static RandomAccessFile s(Uri uri) throws c {
        try {
            return new RandomAccessFile((String) AbstractC2240a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new c(e10, (N.f33109a < 21 || !a.b(e10.getCause())) ? 2005 : 2006);
            }
            throw new c(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new c(e11, 2006);
        } catch (RuntimeException e12) {
            throw new c(e12, 2000);
        }
    }

    @Override // p230r0.g
    public long a(k kVar) throws c {
        Uri uri = kVar.f34931a;
        this.f34993f = uri;
        q(kVar);
        RandomAccessFile randomAccessFileS = s(uri);
        this.f34992e = randomAccessFileS;
        try {
            randomAccessFileS.seek(kVar.f34937g);
            long length = kVar.f34938h;
            if (length == -1) {
                length = this.f34992e.length() - kVar.f34937g;
            }
            this.f34994g = length;
            if (length < 0) {
                throw new c(null, null, 2008);
            }
            this.f34995h = true;
            r(kVar);
            return this.f34994g;
        } catch (IOException e10) {
            throw new c(e10, 2000);
        }
    }

    @Override // p230r0.g
    public void close() {
        this.f34993f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f34992e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f34992e = null;
                if (this.f34995h) {
                    this.f34995h = false;
                    p();
                }
            } catch (IOException e10) {
                throw new c(e10, 2000);
            }
        } catch (Throwable th) {
            this.f34992e = null;
            if (this.f34995h) {
                this.f34995h = false;
                p();
            }
            throw th;
        }
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f34993f;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws c {
        if (i11 == 0) {
            return 0;
        }
        if (this.f34994g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) N.i(this.f34992e)).read(bArr, i10, (int) Math.min(this.f34994g, i11));
            if (i12 > 0) {
                this.f34994g -= (long) i12;
                o(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new c(e10, 2000);
        }
    }
}
