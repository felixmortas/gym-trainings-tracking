package p279ua;

import Ca.c;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import p292va.a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f36241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ya.b f36242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f36243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f36244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p292va.b f36245e;

    public b(File file, c cVar, Ya.b bVar) {
        this.f36241a = file;
        this.f36243c = cVar;
        this.f36242b = bVar;
    }

    private boolean M(long j10, long j11) {
        return j10 >= j11 + this.f36243c.f();
    }

    private int V(File[] fileArr, long j10) {
        int i10 = 0;
        for (File file : fileArr) {
            if (o(j10, Long.parseLong(file.getName()))) {
                a aVar = this.f36244d;
                if (aVar != null && file.equals(aVar.b())) {
                    this.f36244d.close();
                }
                if (file.delete()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    private void X(File[] fileArr) throws IOException {
        if (fileArr.length <= 0 || !v(fileArr)) {
            return;
        }
        File fileJ = j(fileArr);
        a aVar = this.f36244d;
        if (aVar != null && fileJ.equals(aVar.b())) {
            this.f36244d.close();
        }
        if (fileJ.delete()) {
            return;
        }
        throw new IOException("Could not delete the file: " + fileJ);
    }

    private synchronized void a() {
        try {
            a aVar = this.f36244d;
            if (aVar != null) {
                aVar.close();
            }
            p292va.b bVar = this.f36245e;
            if (bVar != null) {
                bVar.close();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static b b(File file, c cVar, Ya.b bVar) {
        if (file.isFile()) {
            throw new IllegalArgumentException("destinationDir must be a directory");
        }
        if (file.exists() || file.mkdirs()) {
            return new b(file, cVar, bVar);
        }
        throw new IllegalStateException("Could not create dir: " + file);
    }

    private File i() {
        p292va.b bVar;
        long jA = p344za.a.a(this.f36242b);
        File[] fileArrListFiles = this.f36241a.listFiles();
        File file = null;
        if (fileArrListFiles != null) {
            long j10 = 0;
            for (File file2 : fileArrListFiles) {
                long j11 = Long.parseLong(file2.getName());
                if (M(jA, j11) && !o(jA, j11) && (file == null || j11 < j10)) {
                    file = file2;
                    j10 = j11;
                }
            }
        }
        if (file != null && (bVar = this.f36245e) != null && file.equals(bVar.b())) {
            this.f36245e.close();
        }
        return file;
    }

    private static File j(File[] fileArr) {
        File file = null;
        for (File file2 : fileArr) {
            if (file == null || file2.getName().compareTo(file.getName()) < 0) {
                file = file2;
            }
        }
        Objects.requireNonNull(file);
        return file;
    }

    private boolean o(long j10, long j11) {
        return j10 > j11 + this.f36243c.b();
    }

    private boolean v(File[] fileArr) {
        int length = 0;
        for (File file : fileArr) {
            length += (int) file.length();
        }
        return length + this.f36243c.d() > this.f36243c.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    public synchronized p292va.b d() {
        p292va.b bVar;
        try {
            long jA = p344za.a.a(this.f36242b);
            File[] fileArrListFiles = this.f36241a.listFiles();
            if (fileArrListFiles != null && V(fileArrListFiles, jA) == 0) {
                X(fileArrListFiles);
            }
            bVar = new p292va.b(new File(this.f36241a, String.valueOf(jA)), jA, this.f36243c, this.f36242b);
            this.f36245e = bVar;
        } catch (Throwable th) {
            throw th;
        }
        return bVar;
    }

    public synchronized a k() {
        this.f36244d = null;
        File fileI = i();
        if (fileI == null) {
            return null;
        }
        a aVar = new a(fileI, Long.parseLong(fileI.getName()), this.f36242b, this.f36243c);
        this.f36244d = aVar;
        return aVar;
    }
}
