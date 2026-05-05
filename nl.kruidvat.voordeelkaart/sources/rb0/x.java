package rb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3126q1;
import kotlin.C3423nc;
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
import l00.a;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.p1;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoriesGrid.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aO\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "categories", "Lkotlin/Function1;", "Ll30/j0;", "onOpenCategory", "", "onOpenSubCategoryID", "f", "(Lo4/m;Ljava/util/List;Lz30/l;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    public static final void f(o4.m mVar, final List<NavigationCategoryHierarchy> categories, final z30.l<? super NavigationCategoryHierarchy, l30.j0> onOpenCategory, final z30.l<? super String, l30.j0> onOpenSubCategoryID, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        kotlin.jvm.internal.s.i(categories, "categories");
        kotlin.jvm.internal.s.i(onOpenCategory, "onOpenCategory");
        kotlin.jvm.internal.s.i(onOpenSubCategoryID, "onOpenSubCategoryID");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(443808685);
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
                C3804c0.q(443808685, i13, -1, "nl.kruidvat.customer.app.ui.catalog.CategoriesGrid (CategoriesGrid.kt:40)");
            }
            t2.d1.h(mVar2, null, null, null, 0, 0, h4.m.e(1302183208, true, new z30.q() { // from class: rb0.s
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return x.g(categories, onOpenCategory, onOpenSubCategoryID, (p1) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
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
            interfaceC3878m4M.a(new z30.p() { // from class: rb0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return x.k(mVar3, categories, onOpenCategory, onOpenSubCategoryID, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7 */
    public static final l30.j0 g(final List list, final z30.l lVar, final z30.l lVar2, p1 FlowRow, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(FlowRow, "$this$FlowRow");
        ?? r13 = 0;
        int i12 = 1;
        int i13 = 16;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1302183208, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoriesGrid.<anonymous> (CategoriesGrid.kt:43)");
            }
            final int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.u.x();
                }
                final NavigationCategoryHierarchy navigationCategoryHierarchy = (NavigationCategoryHierarchy) obj;
                e.b bVarG = o4.e.INSTANCE.g();
                float f11 = i13;
                j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
                m.Companion companion = o4.m.INSTANCE;
                o4.m mVarG = x3.g(companion, 0.5f);
                boolean zG = interfaceC3901q2.G(navigationCategoryHierarchy) | interfaceC3901q2.X(lVar) | interfaceC3901q2.X(lVar2);
                Object objE = interfaceC3901q2.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: rb0.u
                        @Override // z30.a
                        public final Object invoke() {
                            return x.h(navigationCategoryHierarchy, lVar, lVar2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarL = ee0.l0.l(mVarG, (z30.a) objE);
                Object objE2 = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
                int i16 = i13;
                if (objE2 == companion2.a()) {
                    objE2 = new z30.l() { // from class: rb0.v
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return x.i((u5.i0) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                o4.m mVarD = u5.w.d(mVarL, r13, (z30.l) objE2, i12, null);
                boolean zD = interfaceC3901q2.d(i14) | interfaceC3901q2.G(list);
                Object objE3 = interfaceC3901q2.E();
                if (zD || objE3 == companion2.a()) {
                    objE3 = new z30.l() { // from class: rb0.w
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return x.j(i14, list, (x4.f) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                o4.m mVarN = e3.n(s4.k.b(mVarD, (z30.l) objE3), l6.i.j(f11));
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, bVarG, interfaceC3901q2, 54);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, r13));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                o4.m mVarE = o4.k.e(interfaceC3901q2, mVarN);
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
                C3126q1.b(navigationCategoryHierarchy.getImage(), e3.p(x3.i(companion, k00.a.d(100, 0.0f, new a.ScreenWidth(0.35f), interfaceC3901q2, 6, 1)), l6.i.j(f11), 0.0f, 2, null), null, null, InterfaceC2414l.INSTANCE.a(), null, null, interfaceC3901q, 24576, 108);
                String name = navigationCategoryHierarchy.getName();
                if (name == null) {
                    name = "";
                }
                C3423nc.o(name, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 2, 2, null, new TextStyle(ce0.a.u0(), l6.x.g(i16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 221568, 77822);
                interfaceC3901q.y();
                interfaceC3901q2 = interfaceC3901q;
                i14 = i15;
                r13 = r13 == true ? 1 : 0;
                i12 = 1;
                i13 = i16;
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
    public static final l30.j0 h(NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2) {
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
    public static final l30.j0 i(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(int i11, List list, x4.f drawBehind) {
        float f11;
        int i12;
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        if (i11 > 1) {
            f11 = 0.0f;
            i12 = 1;
            x4.f.c0(drawBehind, ce0.a.j(), u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        } else {
            f11 = 0.0f;
            i12 = 1;
        }
        if ((list.size() % 2 == i12 && i11 < kotlin.collections.u.p(list)) || (list.size() % 2 == 0 && i11 < kotlin.collections.u.p(list) - i12)) {
            long j11 = ce0.a.j();
            long jE = u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32));
            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
            x4.f.c0(drawBehind, j11, jE, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        }
        if (i11 % 2 == 0) {
            long j12 = ce0.a.j();
            long jE2 = u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
            x4.f.c0(drawBehind, j12, jE2, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, List list, z30.l lVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, list, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
