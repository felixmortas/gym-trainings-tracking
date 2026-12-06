package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements F9.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26698d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f26699a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f26700b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f26701c = new SparseArray();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final int[] f(ReadableMap readableMap, String str) {
        ReadableArray array = readableMap.getArray(str);
        q.d(array);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = array.getInt(i10);
        }
        return iArr;
    }

    @Override // F9.e
    public boolean a(AbstractC0771d handler, AbstractC0771d otherHandler) {
        q.g(handler, "handler");
        q.g(otherHandler, "otherHandler");
        if (otherHandler instanceof F9.q) {
            return ((F9.q) otherHandler).S0();
        }
        return otherHandler instanceof i.b;
    }

    @Override // F9.e
    public boolean b(AbstractC0771d handler, AbstractC0771d otherHandler) {
        q.g(handler, "handler");
        q.g(otherHandler, "otherHandler");
        int[] iArr = (int[]) this.f26701c.get(handler.R());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == otherHandler.R()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // F9.e
    public boolean c(AbstractC0771d handler, AbstractC0771d otherHandler) {
        q.g(handler, "handler");
        q.g(otherHandler, "otherHandler");
        int[] iArr = (int[]) this.f26700b.get(handler.R());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == otherHandler.R()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // F9.e
    public boolean d(AbstractC0771d handler, AbstractC0771d otherHandler) {
        q.g(handler, "handler");
        q.g(otherHandler, "otherHandler");
        int[] iArr = (int[]) this.f26699a.get(handler.R());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == otherHandler.R()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(AbstractC0771d handler, ReadableMap config) {
        q.g(handler, "handler");
        q.g(config, "config");
        handler.y0(this);
        if (config.hasKey("waitFor")) {
            this.f26699a.put(handler.R(), f(config, "waitFor"));
        }
        if (config.hasKey("simultaneousHandlers")) {
            this.f26700b.put(handler.R(), f(config, "simultaneousHandlers"));
        }
        if (config.hasKey("blocksHandlers")) {
            this.f26701c.put(handler.R(), f(config, "blocksHandlers"));
        }
    }

    public final void g(int i10) {
        this.f26699a.remove(i10);
        this.f26700b.remove(i10);
    }

    public final void h() {
        this.f26699a.clear();
        this.f26700b.clear();
    }
}
