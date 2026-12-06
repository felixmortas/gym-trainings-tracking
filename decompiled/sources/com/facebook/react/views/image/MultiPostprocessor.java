package com.facebook.react.views.image;

import android.graphics.Bitmap;
import com.amazon.a.a.o.b.f;
import com.facebook.imagepipeline.request.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p047d4.b;
import p306wb.AbstractC2399p;
import p337z3.a;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiPostprocessor implements d {
    public static final Companion Companion = new Companion(null);
    private final List<d> postprocessors;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d from(List<? extends d> postprocessors) {
            q.g(postprocessors, "postprocessors");
            int size = postprocessors.size();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (size != 0) {
                return size != 1 ? new MultiPostprocessor(postprocessors, defaultConstructorMarker) : postprocessors.get(0);
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MultiPostprocessor(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public static final d from(List<? extends d> list) {
        return Companion.from(list);
    }

    @Override // com.facebook.imagepipeline.request.d
    public String getName() {
        return "MultiPostProcessor (" + AbstractC2399p.k0(this.postprocessors, f.f17904a, null, null, 0, null, null, 62, null) + ")";
    }

    @Override // com.facebook.imagepipeline.request.d
    public p194o3.d getPostprocessorCacheKey() {
        List<d> list = this.postprocessors;
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((d) it.next()).getPostprocessorCacheKey());
        }
        return new p194o3.f(arrayList);
    }

    @Override // com.facebook.imagepipeline.request.d
    public a process(Bitmap sourceBitmap, b bitmapFactory) {
        Bitmap bitmap;
        q.g(sourceBitmap, "sourceBitmap");
        q.g(bitmapFactory, "bitmapFactory");
        a aVarProcess = null;
        try {
            a aVarClone = null;
            for (d dVar : this.postprocessors) {
                if (aVarClone == null || (bitmap = (Bitmap) aVarClone.v()) == null) {
                    bitmap = sourceBitmap;
                }
                aVarProcess = dVar.process(bitmap, bitmapFactory);
                a.o(aVarClone);
                aVarClone = aVarProcess.clone();
            }
            if (aVarProcess != null) {
                a aVarClone2 = aVarProcess.clone();
                q.f(aVarClone2, "clone(...)");
                a.o(aVarProcess);
                return aVarClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + this.postprocessors.size()).toString());
        } catch (Throwable th) {
            a.o(null);
            throw th;
        }
    }

    private MultiPostprocessor(List<? extends d> list) {
        this.postprocessors = new LinkedList(list);
    }
}
