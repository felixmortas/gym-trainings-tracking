package A2;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class x implements p323y2.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final S2.h f447j = new S2.h(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.b f448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p323y2.f f449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p323y2.f f450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p323y2.i f454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p323y2.m f455i;

    x(B2.b bVar, p323y2.f fVar, p323y2.f fVar2, int i10, int i11, p323y2.m mVar, Class cls, p323y2.i iVar) {
        this.f448b = bVar;
        this.f449c = fVar;
        this.f450d = fVar2;
        this.f451e = i10;
        this.f452f = i11;
        this.f455i = mVar;
        this.f453g = cls;
        this.f454h = iVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] a() {
        S2.h hVar = f447j;
        byte[] bArr = (byte[]) hVar.g(this.f453g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f453g.getName().getBytes(p323y2.f.f38851a);
        hVar.k(this.f453g, bytes);
        return bytes;
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f452f == xVar.f452f && this.f451e == xVar.f451e && S2.l.e(this.f455i, xVar.f455i) && this.f453g.equals(xVar.f453g) && this.f449c.equals(xVar.f449c) && this.f450d.equals(xVar.f450d) && this.f454h.equals(xVar.f454h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        int iHashCode = (((((this.f449c.hashCode() * 31) + this.f450d.hashCode()) * 31) + this.f451e) * 31) + this.f452f;
        p323y2.m mVar = this.f455i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return (((iHashCode * 31) + this.f453g.hashCode()) * 31) + this.f454h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f449c + ", signature=" + this.f450d + ", width=" + this.f451e + ", height=" + this.f452f + ", decodedResourceClass=" + this.f453g + ", transformation='" + this.f455i + "', options=" + this.f454h + '}';
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f448b.e(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f451e).putInt(this.f452f).array();
        this.f450d.updateDiskCacheKey(messageDigest);
        this.f449c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        p323y2.m mVar = this.f455i;
        if (mVar != null) {
            mVar.updateDiskCacheKey(messageDigest);
        }
        this.f454h.updateDiskCacheKey(messageDigest);
        messageDigest.update(a());
        this.f448b.c(bArr);
    }
}
