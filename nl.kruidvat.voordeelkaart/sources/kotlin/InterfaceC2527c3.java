package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: p2.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TargetedFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J0\u0010\b\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lp2/c3;", "Lp2/i1;", "Lp2/f2;", "", "initialVelocity", "Lkotlin/Function1;", "Ll30/j0;", "onRemainingDistanceUpdated", "d", "(Lp2/f2;FLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lp2/f2;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2527c3 extends InterfaceC2555i1 {
    static /* synthetic */ Object c(InterfaceC2527c3 interfaceC2527c3, InterfaceC2541f2 interfaceC2541f2, float f11, Continuation<? super Float> continuation) {
        return interfaceC2527c3.d(interfaceC2541f2, f11, C2537e3.f59563a, continuation);
    }

    @Override // kotlin.InterfaceC2555i1
    default Object a(InterfaceC2541f2 interfaceC2541f2, float f11, Continuation<? super Float> continuation) {
        return c(this, interfaceC2541f2, f11, continuation);
    }

    Object d(InterfaceC2541f2 interfaceC2541f2, float f11, l<? super Float, j0> lVar, Continuation<? super Float> continuation);
}
