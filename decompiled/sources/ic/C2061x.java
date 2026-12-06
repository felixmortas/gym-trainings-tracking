package ic;

import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: ic.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2061x implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Enum[] f29783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p097gc.e f29784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f29785c;

    /* JADX INFO: renamed from: ic.x$a */
    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29787b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f29787b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p097gc.e invoke() {
            p097gc.e eVar = C2061x.this.f29784b;
            return eVar == null ? C2061x.this.c(this.f29787b) : eVar;
        }
    }

    public C2061x(String serialName, Enum[] values) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(values, "values");
        this.f29783a = values;
        this.f29785c = p293vb.k.a(new a(serialName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p097gc.e c(String str) {
        C2060w c2060w = new C2060w(str, this.f29783a.length);
        for (Enum r10 : this.f29783a) {
            C2038b0.m(c2060w, r10.name(), false, 2, null);
        }
        return c2060w;
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Enum deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        int iH = decoder.H(getDescriptor());
        if (iH >= 0) {
            Enum[] enumArr = this.f29783a;
            if (iH < enumArr.length) {
                return enumArr[iH];
            }
        }
        throw new p069ec.g(iH + " is not among valid " + getDescriptor().i() + " enum values, values size is " + this.f29783a.length);
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, Enum value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        int iN = AbstractC2392i.N(this.f29783a, value);
        if (iN != -1) {
            encoder.q(getDescriptor(), iN);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().i());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.f29783a);
        kotlin.jvm.internal.q.f(string, "toString(...)");
        sb2.append(string);
        throw new p069ec.g(sb2.toString());
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return (p097gc.e) this.f29785c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2061x(String serialName, Enum[] values, p097gc.e descriptor) {
        this(serialName, values);
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(values, "values");
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        this.f29784b = descriptor;
    }
}
