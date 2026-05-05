package ec0;

import com.adyen.threeds2.R;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.e3;
import t2.x3;
import v4.r1;

/* JADX INFO: compiled from: EngagementToolbarComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25412a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f25413b = h4.m.c(387317624, false, new z30.p() { // from class: ec0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.e((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f25414c = h4.m.c(-1337290698, false, new z30.p() { // from class: ec0.b
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.f((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(387317624, i11, -1, "nl.kruidvat.customer.app.ui.engagement.ComposableSingletons$EngagementToolbarComposableKt.lambda$387317624.<anonymous> (EngagementToolbarComposable.kt:53)");
            }
            C3559x2.e(s5.d.c(2131165878, interfaceC3901q, 6), null, x3.h(e3.r(o4.m.INSTANCE, l6.i.j(16), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), r1.INSTANCE.h(), interfaceC3901q, z4.c.f91912g | 3504, 0);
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
                C3804c0.q(-1337290698, i11, -1, "nl.kruidvat.customer.app.ui.engagement.ComposableSingletons$EngagementToolbarComposableKt.lambda$-1337290698.<anonymous> (EngagementToolbarComposable.kt:61)");
            }
            t2.s.b(o4.m.INSTANCE, interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, j0> c() {
        return f25414c;
    }

    public final z30.p<InterfaceC3901q, Integer, j0> d() {
        return f25413b;
    }
}
