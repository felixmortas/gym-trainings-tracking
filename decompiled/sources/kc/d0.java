package kc;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes3.dex */
public enum d0 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f30966h = Cb.a.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f30967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f30968b;

    d0(char c10, char c11) {
        this.f30967a = c10;
        this.f30968b = c11;
    }

    public static EnumEntries b() {
        return f30966h;
    }
}
