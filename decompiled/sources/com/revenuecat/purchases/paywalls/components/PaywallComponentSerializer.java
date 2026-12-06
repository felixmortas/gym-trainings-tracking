package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.rrweb.RRWebVideoEvent;
import jc.i;
import jc.j;
import jc.v;
import jc.y;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.g;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class PaywallComponentSerializer implements b {
    private final e descriptor = h.b("PaywallComponent", new e[0], PaywallComponentSerializer$descriptor$1.INSTANCE);

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return this.descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p069ec.a
    public PaywallComponent deserialize(p111hc.e decoder) {
        String string;
        y yVarO;
        q.g(decoder, "decoder");
        jc.h hVar = decoder instanceof jc.h ? (jc.h) decoder : null;
        if (hVar == null) {
            throw new g("Can only deserialize PaywallComponent from JSON, got: " + K.b(decoder.getClass()));
        }
        v vVarN = j.n(hVar.g());
        i iVar = (i) vVarN.get("type");
        String strB = (iVar == null || (yVarO = j.o(iVar)) == null) ? null : yVarO.b();
        if (strB != null) {
            switch (strB.hashCode()) {
                case -2076650431:
                    if (strB.equals("timeline")) {
                        jc.b bVarD = hVar.d();
                        String string2 = vVarN.toString();
                        bVarD.a();
                        return (PaywallComponent) bVarD.d(TimelineComponent.Companion.serializer(), string2);
                    }
                    break;
                case -1896978765:
                    if (strB.equals("tab_control")) {
                        jc.b bVarD2 = hVar.d();
                        String string3 = vVarN.toString();
                        bVarD2.a();
                        return (PaywallComponent) bVarD2.d(TabControlComponent.INSTANCE.serializer(), string3);
                    }
                    break;
                case -1822017359:
                    if (strB.equals("sticky_footer")) {
                        jc.b bVarD3 = hVar.d();
                        String string4 = vVarN.toString();
                        bVarD3.a();
                        return (PaywallComponent) bVarD3.d(StickyFooterComponent.Companion.serializer(), string4);
                    }
                    break;
                case -1391809488:
                    if (strB.equals("purchase_button")) {
                        jc.b bVarD4 = hVar.d();
                        String string5 = vVarN.toString();
                        bVarD4.a();
                        return (PaywallComponent) bVarD4.d(PurchaseButtonComponent.Companion.serializer(), string5);
                    }
                    break;
                case -1377687758:
                    if (strB.equals("button")) {
                        jc.b bVarD5 = hVar.d();
                        String string6 = vVarN.toString();
                        bVarD5.a();
                        return (PaywallComponent) bVarD5.d(ButtonComponent.Companion.serializer(), string6);
                    }
                    break;
                case -807062458:
                    if (strB.equals(SentryStackFrame.JsonKeys.PACKAGE)) {
                        jc.b bVarD6 = hVar.d();
                        String string7 = vVarN.toString();
                        bVarD6.a();
                        return (PaywallComponent) bVarD6.d(PackageComponent.Companion.serializer(), string7);
                    }
                    break;
                case 2908512:
                    if (strB.equals("carousel")) {
                        jc.b bVarD7 = hVar.d();
                        String string8 = vVarN.toString();
                        bVarD7.a();
                        return (PaywallComponent) bVarD7.d(CarouselComponent.Companion.serializer(), string8);
                    }
                    break;
                case 3226745:
                    if (strB.equals("icon")) {
                        jc.b bVarD8 = hVar.d();
                        String string9 = vVarN.toString();
                        bVarD8.a();
                        return (PaywallComponent) bVarD8.d(IconComponent.Companion.serializer(), string9);
                    }
                    break;
                case 3552126:
                    if (strB.equals("tabs")) {
                        jc.b bVarD9 = hVar.d();
                        String string10 = vVarN.toString();
                        bVarD9.a();
                        return (PaywallComponent) bVarD9.d(TabsComponent.Companion.serializer(), string10);
                    }
                    break;
                case 3556653:
                    if (strB.equals("text")) {
                        jc.b bVarD10 = hVar.d();
                        String string11 = vVarN.toString();
                        bVarD10.a();
                        return (PaywallComponent) bVarD10.d(TextComponent.Companion.serializer(), string11);
                    }
                    break;
                case 100313435:
                    if (strB.equals("image")) {
                        jc.b bVarD11 = hVar.d();
                        String string12 = vVarN.toString();
                        bVarD11.a();
                        return (PaywallComponent) bVarD11.d(ImageComponent.Companion.serializer(), string12);
                    }
                    break;
                case 109757064:
                    if (strB.equals(StackTraceHelper.STACK_KEY)) {
                        jc.b bVarD12 = hVar.d();
                        String string13 = vVarN.toString();
                        bVarD12.a();
                        return (PaywallComponent) bVarD12.d(StackComponent.Companion.serializer(), string13);
                    }
                    break;
                case 112202875:
                    if (strB.equals(RRWebVideoEvent.EVENT_TAG)) {
                        jc.b bVarD13 = hVar.d();
                        String string14 = vVarN.toString();
                        bVarD13.a();
                        return (PaywallComponent) bVarD13.d(VideoComponent.Companion.serializer(), string14);
                    }
                    break;
                case 318201406:
                    if (strB.equals("tab_control_button")) {
                        jc.b bVarD14 = hVar.d();
                        String string15 = vVarN.toString();
                        bVarD14.a();
                        return (PaywallComponent) bVarD14.d(TabControlButtonComponent.Companion.serializer(), string15);
                    }
                    break;
                case 827585120:
                    if (strB.equals("tab_control_toggle")) {
                        jc.b bVarD15 = hVar.d();
                        String string16 = vVarN.toString();
                        bVarD15.a();
                        return (PaywallComponent) bVarD15.d(TabControlToggleComponent.Companion.serializer(), string16);
                    }
                    break;
                case 1352226353:
                    if (strB.equals("countdown")) {
                        jc.b bVarD16 = hVar.d();
                        String string17 = vVarN.toString();
                        bVarD16.a();
                        return (PaywallComponent) bVarD16.d(CountdownComponent.Companion.serializer(), string17);
                    }
                    break;
            }
        }
        i iVar2 = (i) vVarN.get("fallback");
        if (iVar2 != null) {
            v vVar = iVar2 instanceof v ? (v) iVar2 : null;
            if (vVar != null && (string = vVar.toString()) != null) {
                jc.b bVarD17 = hVar.d();
                bVarD17.a();
                PaywallComponent paywallComponent = (PaywallComponent) bVarD17.d(PaywallComponent.Companion.serializer(), string);
                if (paywallComponent != null) {
                    return paywallComponent;
                }
            }
        }
        throw new g("No fallback provided for unknown type: " + strB);
    }
}
