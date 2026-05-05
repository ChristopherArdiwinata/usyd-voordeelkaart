package wz;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3581ya;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.TabPosition;
import l30.j0;
import v4.r1;

/* JADX INFO: compiled from: GandalfUIHomeTabs.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f84973a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.r<r1, o4.m, InterfaceC3901q, Integer, j0> f84974b = h4.m.c(623300402, false, a.f84977a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<List<TabPosition>, InterfaceC3901q, Integer, j0> f84975c = h4.m.c(-1161319709, false, new z30.q() { // from class: wz.a
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.f((List) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f84976d = h4.m.c(-184168186, false, new z30.p() { // from class: wz.b
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.g((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: compiled from: GandalfUIHomeTabs.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.r<r1, o4.m, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f84977a = new a();

        a() {
        }

        public final void a(long j11, o4.m indicatorModifier, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            kotlin.jvm.internal.s.i(indicatorModifier, "indicatorModifier");
            if ((i11 & 6) == 0) {
                i12 = (interfaceC3901q.e(j11) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= interfaceC3901q.X(indicatorModifier) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(623300402, i12, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeTabsKt.lambda$623300402.<anonymous> (GandalfUIHomeTabs.kt:39)");
            }
            int i13 = i12;
            C3581ya.f79765a.b(indicatorModifier, 0.0f, j11, interfaceC3901q, (C3581ya.f79768d << 9) | ((i13 << 6) & 896) | ((i13 >> 3) & 14), 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(r1 r1Var, o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            a(r1Var.getValue(), mVar, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(List it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1161319709, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeTabsKt.lambda$-1161319709.<anonymous> (GandalfUIHomeTabs.kt:84)");
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-184168186, i11, -1, "com.ovolab.aswgandalf.ui.core.multiplehomepages.ui.ComposableSingletons$GandalfUIHomeTabsKt.lambda$-184168186.<anonymous> (GandalfUIHomeTabs.kt:71)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.q<List<TabPosition>, InterfaceC3901q, Integer, j0> c() {
        return f84975c;
    }

    public final z30.p<InterfaceC3901q, Integer, j0> d() {
        return f84976d;
    }

    public final z30.r<r1, o4.m, InterfaceC3901q, Integer, j0> e() {
        return f84974b;
    }
}
