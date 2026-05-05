package q00;

import com.ovolab.criteo.ASWCriteo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62258c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ASWCriteo aSWCriteo, Continuation continuation) {
        super(continuation);
        this.f62257b = aSWCriteo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f62256a = obj;
        this.f62258c |= Integer.MIN_VALUE;
        return this.f62257b.fetchSearchResultPlacements(null, null, 0, null, 0, null, this);
    }
}
