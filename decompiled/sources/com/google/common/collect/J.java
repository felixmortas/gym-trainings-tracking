package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J {

    class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23086a;

        a(int i10) {
            this.f23086a = i10;
        }

        @Override // com.google.common.collect.J.e
        Map c() {
            return P.c(this.f23086a);
        }
    }

    class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f23087a;

        b(Comparator comparator) {
            this.f23087a = comparator;
        }

        @Override // com.google.common.collect.J.e
        Map c() {
            return new TreeMap(this.f23087a);
        }
    }

    private static final class c implements K6.r, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23088a;

        c(int i10) {
            this.f23088a = AbstractC1756k.b(i10, "expectedValuesPerKey");
        }

        @Override // K6.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.f23088a);
        }
    }

    public static abstract class d extends J {
        d() {
            super(null);
        }

        public abstract E e();
    }

    public static abstract class e {

        class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f23089a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f23090b;

            a(e eVar, int i10) {
                this.f23089a = i10;
                this.f23090b = eVar;
            }

            @Override // com.google.common.collect.J.d
            public E e() {
                return K.b(this.f23090b.c(), new c(this.f23089a));
            }
        }

        e() {
        }

        public d a() {
            return b(2);
        }

        public d b(int i10) {
            AbstractC1756k.b(i10, "expectedValuesPerKey");
            return new a(this, i10);
        }

        abstract Map c();
    }

    /* synthetic */ J(a aVar) {
        this();
    }

    public static e a() {
        return b(8);
    }

    public static e b(int i10) {
        AbstractC1756k.b(i10, "expectedKeys");
        return new a(i10);
    }

    public static e c() {
        return d(O.d());
    }

    public static e d(Comparator comparator) {
        K6.m.j(comparator);
        return new b(comparator);
    }

    private J() {
    }
}
