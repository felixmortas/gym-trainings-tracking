package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1761p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1761p f23205a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1761p f23206b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1761p f23207c = new b(1);

    /* JADX INFO: renamed from: com.google.common.collect.p$a */
    class a extends AbstractC1761p {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p d(int i10, int i11) {
            return k(Integer.compare(i10, i11));
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p e(long j10, long j11) {
            return k(Long.compare(j10, j11));
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p f(Object obj, Object obj2, Comparator comparator) {
            return k(comparator.compare(obj, obj2));
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p g(boolean z10, boolean z11) {
            return k(Boolean.compare(z10, z11));
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p h(boolean z10, boolean z11) {
            return k(Boolean.compare(z11, z10));
        }

        @Override // com.google.common.collect.AbstractC1761p
        public int i() {
            return 0;
        }

        AbstractC1761p k(int i10) {
            if (i10 < 0) {
                return AbstractC1761p.f23206b;
            }
            return i10 > 0 ? AbstractC1761p.f23207c : AbstractC1761p.f23205a;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.p$b */
    private static final class b extends AbstractC1761p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f23208d;

        b(int i10) {
            super(null);
            this.f23208d = i10;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p d(int i10, int i11) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p e(long j10, long j11) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p f(Object obj, Object obj2, Comparator comparator) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p g(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public AbstractC1761p h(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC1761p
        public int i() {
            return this.f23208d;
        }
    }

    /* synthetic */ AbstractC1761p(a aVar) {
        this();
    }

    public static AbstractC1761p j() {
        return f23205a;
    }

    public abstract AbstractC1761p d(int i10, int i11);

    public abstract AbstractC1761p e(long j10, long j11);

    public abstract AbstractC1761p f(Object obj, Object obj2, Comparator comparator);

    public abstract AbstractC1761p g(boolean z10, boolean z11);

    public abstract AbstractC1761p h(boolean z10, boolean z11);

    public abstract int i();

    private AbstractC1761p() {
    }
}
