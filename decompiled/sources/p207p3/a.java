package p207p3;

import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p194o3.j;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements p207p3.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class f33765f = a.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f33766g = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f33767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f33769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p194o3.a f33770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C3.a f33771e;

    /* JADX INFO: renamed from: p3.a$a, reason: collision with other inner class name */
    private class C0607a implements p272u3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f33772a;

        @Override // p272u3.b
        public void b(File file) {
            c cVarV = a.this.v(file);
            if (cVarV == null || cVarV.f33778a != ".cnt") {
                return;
            }
            this.f33772a.add(new b(cVarV.f33779b, file));
        }

        public List d() {
            return Collections.unmodifiableList(this.f33772a);
        }

        private C0607a() {
            this.f33772a = new ArrayList();
        }

        @Override // p272u3.b
        public void a(File file) {
        }

        @Override // p272u3.b
        public void c(File file) {
        }
    }

    static class b implements p3.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f33774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p181n3.b f33775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f33776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f33777d;

        @Override // p3.f.a
        public long a() {
            if (this.f33776c < 0) {
                this.f33776c = this.f33775b.size();
            }
            return this.f33776c;
        }

        public p181n3.b b() {
            return this.f33775b;
        }

        @Override // p3.f.a
        public String getId() {
            return this.f33774a;
        }

        @Override // p3.f.a
        public long getTimestamp() {
            if (this.f33777d < 0) {
                this.f33777d = this.f33775b.d().lastModified();
            }
            return this.f33777d;
        }

        private b(String str, File file) {
            k.g(file);
            this.f33774a = (String) k.g(str);
            this.f33775b = p181n3.b.b(file);
            this.f33776c = -1L;
            this.f33777d = -1L;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f33779b;

        public static c b(File file) {
            String strT;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strT = a.t(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strT.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new c(strT, strSubstring);
        }

        public File a(File file) {
            return File.createTempFile(this.f33779b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f33779b + this.f33778a;
        }

        public String toString() {
            return this.f33778a + "(" + this.f33779b + ")";
        }

        private c(String str, String str2) {
            this.f33778a = str;
            this.f33779b = str2;
        }
    }

    private static class d extends IOException {
        public d(long j10, long j11) {
            super("File was not written completely. Expected: " + j10 + ", found: " + j11);
        }
    }

    class e implements p3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f33780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final File f33781b;

        public e(String str, File file) {
            this.f33780a = str;
            this.f33781b = file;
        }

        @Override // p3.f.b
        public p181n3.a a(Object obj) {
            return c(obj, a.this.f33771e.now());
        }

        @Override // p3.f.b
        public void b(j jVar, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f33781b);
                try {
                    p285v3.c cVar = new p285v3.c(fileOutputStream);
                    jVar.a(cVar);
                    cVar.flush();
                    long jA = cVar.a();
                    fileOutputStream.close();
                    if (this.f33781b.length() != jA) {
                        throw new d(jA, this.f33781b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                a.this.f33770d.a(p194o3.a.EnumC0603a.WRITE_UPDATE_FILE_NOT_FOUND, a.f33765f, "updateResource", e10);
                throw e10;
            }
        }

        public p181n3.a c(Object obj, long j10) throws u3.c.d {
            p194o3.a.EnumC0603a enumC0603a;
            File fileR = a.this.r(this.f33780a);
            try {
                p272u3.c.b(this.f33781b, fileR);
                if (fileR.exists()) {
                    fileR.setLastModified(j10);
                }
                return p181n3.b.b(fileR);
            } catch (u3.c.d e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    enumC0603a = p194o3.a.EnumC0603a.WRITE_RENAME_FILE_OTHER;
                } else if (cause instanceof p272u3.c.C0634c) {
                    enumC0603a = p194o3.a.EnumC0603a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else {
                    enumC0603a = cause instanceof FileNotFoundException ? p194o3.a.EnumC0603a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : p194o3.a.EnumC0603a.WRITE_RENAME_FILE_OTHER;
                }
                a.this.f33770d.a(enumC0603a, a.f33765f, "commit", e10);
                throw e10;
            }
        }

        @Override // p3.f.b
        public boolean e() {
            return !this.f33781b.exists() || this.f33781b.delete();
        }
    }

    private class f implements p272u3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33783a;

        private boolean d(File file) {
            c cVarV = a.this.v(file);
            if (cVarV == null) {
                return false;
            }
            String str = cVarV.f33778a;
            if (str == ".tmp") {
                return e(file);
            }
            k.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > a.this.f33771e.now() - a.f33766g;
        }

        @Override // p272u3.b
        public void a(File file) {
            if (!a.this.f33767a.equals(file) && !this.f33783a) {
                file.delete();
            }
            if (this.f33783a && file.equals(a.this.f33769c)) {
                this.f33783a = false;
            }
        }

        @Override // p272u3.b
        public void b(File file) {
            if (this.f33783a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // p272u3.b
        public void c(File file) {
            if (this.f33783a || !file.equals(a.this.f33769c)) {
                return;
            }
            this.f33783a = true;
        }

        private f() {
        }
    }

    public a(File file, int i10, p194o3.a aVar) {
        k.g(file);
        this.f33767a = file;
        this.f33768b = z(file, aVar);
        this.f33769c = new File(file, y(i10));
        this.f33770d = aVar;
        C();
        this.f33771e = C3.d.a();
    }

    private void A(File file, String str) throws u3.c.a {
        try {
            p272u3.c.a(file);
        } catch (u3.c.a e10) {
            this.f33770d.a(p194o3.a.EnumC0603a.WRITE_CREATE_DIR, f33765f, str, e10);
            throw e10;
        }
    }

    private boolean B(String str, boolean z10) {
        File fileR = r(str);
        boolean zExists = fileR.exists();
        if (z10 && zExists) {
            fileR.setLastModified(this.f33771e.now());
        }
        return zExists;
    }

    private void C() {
        if (this.f33767a.exists()) {
            if (this.f33769c.exists()) {
                return;
            } else {
                p272u3.a.b(this.f33767a);
            }
        }
        try {
            p272u3.c.a(this.f33769c);
        } catch (u3.c.a unused) {
            this.f33770d.a(p194o3.a.EnumC0603a.WRITE_CREATE_DIR, f33765f, "version directory could not be created: " + this.f33769c, null);
        }
    }

    private long q(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String u(String str) {
        c cVar = new c(".cnt", str);
        return cVar.c(x(cVar.f33779b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c v(File file) {
        c cVarB = c.b(file);
        if (cVarB != null && w(cVarB.f33779b).equals(file.getParentFile())) {
            return cVarB;
        }
        return null;
    }

    private File w(String str) {
        return new File(x(str));
    }

    private String x(String str) {
        return this.f33769c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String y(int i10) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i10));
    }

    private static boolean z(File file, p194o3.a aVar) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
                try {
                    return canonicalPath.contains(string);
                } catch (IOException e10) {
                    e = e10;
                    aVar.a(p194o3.a.EnumC0603a.OTHER, f33765f, "failed to read folder to check if external: " + canonicalPath, e);
                    return false;
                }
            } catch (IOException e11) {
                e = e11;
                canonicalPath = null;
            }
        } catch (Exception e12) {
            aVar.a(p194o3.a.EnumC0603a.OTHER, f33765f, "failed to get the external storage directory!", e12);
            return false;
        }
    }

    @Override // p207p3.f
    public void a() {
        p272u3.a.a(this.f33767a);
    }

    @Override // p207p3.f
    public void b() {
        p272u3.a.c(this.f33767a, new f());
    }

    @Override // p207p3.f
    public boolean c(String str, Object obj) {
        return B(str, true);
    }

    @Override // p207p3.f
    public p3.f.b d(String str, Object obj) throws IOException {
        c cVar = new c(".tmp", str);
        File fileW = w(cVar.f33779b);
        if (!fileW.exists()) {
            A(fileW, "insert");
        }
        try {
            return new e(str, cVar.a(fileW));
        } catch (IOException e10) {
            this.f33770d.a(p194o3.a.EnumC0603a.WRITE_CREATE_TEMPFILE, f33765f, "insert", e10);
            throw e10;
        }
    }

    @Override // p207p3.f
    public boolean e(String str, Object obj) {
        return B(str, false);
    }

    @Override // p207p3.f
    public p181n3.a f(String str, Object obj) {
        File fileR = r(str);
        if (!fileR.exists()) {
            return null;
        }
        fileR.setLastModified(this.f33771e.now());
        return p181n3.b.c(fileR);
    }

    @Override // p207p3.f
    public long h(p3.f.a aVar) {
        return q(((b) aVar).b().d());
    }

    @Override // p207p3.f
    public long i(String str) {
        return q(r(str));
    }

    @Override // p207p3.f
    public boolean isExternal() {
        return this.f33768b;
    }

    File r(String str) {
        return new File(u(str));
    }

    @Override // p207p3.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public List g() {
        C0607a c0607a = new C0607a();
        p272u3.a.c(this.f33769c, c0607a);
        return c0607a.d();
    }
}
