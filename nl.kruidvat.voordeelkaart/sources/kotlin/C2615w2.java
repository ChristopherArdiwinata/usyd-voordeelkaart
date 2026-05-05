package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: p2.w2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ScrollableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "", "consumeScrollDelta", "Lp2/u2;", "b", "(Lz30/l;)Lp2/u2;", "c", "(Lz30/l;Lz3/q;I)Lp2/u2;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2615w2 {
    public static final InterfaceC2607u2 b(l<? super Float, Float> lVar) {
        return new C2549h0(lVar);
    }

    public static final InterfaceC2607u2 c(l<? super Float, Float> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-180460798, i11, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:169)");
        }
        final InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(lVar, interfaceC3901q, i11 & 14);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = b(new l() { // from class: p2.v2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Float.valueOf(C2615w2.d(interfaceC3928t5P, ((Float) obj).floatValue()));
                }
            });
            interfaceC3901q.w(objE);
        }
        InterfaceC2607u2 interfaceC2607u2 = (InterfaceC2607u2) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2607u2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(InterfaceC3928t5 interfaceC3928t5, float f11) {
        return ((Number) ((l) interfaceC3928t5.getValue()).invoke(Float.valueOf(f11))).floatValue();
    }
}
