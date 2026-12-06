package com.amazon.a.a.o;

import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class g<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<T, Object> f17939a = new WeakHashMap<>();

    public void a(T t10) {
        this.f17939a.put(t10, null);
    }

    public void b(T t10) {
        this.f17939a.remove(t10);
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f17939a.keySet().iterator();
    }

    public String toString() {
        return this.f17939a.keySet().toString();
    }

    public boolean a() {
        return this.f17939a.isEmpty();
    }

    public int b() {
        return this.f17939a.size();
    }
}
