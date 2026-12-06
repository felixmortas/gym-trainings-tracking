package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class l extends com.bumptech.glide.request.a implements Cloneable {
    protected static final com.bumptech.glide.request.h DOWNLOAD_ONLY_OPTIONS = (com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) new com.bumptech.glide.request.h().diskCacheStrategy(A2.j.f339c)).priority(h.LOW)).skipMemoryCache(true);
    private final Context context;
    private l errorBuilder;
    private final c glide;
    private final e glideContext;
    private boolean isDefaultTransitionOptionsSet;
    private boolean isModelSet;
    private boolean isThumbnailBuilt;
    private Object model;
    private List<com.bumptech.glide.request.g> requestListeners;
    private final m requestManager;
    private Float thumbSizeMultiplier;
    private l thumbnailBuilder;
    private final Class<Object> transcodeClass;
    private n transitionOptions;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19042b;

        static {
            int[] iArr = new int[h.values().length];
            f19042b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19042b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19042b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19042b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f19041a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19041a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19041a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19041a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19041a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19041a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19041a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19041a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected l(c cVar, m mVar, Class cls, Context context) {
        this.isDefaultTransitionOptionsSet = true;
        this.glide = cVar;
        this.requestManager = mVar;
        this.transcodeClass = cls;
        this.context = context;
        this.transitionOptions = mVar.getDefaultTransitionOptions(cls);
        this.glideContext = cVar.k();
        o(mVar.getDefaultRequestListeners());
        apply((com.bumptech.glide.request.a) mVar.getDefaultRequestOptions());
    }

    private l h(l lVar) {
        return (l) ((l) lVar.theme(this.context.getTheme())).signature(R2.a.a(this.context));
    }

    private com.bumptech.glide.request.d j(P2.j jVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, Executor executor) {
        return k(new Object(), jVar, gVar, null, this.transitionOptions, aVar.getPriority(), aVar.getOverrideWidth(), aVar.getOverrideHeight(), aVar, executor);
    }

    private com.bumptech.glide.request.d k(Object obj, P2.j jVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.e eVar, n nVar, h hVar, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        com.bumptech.glide.request.b bVar;
        com.bumptech.glide.request.e eVar2;
        if (this.errorBuilder != null) {
            bVar = new com.bumptech.glide.request.b(obj, eVar);
            eVar2 = bVar;
        } else {
            bVar = null;
            eVar2 = eVar;
        }
        com.bumptech.glide.request.d dVarL = l(obj, jVar, gVar, eVar2, nVar, hVar, i10, i11, aVar, executor);
        if (bVar == null) {
            return dVarL;
        }
        int overrideWidth = this.errorBuilder.getOverrideWidth();
        int overrideHeight = this.errorBuilder.getOverrideHeight();
        if (S2.l.u(i10, i11) && !this.errorBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        l lVar = this.errorBuilder;
        com.bumptech.glide.request.b bVar2 = bVar;
        bVar2.p(dVarL, lVar.k(obj, jVar, gVar, bVar2, lVar.transitionOptions, lVar.getPriority(), overrideWidth, overrideHeight, this.errorBuilder, executor));
        return bVar2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private com.bumptech.glide.request.d l(Object obj, P2.j jVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.e eVar, n nVar, h hVar, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        l lVar = this.thumbnailBuilder;
        if (lVar == null) {
            if (this.thumbSizeMultiplier == null) {
                return t(obj, jVar, gVar, aVar, eVar, nVar, hVar, i10, i11, executor);
            }
            com.bumptech.glide.request.k kVar = new com.bumptech.glide.request.k(obj, eVar);
            kVar.o(t(obj, jVar, gVar, aVar, kVar, nVar, hVar, i10, i11, executor), t(obj, jVar, gVar, aVar.mo10clone().sizeMultiplier(this.thumbSizeMultiplier.floatValue()), kVar, nVar, n(hVar), i10, i11, executor));
            return kVar;
        }
        if (this.isThumbnailBuilt) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        n nVar2 = lVar.isDefaultTransitionOptionsSet ? nVar : lVar.transitionOptions;
        h priority = lVar.isPrioritySet() ? this.thumbnailBuilder.getPriority() : n(hVar);
        int overrideWidth = this.thumbnailBuilder.getOverrideWidth();
        int overrideHeight = this.thumbnailBuilder.getOverrideHeight();
        if (S2.l.u(i10, i11) && !this.thumbnailBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        com.bumptech.glide.request.k kVar2 = new com.bumptech.glide.request.k(obj, eVar);
        com.bumptech.glide.request.d dVarT = t(obj, jVar, gVar, aVar, kVar2, nVar, hVar, i10, i11, executor);
        this.isThumbnailBuilt = true;
        l lVar2 = this.thumbnailBuilder;
        com.bumptech.glide.request.d dVarK = lVar2.k(obj, jVar, gVar, kVar2, nVar2, priority, overrideWidth, overrideHeight, lVar2, executor);
        this.isThumbnailBuilt = false;
        kVar2.o(dVarT, dVarK);
        return kVar2;
    }

    private l m() {
        return mo10clone().error((l) null).thumbnail((l) null);
    }

    private h n(h hVar) {
        int i10 = a.f19042b[hVar.ordinal()];
        if (i10 == 1) {
            return h.NORMAL;
        }
        if (i10 == 2) {
            return h.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + getPriority());
    }

    private void o(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            addListener((com.bumptech.glide.request.g) it.next());
        }
    }

    private P2.j p(P2.j jVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, Executor executor) {
        S2.k.d(jVar);
        if (!this.isModelSet) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.d dVarJ = j(jVar, gVar, aVar, executor);
        com.bumptech.glide.request.d request = jVar.getRequest();
        if (dVarJ.h(request) && !q(aVar, request)) {
            if (!((com.bumptech.glide.request.d) S2.k.d(request)).isRunning()) {
                request.i();
            }
            return jVar;
        }
        this.requestManager.clear(jVar);
        jVar.f(dVarJ);
        this.requestManager.track(jVar, dVarJ);
        return jVar;
    }

    private boolean q(com.bumptech.glide.request.a aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.isMemoryCacheable() && dVar.g();
    }

    private l r(Object obj) {
        if (isAutoCloneEnabled()) {
            return mo10clone().r(obj);
        }
        this.model = obj;
        this.isModelSet = true;
        return (l) selfOrThrowIfLocked();
    }

    private l s(Uri uri, l lVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? lVar : h(lVar);
    }

    private com.bumptech.glide.request.d t(Object obj, P2.j jVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, com.bumptech.glide.request.e eVar, n nVar, h hVar, int i10, int i11, Executor executor) {
        Context context = this.context;
        e eVar2 = this.glideContext;
        return com.bumptech.glide.request.j.y(context, eVar2, obj, this.model, this.transcodeClass, aVar, i10, i11, hVar, jVar, gVar, this.requestListeners, eVar, eVar2.f(), nVar.b(), executor);
    }

    public l addListener(com.bumptech.glide.request.g gVar) {
        if (isAutoCloneEnabled()) {
            return mo10clone().addListener(gVar);
        }
        if (gVar != null) {
            if (this.requestListeners == null) {
                this.requestListeners = new ArrayList();
            }
            this.requestListeners.add(gVar);
        }
        return (l) selfOrThrowIfLocked();
    }

    @Deprecated
    public <Y extends P2.j> Y downloadOnly(Y y10) {
        return (Y) getDownloadOnlyRequest().into(y10);
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (super.equals(lVar) && Objects.equals(this.transcodeClass, lVar.transcodeClass) && this.transitionOptions.equals(lVar.transitionOptions) && Objects.equals(this.model, lVar.model) && Objects.equals(this.requestListeners, lVar.requestListeners) && Objects.equals(this.thumbnailBuilder, lVar.thumbnailBuilder) && Objects.equals(this.errorBuilder, lVar.errorBuilder) && Objects.equals(this.thumbSizeMultiplier, lVar.thumbSizeMultiplier) && this.isDefaultTransitionOptionsSet == lVar.isDefaultTransitionOptionsSet && this.isModelSet == lVar.isModelSet) {
                return true;
            }
        }
        return false;
    }

    public l error(l lVar) {
        if (isAutoCloneEnabled()) {
            return mo10clone().error(lVar);
        }
        this.errorBuilder = lVar;
        return (l) selfOrThrowIfLocked();
    }

    protected l getDownloadOnlyRequest() {
        return new l(File.class, this).apply((com.bumptech.glide.request.a) DOWNLOAD_ONLY_OPTIONS);
    }

    Object getModel() {
        return this.model;
    }

    m getRequestManager() {
        return this.requestManager;
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return S2.l.q(this.isModelSet, S2.l.q(this.isDefaultTransitionOptionsSet, S2.l.p(this.thumbSizeMultiplier, S2.l.p(this.errorBuilder, S2.l.p(this.thumbnailBuilder, S2.l.p(this.requestListeners, S2.l.p(this.model, S2.l.p(this.transitionOptions, S2.l.p(this.transcodeClass, super.hashCode())))))))));
    }

    public <Y extends P2.j> Y into(Y y10) {
        return (Y) into(y10, null, S2.e.b());
    }

    public l listener(com.bumptech.glide.request.g gVar) {
        if (isAutoCloneEnabled()) {
            return mo10clone().listener(gVar);
        }
        this.requestListeners = null;
        return addListener(gVar);
    }

    /* JADX INFO: renamed from: load */
    public l m16load(Object obj) {
        return r(obj);
    }

    public P2.j preload(int i10, int i11) {
        return into(P2.h.i(this.requestManager, i10, i11));
    }

    public com.bumptech.glide.request.c submit() {
        return submit(androidx.customview.widget.a.INVALID_ID, androidx.customview.widget.a.INVALID_ID);
    }

    public l thumbnail(l lVar) {
        if (isAutoCloneEnabled()) {
            return mo10clone().thumbnail(lVar);
        }
        this.thumbnailBuilder = lVar;
        return (l) selfOrThrowIfLocked();
    }

    public l transition(n nVar) {
        if (isAutoCloneEnabled()) {
            return mo10clone().transition(nVar);
        }
        this.transitionOptions = (n) S2.k.d(nVar);
        this.isDefaultTransitionOptionsSet = false;
        return (l) selfOrThrowIfLocked();
    }

    @Override // com.bumptech.glide.request.a
    public l apply(com.bumptech.glide.request.a aVar) {
        S2.k.d(aVar);
        return (l) super.apply(aVar);
    }

    @Deprecated
    public com.bumptech.glide.request.c downloadOnly(int i10, int i11) {
        return getDownloadOnlyRequest().submit(i10, i11);
    }

    <Y extends P2.j> Y into(Y y10, com.bumptech.glide.request.g gVar, Executor executor) {
        return (Y) p(y10, gVar, this, executor);
    }

    /* JADX INFO: renamed from: load */
    public l m11load(Bitmap bitmap) {
        return r(bitmap).apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.diskCacheStrategyOf(A2.j.f338b));
    }

    public com.bumptech.glide.request.c submit(int i10, int i11) {
        com.bumptech.glide.request.f fVar = new com.bumptech.glide.request.f(i10, i11);
        return (com.bumptech.glide.request.c) into(fVar, fVar, S2.e.a());
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: clone */
    public l mo10clone() {
        l lVar = (l) super.mo10clone();
        lVar.transitionOptions = lVar.transitionOptions.clone();
        if (lVar.requestListeners != null) {
            lVar.requestListeners = new ArrayList(lVar.requestListeners);
        }
        l lVar2 = lVar.thumbnailBuilder;
        if (lVar2 != null) {
            lVar.thumbnailBuilder = lVar2.mo10clone();
        }
        l lVar3 = lVar.errorBuilder;
        if (lVar3 != null) {
            lVar.errorBuilder = lVar3.mo10clone();
        }
        return lVar;
    }

    public P2.k into(ImageView imageView) {
        com.bumptech.glide.request.a aVarOptionalCenterCrop;
        S2.l.b();
        S2.k.d(imageView);
        if (!isTransformationSet() && isTransformationAllowed() && imageView.getScaleType() != null) {
            switch (a.f19041a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarOptionalCenterCrop = mo10clone().optionalCenterCrop();
                    break;
                case 2:
                    aVarOptionalCenterCrop = mo10clone().optionalCenterInside();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarOptionalCenterCrop = mo10clone().optionalFitCenter();
                    break;
                case 6:
                    aVarOptionalCenterCrop = mo10clone().optionalCenterInside();
                    break;
                default:
                    aVarOptionalCenterCrop = this;
                    break;
            }
        } else {
            aVarOptionalCenterCrop = this;
        }
        return (P2.k) p(this.glideContext.a(imageView, this.transcodeClass), null, aVarOptionalCenterCrop, S2.e.b());
    }

    /* JADX INFO: renamed from: load */
    public l m12load(Drawable drawable) {
        return r(drawable).apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.diskCacheStrategyOf(A2.j.f338b));
    }

    public P2.j preload() {
        return preload(androidx.customview.widget.a.INVALID_ID, androidx.customview.widget.a.INVALID_ID);
    }

    /* JADX INFO: renamed from: load */
    public l m17load(String str) {
        return r(str);
    }

    public l error(Object obj) {
        if (obj == null) {
            return error((l) null);
        }
        return error(m().m16load(obj));
    }

    /* JADX INFO: renamed from: load */
    public l m13load(Uri uri) {
        return s(uri, r(uri));
    }

    public l thumbnail(l... lVarArr) {
        if (lVarArr != null && lVarArr.length != 0) {
            return thumbnail(Arrays.asList(lVarArr));
        }
        return thumbnail((l) null);
    }

    /* JADX INFO: renamed from: load */
    public l m14load(File file) {
        return r(file);
    }

    /* JADX INFO: renamed from: load */
    public l m15load(Integer num) {
        return h(r(num));
    }

    /* JADX INFO: renamed from: load */
    public l m18load(URL url) {
        return r(url);
    }

    public l thumbnail(List list) {
        l lVarThumbnail = null;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                l lVar = (l) list.get(size);
                if (lVar != null) {
                    lVarThumbnail = lVarThumbnail == null ? lVar : lVar.thumbnail(lVarThumbnail);
                }
            }
            return thumbnail(lVarThumbnail);
        }
        return thumbnail((l) null);
    }

    /* JADX INFO: renamed from: load */
    public l m19load(byte[] bArr) {
        l lVarR = r(bArr);
        if (!lVarR.isDiskCacheStrategySet()) {
            lVarR = lVarR.apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.diskCacheStrategyOf(A2.j.f338b));
        }
        return !lVarR.isSkipMemoryCacheSet() ? lVarR.apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.skipMemoryCacheOf(true)) : lVarR;
    }

    protected l(Class cls, l lVar) {
        this(lVar.glide, lVar.requestManager, cls, lVar.context);
        this.model = lVar.model;
        this.isModelSet = lVar.isModelSet;
        apply((com.bumptech.glide.request.a) lVar);
    }

    public l thumbnail(float f10) {
        if (isAutoCloneEnabled()) {
            return mo10clone().thumbnail(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.thumbSizeMultiplier = Float.valueOf(f10);
            return (l) selfOrThrowIfLocked();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @Deprecated
    public com.bumptech.glide.request.c into(int i10, int i11) {
        return submit(i10, i11);
    }
}
