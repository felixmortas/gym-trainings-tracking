package fit.epilog.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogPhotoProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28121a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f28122b = new ConcurrentHashMap();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(String str) {
            EpilogPhotoProvider.f28122b.remove(str);
        }

        public final void b() {
            EpilogPhotoProvider.f28122b.clear();
        }

        public final String c(byte[] bytes) {
            kotlin.jvm.internal.q.g(bytes, "bytes");
            b();
            final String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.q.f(string, "toString(...)");
            EpilogPhotoProvider.f28122b.put(string, new b(bytes, SystemClock.elapsedRealtime() + ((long) 300000)));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: fit.epilog.app.n
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogPhotoProvider.a.d(string);
                }
            }, 300000L);
            return string;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f28123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28124b;

        public b(byte[] bytes, long j10) {
            kotlin.jvm.internal.q.g(bytes, "bytes");
            this.f28123a = bytes;
            this.f28124b = j10;
        }

        public final byte[] a() {
            return this.f28123a;
        }

        public final long b() {
            return this.f28124b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.q.b(this.f28123a, bVar.f28123a) && this.f28124b == bVar.f28124b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f28123a) * 31) + Long.hashCode(this.f28124b);
        }

        public String toString() {
            return "Export(bytes=" + Arrays.toString(this.f28123a) + ", expires=" + this.f28124b + ")";
        }
    }

    private final File d(Uri uri) throws FileNotFoundException {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            throw new FileNotFoundException();
        }
        if (!new Rb.j("^[0-9a-f-]{36}$").d(lastPathSegment)) {
            throw new FileNotFoundException();
        }
        Context context = getContext();
        kotlin.jvm.internal.q.d(context);
        return new File(new File(context.getCacheDir(), "epilog-photo-camera"), lastPathSegment + ".jpg");
    }

    private final byte[] e(Uri uri) throws FileNotFoundException {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            throw new FileNotFoundException();
        }
        ConcurrentHashMap concurrentHashMap = f28122b;
        b bVar = (b) concurrentHashMap.get(lastPathSegment);
        if (bVar == null) {
            throw new FileNotFoundException();
        }
        if (bVar.b() >= SystemClock.elapsedRealtime()) {
            return bVar.a();
        }
        concurrentHashMap.remove(lastPathSegment);
        throw new FileNotFoundException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(EpilogPhotoProvider epilogPhotoProvider, ParcelFileDescriptor[] parcelFileDescriptorArr) {
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            parcelFileDescriptorArr[1].close();
            p293vb.r.b(p293vb.H.f36859a);
        } catch (Throwable th) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            p293vb.r.b(p293vb.s.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(EpilogPhotoProvider epilogPhotoProvider, ParcelFileDescriptor[] parcelFileDescriptorArr, byte[] bArr) {
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArr[1]);
            try {
                autoCloseOutputStream.write(bArr);
                p293vb.H h10 = p293vb.H.f36859a;
                Gb.c.a(autoCloseOutputStream, null);
                p293vb.r.b(p293vb.H.f36859a);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(autoCloseOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            p293vb.r.b(p293vb.s.a(th3));
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        kotlin.jvm.internal.q.g(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        kotlin.jvm.internal.q.g(uri, "uri");
        return "image/jpeg";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        kotlin.jvm.internal.q.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws IOException {
        kotlin.jvm.internal.q.g(uri, "uri");
        kotlin.jvm.internal.q.g(mode, "mode");
        List<String> pathSegments = uri.getPathSegments();
        kotlin.jvm.internal.q.f(pathSegments, "getPathSegments(...)");
        if (kotlin.jvm.internal.q.b(AbstractC2399p.e0(pathSegments), "camera")) {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(d(uri), ParcelFileDescriptor.parseMode(mode));
            kotlin.jvm.internal.q.f(parcelFileDescriptorOpen, "open(...)");
            return parcelFileDescriptorOpen;
        }
        List<String> pathSegments2 = uri.getPathSegments();
        kotlin.jvm.internal.q.f(pathSegments2, "getPathSegments(...)");
        if (!kotlin.jvm.internal.q.b(AbstractC2399p.e0(pathSegments2), "export") || !kotlin.jvm.internal.q.b(mode, "r")) {
            throw new FileNotFoundException();
        }
        final byte[] bArrE = e(uri);
        final ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: fit.epilog.app.l
            @Override // java.lang.Runnable
            public final void run() {
                EpilogPhotoProvider.f(this.f28152a, parcelFileDescriptorArrCreatePipe);
            }
        }, 300000L);
        new Thread(new Runnable() { // from class: fit.epilog.app.m
            @Override // java.lang.Runnable
            public final void run() {
                EpilogPhotoProvider.g(this.f28154a, parcelFileDescriptorArrCreatePipe, bArrE);
            }
        }).start();
        ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
        kotlin.jvm.internal.q.f(parcelFileDescriptor, "get(...)");
        return parcelFileDescriptor;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        kotlin.jvm.internal.q.g(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        kotlin.jvm.internal.q.f(pathSegments, "getPathSegments(...)");
        long length = kotlin.jvm.internal.q.b(AbstractC2399p.e0(pathSegments), "camera") ? d(uri).length() : e(uri).length;
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_display_name", "_size"});
        matrixCursor.addRow(new Object[]{"epilog-photo.jpg", Long.valueOf(length)});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        kotlin.jvm.internal.q.g(uri, "uri");
        return 0;
    }
}
