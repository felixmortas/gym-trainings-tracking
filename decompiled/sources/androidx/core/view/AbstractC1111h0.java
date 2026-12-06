package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.core.view.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1111h0 {

    /* JADX INFO: renamed from: androidx.core.view.h0$a */
    public static final class a implements Qb.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12994a;

        a(ViewGroup viewGroup) {
            this.f12994a = viewGroup;
        }

        @Override // Qb.g
        public Iterator iterator() {
            return AbstractC1111h0.c(this.f12994a);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.h0$b */
    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12995a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator invoke(View view) {
            Qb.g gVarA;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (gVarA = AbstractC1111h0.a(viewGroup)) == null) {
                return null;
            }
            return gVarA.iterator();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.h0$c */
    public static final class c implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12997b;

        c(ViewGroup viewGroup) {
            this.f12997b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f12997b;
            int i10 = this.f12996a;
            this.f12996a = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12996a < this.f12997b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f12997b;
            int i10 = this.f12996a - 1;
            this.f12996a = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.h0$d */
    public static final class d implements Qb.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f12998a;

        public d(ViewGroup viewGroup) {
            this.f12998a = viewGroup;
        }

        @Override // Qb.g
        public Iterator iterator() {
            return new X(AbstractC1111h0.a(this.f12998a).iterator(), b.f12995a);
        }
    }

    public static final Qb.g a(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public static final Qb.g b(ViewGroup viewGroup) {
        return new d(viewGroup);
    }

    public static final Iterator c(ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
