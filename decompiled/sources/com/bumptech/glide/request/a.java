package com.bumptech.glide.request;

import H2.C0774c;
import H2.C0783l;
import H2.L;
import H2.n;
import H2.p;
import H2.v;
import H2.x;
import H2.z;
import S2.l;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.Map;
import p323y2.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {
    private static final int DISK_CACHE_STRATEGY = 4;
    private static final int ERROR_ID = 32;
    private static final int ERROR_PLACEHOLDER = 16;
    private static final int FALLBACK = 8192;
    private static final int FALLBACK_ID = 16384;
    private static final int IS_CACHEABLE = 256;
    private static final int ONLY_RETRIEVE_FROM_CACHE = 524288;
    private static final int OVERRIDE = 512;
    private static final int PLACEHOLDER = 64;
    private static final int PLACEHOLDER_ID = 128;
    private static final int PRIORITY = 8;
    private static final int RESOURCE_CLASS = 4096;
    private static final int SIGNATURE = 1024;
    private static final int SIZE_MULTIPLIER = 2;
    private static final int THEME = 32768;
    private static final int TRANSFORMATION = 2048;
    private static final int TRANSFORMATION_ALLOWED = 65536;
    private static final int TRANSFORMATION_REQUIRED = 131072;
    private static final int UNSET = -1;
    private static final int USE_ANIMATION_POOL = 1048576;
    private static final int USE_UNLIMITED_SOURCE_GENERATORS_POOL = 262144;
    private int errorId;
    private Drawable errorPlaceholder;
    private Drawable fallbackDrawable;
    private int fallbackId;
    private int fields;
    private boolean isAutoCloneEnabled;
    private boolean isLocked;
    private boolean isTransformationRequired;
    private boolean onlyRetrieveFromCache;
    private Drawable placeholderDrawable;
    private int placeholderId;
    private Resources.Theme theme;
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorsPool;
    private float sizeMultiplier = 1.0f;
    private A2.j diskCacheStrategy = A2.j.f341e;
    private com.bumptech.glide.h priority = com.bumptech.glide.h.NORMAL;
    private boolean isCacheable = true;
    private int overrideHeight = -1;
    private int overrideWidth = -1;
    private p323y2.f signature = R2.c.a();
    private boolean isTransformationAllowed = true;
    private p323y2.i options = new p323y2.i();
    private Map<Class<?>, m> transformations = new S2.b();
    private Class<?> resourceClass = Object.class;
    private boolean isScaleOnlyOrNoTransform = true;

    private boolean a(int i10) {
        return b(this.fields, i10);
    }

    private static boolean b(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    private a c(p pVar, m mVar) {
        return f(pVar, mVar, false);
    }

    private a e(p pVar, m mVar) {
        return f(pVar, mVar, true);
    }

    private a f(p pVar, m mVar, boolean z10) {
        a aVarTransform = z10 ? transform(pVar, mVar) : optionalTransform(pVar, mVar);
        aVarTransform.isScaleOnlyOrNoTransform = true;
        return aVarTransform;
    }

    private a g() {
        return this;
    }

    public a apply(a aVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().apply(aVar);
        }
        if (b(aVar.fields, 2)) {
            this.sizeMultiplier = aVar.sizeMultiplier;
        }
        if (b(aVar.fields, USE_UNLIMITED_SOURCE_GENERATORS_POOL)) {
            this.useUnlimitedSourceGeneratorsPool = aVar.useUnlimitedSourceGeneratorsPool;
        }
        if (b(aVar.fields, USE_ANIMATION_POOL)) {
            this.useAnimationPool = aVar.useAnimationPool;
        }
        if (b(aVar.fields, 4)) {
            this.diskCacheStrategy = aVar.diskCacheStrategy;
        }
        if (b(aVar.fields, 8)) {
            this.priority = aVar.priority;
        }
        if (b(aVar.fields, 16)) {
            this.errorPlaceholder = aVar.errorPlaceholder;
            this.errorId = 0;
            this.fields &= -33;
        }
        if (b(aVar.fields, 32)) {
            this.errorId = aVar.errorId;
            this.errorPlaceholder = null;
            this.fields &= -17;
        }
        if (b(aVar.fields, PLACEHOLDER)) {
            this.placeholderDrawable = aVar.placeholderDrawable;
            this.placeholderId = 0;
            this.fields &= -129;
        }
        if (b(aVar.fields, 128)) {
            this.placeholderId = aVar.placeholderId;
            this.placeholderDrawable = null;
            this.fields &= -65;
        }
        if (b(aVar.fields, 256)) {
            this.isCacheable = aVar.isCacheable;
        }
        if (b(aVar.fields, OVERRIDE)) {
            this.overrideWidth = aVar.overrideWidth;
            this.overrideHeight = aVar.overrideHeight;
        }
        if (b(aVar.fields, SIGNATURE)) {
            this.signature = aVar.signature;
        }
        if (b(aVar.fields, RESOURCE_CLASS)) {
            this.resourceClass = aVar.resourceClass;
        }
        if (b(aVar.fields, FALLBACK)) {
            this.fallbackDrawable = aVar.fallbackDrawable;
            this.fallbackId = 0;
            this.fields &= -16385;
        }
        if (b(aVar.fields, FALLBACK_ID)) {
            this.fallbackId = aVar.fallbackId;
            this.fallbackDrawable = null;
            this.fields &= -8193;
        }
        if (b(aVar.fields, THEME)) {
            this.theme = aVar.theme;
        }
        if (b(aVar.fields, TRANSFORMATION_ALLOWED)) {
            this.isTransformationAllowed = aVar.isTransformationAllowed;
        }
        if (b(aVar.fields, TRANSFORMATION_REQUIRED)) {
            this.isTransformationRequired = aVar.isTransformationRequired;
        }
        if (b(aVar.fields, 2048)) {
            this.transformations.putAll(aVar.transformations);
            this.isScaleOnlyOrNoTransform = aVar.isScaleOnlyOrNoTransform;
        }
        if (b(aVar.fields, ONLY_RETRIEVE_FROM_CACHE)) {
            this.onlyRetrieveFromCache = aVar.onlyRetrieveFromCache;
        }
        if (!this.isTransformationAllowed) {
            this.transformations.clear();
            int i10 = this.fields;
            this.isTransformationRequired = false;
            this.fields = i10 & (-133121);
            this.isScaleOnlyOrNoTransform = true;
        }
        this.fields |= aVar.fields;
        this.options.b(aVar.options);
        return selfOrThrowIfLocked();
    }

    public a autoClone() {
        if (this.isLocked && !this.isAutoCloneEnabled) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.isAutoCloneEnabled = true;
        return lock();
    }

    public a centerCrop() {
        return transform(p.f3424e, new C0783l());
    }

    public a centerInside() {
        return e(p.f3423d, new H2.m());
    }

    public a circleCrop() {
        return transform(p.f3423d, new n());
    }

    public a decode(Class cls) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().decode(cls);
        }
        this.resourceClass = (Class) S2.k.d(cls);
        this.fields |= RESOURCE_CLASS;
        return selfOrThrowIfLocked();
    }

    public a disallowHardwareConfig() {
        return set(v.f3436j, Boolean.FALSE);
    }

    public a diskCacheStrategy(A2.j jVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().diskCacheStrategy(jVar);
        }
        this.diskCacheStrategy = (A2.j) S2.k.d(jVar);
        this.fields |= 4;
        return selfOrThrowIfLocked();
    }

    public a dontAnimate() {
        return set(L2.i.f4476b, Boolean.TRUE);
    }

    public a dontTransform() {
        if (this.isAutoCloneEnabled) {
            return mo10clone().dontTransform();
        }
        this.transformations.clear();
        int i10 = this.fields;
        this.isTransformationRequired = false;
        this.isTransformationAllowed = false;
        this.fields = (i10 & (-133121)) | TRANSFORMATION_ALLOWED;
        this.isScaleOnlyOrNoTransform = true;
        return selfOrThrowIfLocked();
    }

    public a downsample(p pVar) {
        return set(p.f3427h, S2.k.d(pVar));
    }

    public a encodeFormat(Bitmap.CompressFormat compressFormat) {
        return set(C0774c.f3405c, S2.k.d(compressFormat));
    }

    public a encodeQuality(int i10) {
        return set(C0774c.f3404b, Integer.valueOf(i10));
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return isEquivalentTo((a) obj);
        }
        return false;
    }

    public a error(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().error(drawable);
        }
        this.errorPlaceholder = drawable;
        int i10 = this.fields | 16;
        this.errorId = 0;
        this.fields = i10 & (-33);
        return selfOrThrowIfLocked();
    }

    public a fallback(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().fallback(drawable);
        }
        this.fallbackDrawable = drawable;
        int i10 = this.fields | FALLBACK;
        this.fallbackId = 0;
        this.fields = i10 & (-16385);
        return selfOrThrowIfLocked();
    }

    public a fitCenter() {
        return e(p.f3422c, new z());
    }

    public a format(p323y2.b bVar) {
        S2.k.d(bVar);
        return set(v.f3432f, bVar).set(L2.i.f4475a, bVar);
    }

    public a frame(long j10) {
        return set(L.f3389d, Long.valueOf(j10));
    }

    public final A2.j getDiskCacheStrategy() {
        return this.diskCacheStrategy;
    }

    public final int getErrorId() {
        return this.errorId;
    }

    public final Drawable getErrorPlaceholder() {
        return this.errorPlaceholder;
    }

    public final Drawable getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    public final int getFallbackId() {
        return this.fallbackId;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.onlyRetrieveFromCache;
    }

    public final p323y2.i getOptions() {
        return this.options;
    }

    public final int getOverrideHeight() {
        return this.overrideHeight;
    }

    public final int getOverrideWidth() {
        return this.overrideWidth;
    }

    public final Drawable getPlaceholderDrawable() {
        return this.placeholderDrawable;
    }

    public final int getPlaceholderId() {
        return this.placeholderId;
    }

    public final com.bumptech.glide.h getPriority() {
        return this.priority;
    }

    public final Class<?> getResourceClass() {
        return this.resourceClass;
    }

    public final p323y2.f getSignature() {
        return this.signature;
    }

    public final float getSizeMultiplier() {
        return this.sizeMultiplier;
    }

    public final Resources.Theme getTheme() {
        return this.theme;
    }

    public final Map<Class<?>, m> getTransformations() {
        return this.transformations;
    }

    public final boolean getUseAnimationPool() {
        return this.useAnimationPool;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.useUnlimitedSourceGeneratorsPool;
    }

    public int hashCode() {
        return l.p(this.theme, l.p(this.signature, l.p(this.resourceClass, l.p(this.transformations, l.p(this.options, l.p(this.priority, l.p(this.diskCacheStrategy, l.q(this.onlyRetrieveFromCache, l.q(this.useUnlimitedSourceGeneratorsPool, l.q(this.isTransformationAllowed, l.q(this.isTransformationRequired, l.o(this.overrideWidth, l.o(this.overrideHeight, l.q(this.isCacheable, l.p(this.fallbackDrawable, l.o(this.fallbackId, l.p(this.placeholderDrawable, l.o(this.placeholderId, l.p(this.errorPlaceholder, l.o(this.errorId, l.m(this.sizeMultiplier)))))))))))))))))))));
    }

    protected final boolean isAutoCloneEnabled() {
        return this.isAutoCloneEnabled;
    }

    public final boolean isDiskCacheStrategySet() {
        return a(4);
    }

    public final boolean isEquivalentTo(a aVar) {
        return Float.compare(aVar.sizeMultiplier, this.sizeMultiplier) == 0 && this.errorId == aVar.errorId && l.e(this.errorPlaceholder, aVar.errorPlaceholder) && this.placeholderId == aVar.placeholderId && l.e(this.placeholderDrawable, aVar.placeholderDrawable) && this.fallbackId == aVar.fallbackId && l.e(this.fallbackDrawable, aVar.fallbackDrawable) && this.isCacheable == aVar.isCacheable && this.overrideHeight == aVar.overrideHeight && this.overrideWidth == aVar.overrideWidth && this.isTransformationRequired == aVar.isTransformationRequired && this.isTransformationAllowed == aVar.isTransformationAllowed && this.useUnlimitedSourceGeneratorsPool == aVar.useUnlimitedSourceGeneratorsPool && this.onlyRetrieveFromCache == aVar.onlyRetrieveFromCache && this.diskCacheStrategy.equals(aVar.diskCacheStrategy) && this.priority == aVar.priority && this.options.equals(aVar.options) && this.transformations.equals(aVar.transformations) && this.resourceClass.equals(aVar.resourceClass) && l.e(this.signature, aVar.signature) && l.e(this.theme, aVar.theme);
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final boolean isMemoryCacheable() {
        return this.isCacheable;
    }

    public final boolean isPrioritySet() {
        return a(8);
    }

    boolean isScaleOnlyOrNoTransform() {
        return this.isScaleOnlyOrNoTransform;
    }

    public final boolean isSkipMemoryCacheSet() {
        return a(256);
    }

    public final boolean isTransformationAllowed() {
        return this.isTransformationAllowed;
    }

    public final boolean isTransformationRequired() {
        return this.isTransformationRequired;
    }

    public final boolean isTransformationSet() {
        return a(2048);
    }

    public final boolean isValidOverride() {
        return l.u(this.overrideWidth, this.overrideHeight);
    }

    public a lock() {
        this.isLocked = true;
        return g();
    }

    public a onlyRetrieveFromCache(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().onlyRetrieveFromCache(z10);
        }
        this.onlyRetrieveFromCache = z10;
        this.fields |= ONLY_RETRIEVE_FROM_CACHE;
        return selfOrThrowIfLocked();
    }

    public a optionalCenterCrop() {
        return optionalTransform(p.f3424e, new C0783l());
    }

    public a optionalCenterInside() {
        return c(p.f3423d, new H2.m());
    }

    public a optionalCircleCrop() {
        return optionalTransform(p.f3424e, new n());
    }

    public a optionalFitCenter() {
        return c(p.f3422c, new z());
    }

    final a optionalTransform(p pVar, m mVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().optionalTransform(pVar, mVar);
        }
        downsample(pVar);
        return transform(mVar, false);
    }

    public a override(int i10, int i11) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().override(i10, i11);
        }
        this.overrideWidth = i10;
        this.overrideHeight = i11;
        this.fields |= OVERRIDE;
        return selfOrThrowIfLocked();
    }

    public a placeholder(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().placeholder(drawable);
        }
        this.placeholderDrawable = drawable;
        int i10 = this.fields | PLACEHOLDER;
        this.placeholderId = 0;
        this.fields = i10 & (-129);
        return selfOrThrowIfLocked();
    }

    public a priority(com.bumptech.glide.h hVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().priority(hVar);
        }
        this.priority = (com.bumptech.glide.h) S2.k.d(hVar);
        this.fields |= 8;
        return selfOrThrowIfLocked();
    }

    a removeOption(p323y2.h hVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().removeOption(hVar);
        }
        this.options.c(hVar);
        return selfOrThrowIfLocked();
    }

    protected final a selfOrThrowIfLocked() {
        if (this.isLocked) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return g();
    }

    public a set(p323y2.h hVar, Object obj) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().set(hVar, obj);
        }
        S2.k.d(hVar);
        S2.k.d(obj);
        this.options.d(hVar, obj);
        return selfOrThrowIfLocked();
    }

    public a signature(p323y2.f fVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().signature(fVar);
        }
        this.signature = (p323y2.f) S2.k.d(fVar);
        this.fields |= SIGNATURE;
        return selfOrThrowIfLocked();
    }

    public a sizeMultiplier(float f10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().sizeMultiplier(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.sizeMultiplier = f10;
        this.fields |= 2;
        return selfOrThrowIfLocked();
    }

    public a skipMemoryCache(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().skipMemoryCache(true);
        }
        this.isCacheable = !z10;
        this.fields |= 256;
        return selfOrThrowIfLocked();
    }

    public a theme(Resources.Theme theme) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().theme(theme);
        }
        this.theme = theme;
        if (theme != null) {
            this.fields |= THEME;
            return set(J2.m.f4148b, theme);
        }
        this.fields &= -32769;
        return removeOption(J2.m.f4148b);
    }

    public a timeout(int i10) {
        return set(F2.a.f2242b, Integer.valueOf(i10));
    }

    final a transform(p pVar, m mVar) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().transform(pVar, mVar);
        }
        downsample(pVar);
        return transform(mVar);
    }

    public a transforms(m... mVarArr) {
        return transform((m) new p323y2.g(mVarArr), true);
    }

    public a useAnimationPool(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().useAnimationPool(z10);
        }
        this.useAnimationPool = z10;
        this.fields |= USE_ANIMATION_POOL;
        return selfOrThrowIfLocked();
    }

    public a useUnlimitedSourceGeneratorsPool(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().useUnlimitedSourceGeneratorsPool(z10);
        }
        this.useUnlimitedSourceGeneratorsPool = z10;
        this.fields |= USE_UNLIMITED_SOURCE_GENERATORS_POOL;
        return selfOrThrowIfLocked();
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public a mo10clone() {
        try {
            a aVar = (a) super.clone();
            p323y2.i iVar = new p323y2.i();
            aVar.options = iVar;
            iVar.b(this.options);
            S2.b bVar = new S2.b();
            aVar.transformations = bVar;
            bVar.putAll(this.transformations);
            aVar.isLocked = false;
            aVar.isAutoCloneEnabled = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public a optionalTransform(m mVar) {
        return transform(mVar, false);
    }

    public a transform(m mVar) {
        return transform(mVar, true);
    }

    public a optionalTransform(Class cls, m mVar) {
        return transform(cls, mVar, false);
    }

    public a transform(m... mVarArr) {
        if (mVarArr.length > 1) {
            return transform((m) new p323y2.g(mVarArr), true);
        }
        if (mVarArr.length == 1) {
            return transform(mVarArr[0]);
        }
        return selfOrThrowIfLocked();
    }

    public a override(int i10) {
        return override(i10, i10);
    }

    public a error(int i10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().error(i10);
        }
        this.errorId = i10;
        int i11 = this.fields | 32;
        this.errorPlaceholder = null;
        this.fields = i11 & (-17);
        return selfOrThrowIfLocked();
    }

    public a fallback(int i10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().fallback(i10);
        }
        this.fallbackId = i10;
        int i11 = this.fields | FALLBACK_ID;
        this.fallbackDrawable = null;
        this.fields = i11 & (-8193);
        return selfOrThrowIfLocked();
    }

    public a placeholder(int i10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().placeholder(i10);
        }
        this.placeholderId = i10;
        int i11 = this.fields | 128;
        this.placeholderDrawable = null;
        this.fields = i11 & (-65);
        return selfOrThrowIfLocked();
    }

    a transform(m mVar, boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().transform(mVar, z10);
        }
        x xVar = new x(mVar, z10);
        transform(Bitmap.class, mVar, z10);
        transform(Drawable.class, xVar, z10);
        transform(BitmapDrawable.class, xVar.a(), z10);
        transform(L2.c.class, new L2.f(mVar), z10);
        return selfOrThrowIfLocked();
    }

    <Y> a transform(Class<Y> cls, m mVar, boolean z10) {
        if (this.isAutoCloneEnabled) {
            return mo10clone().transform(cls, mVar, z10);
        }
        S2.k.d(cls);
        S2.k.d(mVar);
        this.transformations.put(cls, mVar);
        int i10 = this.fields;
        this.isTransformationAllowed = true;
        this.fields = 67584 | i10;
        this.isScaleOnlyOrNoTransform = false;
        if (z10) {
            this.fields = i10 | 198656;
            this.isTransformationRequired = true;
        }
        return selfOrThrowIfLocked();
    }

    public a transform(Class cls, m mVar) {
        return transform(cls, mVar, true);
    }
}
