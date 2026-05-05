package s00;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f66901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66902c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, Continuation continuation) {
        super(continuation);
        this.f66901b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f66900a = obj;
        this.f66902c |= Integer.MIN_VALUE;
        return this.f66901b.a(this);
    }
}
