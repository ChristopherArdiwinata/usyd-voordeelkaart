package rb0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.CategoryMedicalState;
import java.util.List;
import kotlin.C1421b;
import kotlin.C2999d4;
import kotlin.C3169u9;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3830f5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.gh;
import kotlin.kc;
import n2.v2;
import n5.g;
import o4.m;
import t2.e3;
import t2.h3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoryLevel1Screen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0099\u0001\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u0016\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "category", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "promotions", "Lv4/r1;", "categoryColor", "Lie0/j;", "medicalState", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Ll30/j0;", "onOpenCategory", "", "onOpenSubCategoryID", "Lkotlin/Function0;", "onCategoryBack", "onOpenPromotion", "onMedGuideClick", "u", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/util/List;JLie0/j;Lo4/m;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz3/q;II)V", "l", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Lz30/l;Lz30/l;Ljava/util/List;Lz30/l;Lz3/q;I)V", "Ll6/s;", "carouselItemsSize", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {
    private static final void l(final o4.m mVar, final NavigationCategoryHierarchy navigationCategoryHierarchy, final z30.l<? super NavigationCategoryHierarchy, l30.j0> lVar, final z30.l<? super String, l30.j0> lVar2, final List<PromotionTile> list, final z30.l<? super String, l30.j0> lVar3, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1989237334);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(navigationCategoryHierarchy) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(lVar2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(list) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(lVar3) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1989237334, i12, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Content (CategoryLevel1Screen.kt:119)");
            }
            gh.h(mVar, null, h4.m.e(-1924874117, true, new z30.r() { // from class: rb0.q0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return v0.m(navigationCategoryHierarchy, list, lVar3, lVar, lVar2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i12 & 14) | 384, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: rb0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.t(mVar, navigationCategoryHierarchy, lVar, lVar2, list, lVar3, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(NavigationCategoryHierarchy navigationCategoryHierarchy, List list, final z30.l lVar, z30.l lVar2, z30.l lVar3, t2.x KVTooltipScreen, final z30.l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        float f11;
        InterfaceC3830f5 interfaceC3830f5;
        int i12;
        int i13;
        int i14;
        Context context;
        int i15;
        Context context2;
        float f12;
        int i16;
        int i17;
        InterfaceC3830f5 interfaceC3830f52;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        int i18 = 16;
        int i19 = (i11 & 48) == 0 ? i11 | (interfaceC3901q2.G(onTooltip) ? 32 : 16) : i11;
        int i21 = 0;
        int i22 = 1;
        if (interfaceC3901q2.q((i19 & 145) != 144, i19 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1924874117, i19, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Content.<anonymous> (CategoryLevel1Screen.kt:124)");
            }
            Context context3 = (Context) interfaceC3901q2.Q(AndroidCompositionLocals_androidKt.d());
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            List<NavigationCategoryHierarchy> subcategories = navigationCategoryHierarchy.getSubcategories();
            if (subcategories == null) {
                interfaceC3901q2.Y(-1112243550);
            } else {
                interfaceC3901q2.Y(-1112243549);
                x.f(null, subcategories, lVar2, lVar3, interfaceC3901q2, 0, 1);
                l30.j0 j0Var2 = l30.j0.f45804a;
            }
            interfaceC3901q2.R();
            List<NavigationCategoryHierarchy> subsections = navigationCategoryHierarchy.getSubsections();
            int i23 = 2;
            int i24 = 700;
            float f13 = 0.0f;
            InterfaceC3830f5 interfaceC3830f53 = null;
            if (subsections == null) {
                interfaceC3901q2.Y(-1111934542);
                interfaceC3901q2.R();
                f11 = 0.0f;
                interfaceC3830f5 = null;
                i12 = i19;
                i13 = 0;
                i14 = 1;
                context = context3;
            } else {
                interfaceC3901q2.Y(-1111934541);
                for (NavigationCategoryHierarchy navigationCategoryHierarchy2 : subsections) {
                    List<NavigationCategoryHierarchy> subcategories2 = navigationCategoryHierarchy2.getSubcategories();
                    if (subcategories2 == null) {
                        interfaceC3901q2.Y(-1889927552);
                        interfaceC3901q2.R();
                        f12 = f13;
                        interfaceC3830f52 = interfaceC3830f53;
                        i15 = i19;
                        i17 = i21;
                        i16 = i22;
                        context2 = context3;
                    } else {
                        interfaceC3901q2.Y(-1889927551);
                        String name = navigationCategoryHierarchy2.getName();
                        if (name == null) {
                            name = "";
                        }
                        TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(i24), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
                        m.Companion companion3 = o4.m.INSTANCE;
                        float f14 = i18;
                        i15 = i19;
                        context2 = context3;
                        f12 = f13;
                        i16 = i22;
                        i17 = i21;
                        C3423nc.o(name, e3.p(x3.h(companion3, f13, i22, interfaceC3830f53), l6.i.j(f14), f13, i23, interfaceC3830f53), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 48, 0, 131068);
                        interfaceC3830f52 = null;
                        interfaceC3901q2 = interfaceC3901q;
                        b0.d(x3.h(e3.r(companion3, 0.0f, l6.i.j(f14), 0.0f, 0.0f, 13, null), f12, i16, null), subcategories2, lVar2, lVar3, interfaceC3901q2, 6, 0);
                        l30.j0 j0Var3 = l30.j0.f45804a;
                        interfaceC3901q2.R();
                    }
                    i22 = i16;
                    f13 = f12;
                    interfaceC3830f53 = interfaceC3830f52;
                    i21 = i17;
                    context3 = context2;
                    i19 = i15;
                    i23 = 2;
                    i24 = 700;
                    i18 = 16;
                }
                f11 = f13;
                interfaceC3830f5 = interfaceC3830f53;
                i12 = i19;
                i13 = i21;
                i14 = i22;
                context = context3;
                interfaceC3901q2.R();
                l30.j0 j0Var4 = l30.j0.f45804a;
            }
            if (list.isEmpty()) {
                interfaceC3901q2.Y(-1117317443);
            } else {
                interfaceC3901q2.Y(-1110807319);
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE == companion4.a()) {
                    objE = C3886n5.e(interfaceC3830f5, interfaceC3830f5, 2, interfaceC3830f5);
                    interfaceC3901q2.w(objE);
                }
                final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.categories_offers, interfaceC3901q2, 6);
                TextStyle textStyle2 = new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
                m.Companion companion5 = o4.m.INSTANCE;
                float f15 = 16;
                C3423nc.o(strB, e3.n(companion5, l6.i.j(f15)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 48, 0, 131068);
                o4.m mVarH = x3.h(e3.r(companion5, 0.0f, l6.i.j(f15), 0.0f, l6.i.j(52), 5, null), f11, i14, null);
                String name2 = navigationCategoryHierarchy.getName();
                l6.s sVarN = n(interfaceC3848i2);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == companion4.a()) {
                    objE2 = new z30.l() { // from class: rb0.s0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return v0.p(interfaceC3848i2, (l6.s) obj);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.l lVar4 = (z30.l) objE2;
                boolean zX = interfaceC3901q.X(lVar);
                Object objE3 = interfaceC3901q.E();
                if (zX || objE3 == companion4.a()) {
                    objE3 = new z30.p() { // from class: rb0.t0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return v0.q(lVar, ((Boolean) obj).booleanValue(), (String) obj2);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                z30.p pVar = (z30.p) objE3;
                final Context context4 = context;
                int i25 = (interfaceC3901q.G(context4) ? 1 : 0) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 ? i14 : i13);
                Object objE4 = interfaceC3901q.E();
                if (i25 != 0 || objE4 == companion4.a()) {
                    objE4 = new z30.l() { // from class: rb0.u0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return v0.r(onTooltip, context4, (String) obj);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                z30.l lVar5 = (z30.l) objE4;
                Object objE5 = interfaceC3901q.E();
                if (objE5 == companion4.a()) {
                    objE5 = new z30.t() { // from class: rb0.l0
                        @Override // z30.t
                        public final Object j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                            return v0.s((String) obj, (String) obj2, ((Integer) obj3).intValue(), (String) obj4, (String) obj5, (d80.b) obj6);
                        }
                    };
                    interfaceC3901q.w(objE5);
                }
                kc.l(mVarH, list, false, name2, null, sVarN, true, lVar4, pVar, null, lVar5, (z30.t) objE5, interfaceC3901q, 14156166, 48, 528);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    private static final l6.s n(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void o(InterfaceC3848i2<l6.s> interfaceC3848i2, l6.s sVar) {
        interfaceC3848i2.setValue(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(InterfaceC3848i2 interfaceC3848i2, l6.s sVar) {
        o(interfaceC3848i2, sVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(z30.l lVar, boolean z11, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        lVar.invoke(url);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.l lVar, Context context, String text) {
        kotlin.jvm.internal.s.i(text, "text");
        lVar.invoke(new Tooltip(context.getString(nl.kruidvat.voordeelkaart.R.string.inactive_tooltip_title), text, null, Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_inactive_offer), l6.i.d(l6.i.j(56)), context.getString(nl.kruidvat.voordeelkaart.R.string.button_ok), o4.e.INSTANCE.k(), 4, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(String str, String str2, int i11, String str3, String str4, d80.b bVar) {
        kotlin.jvm.internal.s.i(str3, "<unused var>");
        kotlin.jvm.internal.s.i(bVar, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(o4.m mVar, NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2, List list, z30.l lVar3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(mVar, navigationCategoryHierarchy, lVar, lVar2, list, lVar3, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy r28, final java.util.List<com.ovolab.asw.consumer2.network.model.promotion.PromotionTile> r29, final long r30, final ie0.CategoryMedicalState r32, o4.m r33, final z30.l<? super com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, l30.j0> r34, final z30.l<? super java.lang.String, l30.j0> r35, final z30.a<l30.j0> r36, final z30.l<? super java.lang.String, l30.j0> r37, final z30.a<l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rb0.v0.u(com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy, java.util.List, long, ie0.j, o4.m, z30.l, z30.l, z30.a, z30.l, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(NavigationCategoryHierarchy navigationCategoryHierarchy, long j11, final CategoryMedicalState categoryMedicalState, z30.a aVar, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-612401056, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Screen.<anonymous> (CategoryLevel1Screen.kt:62)");
            }
            String name = navigationCategoryHierarchy.getName();
            if (name == null) {
                name = "";
            }
            String headerImage = navigationCategoryHierarchy.getHeaderImage();
            if (categoryMedicalState != null) {
                headerImage = null;
            }
            InterfaceC2414l interfaceC2414lC = InterfaceC2414l.INSTANCE.c();
            String color = navigationCategoryHierarchy.getColor();
            C2999d4.d(null, name, null, headerImage, interfaceC2414lC, false, color != null ? C1421b.a(color) : j11, 0.0f, l6.i.j(categoryMedicalState == null ? 8 : 0), null, false, null, ce0.a.B(), null, false, aVar, h4.m.e(-1391383764, true, new z30.p() { // from class: rb0.p0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.w(categoryMedicalState, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 24576, 1573248, 28325);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(CategoryMedicalState categoryMedicalState, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1391383764, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Screen.<anonymous>.<anonymous> (CategoryLevel1Screen.kt:71)");
            }
            if (categoryMedicalState == null) {
                interfaceC3901q.Y(15709353);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(15709354);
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
    public static final l30.j0 x(final o4.m mVar, final NavigationCategoryHierarchy navigationCategoryHierarchy, final z30.l lVar, final z30.l lVar2, final List list, final z30.l lVar3, final h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1744202197, i12, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Screen.<anonymous> (CategoryLevel1Screen.kt:84)");
            }
            C3169u9.i(h4.m.e(-1696879953, true, new z30.p() { // from class: rb0.o0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v0.y(mVar, it, navigationCategoryHierarchy, lVar, lVar2, list, lVar3, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), h1.f65388a.b(), null, null, null, null, interfaceC3901q, 54, 60);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, h3 h3Var, NavigationCategoryHierarchy navigationCategoryHierarchy, z30.l lVar, z30.l lVar2, List list, z30.l lVar3, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1696879953, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CategoryLevel1Screen.<anonymous>.<anonymous> (CategoryLevel1Screen.kt:86)");
            }
            l(e3.l(v2.i(n2.j.d(x3.f(x3.f(mVar, 0.0f, 1, null), 0.0f, 1, null), ce0.a.c(), null, 2, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null), h3Var), navigationCategoryHierarchy, lVar, lVar2, list, lVar3, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(NavigationCategoryHierarchy navigationCategoryHierarchy, List list, long j11, CategoryMedicalState categoryMedicalState, o4.m mVar, z30.l lVar, z30.l lVar2, z30.a aVar, z30.l lVar3, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(navigationCategoryHierarchy, list, j11, categoryMedicalState, mVar, lVar, lVar2, aVar, lVar3, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
