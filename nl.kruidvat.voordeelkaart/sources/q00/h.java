package q00;

import com.ovolab.criteo.ASWCriteo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62235c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ASWCriteo aSWCriteo, Continuation continuation) {
        super(continuation);
        this.f62234b = aSWCriteo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f62233a = obj;
        this.f62235c |= Integer.MIN_VALUE;
        return this.f62234b.fetchProductDetailPlacements(0, null, null, 0.0d, null, 0.0d, null, this);
    }
}
