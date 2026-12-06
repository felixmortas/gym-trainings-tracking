package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
class r extends C1769y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final r f23210g = new r();
    private static final long serialVersionUID = 0;

    private r() {
        super(AbstractC1770z.j(), 0);
    }

    private Object readResolve() {
        return f23210g;
    }

    @Override // com.google.common.collect.A, com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    /* JADX INFO: renamed from: l */
    public AbstractC1770z asMap() {
        return super.asMap();
    }
}
