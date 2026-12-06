package androidx.core.view;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.core.view.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1113i0 {

    /* JADX INFO: renamed from: androidx.core.view.i0$a */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f13000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f13001d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, Ab.d dVar) {
            super(2, dVar);
            this.f13001d = view;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Qb.i iVar, Ab.d dVar) {
            return ((a) create(iVar, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f13001d, dVar);
            aVar.f13000c = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.e(r5, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r4.f12999b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r5)
                goto L4f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.f13000c
                Qb.i r1 = (Qb.i) r1
                p293vb.s.b(r5)
                goto L37
            L22:
                p293vb.s.b(r5)
                java.lang.Object r5 = r4.f13000c
                r1 = r5
                Qb.i r1 = (Qb.i) r1
                android.view.View r5 = r4.f13001d
                r4.f13000c = r1
                r4.f12999b = r3
                java.lang.Object r5 = r1.d(r5, r4)
                if (r5 != r0) goto L37
                goto L4e
            L37:
                android.view.View r5 = r4.f13001d
                boolean r3 = r5 instanceof android.view.ViewGroup
                if (r3 == 0) goto L4f
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                Qb.g r5 = androidx.core.view.AbstractC1111h0.b(r5)
                r3 = 0
                r4.f13000c = r3
                r4.f12999b = r2
                java.lang.Object r5 = r1.e(r5, r4)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                vb.H r5 = p293vb.H.f36859a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.AbstractC1113i0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Qb.g a(View view) {
        return Qb.j.b(new a(view, null));
    }
}
