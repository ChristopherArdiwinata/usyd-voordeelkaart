package v00;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f77083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77084b;

    public c(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f77083a = obj;
        this.f77084b |= Integer.MIN_VALUE;
        return b.b(null, this);
    }
}
