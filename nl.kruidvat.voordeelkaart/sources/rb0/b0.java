package rb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.p1;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoriesList.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aO\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "categories", "Lkotlin/Function1;", "Ll30/j0;", "onOpenCategory", "", "onOpenSubCategoryID", "d", "(Lo4/m;Ljava/util/List;Lz30/l;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    public static final void d(o4.m mVar, final List<NavigationCategoryHierarchy> categories, final z30.l<? super NavigationCategoryHierarchy, l30.j0> onOpenCategory, final z30.l<? super String, l30.j0> onOpenSubCategoryID, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        kotlin.jvm.internal.s.i(categories, "categories");
        kotlin.jvm.internal.s.i(onOpenCategory, "onOpenCategory");
        kotlin.jvm.internal.s.i(onOpenSubCategoryID, "onOpenSubCategoryID");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-336045395);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(categories) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenCategory) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenSubCategoryID) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-336045395, i13, -1, "nl.kruidvat.customer.app.ui.catalog.CategoriesList (CategoriesList.kt:36)");
            }
            t2.d1.h(mVar2, null, null, null, 0, 0, h4.m.e(522329128, true, new z30.q() { // from class: rb0.y
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return b0.e(categories, onOpenCategory, onOpenSubCategoryID, (p1) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i13 & 14) | 1572864, 62);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar3 = mVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rb0.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b0.g(mVar3, categories, onOpenCategory, onOpenSubCategoryID, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(List list, z30.l lVar, z30.l lVar2, p1 FlowRow, InterfaceC3901q interfaceC3901q, int i11) {
        final z30.l lVar3 = lVar;
        final z30.l lVar4 = lVar2;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(FlowRow, "$this$FlowRow");
        int i12 = 0;
        int i13 = 1;
        int i14 = 16;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(522329128, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoriesList.<anonymous> (CategoriesList.kt:38)");
            }
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    kotlin.collections.u.x();
                }
                final NavigationCategoryHierarchy navigationCategoryHierarchy = (NavigationCategoryHierarchy) obj;
                m.Companion companion = o4.m.INSTANCE;
                o4.m mVarH = x3.h(companion, 0.0f, i13, null);
                boolean zG = interfaceC3901q2.G(navigationCategoryHierarchy) | interfaceC3901q2.X(lVar3) | interfaceC3901q2.X(lVar4);
                Object objE = interfaceC3901q2.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: rb0.a0
                        @Override // z30.a
                        public final Object invoke() {
                            return b0.f(navigationCategoryHierarchy, lVar3, lVar4);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarL = ee0.l0.l(mVarH, (z30.a) objE);
                t2.j jVar = t2.j.f70622a;
                j.m mVarK = jVar.k();
                e.Companion companion2 = o4.e.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q2, i12);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, i12));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                o4.m mVarE = o4.k.e(interfaceC3901q2, mVarL);
                g.Companion companion3 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
                C3970z5.g(interfaceC3901qC, companion3.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
                t2.j0 j0Var = t2.j0.f70646a;
                float f11 = i14;
                o4.m mVarH2 = x3.h(e3.n(companion, l6.i.j(f11)), 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(l6.i.j(f11)), companion2.i(), interfaceC3901q2, 54);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarH2);
                z30.a<n5.g> aVarB2 = companion3.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
                C3970z5.g(interfaceC3901qC2, companion3.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
                o4.m mVarA = u3.f70811a.a(companion, 1.0f, true);
                String name = navigationCategoryHierarchy.getName();
                if (name == null) {
                    name = "";
                }
                String str = name;
                C3423nc.o(str, mVarA, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(i14), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right, interfaceC3901q, 6), "", x3.r(companion, l6.i.j(20)), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3504, 0);
                interfaceC3901q.y();
                interfaceC3901q2 = interfaceC3901q;
                C3353j2.h(x3.h(e3.p(companion, l6.i.j(f11), 0.0f, 2, null), 0.0f, 1, null), l6.i.j(1), ce0.a.j(), interfaceC3901q2, 438, 0);
                interfaceC3901q.y();
                lVar3 = lVar;
                lVar4 = lVar2;
                i13 = 1;
                i15 = i16;
                i12 = 0;
                i14 = i14;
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
    public static final l30.j0 f(NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2) {
        List<NavigationCategoryHierarchy> subsections;
        List<NavigationCategoryHierarchy> subcategories = navigationCategoryHierarchy.getSubcategories();
        if ((subcategories == null || subcategories.isEmpty()) && ((subsections = navigationCategoryHierarchy.getSubsections()) == null || subsections.isEmpty())) {
            lVar.invoke(navigationCategoryHierarchy);
        } else {
            String id2 = navigationCategoryHierarchy.getId();
            if (id2 != null) {
                lVar2.invoke(id2);
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, List list, z30.l lVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, list, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
