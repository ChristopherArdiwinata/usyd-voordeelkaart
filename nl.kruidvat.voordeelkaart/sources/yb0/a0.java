package yb0;

import android.app.Activity;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: HelpdeskBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "showHelpdesk", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "f", "(ZLz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    public static final void f(final boolean z11, z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<l30.j0> onDismiss = aVar;
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(171151846);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.b(z11) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(171151846, i12, -1, "nl.kruidvat.customer.app.ui.credentials.reset.HelpdeskBottomSheet (HelpdeskBottomSheet.kt:22)");
            }
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            final nl.kruidvat.customer.app.core.c cVar = (nl.kruidvat.customer.app.core.c) objE;
            final Activity activity = (Activity) interfaceC3901qJ.Q(d0.f.a());
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = (String) KVApp.INSTANCE.get().E(aa0.a.CustomerServiceNumber);
                interfaceC3901qJ.w(objE2);
            }
            final String str = (String) objE2;
            if (z11) {
                interfaceC3901qJ.Y(658799411);
                a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(1837381171, true, new z30.r() { // from class: yb0.v
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return a0.g(str, cVar, activity, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 0, (i12 << 12) & 458752, 6, 1015807);
                onDismiss = aVar;
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.Y(657680156);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: yb0.w
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a0.k(z11, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(final String str, final nl.kruidvat.customer.app.core.c cVar, final Activity activity, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1837381171, i12, -1, "nl.kruidvat.customer.app.ui.credentials.reset.HelpdeskBottomSheet.<anonymous> (HelpdeskBottomSheet.kt:36)");
            }
            String str2 = str == null ? "" : str;
            boolean zG = interfaceC3901q.G(cVar) | interfaceC3901q.G(activity);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yb0.x
                    @Override // z30.a
                    public final Object invoke() {
                        return a0.h(cVar, activity);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar2 = (z30.a) objE;
            boolean zG2 = interfaceC3901q.G(activity);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: yb0.y
                    @Override // z30.a
                    public final Object invoke() {
                        return a0.i(activity, str);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar3 = (z30.a) objE2;
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE3 = interfaceC3901q.E();
            if (z11 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: yb0.z
                    @Override // z30.a
                    public final Object invoke() {
                        return a0.j(aVar);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            xb0.d0.r(modifier, str2, aVar2, aVar3, (z30.a) objE3, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(nl.kruidvat.customer.app.core.c cVar, Activity activity) {
        cVar.D(activity);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(Activity activity, String str) {
        nl.kruidvat.customer.utils.m0.INSTANCE.g(activity, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(boolean z11, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        f(z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
