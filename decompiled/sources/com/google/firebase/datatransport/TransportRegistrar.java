package com.google.firebase.datatransport;

import U6.C0994c;
import U6.D;
import U6.InterfaceC0995d;
import U6.g;
import U6.q;
import W6.b;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p185n7.h;
import p222q5.i;
import p248s5.t;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i a(InterfaceC0995d interfaceC0995d) {
        t.f((Context) interfaceC0995d.a(Context.class));
        return t.c().g(a.f20758g);
    }

    public static /* synthetic */ i b(InterfaceC0995d interfaceC0995d) {
        t.f((Context) interfaceC0995d.a(Context.class));
        return t.c().g(a.f20759h);
    }

    public static /* synthetic */ i c(InterfaceC0995d interfaceC0995d) {
        t.f((Context) interfaceC0995d.a(Context.class));
        return t.c().g(a.f20759h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0994c> getComponents() {
        return Arrays.asList(C0994c.e(i.class).g(LIBRARY_NAME).b(q.k(Context.class)).e(new g() { // from class: W6.c
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return TransportRegistrar.c(interfaceC0995d);
            }
        }).d(), C0994c.c(D.a(W6.a.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: W6.d
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return TransportRegistrar.b(interfaceC0995d);
            }
        }).d(), C0994c.c(D.a(b.class, i.class)).b(q.k(Context.class)).e(new g() { // from class: W6.e
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return TransportRegistrar.a(interfaceC0995d);
            }
        }).d(), h.b(LIBRARY_NAME, "18.2.0"));
    }
}
