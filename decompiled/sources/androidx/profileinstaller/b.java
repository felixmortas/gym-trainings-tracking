package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f15450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f15451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.c f15452c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f15454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f15455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f15456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f15457h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c[] f15459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f15460k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15458i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f15453d = d();

    public b(AssetManager assetManager, Executor executor, f.c cVar, String str, String str2, String str3, File file) {
        this.f15450a = assetManager;
        this.f15451b = executor;
        this.f15452c = cVar;
        this.f15455f = str;
        this.f15456g = str2;
        this.f15457h = str3;
        this.f15454e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.f15450a, this.f15457h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.f15459j = g.r(inputStreamG, g.p(inputStreamG, g.f15480b), bArr, cVarArr);
                inputStreamG.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f15452c.a(9, e10);
        } catch (IOException e11) {
            this.f15452c.a(7, e11);
        } catch (IllegalStateException e12) {
            this.f15459j = null;
            this.f15452c.a(8, e12);
        }
    }

    private void c() {
        if (!this.f15458i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return i.f15492a;
        }
        switch (i10) {
            case 24:
            case 25:
                return i.f15496e;
            case 26:
                return i.f15495d;
            case 27:
                return i.f15494c;
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
            case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
            case 30:
                return i.f15493b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f15456g);
        } catch (FileNotFoundException e10) {
            this.f15452c.a(6, e10);
            return null;
        } catch (IOException e11) {
            this.f15452c.a(7, e11);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f15452c.b(5, null);
            }
            return null;
        }
    }

    private c[] i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        c[] cVarArrX = g.x(inputStream, g.p(inputStream, g.f15479a), this.f15455f);
                        try {
                            return cVarArrX;
                        } catch (IOException e10) {
                            return cVarArrX;
                        }
                    } catch (IOException e11) {
                        this.f15452c.a(7, e11);
                        return null;
                    }
                } catch (IllegalStateException e12) {
                    this.f15452c.a(8, e12);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e13) {
                this.f15452c.a(7, e13);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f15452c.a(7, e14);
            }
        }
    }

    private static boolean j() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 31 || i10 == 24 || i10 == 25;
    }

    private void k(final int i10, final Object obj) {
        this.f15451b.execute(new Runnable() { // from class: D1.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f1526a.f15452c.a(i10, obj);
            }
        });
    }

    public boolean e() {
        if (this.f15453d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f15454e.exists()) {
            try {
                if (!this.f15454e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f15454e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f15458i = true;
        return true;
    }

    public b h() {
        b bVarB;
        c();
        if (this.f15453d != null) {
            InputStream inputStreamF = f(this.f15450a);
            if (inputStreamF != null) {
                this.f15459j = i(inputStreamF);
            }
            c[] cVarArr = this.f15459j;
            if (cVarArr != null && j() && (bVarB = b(cVarArr, this.f15453d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public b l() {
        c[] cVarArr = this.f15459j;
        byte[] bArr = this.f15453d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.F(byteArrayOutputStream, bArr);
                    if (!g.C(byteArrayOutputStream, bArr, cVarArr)) {
                        this.f15452c.a(5, null);
                        this.f15459j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f15460k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f15459j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f15452c.a(7, e10);
            } catch (IllegalStateException e11) {
                this.f15452c.a(8, e11);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.f15460k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f15454e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f15460k = null;
                                this.f15459j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e10) {
                k(6, e10);
                this.f15460k = null;
                this.f15459j = null;
                return false;
            } catch (IOException e11) {
                k(7, e11);
                this.f15460k = null;
                this.f15459j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.f15460k = null;
            this.f15459j = null;
            throw th9;
        }
    }
}
