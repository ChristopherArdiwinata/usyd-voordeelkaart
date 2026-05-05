package h3;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f34234a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.s<f3.g, j3.j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, l30.j0> f34235b = h4.m.c(129995601, false, new z30.s() { // from class: h3.u
        @Override // z30.s
        public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return x.f((f3.g) obj, (j3.j) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.s<f3.g, j3.j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, l30.j0> f34236c = h4.m.c(636288403, false, new z30.s() { // from class: h3.v
        @Override // z30.s
        public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return x.g((f3.g) obj, (j3.j) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static z30.s<f3.g, j3.j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, l30.j0> f34237d = h4.m.c(-1357803046, false, new z30.s() { // from class: h3.w
        @Override // z30.s
        public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return x.h((f3.g) obj, (j3.j) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(f3.g gVar, j3.j jVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901q.X(gVar) : interfaceC3901q.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901q.X(jVar) : interfaceC3901q.G(jVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901q.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(129995601, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
            }
            j0.t(gVar, jVar, aVar, interfaceC3901q, i12 & 1022);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(f3.g gVar, j3.j jVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901q.X(gVar) : interfaceC3901q.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901q.X(jVar) : interfaceC3901q.G(jVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901q.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(636288403, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
            }
            j0.t(gVar, jVar, aVar, interfaceC3901q, i12 & 1022);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(f3.g gVar, j3.j jVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901q.X(gVar) : interfaceC3901q.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901q.X(jVar) : interfaceC3901q.G(jVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901q.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1357803046, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
            }
            j0.t(gVar, jVar, aVar, interfaceC3901q, i12 & 1022);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.s<f3.g, j3.j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, l30.j0> d() {
        return f34237d;
    }

    public final z30.s<f3.g, j3.j, z30.a<? extends InterfaceC2371a0>, InterfaceC3901q, Integer, l30.j0> e() {
        return f34236c;
    }
}
