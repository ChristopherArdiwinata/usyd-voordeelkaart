package q00;

import com.ovolab.criteo.ASWCriteo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62179c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ASWCriteo aSWCriteo, Continuation continuation) {
        super(continuation);
        this.f62178b = aSWCriteo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f62177a = obj;
        this.f62179c |= Integer.MIN_VALUE;
        return this.f62178b.fetchBasketPlacements(null, null, null, null, null, this);
    }
}
