package p234r4;

import p019b4.c;

/* JADX INFO: loaded from: classes.dex */
public class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35127a;

    public h(int i10) {
        this.f35127a = i10;
    }

    @Override // p234r4.d
    public c createImageTranscoder(c cVar, boolean z10) {
        return new g(z10, this.f35127a);
    }
}
