package nc0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfCMSLinkComponent;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import kotlin.C3156t4;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.aa;
import n5.g;
import nl.kruidvat.customer.app.ui.gandalf.composable.s4;
import o4.m;
import t2.e3;
import t2.x3;
import t2.x4;

/* JADX INFO: compiled from: ProductRecallSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;", "component", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "d", "(Lcom/ovolab/aswgandalf/model/GandalfProductRecallComponent;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1 {
    public static final void d(final GandalfProductRecallComponent component, final z30.a<l30.j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1933477088);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(component) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1933477088, i12, -1, "nl.kruidvat.customer.app.ui.home.ProductRecallSheet (ProductRecallSheet.kt:31)");
            }
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901qJ, 6);
            o4.m mVarG = x4.g(o4.m.INSTANCE);
            boolean zG = interfaceC3901qJ.G(component) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nc0.m1
                    @Override // z30.a
                    public final Object invoke() {
                        return p1.e(component, onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(mVarG, null, cVarC, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE, null, null, null, null, h4.m.e(-773254952, true, new z30.r() { // from class: nc0.n1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return p1.f(component, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, z4.c.f91912g << 6, 0, 6, 1015802);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nc0.o1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p1.g(component, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(GandalfProductRecallComponent gandalfProductRecallComponent, z30.a aVar) {
        e90.a.f25306a.a(new s80.b("product_recall - " + gandalfProductRecallComponent.getText(), s80.d.WARNING, "page"));
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(GandalfProductRecallComponent gandalfProductRecallComponent, o4.m modifier, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-773254952, i12, -1, "nl.kruidvat.customer.app.ui.home.ProductRecallSheet.<anonymous> (ProductRecallSheet.kt:46)");
            }
            o4.m mVarF = x3.f(modifier, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            s4.g(e3.n(x3.h(companion2, 0.0f, 1, null), l6.i.j(16)), gandalfProductRecallComponent, true, interfaceC3901q, 390, 0);
            C3156t4.b(null, 0L, 0.0f, false, interfaceC3901q, 0, 15);
            GandalfCMSLinkComponent link = gandalfProductRecallComponent.getLink();
            String localizedUrl = link != null ? link.getLocalizedUrl() : null;
            if (localizedUrl == null) {
                interfaceC3901q.Y(-1072825625);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1072825624);
                String strU = nl.kruidvat.customer.app.core.c.INSTANCE.u(localizedUrl);
                if (strU == null) {
                    interfaceC3901q.Y(67694569);
                    interfaceC3901q.R();
                } else {
                    interfaceC3901q.Y(67694570);
                    aa.d(t2.i0.e(j0Var, x3.h(companion2, 0.0f, 1, null), 1.0f, false, 2, null), strU, null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
                    interfaceC3901q.R();
                }
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(GandalfProductRecallComponent gandalfProductRecallComponent, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(gandalfProductRecallComponent, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
