package kotlin;

import ir.c;
import ir.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.u;

/* JADX INFO: renamed from: ix.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir/c;", "it", "Ll30/j0;", "a", "(Lir/c;)V"}, k = 3, mv = {1, 9, 0})
public final class C2302m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Continuation f40284a;

    public C2302m(Continuation continuation) {
        this.f40284a = continuation;
    }

    @Override // ir.h
    public final void a(c it) {
        s.i(it, "it");
        this.f40284a.resumeWith(u.b(it));
    }
}
