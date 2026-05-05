package rb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import ie0.CategoryMedicalState;
import java.util.List;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ug;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoryLevel2Screen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aq\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "category", "Lie0/j;", "medicalState", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Ll30/j0;", "onOpenCategory", "", "onOpenSubCategoryID", "Lkotlin/Function0;", "onCategoryBack", "onMedGuideClick", "m", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Lie0/j;Lo4/m;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "content", "onClick", "j", "(Lo4/m;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1 {
    private static final void j(o4.m mVar, final String str, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(480045931);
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(480045931, i13, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryItem (CategoryLevel2Screen.kt:139)");
            }
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: rb0.d1
                    @Override // z30.a
                    public final Object invoke() {
                        return f1.k(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVar4, (z30.a) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarJ = yVar.j(e3.n(companion3, l6.i.j(f11)), companion.h());
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), companion.l(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarJ);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            o4.m mVar5 = mVar4;
            C3423nc.o(str, t3.e(u3.f70811a, companion3, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, (i13 >> 3) & 14, 0, 131068);
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901qJ, 6), null, null, ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            interfaceC3901qJ.y();
            C3353j2.h(yVar.j(e3.p(companion3, l6.i.j(f11), 0.0f, 2, null), companion.b()), l6.i.j(1), ce0.a.j(), interfaceC3901qJ, 432, 0);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rb0.e1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f1.l(mVar3, str, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(final com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r24, final ie0.CategoryMedicalState r25, o4.m r26, final z30.l<? super com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, l30.j0> r27, final z30.l<? super java.lang.String, l30.j0> r28, z30.a<l30.j0> r29, final z30.a<l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rb0.f1.m(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, ie0.j, o4.m, z30.l, z30.l, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(NavigationCategoryHierarchy navigationCategoryHierarchy, final CategoryMedicalState categoryMedicalState, z30.a aVar, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1882955626, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel2Screen.<anonymous> (CategoryLevel2Screen.kt:53)");
            }
            String name = navigationCategoryHierarchy.getName();
            if (name == null) {
                name = "";
            }
            String headerImage = navigationCategoryHierarchy.getHeaderImage();
            if (categoryMedicalState != null) {
                headerImage = null;
            }
            ug.c(null, name, null, null, headerImage, InterfaceC2414l.INSTANCE.e(), false, 0L, r1.INSTANCE.g(), 0.0f, l6.i.j(categoryMedicalState == null ? 8 : 0), null, false, null, 0L, null, false, aVar, h4.m.e(-1938551885, true, new z30.p() { // from class: rb0.a1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f1.p(categoryMedicalState, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 100859904, 100663296, 129741);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(CategoryMedicalState categoryMedicalState, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1938551885, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel2Screen.<anonymous>.<anonymous> (CategoryLevel2Screen.kt:61)");
            }
            if (categoryMedicalState == null) {
                interfaceC3901q.Y(-1268895038);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1268895037);
                sc0.g.g(null, null, null, null, categoryMedicalState.getTextColor(), categoryMedicalState.getButtonTextColor(), categoryMedicalState.getBackgroundColor(), categoryMedicalState.getButtonColor(), null, aVar, interfaceC3901q, 0, 271);
                interfaceC3901q.R();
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
    public static final l30.j0 q(o4.m mVar, NavigationCategoryHierarchy navigationCategoryHierarchy, final z30.l lVar, final z30.l lVar2, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        float f11;
        Object obj;
        int i13;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(it, "it");
        int i14 = 2;
        int i15 = (i11 & 6) == 0 ? i11 | (interfaceC3901q2.X(it) ? 4 : 2) : i11;
        int i16 = 1;
        if (interfaceC3901q2.q((i15 & 19) != 18, i15 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1669537983, i15, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel2Screen.<anonymous> (CategoryLevel2Screen.kt:74)");
            }
            float f12 = 0.0f;
            Object obj2 = null;
            o4.m mVarL = e3.l(v2.i(n2.j.d(x3.f(mVar, 0.0f, 1, null), ce0.a.c(), null, 2, null), v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null), it);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarL);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            List<NavigationCategoryHierarchy> subcategories = navigationCategoryHierarchy.getSubcategories();
            if (subcategories == null) {
                interfaceC3901q2.Y(-330680401);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-330680400);
                for (final NavigationCategoryHierarchy navigationCategoryHierarchy2 : subcategories) {
                    String name = navigationCategoryHierarchy2.getName();
                    if (name == null) {
                        interfaceC3901q2.Y(-239077973);
                    } else {
                        interfaceC3901q2.Y(-239077972);
                        boolean zG = interfaceC3901q2.G(navigationCategoryHierarchy2) | interfaceC3901q2.X(lVar) | interfaceC3901q2.X(lVar2);
                        Object objE = interfaceC3901q2.E();
                        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                            objE = new z30.a() { // from class: rb0.b1
                                @Override // z30.a
                                public final Object invoke() {
                                    return f1.r(navigationCategoryHierarchy2, lVar, lVar2);
                                }
                            };
                            interfaceC3901q2.w(objE);
                        }
                        j(null, name, (z30.a) objE, interfaceC3901q2, 0, 1);
                        l30.j0 j0Var2 = l30.j0.f45804a;
                    }
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
                l30.j0 j0Var3 = l30.j0.f45804a;
            }
            List<NavigationCategoryHierarchy> subsections = navigationCategoryHierarchy.getSubsections();
            if (subsections == null) {
                interfaceC3901q2.Y(-330053302);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-330053301);
                for (NavigationCategoryHierarchy navigationCategoryHierarchy3 : subsections) {
                    String name2 = navigationCategoryHierarchy3.getName();
                    if (name2 == null) {
                        interfaceC3901q2.Y(1795792610);
                        interfaceC3901q2.R();
                        i13 = i14;
                        i12 = i16;
                        f11 = f12;
                        obj = obj2;
                    } else {
                        interfaceC3901q2.Y(1795792611);
                        i12 = i16;
                        f11 = f12;
                        obj = obj2;
                        i13 = i14;
                        C3423nc.o(name2, e3.p(x3.h(o4.m.INSTANCE, f12, i16, obj2), l6.i.j(16), f12, i14, obj2), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                        interfaceC3901q2 = interfaceC3901q;
                        l30.j0 j0Var4 = l30.j0.f45804a;
                        interfaceC3901q2.R();
                    }
                    List<NavigationCategoryHierarchy> subcategories2 = navigationCategoryHierarchy3.getSubcategories();
                    if (subcategories2 == null) {
                        interfaceC3901q2.Y(1796411959);
                        interfaceC3901q2.R();
                    } else {
                        interfaceC3901q2.Y(1796411960);
                        for (final NavigationCategoryHierarchy navigationCategoryHierarchy4 : subcategories2) {
                            String name3 = navigationCategoryHierarchy4.getName();
                            if (name3 == null) {
                                interfaceC3901q2.Y(-898613340);
                                interfaceC3901q2.R();
                            } else {
                                interfaceC3901q2.Y(-898613339);
                                boolean zG2 = interfaceC3901q2.G(navigationCategoryHierarchy4) | interfaceC3901q2.X(lVar) | interfaceC3901q2.X(lVar2);
                                Object objE2 = interfaceC3901q2.E();
                                if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                                    objE2 = new z30.a() { // from class: rb0.c1
                                        @Override // z30.a
                                        public final Object invoke() {
                                            return f1.s(navigationCategoryHierarchy4, lVar, lVar2);
                                        }
                                    };
                                    interfaceC3901q2.w(objE2);
                                }
                                j(null, name3, (z30.a) objE2, interfaceC3901q2, 0, 1);
                                l30.j0 j0Var5 = l30.j0.f45804a;
                                interfaceC3901q.R();
                            }
                            interfaceC3901q2 = interfaceC3901q;
                        }
                        interfaceC3901q.R();
                        l30.j0 j0Var6 = l30.j0.f45804a;
                    }
                    interfaceC3901q2 = interfaceC3901q;
                    i14 = i13;
                    obj2 = obj;
                    f12 = f11;
                    i16 = i12;
                }
                interfaceC3901q.R();
                l30.j0 j0Var7 = l30.j0.f45804a;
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
    public static final l30.j0 r(NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2) {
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
    public static final l30.j0 s(NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2) {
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
    public static final l30.j0 t(NavigationCategoryHierarchy navigationCategoryHierarchy, CategoryMedicalState categoryMedicalState, o4.m mVar, z30.l lVar, z30.l lVar2, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(navigationCategoryHierarchy, categoryMedicalState, mVar, lVar, lVar2, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
