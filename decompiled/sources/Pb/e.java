package Pb;

import kotlin.Function;

/* JADX INFO: loaded from: classes3.dex */
public interface e extends b, Function {
    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override // Pb.b
    boolean isSuspend();
}
