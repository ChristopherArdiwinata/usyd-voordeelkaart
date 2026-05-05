package jc0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.t3;

/* JADX INFO: compiled from: FolderBannerGridComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f41717a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f41718b = h4.m.c(-1180403815, false, new z30.p() { // from class: jc0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<t3, InterfaceC3901q, Integer, l30.j0> f41719c = h4.m.c(1296467086, false, new z30.q() { // from class: jc0.b
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1296467086, i11, -1, "nl.kruidvat.customer.app.ui.folders.ComposableSingletons$FolderBannerGridComposableKt.lambda$1296467086.<anonymous> (FolderBannerGridComposable.kt:99)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1180403815, i11, -1, "nl.kruidvat.customer.app.ui.folders.ComposableSingletons$FolderBannerGridComposableKt.lambda$-1180403815.<anonymous> (FolderBannerGridComposable.kt:67)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> c() {
        return f41718b;
    }

    public final z30.q<t3, InterfaceC3901q, Integer, l30.j0> d() {
        return f41719c;
    }
}
