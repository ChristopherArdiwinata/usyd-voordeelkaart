package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: z3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3866l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3866l f91590a = new C3866l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f91591b = m.c(954879418, false, new p() { // from class: z3.j
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return C3866l.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f91592c = m.c(1918065384, false, new p() { // from class: z3.k
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return C3866l.e((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1918065384, i11, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$1918065384.<anonymous> (Composition.kt:857)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(954879418, i11, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$954879418.<anonymous> (Composition.kt:620)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final p<InterfaceC3901q, Integer, j0> c() {
        return f91592c;
    }

    public final p<InterfaceC3901q, Integer, j0> d() {
        return f91591b;
    }
}
