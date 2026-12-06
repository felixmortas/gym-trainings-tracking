package wc;

import Cc.H;
import Cc.I;
import Cc.V;
import Cc.X;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0653a f37516a = C0653a.f37518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f37517b = new C0653a.C0654a();

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    public static final class C0653a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ C0653a f37518a = new C0653a();

        /* JADX INFO: renamed from: wc.a$a$a, reason: collision with other inner class name */
        private static final class C0654a implements a {
            @Override // wc.a
            public void a(File directory) throws IOException {
                q.g(directory, "directory");
                File[] fileArrListFiles = directory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + directory);
                }
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        q.f(file, "file");
                        a(file);
                    }
                    if (!file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                }
            }

            @Override // wc.a
            public boolean b(File file) {
                q.g(file, "file");
                return file.exists();
            }

            @Override // wc.a
            public V c(File file) {
                q.g(file, "file");
                try {
                    return H.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return H.a(file);
                }
            }

            @Override // wc.a
            public long d(File file) {
                q.g(file, "file");
                return file.length();
            }

            @Override // wc.a
            public X e(File file) {
                q.g(file, "file");
                return H.k(file);
            }

            @Override // wc.a
            public V f(File file) {
                q.g(file, "file");
                try {
                    return I.h(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return I.h(file, false, 1, null);
                }
            }

            @Override // wc.a
            public void g(File from, File to) throws IOException {
                q.g(from, "from");
                q.g(to, "to");
                h(to);
                if (from.renameTo(to)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to);
            }

            @Override // wc.a
            public void h(File file) throws IOException {
                q.g(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C0653a() {
        }
    }

    void a(File file);

    boolean b(File file);

    V c(File file);

    long d(File file);

    X e(File file);

    V f(File file);

    void g(File file, File file2);

    void h(File file);
}
