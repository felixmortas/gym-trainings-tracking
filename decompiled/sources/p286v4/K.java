package p286v4;

import Gb.j;
import Rb.m;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.AbstractC1509w;
import com.facebook.C1512z;
import com.facebook.M;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f36469a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36470b = K.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static File f36471c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UUID f36472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f36473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f36474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f36475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f36476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f36477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f36478g;

        public a(UUID callId, Bitmap bitmap, Uri uri) {
            q.g(callId, "callId");
            this.f36472a = callId;
            this.f36473b = bitmap;
            this.f36474c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if (m.x("content", scheme, true)) {
                    this.f36477f = true;
                    String authority = uri.getAuthority();
                    this.f36478g = (authority == null || m.I(authority, "media", false, 2, null)) ? false : true;
                } else if (m.x("file", uri.getScheme(), true)) {
                    this.f36478g = true;
                } else if (!Y.g0(uri)) {
                    throw new C1512z("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new C1512z("Cannot share media without a bitmap or Uri set");
                }
                this.f36478g = true;
            }
            String string = this.f36478g ? UUID.randomUUID().toString() : null;
            this.f36476e = string;
            this.f36475d = !this.f36478g ? String.valueOf(uri) : AbstractC1509w.f20593a.a(M.n(), callId, string);
        }

        public final String a() {
            return this.f36476e;
        }

        public final String b() {
            return this.f36475d;
        }

        public final Bitmap c() {
            return this.f36473b;
        }

        public final UUID d() {
            return this.f36472a;
        }

        public final Uri e() {
            return this.f36474c;
        }

        public final boolean f() {
            return this.f36478g;
        }

        public final boolean g() {
            return this.f36477f;
        }
    }

    private K() {
    }

    public static final void a(Collection collection) {
        File fileG;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f36471c == null) {
            b();
        }
        f();
        ArrayList<File> arrayList = new ArrayList();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.f() && (fileG = g(aVar.d(), aVar.a(), true)) != null) {
                    arrayList.add(fileG);
                    if (aVar.c() != null) {
                        f36469a.j(aVar.c(), fileG);
                    } else if (aVar.e() != null) {
                        f36469a.k(aVar.e(), aVar.g(), fileG);
                    }
                }
            }
        } catch (IOException e10) {
            Log.e(f36470b, "Got unexpected exception:" + e10);
            for (File file : arrayList) {
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new C1512z(e10);
        }
    }

    public static final void b() {
        File fileH = h();
        if (fileH != null) {
            j.o(fileH);
        }
    }

    public static final void c(UUID callId) {
        q.g(callId, "callId");
        File fileI = i(callId, false);
        if (fileI != null) {
            j.o(fileI);
        }
    }

    public static final a d(UUID callId, Bitmap attachmentBitmap) {
        q.g(callId, "callId");
        q.g(attachmentBitmap, "attachmentBitmap");
        return new a(callId, attachmentBitmap, null);
    }

    public static final a e(UUID callId, Uri attachmentUri) {
        q.g(callId, "callId");
        q.g(attachmentUri, "attachmentUri");
        return new a(callId, null, attachmentUri);
    }

    public static final File f() {
        File fileH = h();
        if (fileH != null) {
            fileH.mkdirs();
        }
        return fileH;
    }

    public static final File g(UUID callId, String str, boolean z10) {
        q.g(callId, "callId");
        File fileI = i(callId, z10);
        if (fileI == null) {
            return null;
        }
        try {
            return new File(fileI, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final synchronized File h() {
        try {
            if (f36471c == null) {
                f36471c = new File(M.m().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f36471c;
    }

    public static final File i(UUID callId, boolean z10) {
        q.g(callId, "callId");
        if (f36471c == null) {
            return null;
        }
        File file = new File(f36471c, callId.toString());
        if (z10 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private final void j(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            Y.j(fileOutputStream);
        }
    }

    private final void k(Uri uri, boolean z10, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            Y.q(!z10 ? new FileInputStream(uri.getPath()) : M.m().getContentResolver().openInputStream(uri), fileOutputStream);
            Y.j(fileOutputStream);
        } catch (Throwable th) {
            Y.j(fileOutputStream);
            throw th;
        }
    }
}
