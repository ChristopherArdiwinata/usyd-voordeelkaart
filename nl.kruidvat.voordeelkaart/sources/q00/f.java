package q00;

import com.ovolab.criteo.ASWCriteo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62222c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ASWCriteo aSWCriteo, Continuation continuation) {
        super(continuation);
        this.f62221b = aSWCriteo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f62220a = obj;
        this.f62222c |= Integer.MIN_VALUE;
        return this.f62221b.fetchHomepagePlacements(null, this);
    }
}
