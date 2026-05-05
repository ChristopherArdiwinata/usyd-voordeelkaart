package pf;

import androidx.view.C1406m;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import i70.l0;
import i70.p0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;

/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u001e\u0010\u0011\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u0010\"\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"T", "Li70/g;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lf70/o0;", "coroutineScope", "Lkotlin/Function1;", "Ll30/j0;", "callback", "Lf70/b2;", "a", "(Li70/g;Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)Lf70/b2;", "scope", "Li70/l0;", "started", "initialValue", "", "flows", "Li70/p0;", "b", "(Lf70/o0;Li70/l0;Ljava/lang/Object;[Li70/g;)Li70/p0;", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowExtensions.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.util.FlowExtensionsKt$mapToCallbackWithLifeCycle$1", f = "FlowExtensions.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<T, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f61445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<T, j0> f61446c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super T, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61446c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f61446c, continuation);
            aVar.f61445b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f61444a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f61446c.invoke((T) this.f61445b);
            return j0.f45804a;
        }

        @Override // z30.p
        public final Object invoke(T t11, Continuation<? super j0> continuation) {
            return ((a) create(t11, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public static final <T> b2 a(i70.g<? extends T> gVar, LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super T, j0> callback) {
        s.i(gVar, "<this>");
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        return i70.i.K(i70.i.P(C1406m.b(gVar, lifecycleOwner.getLifecycle(), null, 2, null), new a(callback, null)), coroutineScope);
    }

    public static final <T> p0<T> b(o0 scope, l0 started, T t11, i70.g<? extends T>... flows) {
        s.i(scope, "scope");
        s.i(started, "started");
        s.i(flows, "flows");
        return i70.i.V(i70.i.N((i70.g[]) Arrays.copyOf(flows, flows.length)), scope, started, t11);
    }
}
