package lm;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import lm.b;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Llm/b;", "d", "(Lz3/q;I)Llm/b;", "a", "()Llm/b;", "Ll30/j0;", "e", "(Llm/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhm/f;", "composition", "Llm/k;", "clipSpec", "", "speed", "c", "(Lhm/f;Llm/k;F)F", "lottie-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final b a() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(hm.f fVar, k kVar, float f11) {
        if (f11 < 0.0f && fVar == null) {
            return 1.0f;
        }
        if (fVar == null) {
            return 0.0f;
        }
        if (f11 < 0.0f) {
            if (kVar != null) {
                return kVar.a(fVar);
            }
            return 1.0f;
        }
        if (kVar != null) {
            return kVar.b(fVar);
        }
        return 0.0f;
    }

    public static final b d(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(2024497114);
        if (C3804c0.m()) {
            C3804c0.q(2024497114, i11, -1, "com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        interfaceC3901q.D(-610207850);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = a();
            interfaceC3901q.w(objE);
        }
        b bVar = (b) objE;
        interfaceC3901q.W();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return bVar;
    }

    public static final Object e(b bVar, Continuation<? super j0> continuation) {
        Object objB = b.a.b(bVar, null, c(bVar.R(), bVar.S(), bVar.I()), 1, false, continuation, 9, null);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }
}
