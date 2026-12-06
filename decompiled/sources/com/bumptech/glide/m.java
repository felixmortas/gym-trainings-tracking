package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.manager.r;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class m implements ComponentCallbacks2, com.bumptech.glide.manager.k {
    private static final com.bumptech.glide.request.h DECODE_TYPE_BITMAP = (com.bumptech.glide.request.h) com.bumptech.glide.request.h.decodeTypeOf(Bitmap.class).lock();
    private static final com.bumptech.glide.request.h DECODE_TYPE_GIF = (com.bumptech.glide.request.h) com.bumptech.glide.request.h.decodeTypeOf(L2.c.class).lock();
    private static final com.bumptech.glide.request.h DOWNLOAD_ONLY_OPTIONS = (com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) com.bumptech.glide.request.h.diskCacheStrategyOf(A2.j.f339c).priority(h.LOW)).skipMemoryCache(true);
    private final Runnable addSelfToLifecycle;
    private boolean clearOnStop;
    private final com.bumptech.glide.manager.b connectivityMonitor;
    protected final Context context;
    private final CopyOnWriteArrayList<com.bumptech.glide.request.g> defaultRequestListeners;
    protected final com.bumptech.glide.c glide;
    final com.bumptech.glide.manager.j lifecycle;
    private boolean pauseAllRequestsOnTrimMemoryModerate;
    private com.bumptech.glide.request.h requestOptions;
    private final p requestTracker;
    private final r targetTracker;
    private final o treeNode;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = m.this;
            mVar.lifecycle.c(mVar);
        }
    }

    private class c implements com.bumptech.glide.manager.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f19086a;

        c(p pVar) {
            this.f19086a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (m.this) {
                    this.f19086a.f();
                }
            }
        }
    }

    public m(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, o oVar, Context context) {
        this(cVar, jVar, oVar, new p(), cVar.i(), context);
    }

    private synchronized void b() {
        try {
            Iterator it = this.targetTracker.i().iterator();
            while (it.hasNext()) {
                clear((P2.j) it.next());
            }
            this.targetTracker.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void i(P2.j jVar) {
        boolean zUntrack = untrack(jVar);
        com.bumptech.glide.request.d request = jVar.getRequest();
        if (zUntrack || this.glide.w(jVar) || request == null) {
            return;
        }
        jVar.f(null);
        request.clear();
    }

    private synchronized void j(com.bumptech.glide.request.h hVar) {
        this.requestOptions = (com.bumptech.glide.request.h) this.requestOptions.apply(hVar);
    }

    public m addDefaultRequestListener(com.bumptech.glide.request.g gVar) {
        this.defaultRequestListeners.add(gVar);
        return this;
    }

    public synchronized m applyDefaultRequestOptions(com.bumptech.glide.request.h hVar) {
        j(hVar);
        return this;
    }

    public l as(Class cls) {
        return new l(this.glide, this, cls, this.context);
    }

    public l asBitmap() {
        return as(Bitmap.class).apply((com.bumptech.glide.request.a) DECODE_TYPE_BITMAP);
    }

    public l asDrawable() {
        return as(Drawable.class);
    }

    public l asFile() {
        return as(File.class).apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.skipMemoryCacheOf(true));
    }

    public l asGif() {
        return as(L2.c.class).apply((com.bumptech.glide.request.a) DECODE_TYPE_GIF);
    }

    public void clear(View view) {
        clear(new b(view));
    }

    public synchronized m clearOnStop() {
        this.clearOnStop = true;
        return this;
    }

    public l download(Object obj) {
        return downloadOnly().load(obj);
    }

    public l downloadOnly() {
        return as(File.class).apply((com.bumptech.glide.request.a) DOWNLOAD_ONLY_OPTIONS);
    }

    List<com.bumptech.glide.request.g> getDefaultRequestListeners() {
        return this.defaultRequestListeners;
    }

    synchronized com.bumptech.glide.request.h getDefaultRequestOptions() {
        return this.requestOptions;
    }

    <T> n getDefaultTransitionOptions(Class<T> cls) {
        return this.glide.k().e(cls);
    }

    public synchronized boolean isPaused() {
        return this.requestTracker.c();
    }

    public l load(Bitmap bitmap) {
        return asDrawable().load(bitmap);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onDestroy() {
        this.targetTracker.onDestroy();
        b();
        this.requestTracker.b();
        this.lifecycle.b(this);
        this.lifecycle.b(this.connectivityMonitor);
        S2.l.w(this.addSelfToLifecycle);
        this.glide.A(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onStart() {
        resumeRequests();
        this.targetTracker.onStart();
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void onStop() {
        try {
            this.targetTracker.onStop();
            if (this.clearOnStop) {
                b();
            } else {
                pauseRequests();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.pauseAllRequestsOnTrimMemoryModerate) {
            pauseAllRequestsRecursive();
        }
    }

    public synchronized void pauseAllRequests() {
        this.requestTracker.d();
    }

    public synchronized void pauseAllRequestsRecursive() {
        pauseAllRequests();
        Iterator it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            ((m) it.next()).pauseAllRequests();
        }
    }

    public synchronized void pauseRequests() {
        this.requestTracker.e();
    }

    public synchronized void pauseRequestsRecursive() {
        pauseRequests();
        Iterator it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            ((m) it.next()).pauseRequests();
        }
    }

    public synchronized void resumeRequests() {
        this.requestTracker.g();
    }

    public synchronized void resumeRequestsRecursive() {
        S2.l.b();
        resumeRequests();
        Iterator it = this.treeNode.a().iterator();
        while (it.hasNext()) {
            ((m) it.next()).resumeRequests();
        }
    }

    public synchronized m setDefaultRequestOptions(com.bumptech.glide.request.h hVar) {
        setRequestOptions(hVar);
        return this;
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z10) {
        this.pauseAllRequestsOnTrimMemoryModerate = z10;
    }

    protected synchronized void setRequestOptions(com.bumptech.glide.request.h hVar) {
        this.requestOptions = (com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) hVar.mo10clone()).autoClone();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.requestTracker + ", treeNode=" + this.treeNode + "}";
    }

    synchronized void track(P2.j jVar, com.bumptech.glide.request.d dVar) {
        this.targetTracker.j(jVar);
        this.requestTracker.h(dVar);
    }

    synchronized boolean untrack(P2.j jVar) {
        com.bumptech.glide.request.d request = jVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.requestTracker.a(request)) {
            return false;
        }
        this.targetTracker.k(jVar);
        jVar.f(null);
        return true;
    }

    public void clear(P2.j jVar) {
        if (jVar == null) {
            return;
        }
        i(jVar);
    }

    public l load(Drawable drawable) {
        return asDrawable().load(drawable);
    }

    public l load(String str) {
        return asDrawable().load(str);
    }

    m(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, o oVar, p pVar, com.bumptech.glide.manager.c cVar2, Context context) {
        this.targetTracker = new r();
        a aVar = new a();
        this.addSelfToLifecycle = aVar;
        this.glide = cVar;
        this.lifecycle = jVar;
        this.treeNode = oVar;
        this.requestTracker = pVar;
        this.context = context;
        com.bumptech.glide.manager.b bVarA = cVar2.a(context.getApplicationContext(), new c(pVar));
        this.connectivityMonitor = bVarA;
        cVar.v(this);
        if (S2.l.r()) {
            S2.l.v(aVar);
        } else {
            jVar.c(this);
        }
        jVar.c(bVarA);
        this.defaultRequestListeners = new CopyOnWriteArrayList<>(cVar.k().c());
        setRequestOptions(cVar.k().d());
    }

    public l load(Uri uri) {
        return asDrawable().load(uri);
    }

    public l load(File file) {
        return asDrawable().load(file);
    }

    public l load(Integer num) {
        return asDrawable().load(num);
    }

    public l load(URL url) {
        return asDrawable().load(url);
    }

    public l load(byte[] bArr) {
        return asDrawable().load(bArr);
    }

    public l load(Object obj) {
        return asDrawable().load(obj);
    }

    private static class b extends P2.d {
        b(View view) {
            super(view);
        }

        @Override // P2.j
        public void g(Drawable drawable) {
        }

        @Override // P2.d
        protected void k(Drawable drawable) {
        }

        @Override // P2.j
        public void h(Object obj, Q2.d dVar) {
        }
    }
}
