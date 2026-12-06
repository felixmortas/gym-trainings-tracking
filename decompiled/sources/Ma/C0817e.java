package Ma;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ma.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0817e extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final JsonFactory f4903c = new JsonFactory();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JsonGenerator f4904b;

    C0817e(OutputStream outputStream) {
        this(f4903c.createGenerator(outputStream));
    }

    @Override // Ma.w
    public void A1(q qVar, byte[] bArr) {
        this.f4904b.writeFieldName(qVar.c());
        this.f4904b.writeString(new String(bArr, StandardCharsets.UTF_8));
    }

    @Override // Ma.w
    protected void B1(q qVar, String str) {
        this.f4904b.writeStringField(qVar.c(), str);
    }

    @Override // Ma.w
    protected void D1(q qVar, int i10) {
        this.f4904b.writeNumberField(qVar.c(), i10);
    }

    void E1(AbstractC0818f abstractC0818f) {
        this.f4904b.writeStartObject();
        abstractC0818f.d(this);
        this.f4904b.writeEndObject();
    }

    @Override // Ma.w
    public void O0(q qVar, boolean z10) {
        this.f4904b.writeBooleanField(qVar.c(), z10);
    }

    @Override // Ma.w
    public void R0(q qVar, byte[] bArr) {
        this.f4904b.writeBinaryField(qVar.c(), bArr);
    }

    @Override // Ma.w
    public void V(q qVar, List list) {
        this.f4904b.writeArrayFieldStart(qVar.c());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            E1((AbstractC0818f) it.next());
        }
        this.f4904b.writeEndArray();
    }

    @Override // Ma.w
    public void W0(q qVar, double d10) {
        this.f4904b.writeNumberField(qVar.c(), d10);
    }

    @Override // Ma.w
    public void X(q qVar, AbstractC0818f[] abstractC0818fArr) {
        this.f4904b.writeArrayFieldStart(qVar.c());
        for (AbstractC0818f abstractC0818f : abstractC0818fArr) {
            E1(abstractC0818f);
        }
        this.f4904b.writeEndArray();
    }

    @Override // Ma.w
    public void a0(q qVar, List list, y yVar, k kVar) {
        this.f4904b.writeArrayFieldStart(qVar.c());
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            this.f4904b.writeStartObject();
            yVar.a(this, obj, kVar);
            this.f4904b.writeEndObject();
        }
        this.f4904b.writeEndArray();
    }

    @Override // Ma.w, java.lang.AutoCloseable
    public void close() {
        this.f4904b.close();
    }

    @Override // Ma.w
    protected void g1() {
        this.f4904b.writeEndObject();
    }

    @Override // Ma.w
    public void i1() {
        this.f4904b.writeEndArray();
    }

    @Override // Ma.w
    public void o1() {
        this.f4904b.writeEndObject();
    }

    @Override // Ma.w
    protected void p1(q qVar, p pVar) {
        this.f4904b.writeNumberField(qVar.c(), pVar.b());
    }

    @Override // Ma.w
    protected void q1(q qVar, int i10) {
        this.f4904b.writeNumberField(qVar.c(), i10);
    }

    @Override // Ma.w
    protected void r1(q qVar, long j10) {
        this.f4904b.writeStringField(qVar.c(), Long.toString(j10));
    }

    @Override // Ma.w
    public void s1(q qVar, long j10) {
        this.f4904b.writeStringField(qVar.c(), Long.toString(j10));
    }

    @Override // Ma.w
    public void t1(byte[] bArr, String str) {
        this.f4904b.writeRaw(str);
    }

    @Override // Ma.w
    protected void u1(q qVar, String str) {
        this.f4904b.writeStringField(qVar.c(), str);
    }

    @Override // Ma.w
    protected void w1(q qVar, int i10) {
        this.f4904b.writeObjectFieldStart(qVar.c());
    }

    @Override // Ma.w
    public void x1(q qVar) {
        this.f4904b.writeArrayFieldStart(qVar.c());
    }

    @Override // Ma.w
    public void y1(q qVar, int i10) {
        this.f4904b.writeStartObject();
    }

    @Override // Ma.w
    public void z1(q qVar, String str, int i10, k kVar) {
        this.f4904b.writeFieldName(qVar.c());
        this.f4904b.writeString(str);
    }

    C0817e(JsonGenerator jsonGenerator) {
        this.f4904b = jsonGenerator;
    }
}
