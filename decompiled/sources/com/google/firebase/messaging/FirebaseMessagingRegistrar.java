package com.google.firebase.messaging;

import U6.C0994c;
import U6.InterfaceC0995d;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(U6.D d10, InterfaceC0995d interfaceC0995d) {
        R6.e eVar = (R6.e) interfaceC0995d.a(R6.e.class);
        android.support.v4.media.session.b.a(interfaceC0995d.a(p064e7.a.class));
        return new FirebaseMessaging(eVar, null, interfaceC0995d.g(p185n7.i.class), interfaceC0995d.g(p050d7.j.class), (p092g7.e) interfaceC0995d.a(p092g7.e.class), interfaceC0995d.c(d10), (p036c7.d) interfaceC0995d.a(p036c7.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C0994c> getComponents() {
        final U6.D dA = U6.D.a(W6.b.class, p222q5.i.class);
        return Arrays.asList(C0994c.e(FirebaseMessaging.class).g(LIBRARY_NAME).b(U6.q.k(R6.e.class)).b(U6.q.g(p064e7.a.class)).b(U6.q.i(p185n7.i.class)).b(U6.q.i(p050d7.j.class)).b(U6.q.k(p092g7.e.class)).b(U6.q.h(dA)).b(U6.q.k(p036c7.d.class)).e(new U6.g() { // from class: com.google.firebase.messaging.B
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return FirebaseMessagingRegistrar.a(dA, interfaceC0995d);
            }
        }).c().d(), p185n7.h.b(LIBRARY_NAME, "24.0.0"));
    }
}
