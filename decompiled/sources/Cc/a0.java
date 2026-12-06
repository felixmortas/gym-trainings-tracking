package Cc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends AbstractC0721l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f1420i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final N f1421j = N.a.e(N.f1380b, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N f1422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0721l f1423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f1424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f1425h;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public a0(N zipPath, AbstractC0721l fileSystem, Map entries, String str) {
        kotlin.jvm.internal.q.g(zipPath, "zipPath");
        kotlin.jvm.internal.q.g(fileSystem, "fileSystem");
        kotlin.jvm.internal.q.g(entries, "entries");
        this.f1422e = zipPath;
        this.f1423f = fileSystem;
        this.f1424g = entries;
        this.f1425h = str;
    }

    private final N m(N n10) {
        return f1421j.m(n10, true);
    }

    @Override // Cc.AbstractC0721l
    public void a(N source, N target) throws IOException {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Cc.AbstractC0721l
    public void d(N dir, boolean z10) throws IOException {
        kotlin.jvm.internal.q.g(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Cc.AbstractC0721l
    public void f(N path, boolean z10) throws IOException {
        kotlin.jvm.internal.q.g(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // Cc.AbstractC0721l
    public C0720k h(N path) throws Throwable {
        Throwable th;
        Throwable th2;
        kotlin.jvm.internal.q.g(path, "path");
        Dc.i iVarJ = (Dc.i) this.f1424g.get(m(path));
        if (iVarJ == null) {
            return null;
        }
        if (iVarJ.i() != -1) {
            AbstractC0719j abstractC0719jI = this.f1423f.i(this.f1422e);
            try {
                InterfaceC0716g interfaceC0716gD = H.d(abstractC0719jI.f0(iVarJ.i()));
                try {
                    iVarJ = Dc.j.j(interfaceC0716gD, iVarJ);
                    if (interfaceC0716gD != null) {
                        try {
                            interfaceC0716gD.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC0716gD != null) {
                        try {
                            interfaceC0716gD.close();
                        } catch (Throwable th5) {
                            AbstractC2327e.a(th4, th5);
                        }
                    }
                    th2 = th4;
                    iVarJ = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (abstractC0719jI != null) {
                    try {
                        abstractC0719jI.close();
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                th = null;
            } catch (Throwable th7) {
                if (abstractC0719jI != null) {
                    try {
                        abstractC0719jI.close();
                    } catch (Throwable th8) {
                        AbstractC2327e.a(th7, th8);
                    }
                }
                th = th7;
                iVarJ = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new C0720k(!iVarJ.k(), iVarJ.k(), null, iVarJ.k() ? null : Long.valueOf(iVarJ.j()), iVarJ.f(), iVarJ.h(), iVarJ.g(), null, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, null);
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j i(N file) {
        kotlin.jvm.internal.q.g(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j k(N file, boolean z10, boolean z11) throws IOException {
        kotlin.jvm.internal.q.g(file, "file");
        throw new IOException("zip entries are not writable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // Cc.AbstractC0721l
    public X l(N file) throws FileNotFoundException {
        kotlin.jvm.internal.q.g(file, "file");
        Dc.i iVar = (Dc.i) this.f1424g.get(m(file));
        if (iVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC0719j abstractC0719jI = this.f1423f.i(this.f1422e);
        InterfaceC0716g th = null;
        try {
            InterfaceC0716g interfaceC0716gD = H.d(abstractC0719jI.f0(iVar.i()));
            if (abstractC0719jI != null) {
                try {
                    abstractC0719jI.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = interfaceC0716gD;
        } catch (Throwable th3) {
            th = th3;
            if (abstractC0719jI != null) {
                try {
                    abstractC0719jI.close();
                } catch (Throwable th4) {
                    AbstractC2327e.a(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        Dc.j.m(th);
        return iVar.e() == 0 ? new Dc.g(th, iVar.j(), true) : new Dc.g(new C0726q(new Dc.g(th, iVar.d(), true), new Inflater(true)), iVar.j(), false);
    }
}
