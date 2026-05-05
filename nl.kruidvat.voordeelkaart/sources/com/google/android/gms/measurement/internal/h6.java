package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h6 extends f2.c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o6 f16234j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h6(o6 o6Var, int i11) {
        super(20);
        Objects.requireNonNull(o6Var);
        this.f16234j = o6Var;
    }

    @Override // f2.c0
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str = (String) obj;
        kq.q.f(str);
        return this.f16234j.o(str);
    }
}
