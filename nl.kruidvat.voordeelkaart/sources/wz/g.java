package wz;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.x;
import t2.x3;

/* JADX INFO: compiled from: GandalfUIHomeWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f84979a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.s<Boolean, z30.a<j0>, z30.p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> f84980b = h4.m.c(2124609521, false, new z30.s() { // from class: wz.d
        @Override // z30.s
        public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return g.e(((Boolean) obj).booleanValue(), (z30.a) obj2, (z30.p) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f84981c = h4.m.c(-776377050, false, new z30.p() { // from class: wz.e
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return g.g((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11, z30.a refresh, final z30.p content, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(refresh, "refresh");
        kotlin.jvm.internal.s.i(content, "content");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.b(z11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(refresh) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.G(content) ? 256 : 128;
        }
        if (interfaceC3901q.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2124609521, i12, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeWrapperKt.lambda$2124609521.<anonymous> (GandalfUIHomeWrapper.kt:47)");
            }
            x3.q.n(z11, refresh, x3.f(o4.m.INSTANCE, 0.0f, 1, null), null, null, null, h4.m.e(-44588073, true, new z30.q() { // from class: wz.f
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g.f(content, (x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, (i12 & 14) | 1573248 | (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(z30.p pVar, x PullToRefreshBox, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(PullToRefreshBox, "$this$PullToRefreshBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-44588073, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeWrapperKt.lambda$2124609521.<anonymous>.<anonymous> (GandalfUIHomeWrapper.kt:52)");
            }
            pVar.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-776377050, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeWrapperKt.lambda$-776377050.<anonymous> (GandalfUIHomeWrapper.kt:117)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.s<Boolean, z30.a<j0>, z30.p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> d() {
        return f84980b;
    }
}
