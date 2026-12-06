package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f13540n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f13541o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile f f13542p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f13544b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f13547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f13548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f13549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f13550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int[] f13551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f13552j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f13553k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f13554l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f13555m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f13543a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f13545c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f13546d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f13556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile n f13557c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        class C0253a extends h {
            C0253a() {
            }

            @Override // androidx.emoji2.text.f.h
            public void a(Throwable th) {
                a.this.f13559a.m(th);
            }

            @Override // androidx.emoji2.text.f.h
            public void b(n nVar) {
                a.this.d(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        void a() {
            try {
                this.f13559a.f13548f.a(new C0253a());
            } catch (Throwable th) {
                this.f13559a.m(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f13556b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f13557c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f13559a.f13549g);
        }

        void d(n nVar) {
            if (nVar == null) {
                this.f13559a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f13557c = nVar;
            n nVar2 = this.f13557c;
            i iVar = new i();
            d dVar = this.f13559a.f13555m;
            f fVar = this.f13559a;
            this.f13556b = new androidx.emoji2.text.i(nVar2, iVar, dVar, fVar.f13550h, fVar.f13551i);
            this.f13559a.n();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f13559a;

        b(f fVar) {
            this.f13559a = fVar;
        }

        abstract void a();

        abstract CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void c(EditorInfo editorInfo);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f13560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f13561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f13562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f13563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Set f13564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f13565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13566g = -16711936;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f13567h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d f13568i = new androidx.emoji2.text.e();

        protected c(g gVar) {
            L.g.h(gVar, "metadataLoader cannot be null.");
            this.f13560a = gVar;
        }

        protected final g a() {
            return this.f13560a;
        }

        public c b(int i10) {
            this.f13567h = i10;
            return this;
        }
    }

    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    public static abstract class e {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    private static class RunnableC0254f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f13569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f13570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13571c;

        RunnableC0254f(e eVar, int i10) {
            this(Arrays.asList((e) L.g.h(eVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f13569a.size();
            int i10 = 0;
            if (this.f13571c != 1) {
                while (i10 < size) {
                    ((e) this.f13569a.get(i10)).a(this.f13570b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((e) this.f13569a.get(i10)).b();
                    i10++;
                }
            }
        }

        RunnableC0254f(Collection collection, int i10) {
            this(collection, i10, null);
        }

        RunnableC0254f(Collection collection, int i10, Throwable th) {
            L.g.h(collection, "initCallbacks cannot be null");
            this.f13569a = new ArrayList(collection);
            this.f13571c = i10;
            this.f13570b = th;
        }
    }

    public interface g {
        void a(h hVar);
    }

    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    static class i {
        i() {
        }

        j a(androidx.emoji2.text.h hVar) {
            return new p(hVar);
        }
    }

    private f(c cVar) {
        this.f13549g = cVar.f13561b;
        this.f13550h = cVar.f13562c;
        this.f13551i = cVar.f13563d;
        this.f13552j = cVar.f13565f;
        this.f13553k = cVar.f13566g;
        this.f13548f = cVar.f13560a;
        this.f13554l = cVar.f13567h;
        this.f13555m = cVar.f13568i;
        p242s.b bVar = new p242s.b();
        this.f13544b = bVar;
        Set set = cVar.f13564e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f13564e);
        }
        this.f13547e = new a(this);
        l();
    }

    public static f b() {
        f fVar;
        synchronized (f13540n) {
            fVar = f13542p;
            L.g.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.i.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean f(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.d(editable, i10, keyEvent);
    }

    public static f g(c cVar) {
        f fVar;
        f fVar2 = f13542p;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f13540n) {
            try {
                fVar = f13542p;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f13542p = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean h() {
        return f13542p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    private void l() {
        this.f13543a.writeLock().lock();
        try {
            if (this.f13554l == 0) {
                this.f13545c = 0;
            }
            this.f13543a.writeLock().unlock();
            if (d() == 0) {
                this.f13547e.a();
            }
        } catch (Throwable th) {
            this.f13543a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f13553k;
    }

    public int d() {
        this.f13543a.readLock().lock();
        try {
            return this.f13545c;
        } finally {
            this.f13543a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f13552j;
    }

    public void k() {
        L.g.i(this.f13554l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f13543a.writeLock().lock();
        try {
            if (this.f13545c == 0) {
                this.f13543a.writeLock().unlock();
                return;
            }
            this.f13545c = 0;
            this.f13543a.writeLock().unlock();
            this.f13547e.a();
        } catch (Throwable th) {
            this.f13543a.writeLock().unlock();
            throw th;
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f13543a.writeLock().lock();
        try {
            this.f13545c = 2;
            arrayList.addAll(this.f13544b);
            this.f13544b.clear();
            this.f13543a.writeLock().unlock();
            this.f13546d.post(new RunnableC0254f(arrayList, this.f13545c, th));
        } catch (Throwable th2) {
            this.f13543a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f13543a.writeLock().lock();
        try {
            this.f13545c = 1;
            arrayList.addAll(this.f13544b);
            this.f13544b.clear();
            this.f13543a.writeLock().unlock();
            this.f13546d.post(new RunnableC0254f(arrayList, this.f13545c));
        } catch (Throwable th) {
            this.f13543a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, ViewDefaults.NUMBER_OF_LINES);
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        L.g.i(j(), "Not initialized yet");
        L.g.e(i10, "start cannot be negative");
        L.g.e(i11, "end cannot be negative");
        L.g.e(i12, "maxEmojiCount cannot be negative");
        L.g.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        L.g.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        L.g.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f13549g : false;
        } else {
            z10 = true;
        }
        return this.f13547e.b(charSequence, i10, i11, i12, z10);
    }

    public void s(e eVar) {
        L.g.h(eVar, "initCallback cannot be null");
        this.f13543a.writeLock().lock();
        try {
            if (this.f13545c == 1 || this.f13545c == 2) {
                this.f13546d.post(new RunnableC0254f(eVar, this.f13545c));
            } else {
                this.f13544b.add(eVar);
            }
        } finally {
            this.f13543a.writeLock().unlock();
        }
    }

    public void t(e eVar) {
        L.g.h(eVar, "initCallback cannot be null");
        this.f13543a.writeLock().lock();
        try {
            this.f13544b.remove(eVar);
        } finally {
            this.f13543a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f13547e.c(editorInfo);
    }
}
