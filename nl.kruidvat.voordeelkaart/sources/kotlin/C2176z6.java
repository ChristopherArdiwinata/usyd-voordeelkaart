package kotlin;

import com.adyen.threeds2.R;
import f70.g1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import z30.a;
import z30.r;

/* JADX INFO: renamed from: fb0.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartOutOfStockPopup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2176z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2176z6 f29612a = new C2176z6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r<m, a<? extends g1>, InterfaceC3901q, Integer, j0> f29613b = h4.m.c(468924049, false, new r() { // from class: fb0.y6
        @Override // z30.r
        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return C2176z6.d((m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(m modifier, final a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(468924049, i12, -1, "nl.kruidvat.customer.app.ui.cart.ComposableSingletons$CartOutOfStockPopupKt.lambda$468924049.<anonymous> (CartOutOfStockPopup.kt:48)");
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: fb0.x6
                    @Override // z30.a
                    public final Object invoke() {
                        return C2176z6.e(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            Function0.h(modifier, (a) objE, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    public final r<m, a<? extends g1>, InterfaceC3901q, Integer, j0> c() {
        return f29613b;
    }
}
