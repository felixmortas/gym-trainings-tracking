package com.revenuecat.purchases.paywalls.components;

import jc.i;
import jc.j;
import jc.y;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.g;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
final class FontSizeSerializer implements b {
    public static final FontSizeSerializer INSTANCE = new FontSizeSerializer();
    private static final e descriptor = h.a("FontSize", d.f.f28809a);

    private FontSizeSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(f fVar, Object obj) {
        serialize(fVar, ((Number) obj).intValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p069ec.a
    public Integer deserialize(p111hc.e decoder) {
        int iK;
        q.g(decoder, "decoder");
        jc.h hVar = decoder instanceof jc.h ? (jc.h) decoder : null;
        if (hVar == null) {
            throw new g("Expected font_size to be part of a JSON object");
        }
        i iVarG = hVar.g();
        y yVar = iVarG instanceof y ? (y) iVarG : null;
        if (yVar == null) {
            throw new g("Expected font_size to be a JsonPrimitive");
        }
        if (yVar.c()) {
            String strB = yVar.b();
            switch (strB) {
                case "body_l":
                    iK = 17;
                    break;
                case "body_m":
                    iK = 15;
                    break;
                case "body_s":
                    iK = 13;
                    break;
                case "heading_l":
                    iK = 28;
                    break;
                case "heading_m":
                    iK = 24;
                    break;
                case "heading_s":
                    iK = 20;
                    break;
                case "body_xl":
                    iK = 18;
                    break;
                case "heading_xxl":
                    iK = 40;
                    break;
                case "heading_xl":
                    iK = 34;
                    break;
                case "heading_xs":
                    iK = 16;
                    break;
                default:
                    if (strB.equals("body_l")) {
                        iK = 17;
                        break;
                    }
                    throw new g("Unknown font size name: " + strB);
            }
        }
        iK = j.k(yVar);
        return Integer.valueOf(iK);
    }

    public void serialize(f encoder, int i10) {
        q.g(encoder, "encoder");
        throw new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
    }
}
