package p258t2;

import android.os.Build;
import android.os.StrictMode;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f35876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f35877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f35878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f35879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f35882g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f35884i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35886k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35883h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap f35885j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f35887l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f35888m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0631b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable f35889n = new a();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (b.this) {
                try {
                    if (b.this.f35884i == null) {
                        return null;
                    }
                    b.this.g1();
                    if (b.this.i0()) {
                        b.this.O0();
                        b.this.f35886k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t2.b$b, reason: collision with other inner class name */
    private static final class ThreadFactoryC0631b implements ThreadFactory {
        private ThreadFactoryC0631b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ ThreadFactoryC0631b(a aVar) {
            this();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f35891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f35892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35893c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        public void a() {
            b.this.X(this, false);
        }

        public void b() {
            if (this.f35893c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            b.this.X(this, true);
            this.f35893c = true;
        }

        public File f(int i10) {
            File fileK;
            synchronized (b.this) {
                try {
                    if (this.f35891a.f35900f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f35891a.f35899e) {
                        this.f35892b[i10] = true;
                    }
                    fileK = this.f35891a.k(i10);
                    b.this.f35876a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f35891a = dVar;
            this.f35892b = dVar.f35899e ? null : new boolean[b.this.f35882g];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f35896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f35897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f35898d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35899e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f35900f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f35901g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != b.this.f35882g) {
                throw m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f35896b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i10) {
            return this.f35897c[i10];
        }

        public File k(int i10) {
            return this.f35898d[i10];
        }

        public String l() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f35896b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f35895a = str;
            this.f35896b = new long[b.this.f35882g];
            this.f35897c = new File[b.this.f35882g];
            this.f35898d = new File[b.this.f35882g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(com.amazon.a.a.o.c.a.b.f17916a);
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f35882g; i10++) {
                sb2.append(i10);
                this.f35897c[i10] = new File(b.this.f35876a, sb2.toString());
                sb2.append(".tmp");
                this.f35898d[i10] = new File(b.this.f35876a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f35904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f35905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f35906d;

        /* synthetic */ e(b bVar, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f35906d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f35903a = str;
            this.f35904b = j10;
            this.f35906d = fileArr;
            this.f35905c = jArr;
        }
    }

    private b(File file, int i10, int i11, long j10) {
        this.f35876a = file;
        this.f35880e = i10;
        this.f35877b = new File(file, "journal");
        this.f35878c = new File(file, "journal.tmp");
        this.f35879d = new File(file, "journal.bkp");
        this.f35882g = i11;
        this.f35881f = j10;
    }

    private void B0() {
        p258t2.c cVar = new p258t2.c(new FileInputStream(this.f35877b), p258t2.d.f35914a);
        try {
            String strI = cVar.i();
            String strI2 = cVar.i();
            String strI3 = cVar.i();
            String strI4 = cVar.i();
            String strI5 = cVar.i();
            if (!"libcore.io.DiskLruCache".equals(strI) || !"1".equals(strI2) || !Integer.toString(this.f35880e).equals(strI3) || !Integer.toString(this.f35882g).equals(strI4) || !"".equals(strI5)) {
                throw new IOException("unexpected journal header: [" + strI + ", " + strI2 + ", " + strI4 + ", " + strI5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    N0(cVar.i());
                    i10++;
                } catch (EOFException unused) {
                    this.f35886k = i10 - this.f35885j.size();
                    if (cVar.d()) {
                        O0();
                    } else {
                        this.f35884i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f35877b, true), p258t2.d.f35914a));
                    }
                    p258t2.d.a(cVar);
                    return;
                }
            }
        } catch (Throwable th) {
            p258t2.d.a(cVar);
            throw th;
        }
    }

    private void M() {
        if (this.f35884i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void N0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f35885j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) this.f35885j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f35885j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f35899e = true;
            dVar.f35900f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f35900f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void O0() {
        try {
            Writer writer = this.f35884i;
            if (writer != null) {
                V(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f35878c), p258t2.d.f35914a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write("1");
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(Integer.toString(this.f35880e));
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(Integer.toString(this.f35882g));
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                for (d dVar : this.f35885j.values()) {
                    if (dVar.f35900f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f35895a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f35895a + dVar.l() + '\n');
                    }
                }
                V(bufferedWriter);
                if (this.f35877b.exists()) {
                    W0(this.f35877b, this.f35879d, true);
                }
                W0(this.f35878c, this.f35877b, false);
                this.f35879d.delete();
                this.f35884i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f35877b, true), p258t2.d.f35914a));
            } catch (Throwable th) {
                V(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void V(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private static void W0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            Y(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void X(c cVar, boolean z10) {
        d dVar = cVar.f35891a;
        if (dVar.f35900f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f35899e) {
            for (int i10 = 0; i10 < this.f35882g; i10++) {
                if (!cVar.f35892b[i10]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.k(i10).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f35882g; i11++) {
            File fileK = dVar.k(i11);
            if (!z10) {
                Y(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i11);
                fileK.renameTo(fileJ);
                long j10 = dVar.f35896b[i11];
                long length = fileJ.length();
                dVar.f35896b[i11] = length;
                this.f35883h = (this.f35883h - j10) + length;
            }
        }
        this.f35886k++;
        dVar.f35900f = null;
        if (dVar.f35899e || z10) {
            dVar.f35899e = true;
            this.f35884i.append((CharSequence) "CLEAN");
            this.f35884i.append(' ');
            this.f35884i.append((CharSequence) dVar.f35895a);
            this.f35884i.append((CharSequence) dVar.l());
            this.f35884i.append('\n');
            if (z10) {
                long j11 = this.f35887l;
                this.f35887l = 1 + j11;
                dVar.f35901g = j11;
            }
        } else {
            this.f35885j.remove(dVar.f35895a);
            this.f35884i.append((CharSequence) "REMOVE");
            this.f35884i.append(' ');
            this.f35884i.append((CharSequence) dVar.f35895a);
            this.f35884i.append('\n');
        }
        d0(this.f35884i);
        if (this.f35883h > this.f35881f || i0()) {
            this.f35888m.submit(this.f35889n);
        }
    }

    private static void Y(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c b0(String str, long j10) {
        M();
        d dVar = (d) this.f35885j.get(str);
        a aVar = null;
        if (j10 != -1 && (dVar == null || dVar.f35901g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f35885j.put(str, dVar);
        } else if (dVar.f35900f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f35900f = cVar;
        this.f35884i.append((CharSequence) "DIRTY");
        this.f35884i.append(' ');
        this.f35884i.append((CharSequence) str);
        this.f35884i.append('\n');
        d0(this.f35884i);
        return cVar;
    }

    private static void d0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        while (this.f35883h > this.f35881f) {
            R0((String) ((Map.Entry) this.f35885j.entrySet().iterator().next()).getKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i0() {
        int i10 = this.f35886k;
        return i10 >= 2000 && i10 >= this.f35885j.size();
    }

    public static b j0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                W0(file2, file3, false);
            }
        }
        b bVar = new b(file, i10, i11, j10);
        if (bVar.f35877b.exists()) {
            try {
                bVar.B0();
                bVar.q0();
                return bVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                bVar.p();
            }
        }
        file.mkdirs();
        b bVar2 = new b(file, i10, i11, j10);
        bVar2.O0();
        return bVar2;
    }

    private void q0() throws IOException {
        Y(this.f35878c);
        Iterator it = this.f35885j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = 0;
            if (dVar.f35900f == null) {
                while (i10 < this.f35882g) {
                    this.f35883h += dVar.f35896b[i10];
                    i10++;
                }
            } else {
                dVar.f35900f = null;
                while (i10 < this.f35882g) {
                    Y(dVar.j(i10));
                    Y(dVar.k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public synchronized boolean R0(String str) {
        try {
            M();
            d dVar = (d) this.f35885j.get(str);
            if (dVar != null && dVar.f35900f == null) {
                for (int i10 = 0; i10 < this.f35882g; i10++) {
                    File fileJ = dVar.j(i10);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f35883h -= dVar.f35896b[i10];
                    dVar.f35896b[i10] = 0;
                }
                this.f35886k++;
                this.f35884i.append((CharSequence) "REMOVE");
                this.f35884i.append(' ');
                this.f35884i.append((CharSequence) str);
                this.f35884i.append('\n');
                this.f35885j.remove(str);
                if (i0()) {
                    this.f35888m.submit(this.f35889n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public c a0(String str) {
        return b0(str, -1L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f35884i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f35885j.values())) {
                if (dVar.f35900f != null) {
                    dVar.f35900f.a();
                }
            }
            g1();
            V(this.f35884i);
            this.f35884i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized e f0(String str) {
        Throwable th;
        try {
            try {
                M();
                d dVar = (d) this.f35885j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f35899e) {
                    return null;
                }
                for (File file : dVar.f35897c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                this.f35886k++;
                this.f35884i.append((CharSequence) "READ");
                this.f35884i.append(' ');
                this.f35884i.append((CharSequence) str);
                this.f35884i.append('\n');
                if (i0()) {
                    this.f35888m.submit(this.f35889n);
                }
                return new e(this, str, dVar.f35901g, dVar.f35897c, dVar.f35896b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    public void p() throws IOException {
        close();
        p258t2.d.b(this.f35876a);
    }
}
