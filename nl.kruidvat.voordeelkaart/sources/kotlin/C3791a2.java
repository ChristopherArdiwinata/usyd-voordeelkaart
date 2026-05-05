package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;
import z30.l;

/* JADX INFO: renamed from: z3.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MonotonicFrameClock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0005\"\u001e\u0010\r\u001a\u00020\b*\u00020\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"R", "Lkotlin/Function1;", "", "onFrame", "c", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lp30/h;", "Lz3/y1;", "a", "(Lp30/h;)Lz3/y1;", "getMonotonicFrameClock$annotations", "(Lp30/h;)V", "monotonicFrameClock", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3791a2 {
    public static final InterfaceC3959y1 a(h hVar) {
        InterfaceC3959y1 interfaceC3959y1 = (InterfaceC3959y1) hVar.get(InterfaceC3959y1.INSTANCE);
        if (interfaceC3959y1 != null) {
            return interfaceC3959y1;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final <R> Object b(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        return a(continuation.getContext()).c1(new C3966z1(lVar), continuation);
    }

    public static final <R> Object c(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        return a(continuation.getContext()).c1(lVar, continuation);
    }
}
