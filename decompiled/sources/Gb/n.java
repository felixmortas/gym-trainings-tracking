package Gb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n extends m {
    public static final File m(File file, File target, boolean z10, int i10) throws IOException {
        kotlin.jvm.internal.q.g(file, "<this>");
        kotlin.jvm.internal.q.g(target, "target");
        if (!file.exists()) {
            throw new p(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z10) {
                throw new f(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new f(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (target.mkdirs()) {
                return target;
            }
            throw new g(file, target, "Failed to create target directory.");
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                b.a(fileInputStream, fileOutputStream, i10);
                c.a(fileOutputStream, null);
                c.a(fileInputStream, null);
                return target;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                c.a(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static /* synthetic */ File n(File file, File file2, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 8192;
        }
        return m(file, file2, z10, i10);
    }

    public static boolean o(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        while (true) {
            boolean z10 = true;
            for (File file2 : m.l(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    public static String p(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.q.f(name, "getName(...)");
        return Rb.m.L0(name, com.amazon.a.a.o.c.a.b.f17916a, "");
    }

    public static String q(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.q.f(name, "getName(...)");
        return Rb.m.S0(name, ".", null, 2, null);
    }

    public static final File r(File file, File relative) {
        kotlin.jvm.internal.q.g(file, "<this>");
        kotlin.jvm.internal.q.g(relative, "relative");
        if (k.b(relative)) {
            return relative;
        }
        String string = file.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        if (string.length() != 0) {
            char c10 = File.separatorChar;
            if (!Rb.m.Q(string, c10, false, 2, null)) {
                return new File(string + c10 + relative);
            }
        }
        return new File(string + relative);
    }

    public static File s(File file, String relative) {
        kotlin.jvm.internal.q.g(file, "<this>");
        kotlin.jvm.internal.q.g(relative, "relative");
        return r(file, new File(relative));
    }
}
