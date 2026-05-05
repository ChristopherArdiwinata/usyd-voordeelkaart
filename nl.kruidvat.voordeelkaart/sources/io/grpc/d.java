package io.grpc;

import io.grpc.x;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Contexts.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static x a(c30.p pVar) {
        ct.o.o(pVar, "context must not be null");
        if (!pVar.h()) {
            return null;
        }
        Throwable thC = pVar.c();
        if (thC == null) {
            return x.f39797f.q("io.grpc.Context was cancelled without error");
        }
        if (thC instanceof TimeoutException) {
            return x.f39800i.q(thC.getMessage()).p(thC);
        }
        x xVarK = x.k(thC);
        return (x.b.UNKNOWN.equals(xVarK.m()) && xVarK.l() == thC) ? x.f39797f.q("Context cancelled").p(thC) : xVarK.p(thC);
    }
}
