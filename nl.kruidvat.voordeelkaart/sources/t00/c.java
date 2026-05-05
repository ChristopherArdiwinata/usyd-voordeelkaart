package t00;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f70308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f70309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f70310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f70311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, Continuation continuation) {
        super(continuation);
        this.f70310c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f70309b = obj;
        this.f70311d |= Integer.MIN_VALUE;
        return this.f70310c.c(this);
    }
}
