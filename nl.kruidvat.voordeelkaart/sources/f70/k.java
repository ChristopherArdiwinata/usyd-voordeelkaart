package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001aU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lf70/o0;", "Lp30/h;", "context", "Lf70/q0;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lf70/b2;", "c", "(Lf70/o0;Lp30/h;Lf70/q0;Lz30/p;)Lf70/b2;", "T", "Lf70/v0;", "a", "(Lf70/o0;Lp30/h;Lf70/q0;Lz30/p;)Lf70/v0;", "e", "(Lp30/h;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class k {
    public static final <T> v0<T> a(o0 o0Var, p30.h hVar, q0 q0Var, z30.p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar) {
        p30.h hVarJ = i0.j(o0Var, hVar);
        w0 i2Var = q0Var.c() ? new i2(hVarJ, pVar) : new w0(hVarJ, true);
        ((a) i2Var).f1(q0Var, i2Var, pVar);
        return (v0<T>) i2Var;
    }

    public static /* synthetic */ v0 b(o0 o0Var, p30.h hVar, q0 q0Var, z30.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i11 & 2) != 0) {
            q0Var = q0.DEFAULT;
        }
        return i.a(o0Var, hVar, q0Var, pVar);
    }

    public static final b2 c(o0 o0Var, p30.h hVar, q0 q0Var, z30.p<? super o0, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        p30.h hVarJ = i0.j(o0Var, hVar);
        a j2Var = q0Var.c() ? new j2(hVarJ, pVar) : new t2(hVarJ, true);
        j2Var.f1(q0Var, j2Var, pVar);
        return j2Var;
    }

    public static /* synthetic */ b2 d(o0 o0Var, p30.h hVar, q0 q0Var, z30.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i11 & 2) != 0) {
            q0Var = q0.DEFAULT;
        }
        return i.c(o0Var, hVar, q0Var, pVar);
    }

    public static final <T> Object e(p30.h hVar, z30.p<? super o0, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        Object objH1;
        p30.h context = continuation.getContext();
        p30.h hVarK = i0.k(context, hVar);
        d2.j(hVarK);
        if (hVarK == context) {
            k70.a0 a0Var = new k70.a0(hVarK, continuation);
            objH1 = l70.b.d(a0Var, a0Var, pVar);
        } else {
            e.Companion bVar = p30.e.INSTANCE;
            if (kotlin.jvm.internal.s.e(hVarK.get(bVar), context.get(bVar))) {
                e3 e3Var = new e3(hVarK, continuation);
                p30.h context2 = e3Var.getContext();
                Object objI = k70.l0.i(context2, null);
                try {
                    Object objD = l70.b.d(e3Var, e3Var, pVar);
                    k70.l0.f(context2, objI);
                    objH1 = objD;
                } catch (Throwable th2) {
                    k70.l0.f(context2, objI);
                    throw th2;
                }
            } else {
                a1 a1Var = new a1(hVarK, continuation);
                l70.a.c(pVar, a1Var, a1Var);
                objH1 = a1Var.h1();
            }
        }
        if (objH1 == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objH1;
    }
}
