package kotlin;

import com.adyen.threeds2.R;
import k70.l0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.a;
import kotlin.jvm.internal.u0;
import p30.h;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: j70.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aZ\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Li70/h;", "Lp30/h;", "emitContext", "d", "(Li70/h;Lp30/h;)Li70/h;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "b", "(Lp30/h;Ljava/lang/Object;Ljava/lang/Object;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2349e {
    public static final <T, V> Object b(h hVar, V v11, Object obj, p<? super V, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        Object objI = l0.i(hVar, obj);
        try {
            C2368y c2368y = new C2368y(continuation, hVar);
            Object objD = !(pVar instanceof a) ? b.d(pVar, v11, c2368y) : ((p) u0.f(pVar, 2)).invoke(v11, c2368y);
            l0.f(hVar, objI);
            if (objD == b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objD;
        } catch (Throwable th2) {
            l0.f(hVar, objI);
            throw th2;
        }
    }

    public static /* synthetic */ Object c(h hVar, Object obj, Object obj2, p pVar, Continuation continuation, int i11, Object obj3) {
        if ((i11 & 4) != 0) {
            obj2 = l0.g(hVar);
        }
        return b(hVar, obj, obj2, pVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> i70.h<T> d(i70.h<? super T> hVar, h hVar2) {
        return ((hVar instanceof C2367x) || (hVar instanceof C2361q)) ? hVar : new C2345a0(hVar, hVar2);
    }
}
