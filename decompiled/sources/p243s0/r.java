package p243s0;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import p191o0.AbstractC2240a;
import p191o0.q;
import p217q0.b;

/* JADX INFO: loaded from: classes.dex */
public final class r implements p243s0.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashSet f35535l = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f35536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f35537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f35538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f35539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f35540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Random f35541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f35542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p243s0.a.C0623a f35546k;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f35547a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f35547a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (r.this) {
                this.f35547a.open();
                r.this.p();
                r.this.f35537b.e();
            }
        }
    }

    public r(File file, d dVar, b bVar) {
        this(file, dVar, bVar, null, false, false);
    }

    private void k(s sVar) {
        this.f35538c.k(sVar.f35495a).a(sVar);
        this.f35544i += sVar.f35497c;
        t(sVar);
    }

    private static void m(File file) throws p243s0.a.C0623a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        q.c("SimpleCache", str);
        throw new p243s0.a.C0623a(str);
    }

    private static long n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private s o(String str, long j10, long j11) {
        s sVarD;
        j jVarF = this.f35538c.f(str);
        if (jVarF == null) {
            return s.h(str, j10, j11);
        }
        while (true) {
            sVarD = jVarF.d(j10, j11);
            if (!sVarD.f35498d || ((File) AbstractC2240a.e(sVarD.f35499e)).length() == sVarD.f35497c) {
                break;
            }
            y();
        }
        return sVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!this.f35536a.exists()) {
            try {
                m(this.f35536a);
            } catch (p243s0.a.C0623a e10) {
                this.f35546k = e10;
                return;
            }
        }
        File[] fileArrListFiles = this.f35536a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f35536a;
            q.c("SimpleCache", str);
            this.f35546k = new p243s0.a.C0623a(str);
            return;
        }
        long jR = r(fileArrListFiles);
        this.f35543h = jR;
        if (jR == -1) {
            try {
                this.f35543h = n(this.f35536a);
            } catch (IOException e11) {
                String str2 = "Failed to create cache UID: " + this.f35536a;
                q.d("SimpleCache", str2, e11);
                this.f35546k = new p243s0.a.C0623a(str2, e11);
                return;
            }
        }
        try {
            this.f35538c.l(this.f35543h);
            f fVar = this.f35539d;
            if (fVar != null) {
                fVar.e(this.f35543h);
                Map mapB = this.f35539d.b();
                q(this.f35536a, true, fileArrListFiles, mapB);
                this.f35539d.g(mapB.keySet());
            } else {
                q(this.f35536a, true, fileArrListFiles, null);
            }
            this.f35538c.p();
            try {
                this.f35538c.q();
            } catch (IOException e12) {
                q.d("SimpleCache", "Storing index file failed", e12);
            }
        } catch (IOException e13) {
            String str3 = "Failed to initialize cache indices: " + this.f35536a;
            q.d("SimpleCache", str3, e13);
            this.f35546k = new p243s0.a.C0623a(str3, e13);
        }
    }

    private void q(File file, boolean z10, File[] fileArr, Map map) {
        long j10;
        long j11;
        if (fileArr == null || fileArr.length == 0) {
            if (z10) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z10 && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z10 || (!k.m(name) && !name.endsWith(".uid"))) {
                e eVar = map != null ? (e) map.remove(name) : null;
                if (eVar != null) {
                    j10 = eVar.f35489a;
                    j11 = eVar.f35490b;
                } else {
                    j10 = -1;
                    j11 = -9223372036854775807L;
                }
                s sVarF = s.f(file2, j10, j11, this.f35538c);
                if (sVarF != null) {
                    k(sVarF);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            File file = fileArr[i10];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    q.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File file) {
        return f35535l.add(file.getAbsoluteFile());
    }

    private void t(s sVar) {
        ArrayList arrayList = (ArrayList) this.f35540e.get(sVar.f35495a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s0.a.b) arrayList.get(size)).d(this, sVar);
            }
        }
        this.f35537b.d(this, sVar);
    }

    private void u(i iVar) {
        ArrayList arrayList = (ArrayList) this.f35540e.get(iVar.f35495a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s0.a.b) arrayList.get(size)).a(this, iVar);
            }
        }
        this.f35537b.a(this, iVar);
    }

    private void v(s sVar, i iVar) {
        ArrayList arrayList = (ArrayList) this.f35540e.get(sVar.f35495a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((s0.a.b) arrayList.get(size)).f(this, sVar, iVar);
            }
        }
        this.f35537b.f(this, sVar, iVar);
    }

    private static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void x(i iVar) {
        j jVarF = this.f35538c.f(iVar.f35495a);
        if (jVarF == null || !jVarF.j(iVar)) {
            return;
        }
        this.f35544i -= iVar.f35497c;
        if (this.f35539d != null) {
            String name = ((File) AbstractC2240a.e(iVar.f35499e)).getName();
            try {
                this.f35539d.f(name);
            } catch (IOException unused) {
                q.h("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f35538c.n(jVarF.f35502b);
        u(iVar);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f35538c.g().iterator();
        while (it.hasNext()) {
            for (i iVar : ((j) it.next()).e()) {
                if (((File) AbstractC2240a.e(iVar.f35499e)).length() != iVar.f35497c) {
                    arrayList.add(iVar);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            x((i) arrayList.get(i10));
        }
    }

    private s z(String str, s sVar) {
        boolean z10;
        if (!this.f35542g) {
            return sVar;
        }
        String name = ((File) AbstractC2240a.e(sVar.f35499e)).getName();
        long j10 = sVar.f35497c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f35539d;
        if (fVar != null) {
            try {
                fVar.h(name, j10, jCurrentTimeMillis);
            } catch (IOException unused) {
                q.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        s sVarK = ((j) AbstractC2240a.e(this.f35538c.f(str))).k(sVar, jCurrentTimeMillis, z10);
        v(sVar, sVarK);
        return sVarK;
    }

    @Override // p243s0.a
    public synchronized File a(String str, long j10, long j11) throws Throwable {
        Throwable th;
        try {
            try {
                AbstractC2240a.g(!this.f35545j);
                l();
                j jVarF = this.f35538c.f(str);
                AbstractC2240a.e(jVarF);
                AbstractC2240a.g(jVarF.g(j10, j11));
                if (!this.f35536a.exists()) {
                    try {
                        m(this.f35536a);
                        y();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f35537b.c(this, str, j10, j11);
                File file = new File(this.f35536a, Integer.toString(this.f35541f.nextInt(10)));
                if (!file.exists()) {
                    m(file);
                }
                return s.k(file, jVarF.f35501a, j10, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // p243s0.a
    public synchronized void b(i iVar) {
        AbstractC2240a.g(!this.f35545j);
        j jVar = (j) AbstractC2240a.e(this.f35538c.f(iVar.f35495a));
        jVar.l(iVar.f35496b);
        this.f35538c.n(jVar.f35502b);
        notifyAll();
    }

    @Override // p243s0.a
    public synchronized l c(String str) {
        AbstractC2240a.g(!this.f35545j);
        return this.f35538c.h(str);
    }

    @Override // p243s0.a
    public synchronized i d(String str, long j10, long j11) throws Throwable {
        try {
            try {
                AbstractC2240a.g(!this.f35545j);
                l();
                s sVarO = o(str, j10, j11);
                if (sVarO.f35498d) {
                    return z(str, sVarO);
                }
                if (this.f35538c.k(str).i(j10, sVarO.f35497c)) {
                    return sVarO;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p243s0.a
    public synchronized void e(String str, m mVar) {
        AbstractC2240a.g(!this.f35545j);
        l();
        this.f35538c.d(str, mVar);
        try {
            this.f35538c.q();
        } catch (IOException e10) {
            throw new p243s0.a.C0623a(e10);
        }
    }

    @Override // p243s0.a
    public synchronized void f(i iVar) {
        AbstractC2240a.g(!this.f35545j);
        x(iVar);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:? -> B:10:0x001e). Please report as a decompilation issue!!! */
    @Override // p243s0.a
    public synchronized i g(String str, long j10, long j11) throws Throwable {
        try {
            AbstractC2240a.g(!this.f35545j);
            l();
            while (true) {
                i iVarD = d(str, j10, j11);
                long j12 = j11;
                long j13 = j10;
                String str2 = str;
                if (iVarD != null) {
                    return iVarD;
                }
                try {
                    wait();
                    str = str2;
                    j10 = j13;
                    j11 = j12;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // p243s0.a
    public synchronized void h(File file, long j10) {
        AbstractC2240a.g(!this.f35545j);
        if (file.exists()) {
            if (j10 == 0) {
                file.delete();
                return;
            }
            s sVar = (s) AbstractC2240a.e(s.g(file, j10, this.f35538c));
            j jVar = (j) AbstractC2240a.e(this.f35538c.f(sVar.f35495a));
            AbstractC2240a.g(jVar.g(sVar.f35496b, sVar.f35497c));
            long jB = l.b(jVar.c());
            if (jB != -1) {
                AbstractC2240a.g(sVar.f35496b + sVar.f35497c <= jB);
            }
            if (this.f35539d == null) {
                k(sVar);
                this.f35538c.q();
                notifyAll();
                return;
            }
            try {
                this.f35539d.h(file.getName(), sVar.f35497c, sVar.f35500f);
                k(sVar);
                try {
                    this.f35538c.q();
                    notifyAll();
                    return;
                } catch (IOException e10) {
                    throw new p243s0.a.C0623a(e10);
                }
            } catch (IOException e11) {
                throw new p243s0.a.C0623a(e11);
            }
            throw th;
        }
    }

    public synchronized void l() {
        p243s0.a.C0623a c0623a = this.f35546k;
        if (c0623a != null) {
            throw c0623a;
        }
    }

    public r(File file, d dVar, b bVar, byte[] bArr, boolean z10, boolean z11) {
        this(file, dVar, new k(bVar, file, bArr, z10, z11), (bVar == null || z11) ? null : new f(bVar));
    }

    r(File file, d dVar, k kVar, f fVar) {
        if (s(file)) {
            this.f35536a = file;
            this.f35537b = dVar;
            this.f35538c = kVar;
            this.f35539d = fVar;
            this.f35540e = new HashMap();
            this.f35541f = new Random();
            this.f35542g = dVar.b();
            this.f35543h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
