package p144k5;

import A2.v;
import java.nio.ByteBuffer;
import p020b5.d;
import p062e5.c;
import p118i5.g;
import p118i5.h;
import p183n5.l;
import p183n5.m;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes2.dex */
public class b implements k {

    class a extends p157l5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f30795a;

        a(ByteBuffer byteBuffer) {
            this.f30795a = byteBuffer;
        }

        @Override // p157l5.a
        public ByteBuffer b() {
            this.f30795a.position(0);
            return this.f30795a;
        }
    }

    /* JADX INFO: renamed from: k5.b$b, reason: collision with other inner class name */
    private static class C0571b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.github.penfeizhou.animation.decode.b f30797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30798b;

        C0571b(com.github.penfeizhou.animation.decode.b bVar, int i10) {
            this.f30797a = bVar;
            this.f30798b = i10;
        }

        @Override // A2.v
        public int a() {
            return this.f30798b;
        }

        @Override // A2.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.github.penfeizhou.animation.decode.b get() {
            return this.f30797a;
        }

        @Override // A2.v
        public Class c() {
            return com.github.penfeizhou.animation.decode.b.class;
        }

        @Override // A2.v
        public void recycle() {
            this.f30797a.R();
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        com.github.penfeizhou.animation.decode.b aVar;
        a aVar2 = new a(byteBuffer);
        if (m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new l(aVar2, null);
        } else if (d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new p020b5.b(aVar2, null);
        } else if (h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new g(aVar2, null);
        } else {
            if (!c.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
                return null;
            }
            aVar = new p062e5.a(aVar2, null);
        }
        return new C0571b(aVar, byteBuffer.limit());
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, i iVar) {
        if (!((Boolean) iVar.a(p144k5.a.f30791b)).booleanValue() && m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return true;
        }
        if (!((Boolean) iVar.a(p144k5.a.f30792c)).booleanValue() && d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return true;
        }
        if (((Boolean) iVar.a(p144k5.a.f30790a)).booleanValue() || !h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return !((Boolean) iVar.a(p144k5.a.f30794e)).booleanValue() && c.a(new com.github.penfeizhou.animation.io.a(byteBuffer));
        }
        return true;
    }
}
