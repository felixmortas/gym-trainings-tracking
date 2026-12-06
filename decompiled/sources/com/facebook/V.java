package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends AbstractList {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f19316g = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f19317h = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f19318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f19321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f19322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19323f;

    public interface a {
        void a(V v10);
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public V() {
        this.f19320c = String.valueOf(Integer.valueOf(f19317h.incrementAndGet()));
        this.f19322e = new ArrayList();
        this.f19321d = new ArrayList();
    }

    private final List h() {
        return Q.f19280n.i(this);
    }

    private final U l() {
        return Q.f19280n.l(this);
    }

    public Q A(int i10) {
        return (Q) this.f19321d.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Q set(int i10, Q element) {
        kotlin.jvm.internal.q.g(element, "element");
        return (Q) this.f19321d.set(i10, element);
    }

    public final void C(Handler handler) {
        this.f19318a = handler;
    }

    public final void D(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Argument timeoutInMilliseconds must be >= 0.");
        }
        this.f19319b = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Q element) {
        kotlin.jvm.internal.q.g(element, "element");
        this.f19321d.add(i10, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Q element) {
        kotlin.jvm.internal.q.g(element, "element");
        return this.f19321d.add(element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f19321d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof Q) {
            return f((Q) obj);
        }
        return false;
    }

    public final void e(a callback) {
        kotlin.jvm.internal.q.g(callback, "callback");
        if (this.f19322e.contains(callback)) {
            return;
        }
        this.f19322e.add(callback);
    }

    public /* bridge */ boolean f(Q q10) {
        return super.contains(q10);
    }

    public final List g() {
        return h();
    }

    public final U i() {
        return l();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof Q) {
            return w((Q) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof Q) {
            return x((Q) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Q get(int i10) {
        return (Q) this.f19321d.get(i10);
    }

    public final String n() {
        return this.f19323f;
    }

    public final Handler p() {
        return this.f19318a;
    }

    public final List q() {
        return this.f19322e;
    }

    public final String r() {
        return this.f19320c;
    }

    public final List s() {
        return this.f19321d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return t();
    }

    public int t() {
        return this.f19321d.size();
    }

    public final int u() {
        return this.f19319b;
    }

    public /* bridge */ int w(Q q10) {
        return super.indexOf(q10);
    }

    public /* bridge */ int x(Q q10) {
        return super.lastIndexOf(q10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ Q remove(int i10) {
        return A(i10);
    }

    public /* bridge */ boolean z(Q q10) {
        return super.remove(q10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof Q) {
            return z((Q) obj);
        }
        return false;
    }

    public V(Collection requests) {
        kotlin.jvm.internal.q.g(requests, "requests");
        this.f19320c = String.valueOf(Integer.valueOf(f19317h.incrementAndGet()));
        this.f19322e = new ArrayList();
        this.f19321d = new ArrayList(requests);
    }

    public V(Q... requests) {
        kotlin.jvm.internal.q.g(requests, "requests");
        this.f19320c = String.valueOf(Integer.valueOf(f19317h.incrementAndGet()));
        this.f19322e = new ArrayList();
        this.f19321d = new ArrayList(AbstractC2392i.d(requests));
    }
}
