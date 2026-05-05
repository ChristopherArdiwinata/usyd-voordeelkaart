package w9;

import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.ConnectionPoolImpl$acquireWithTimeout$2", f = "ConnectionPoolImpl.kt", l = {171}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
public final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f83462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f83463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ n0<i> f83464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ k f83465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n0<i> n0Var, k kVar, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f83464c = n0Var;
        this.f83465d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
        return new f(this.f83464c, this.f83465d, continuation);
    }

    @Override // z30.p
    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
        return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        n0<i> n0Var;
        T t11;
        Object objF = q30.b.f();
        int i11 = this.f83463b;
        if (i11 == 0) {
            v.b(obj);
            n0<i> n0Var2 = this.f83464c;
            k kVar = this.f83465d;
            this.f83462a = n0Var2;
            this.f83463b = 1;
            Object objA = kVar.a(this);
            if (objA == objF) {
                return objF;
            }
            n0Var = n0Var2;
            t11 = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n0Var = (n0) this.f83462a;
            v.b(obj);
            t11 = obj;
        }
        n0Var.f45123a = t11;
        return j0.f45804a;
    }
}
