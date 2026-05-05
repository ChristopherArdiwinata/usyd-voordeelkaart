package q00;

import com.ovolab.criteo.ASWCriteo;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends kotlin.coroutines.jvm.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ASWCriteo f62299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f62300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ASWCriteo aSWCriteo, Continuation continuation) {
        super(continuation);
        this.f62301c = aSWCriteo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        this.f62300b = obj;
        this.f62302d |= Integer.MIN_VALUE;
        return this.f62301c.resolveDeviceIdentifiers(this);
    }
}
