package kotlin;

import com.adyen.threeds2.R;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import z30.q;

/* JADX INFO: renamed from: j70.u, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/Function3;", "Li70/h;", "", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "a", "Lz30/q;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<h<Object>, Object, Continuation<? super j0>, Object> f41555a;

    /* JADX INFO: renamed from: j70.u$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements q<h<? super Object>, Object, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f41556b = new a();

        a() {
            super(3, h.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h<Object> hVar, Object obj, Continuation<? super j0> continuation) {
            return hVar.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f41556b;
        s.g(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f41555a = (q) u0.f(aVar, 3);
    }
}
