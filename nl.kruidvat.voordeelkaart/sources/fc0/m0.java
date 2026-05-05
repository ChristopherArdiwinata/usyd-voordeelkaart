package fc0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: PromoteClubPageCarousel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f29708a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.r<PromoteClubPage, Integer, InterfaceC3901q, Integer, l30.j0> f29709b = h4.m.c(673807378, false, new z30.r() { // from class: fc0.k0
        @Override // z30.r
        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return m0.d((PromoteClubPage) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(PromoteClubPage page, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        int i14;
        kotlin.jvm.internal.s.i(page, "page");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(page) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 = i11;
            i13 |= interfaceC3901q.d(i14) ? 32 : 16;
        } else {
            i14 = i11;
        }
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(673807378, i13, -1, "nl.kruidvat.customer.app.ui.enrollment.ComposableSingletons$PromoteClubPageCarouselKt.lambda$673807378.<anonymous> (PromoteClubPageCarousel.kt:35)");
            }
            e.Companion companion = o4.e.INSTANCE;
            o4.e eVarE = companion.e();
            m.Companion companion2 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(eVarE, false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, companion2);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            o4.m mVarJ = t2.y.f70889a.j(x3.f(companion2, 0.0f, 1, null), companion.b());
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.e(), companion.g(), interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarJ);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: fc0.l0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m0.e((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            k1.c(s5.d.c(page.getImage(), interfaceC3901q, 0), s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_carousel_image_number, new Object[]{Integer.valueOf(i14)}, interfaceC3901q, 6), u5.w.a(companion2, (z30.l) objE), null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            String strB = s5.f.b(page.getTitle(), interfaceC3901q, 0);
            long jG = l6.x.g(24);
            long jG2 = l6.x.g(30);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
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
    public static final l30.j0 e(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return l30.j0.f45804a;
    }

    public final z30.r<PromoteClubPage, Integer, InterfaceC3901q, Integer, l30.j0> c() {
        return f29709b;
    }
}
