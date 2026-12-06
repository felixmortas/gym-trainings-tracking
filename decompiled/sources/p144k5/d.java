package p144k5;

import A2.v;
import J2.j;
import M2.e;
import android.graphics.drawable.Drawable;
import p118i5.g;
import p183n5.l;
import p323y2.i;

/* JADX INFO: loaded from: classes2.dex */
class d implements e {

    class a extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p006a5.a f30800b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Drawable drawable, p006a5.a aVar) {
            super(drawable);
            this.f30800b = aVar;
        }

        @Override // A2.v
        public int a() {
            return this.f30800b.d();
        }

        @Override // A2.v
        public Class c() {
            return Drawable.class;
        }

        @Override // J2.j, A2.r
        public void initialize() {
            super.initialize();
        }

        @Override // A2.v
        public void recycle() {
            this.f30800b.stop();
        }
    }

    class b extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p170m5.a f30802b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Drawable drawable, p170m5.a aVar) {
            super(drawable);
            this.f30802b = aVar;
        }

        @Override // A2.v
        public int a() {
            return this.f30802b.d();
        }

        @Override // A2.v
        public Class c() {
            return Drawable.class;
        }

        @Override // J2.j, A2.r
        public void initialize() {
            super.initialize();
        }

        @Override // A2.v
        public void recycle() {
            this.f30802b.stop();
        }
    }

    class c extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p104h5.a f30804b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Drawable drawable, p104h5.a aVar) {
            super(drawable);
            this.f30804b = aVar;
        }

        @Override // A2.v
        public int a() {
            return this.f30804b.d();
        }

        @Override // A2.v
        public Class c() {
            return Drawable.class;
        }

        @Override // J2.j, A2.r
        public void initialize() {
            super.initialize();
        }

        @Override // A2.v
        public void recycle() {
            this.f30804b.stop();
        }
    }

    /* JADX INFO: renamed from: k5.d$d, reason: collision with other inner class name */
    class C0572d extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p048d5.a f30806b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0572d(Drawable drawable, p048d5.a aVar) {
            super(drawable);
            this.f30806b = aVar;
        }

        @Override // A2.v
        public int a() {
            return this.f30806b.d();
        }

        @Override // A2.v
        public Class c() {
            return Drawable.class;
        }

        @Override // J2.j, A2.r
        public void initialize() {
            super.initialize();
        }

        @Override // A2.v
        public void recycle() {
            this.f30806b.stop();
        }
    }

    d() {
    }

    @Override // M2.e
    public v a(v vVar, i iVar) {
        com.github.penfeizhou.animation.decode.b bVar = (com.github.penfeizhou.animation.decode.b) vVar.get();
        boolean zBooleanValue = ((Boolean) iVar.a(p144k5.a.f30793d)).booleanValue();
        if (bVar instanceof p020b5.b) {
            p006a5.a aVar = new p006a5.a((p020b5.b) bVar);
            aVar.h(false);
            aVar.i(zBooleanValue);
            return new a(aVar, aVar);
        }
        if (bVar instanceof l) {
            p170m5.a aVar2 = new p170m5.a((l) bVar);
            aVar2.h(false);
            aVar2.i(zBooleanValue);
            return new b(aVar2, aVar2);
        }
        if (bVar instanceof g) {
            p104h5.a aVar3 = new p104h5.a((g) bVar);
            aVar3.h(false);
            aVar3.i(zBooleanValue);
            return new c(aVar3, aVar3);
        }
        if (!(bVar instanceof p062e5.a)) {
            return null;
        }
        p048d5.a aVar4 = new p048d5.a((p062e5.a) bVar);
        aVar4.h(false);
        aVar4.i(zBooleanValue);
        return new C0572d(aVar4, aVar4);
    }
}
