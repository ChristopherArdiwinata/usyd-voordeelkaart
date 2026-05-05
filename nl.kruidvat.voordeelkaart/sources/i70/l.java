package i70;

import com.adyen.threeds2.R;
import f70.b2;
import kotlin.C2361q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001aD\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00002\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Li70/g;", "Ll30/j0;", "a", "(Li70/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lf70/o0;", "scope", "Lf70/b2;", "d", "(Li70/g;Lf70/o0;)Lf70/b2;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "b", "(Li70/g;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li70/h;", "flow", "c", "(Li70/h;Li70/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class l {

    /* JADX INFO: compiled from: Collect.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", l = {46}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g<T> f36902b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(g<? extends T> gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36902b = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f36902b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f36901a;
            if (i11 == 0) {
                l30.v.b(obj);
                g<T> gVar = this.f36902b;
                this.f36901a = 1;
                if (i.i(gVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    public static final Object a(g<?> gVar, Continuation<? super l30.j0> continuation) {
        Object objCollect = gVar.collect(C2361q.f41546a, continuation);
        return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
    }

    public static final <T> Object b(g<? extends T> gVar, z30.p<? super T, ? super Continuation<? super l30.j0>, ? extends Object> pVar, Continuation<? super l30.j0> continuation) {
        Object objI = i.i(m.b(i.L(gVar, pVar), 0, null, 2, null), continuation);
        return objI == q30.b.f() ? objI : l30.j0.f45804a;
    }

    public static final <T> Object c(h<? super T> hVar, g<? extends T> gVar, Continuation<? super l30.j0> continuation) {
        i.y(hVar);
        Object objCollect = gVar.collect(hVar, continuation);
        return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
    }

    public static final <T> b2 d(g<? extends T> gVar, f70.o0 o0Var) {
        return f70.k.d(o0Var, null, null, new a(gVar, null), 3, null);
    }
}
