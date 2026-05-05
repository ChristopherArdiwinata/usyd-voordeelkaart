package se0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.GroupOption;
import ee0.l0;
import g9.s0;
import i6.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C3007e2;
import kotlin.C3027g2;
import kotlin.C3156t4;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.fe;
import l30.j0;
import l4.SnapshotStateList;
import ld0.ProductFacetEntryState;
import ld0.ProductFiltersUiState;
import n2.k1;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import u80.FilterItemListToggleEvent;
import u80.FilterItemSearchEvent;
import v2.r0;
import v4.r1;
import x5.PlatformTextStyle;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductListFilterSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0085\u0001\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001e\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001ao\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b#\u0010$\u001a-\u0010&\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010%\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b&\u0010'\u001a-\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lld0/b;", "filtersUiState", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Facet;", "Ll30/j0;", "onSelectFilter", "onResetFilter", "Lkotlin/Function0;", "onResetFilters", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "onToggleFilterValue", "onSubmitFilters", "onDismiss", "a0", "(Lld0/b;Lz30/l;Lz30/l;Lz30/a;Lz30/p;Lz30/a;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "", "facetCode", "", "facetValues", "", "isMultiselect", "U", "(Lo4/m;Ljava/lang/String;Ljava/util/List;ZLz30/l;Lz3/q;II)V", "value", "label", "Lv4/r1;", "color", "Q", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Value;Ljava/lang/String;Lv4/r1;Lz3/q;I)V", "facetName", "isExpanded", "onToggleExpansion", "K", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLz30/a;Lz30/l;Lz3/q;II)V", "breadcrumbsString", "I", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "text", "isResetEnabled", "onReset", "X", "(Ljava/lang/String;ZLz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    private static final void I(o4.m mVar, final String str, final String str2, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        o4.m mVar4;
        m.Companion companion;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-757079655);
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
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-757079655, i13, -1, "nl.kruidvat.customer.ui.compose.product.DetailedFacet (ProductListFilterSheet.kt:525)");
            }
            if (str == null) {
                interfaceC3901qJ.Y(-1286558107);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-1286558106);
                float f11 = 16;
                InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(f11)), o4.e.INSTANCE.i(), interfaceC3901qJ, 54);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar5);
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                u3 u3Var = u3.f70811a;
                TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                m.Companion companion3 = o4.m.INSTANCE;
                mVar4 = mVar5;
                C3423nc.o(str, t3.e(u3Var, companion3, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
                InterfaceC3901q interfaceC3901q3 = interfaceC3901qJ;
                if (str2 == null) {
                    interfaceC3901q3.Y(-1125385130);
                    interfaceC3901q3.R();
                    companion = companion3;
                } else {
                    interfaceC3901q3.Y(-1125385129);
                    companion = companion3;
                    C3423nc.o(str2, t3.e(u3Var, companion3, 0.5f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.v0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q3, 0, 24960, 110588);
                    interfaceC3901q3 = interfaceC3901q3;
                    interfaceC3901q3.R();
                }
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, interfaceC3901q3, 6), null, x3.r(companion, l6.i.j(f11)), ce0.a.u0(), interfaceC3901q3, z4.c.f91912g | 3504, 0);
                interfaceC3901q2 = interfaceC3901q3;
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: se0.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.J(mVar3, str, str2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        I(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void K(o4.m mVar, final String str, final String str2, List<Value> list, boolean z11, final boolean z12, final z30.a<j0> aVar, z30.l<? super Value, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final z30.l<? super Value, j0> lVar2;
        final boolean z13;
        InterfaceC3901q interfaceC3901q2;
        final List<Value> list2;
        o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(542655620);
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
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(list) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.b(z12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 8388608 : 4194304;
        }
        if (interfaceC3901qJ.q((4793491 & i13) != 4793490, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(542655620, i13, -1, "nl.kruidvat.customer.ui.compose.product.ExpandableFacet (ProductListFilterSheet.kt:450)");
            }
            final String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_filter_dropdownlist_expanded, interfaceC3901qJ, 6);
            final String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_filter_dropdownlist_collapsed, interfaceC3901qJ, 6);
            if (str2 == null) {
                interfaceC3901qJ.Y(-2750991);
                interfaceC3901qJ.R();
                lVar2 = lVar;
                z13 = z11;
                mVar3 = mVar4;
                interfaceC3901q2 = interfaceC3901qJ;
                list2 = list;
            } else {
                interfaceC3901qJ.Y(-2750990);
                t2.j jVar = t2.j.f70622a;
                int i15 = i13;
                float f11 = 16;
                j.f fVarR = jVar.r(l6.i.j(f11));
                e.Companion companion = o4.e.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion.k(), interfaceC3901qJ, 6);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
                g.Companion companion2 = n5.g.INSTANCE;
                o4.m mVar5 = mVar4;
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                e.c cVarI = companion.i();
                j.f fVarR2 = jVar.r(l6.i.j(f11));
                m.Companion companion3 = o4.m.INSTANCE;
                boolean z14 = (i15 & 3670016) == 1048576;
                Object objE = interfaceC3901qJ.E();
                if (z14 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: se0.n
                        @Override // z30.a
                        public final Object invoke() {
                            return i0.L(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                o4.m mVarN = e3.n(l0.l(companion3, (z30.a) objE), l6.i.j(f11));
                boolean zX = ((i15 & 458752) == 131072) | interfaceC3901qJ.X(str2) | interfaceC3901qJ.X(strB) | interfaceC3901qJ.X(strB2);
                Object objE2 = interfaceC3901qJ.E();
                if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: se0.o
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return i0.M(str2, z12, strB, strB2, (u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                o4.m mVarD = u5.w.d(mVarN, false, (z30.l) objE2, 1, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR2, cVarI, interfaceC3901qJ, 54);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarD);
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
                u3 u3Var = u3.f70811a;
                TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                o4.m mVarE3 = t3.e(u3Var, companion3, 1.0f, false, 2, null);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: se0.p
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return i0.N((u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                mVar3 = mVar5;
                C3423nc.o(str2, u5.w.a(mVarE3, (z30.l) objE3), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
                C3559x2.e(s5.d.c(z12 ? nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_up : nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_down, interfaceC3901qJ, 0), null, x3.r(companion3, l6.i.j(f11)), ce0.a.u0(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
                interfaceC3901qJ.y();
                list2 = list;
                z13 = z11;
                lVar2 = lVar;
                C2220l.d(j0Var, z12, null, C2188a0.m(null, companion.l(), false, null, 13, null), C2188a0.A(null, companion.l(), false, null, 13, null), null, h4.m.e(-430658312, true, new z30.q() { // from class: se0.q
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return i0.O(str, list2, z13, lVar2, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901qJ, 1600518 | ((i15 >> 12) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 18);
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.y();
                j0 j0Var2 = j0.f45804a;
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            lVar2 = lVar;
            z13 = z11;
            interfaceC3901q2 = interfaceC3901qJ;
            list2 = list;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final List<Value> list3 = list2;
            final o4.m mVar6 = mVar2;
            final boolean z15 = z13;
            final z30.l<? super Value, j0> lVar3 = lVar2;
            interfaceC3878m4M.a(new z30.p() { // from class: se0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.P(mVar6, str, str2, list3, z15, z12, aVar, lVar3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(String str, boolean z11, String str2, String str3, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.b0(semantics, str);
        if (!z11) {
            str2 = str3;
        }
        u5.g0.v0(semantics, str2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(String str, List list, boolean z11, z30.l lVar, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-430658312, i11, -1, "nl.kruidvat.customer.ui.compose.product.ExpandableFacet.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:509)");
        }
        U(null, str, list, z11, lVar, interfaceC3901q, 0, 1);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(o4.m mVar, String str, String str2, List list, boolean z11, boolean z12, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        K(mVar, str, str2, list, z11, z12, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void Q(final String str, Value value, final String str2, final r1 r1Var, InterfaceC3901q interfaceC3901q, final int i11) {
        Value value2;
        String name;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(296218581);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.X(str) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            value2 = value;
            i12 |= interfaceC3901qJ.G(value2) ? 32 : 16;
        } else {
            value2 = value;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(r1Var) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        boolean z11 = false;
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(296218581, i12, -1, "nl.kruidvat.customer.ui.compose.product.FacetRenderer (ProductListFilterSheet.kt:375)");
            }
            if (kotlin.jvm.internal.s.e(str, "ratingRange")) {
                interfaceC3901qJ.Y(-1509717053);
                try {
                    name = value2.getName();
                } catch (Exception unused) {
                }
                Integer numValueOf = name != null ? Integer.valueOf(Integer.parseInt(name)) : null;
                if (numValueOf == null) {
                    interfaceC3901qJ.Y(-1509717054);
                } else {
                    interfaceC3901qJ.Y(-1509717053);
                    int iIntValue = numValueOf.intValue();
                    final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_filter_stars, new Object[]{Integer.valueOf(iIntValue)}, interfaceC3901qJ, 6);
                    e.c cVarI = o4.e.INSTANCE.i();
                    j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
                    m.Companion companion = o4.m.INSTANCE;
                    boolean zX = interfaceC3901qJ.X(strC);
                    Object objE = interfaceC3901qJ.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.l() { // from class: se0.s
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return i0.R(strC, (u5.i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE);
                    }
                    o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
                    InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
                    o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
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
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                    C3970z5.g(interfaceC3901qC, companion2.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                    u3 u3Var = u3.f70811a;
                    interfaceC3901qJ.Y(-1330537173);
                    int i13 = 0;
                    while (i13 < iIntValue) {
                        k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_review_star_full, interfaceC3901qJ, 6), null, x3.r(o4.m.INSTANCE, l6.i.j(16)), null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                        i13++;
                        iIntValue = iIntValue;
                        z11 = false;
                    }
                    interfaceC3901qJ.R();
                    interfaceC3901qJ.Y(-1330526768);
                    int i14 = 5 - iIntValue;
                    for (int i15 = 0; i15 < i14; i15++) {
                        k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_review_star_empty, interfaceC3901qJ, 6), null, x3.r(o4.m.INSTANCE, l6.i.j(16)), null, null, 0.0f, null, interfaceC3901qJ, z4.c.f91912g | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                    }
                    interfaceC3901qJ.R();
                    String str3 = "(" + value2.getCount() + ")";
                    TextStyle textStyle = new TextStyle(ce0.a.v0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                    m.Companion companion3 = o4.m.INSTANCE;
                    Object objE2 = interfaceC3901qJ.E();
                    if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.l() { // from class: se0.t
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return i0.S((u5.i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE2);
                    }
                    C3423nc.o(str3, u5.w.a(companion3, (z30.l) objE2), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
                    interfaceC3901qJ = interfaceC3901qJ;
                    interfaceC3901qJ.y();
                    j0 j0Var = j0.f45804a;
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1508096590);
                C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(r1Var != null ? r1Var.getValue() : ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, new PlatformTextStyle(false), null, 0, 0, null, 16121816, null), interfaceC3901qJ, (i12 >> 6) & 14, 0, 131070);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
                j0 j0Var2 = j0.f45804a;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final Value value3 = value2;
            interfaceC3878m4M.a(new z30.p() { // from class: se0.u
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.T(str, value3, str2, r1Var, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(u5.i0 clearAndSetSemantics) {
        kotlin.jvm.internal.s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(String str, Value value, String str2, r1 r1Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        Q(str, value, str2, r1Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void U(o4.m r26, final java.lang.String r27, final java.util.List<com.ovolab.asw.consumer2.network.model.product.Value> r28, final boolean r29, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Value, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: se0.i0.U(o4.m, java.lang.String, java.util.List, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(String str, GroupOption option, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(option, "option");
        if (C3804c0.m()) {
            C3804c0.q(1629388536, i11, -1, "nl.kruidvat.customer.ui.compose.product.FilterValues.<anonymous>.<anonymous> (ProductListFilterSheet.kt:339)");
        }
        Q(str, (Value) option.b(), option.getLabel(), option.getColor(), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W(o4.m mVar, String str, List list, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        U(mVar, str, list, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void X(final String str, final boolean z11, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> aVar2 = aVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1011859142);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(aVar2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1011859142, i12, -1, "nl.kruidvat.customer.ui.compose.product.FiltersHeader (ProductListFilterSheet.kt:575)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarH = t2.j.f70622a.h();
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = e3.r(e3.p(n2.j.d(x3.h(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarH, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: se0.h
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i0.Y((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            int i13 = i12;
            C3423nc.o(str, u5.w.d(companion, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, i12 & 14, 0, 131068);
            interfaceC3901q2 = interfaceC3901qJ;
            if (z11) {
                interfaceC3901q2.Y(-1031678223);
                C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_filters_remove, interfaceC3901q2, 6), new TextStyle(ce0.a.s0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), null, r1.INSTANCE.g(), 0L, 0L, l6.i.j(0), null, false, null, null, null, false, k00.a.g(32, interfaceC3901q2, 6), l6.i.j(8), 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q2, 1575936, 24576, (i13 << 3) & 7168, 8363956);
                aVar2 = aVar;
                interfaceC3901q2 = interfaceC3901q2;
            } else {
                aVar2 = aVar;
                interfaceC3901q2.Y(-1056589172);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: se0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.Z(str, z11, aVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(String str, boolean z11, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        X(str, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void a0(final ProductFiltersUiState filtersUiState, final z30.l<? super Facet, j0> onSelectFilter, final z30.l<? super Facet, j0> onResetFilter, final z30.a<j0> onResetFilters, final z30.p<? super Value, ? super Facet, j0> onToggleFilterValue, final z30.a<j0> onSubmitFilters, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        z30.a aVar;
        kotlin.jvm.internal.s.i(filtersUiState, "filtersUiState");
        kotlin.jvm.internal.s.i(onSelectFilter, "onSelectFilter");
        kotlin.jvm.internal.s.i(onResetFilter, "onResetFilter");
        kotlin.jvm.internal.s.i(onResetFilters, "onResetFilters");
        kotlin.jvm.internal.s.i(onToggleFilterValue, "onToggleFilterValue");
        kotlin.jvm.internal.s.i(onSubmitFilters, "onSubmitFilters");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1788805872);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(filtersUiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onSelectFilter) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onResetFilter) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onResetFilters) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onToggleFilterValue) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onSubmitFilters) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 1048576 : 524288;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1788805872, i13, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet (ProductListFilterSheet.kt:88)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            long J = ce0.a.J();
            if (filtersUiState.d() != null) {
                interfaceC3901qJ.Y(-1637924679);
                boolean zG = interfaceC3901qJ.G(c1876s1B) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE = interfaceC3901qJ.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: se0.v
                        @Override // z30.a
                        public final Object invoke() {
                            return i0.b0(onSelectFilter, c1876s1B);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                aVar = (z30.a) objE;
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1637802323);
                interfaceC3901qJ.R();
                aVar = null;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901qJ, 6), null, J, 0L, null, null, 0L, 0.0f, true, 0.0f, true, null, aVar, onDismiss, null, null, null, null, h4.m.e(1752251896, true, new z30.r() { // from class: se0.x
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return i0.c0(c1876s1B, filtersUiState, onResetFilters, onSelectFilter, onToggleFilterValue, onResetFilter, onSubmitFilters, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24576, ((i13 >> 3) & 458752) | 390, 6, 994283);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: se0.y
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.v0(filtersUiState, onSelectFilter, onResetFilter, onResetFilters, onToggleFilterValue, onSubmitFilters, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(z30.l lVar, C1876s1 c1876s1) {
        lVar.invoke(null);
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c0(final C1876s1 c1876s1, final ProductFiltersUiState productFiltersUiState, final z30.a aVar, final z30.l lVar, final z30.p pVar, final z30.l lVar2, final z30.a aVar2, o4.m modifier, final z30.a aVar3, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        String str;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar3) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1752251896, i12, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous> (ProductListFilterSheet.kt:104)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarD = n2.j.d(x3.h(modifier, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarD);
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
            o4.m mVarE2 = t2.i0.e(j0Var, companion2, 1.0f, false, 2, null);
            boolean zG = interfaceC3901q.G(productFiltersUiState) | interfaceC3901q.X(aVar) | interfaceC3901q.X(lVar) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(pVar) | interfaceC3901q.X(lVar2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: se0.z
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i0.d0(productFiltersUiState, aVar, lVar, c1876s1, pVar, lVar2, (C1864p1) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            int i13 = i12;
            s0.v(c1876s1, "filters", mVarE2, null, null, null, null, null, null, null, (z30.l) objE, interfaceC3901q, 48, 0, 1016);
            boolean z11 = productFiltersUiState.getProductsCount() != null;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_filter_confirm, interfaceC3901q, 6);
            Integer productsCount = productFiltersUiState.getProductsCount();
            if (productsCount != null) {
                str = "(" + productsCount.intValue() + ")";
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String str2 = strB + str;
            TextStyle textStyle = new TextStyle(ce0.a.r(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(20), null, null, null, 0, 0, null, 16613336, null);
            o4.m mVarP = e3.p(e3.r(x3.h(companion2, 0.0f, 1, null), 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), l6.i.j(f11), 0.0f, 2, null);
            boolean zX = interfaceC3901q.X(aVar2) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: se0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return i0.u0(aVar2, aVar3);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3027g2.b(str2, mVarP, textStyle, z11, null, false, 0.0f, 0.0f, 0.0f, (z30.a) objE2, interfaceC3901q, 48, 496);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d0(final ProductFiltersUiState productFiltersUiState, final z30.a aVar, final z30.l lVar, final C1876s1 c1876s1, final z30.p pVar, final z30.l lVar2, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        g9.s.c(NavHost, "filters", null, null, null, null, null, null, null, h4.m.c(-370343855, true, new z30.r() { // from class: se0.a
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i0.e0(productFiltersUiState, aVar, lVar, c1876s1, pVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(NavHost, "filter_details", null, null, null, null, null, null, null, h4.m.c(-476709368, true, new z30.r() { // from class: se0.l
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i0.l0(productFiltersUiState, lVar2, pVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e0(final ProductFiltersUiState productFiltersUiState, final z30.a aVar, final z30.l lVar, final C1876s1 c1876s1, final z30.p pVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-370343855, i11, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:117)");
        }
        final SnapshotStateList snapshotStateListD = nl.kruidvat.customer.utils.k.d(new Integer[]{Integer.valueOf(productFiltersUiState.getExpandedFiltersIndexes())}, interfaceC3901q, 0);
        o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(productFiltersUiState) | interfaceC3901q.X(aVar) | interfaceC3901q.X(lVar) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(snapshotStateListD) | interfaceC3901q.X(pVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: se0.b0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return i0.f0(productFiltersUiState, aVar, lVar, c1876s1, snapshotStateListD, pVar, (r0) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        v2.e.d(mVarH, null, null, false, null, null, null, false, null, (z30.l) objE, interfaceC3901q, 6, 510);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(final ProductFiltersUiState productFiltersUiState, final z30.a aVar, final z30.l lVar, final C1876s1 c1876s1, final SnapshotStateList snapshotStateList, final z30.p pVar, r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        r0.e(LazyColumn, null, null, h4.m.c(1347583090, true, new z30.r() { // from class: se0.c0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i0.g0(productFiltersUiState, aVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 3, null);
        r0.i(LazyColumn, productFiltersUiState.g().size(), null, null, h4.m.c(315666415, true, new z30.r() { // from class: se0.d0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i0.h0(productFiltersUiState, lVar, c1876s1, snapshotStateList, pVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g0(ProductFiltersUiState productFiltersUiState, z30.a aVar, v2.f stickyHeader, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1347583090, i12, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:127)");
            }
            X(s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_filter_header, interfaceC3901q, 6), productFiltersUiState.getShowResetAllButton(), aVar, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h0(ProductFiltersUiState productFiltersUiState, final z30.l lVar, final C1876s1 c1876s1, final SnapshotStateList snapshotStateList, final z30.p pVar, v2.f items, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(315666415, i13, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:136)");
            }
            ProductFacetEntryState productFacetEntryState = productFiltersUiState.g().get(i11);
            interfaceC3901q.Y(-1587246959);
            final Facet facet = productFacetEntryState.getFacet();
            if (productFacetEntryState.getShowDetails()) {
                interfaceC3901q.Y(-1639543314);
                String name = facet.getName();
                String breadcrumbsString = productFacetEntryState.getBreadcrumbsString();
                o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
                boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(facet) | interfaceC3901q.G(c1876s1);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: se0.d
                        @Override // z30.a
                        public final Object invoke() {
                            return i0.i0(lVar, facet, c1876s1);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                I(e3.n(l0.l(mVarH, (z30.a) objE), l6.i.j(16)), name, breadcrumbsString, interfaceC3901q, 0, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1638788402);
                String code = facet.getCode();
                String name2 = facet.getName();
                List<Value> values = facet.getValues();
                boolean zE = kotlin.jvm.internal.s.e(facet.getMultiSelect(), Boolean.TRUE);
                boolean zContains = snapshotStateList.contains(Integer.valueOf(i11));
                boolean zX2 = interfaceC3901q.X(snapshotStateList) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q.G(facet);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: se0.e
                        @Override // z30.a
                        public final Object invoke() {
                            return i0.j0(snapshotStateList, i11, facet);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.a aVar = (z30.a) objE2;
                boolean zX3 = interfaceC3901q.X(pVar) | interfaceC3901q.G(facet);
                Object objE3 = interfaceC3901q.E();
                if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: se0.f
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return i0.k0(pVar, facet, (Value) obj);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                K(null, code, name2, values, zE, zContains, aVar, (z30.l) objE3, interfaceC3901q, 0, 1);
                interfaceC3901q.R();
            }
            interfaceC3901q.R();
            C3156t4.b(null, 0L, 0.0f, false, interfaceC3901q, 0, 15);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i0(z30.l lVar, Facet facet, C1876s1 c1876s1) {
        lVar.invoke(facet);
        C1851m0.T(c1876s1, "filter_details", null, null, 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j0(SnapshotStateList snapshotStateList, int i11, Facet facet) {
        boolean zRemove = snapshotStateList.remove(Integer.valueOf(i11));
        boolean z11 = !zRemove;
        if (!zRemove) {
            snapshotStateList.add(Integer.valueOf(i11));
        }
        e90.a aVar = e90.a.f25306a;
        String name = facet.getName();
        if (name == null) {
            name = "";
        }
        aVar.a(new FilterItemListToggleEvent(name, z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k0(z30.p pVar, Facet facet, Value it) {
        kotlin.jvm.internal.s.i(it, "it");
        pVar.invoke(it, facet);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(final ProductFiltersUiState productFiltersUiState, final z30.l lVar, final z30.p pVar, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-476709368, i11, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:184)");
        }
        final Facet facetD = productFiltersUiState.d();
        if (facetD == null) {
            interfaceC3901q.Y(1808291062);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1808291063);
            boolean zX = interfaceC3901q.X(facetD.getValues());
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                List<Value> values = facetD.getValues();
                if (values == null) {
                    values = kotlin.collections.u.n();
                }
                Value[] valueArr = (Value[]) values.toArray(new Value[0]);
                objE = C3837g5.g(Arrays.copyOf(valueArr, valueArr.length));
                interfaceC3901q.w(objE);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) objE;
            boolean zG = interfaceC3901q.G(facetD) | interfaceC3901q.G(productFiltersUiState) | interfaceC3901q.X(lVar) | interfaceC3901q.X(snapshotStateList) | interfaceC3901q.X(pVar);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                Object obj = new z30.l() { // from class: se0.w
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return i0.m0(facetD, productFiltersUiState, lVar, snapshotStateList, pVar, (r0) obj2);
                    }
                };
                interfaceC3901q.w(obj);
                objE2 = obj;
            }
            v2.e.d(null, null, null, false, null, null, null, false, null, (z30.l) objE2, interfaceC3901q, 0, 511);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m0(final Facet facet, final ProductFiltersUiState productFiltersUiState, final z30.l lVar, final SnapshotStateList snapshotStateList, final z30.p pVar, r0 LazyColumn) {
        kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
        r0.e(LazyColumn, null, null, h4.m.c(-1992440645, true, new z30.r() { // from class: se0.e0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return i0.n0(facet, productFiltersUiState, lVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 3, null);
        if (kotlin.jvm.internal.s.e(facet.getSearchableFacet(), Boolean.TRUE)) {
            r0.g(LazyColumn, null, null, h4.m.c(-189999990, true, new z30.q() { // from class: se0.f0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i0.p0(facet, snapshotStateList, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            r0.g(LazyColumn, null, null, h4.m.c(-803481215, true, new z30.q() { // from class: se0.g0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i0.r0(snapshotStateList, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
        }
        r0.g(LazyColumn, null, null, h4.m.c(-591317329, true, new z30.q() { // from class: se0.h0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return i0.s0(facet, snapshotStateList, pVar, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n0(Facet facet, final ProductFiltersUiState productFiltersUiState, final z30.l lVar, v2.f stickyHeader, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(stickyHeader, "$this$stickyHeader");
        if (interfaceC3901q.q((i12 & 129) != 128, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1992440645, i12, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:191)");
            }
            String name = facet.getName();
            if (name == null) {
                name = "";
            }
            boolean showResetDetailsButton = productFiltersUiState.getShowResetDetailsButton();
            boolean zG = interfaceC3901q.G(productFiltersUiState) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: se0.g
                    @Override // z30.a
                    public final Object invoke() {
                        return i0.o0(productFiltersUiState, lVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            X(name, showResetDetailsButton, (z30.a) objE, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o0(ProductFiltersUiState productFiltersUiState, z30.l lVar) {
        Facet facetD = productFiltersUiState.d();
        if (facetD != null) {
            lVar.invoke(facetD);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p0(final Facet facet, final SnapshotStateList snapshotStateList, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-189999990, i11, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:200)");
            }
            o4.m mVarP = e3.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16), 0.0f, 2, null);
            boolean zG = interfaceC3901q.G(facet) | interfaceC3901q.X(snapshotStateList);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: se0.b
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i0.q0(facet, snapshotStateList, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            fe.p(mVarP, null, true, false, false, 0L, null, false, null, null, (z30.l) objE, null, null, interfaceC3901q, 24966, 0, 7146);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q0(Facet facet, SnapshotStateList snapshotStateList, String searched) {
        List<Value> listN;
        kotlin.jvm.internal.s.i(searched, "searched");
        if (x60.r.q0(searched)) {
            listN = facet.getValues();
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
        } else {
            List<Value> values = facet.getValues();
            if (values != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : values) {
                    String name = ((Value) obj).getName();
                    if (name == null ? false : x60.r.Z(name, searched, true)) {
                        arrayList.add(obj);
                    }
                }
                listN = arrayList;
            } else {
                listN = null;
            }
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
        }
        snapshotStateList.clear();
        snapshotStateList.addAll(listN);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(SnapshotStateList snapshotStateList, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-803481215, i11, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:223)");
            }
            if (snapshotStateList.isEmpty()) {
                interfaceC3901q2.Y(-655994374);
                j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
                e.b bVarG = o4.e.INSTANCE.g();
                m.Companion companion = o4.m.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, bVarG, interfaceC3901q2, 54);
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
                k1.c(s5.d.c(2131165960, interfaceC3901q2, 6), null, null, null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_filters_search_empty, interfaceC3901q2, 6);
                long jG = l6.x.g(20);
                long jG2 = l6.x.g(26);
                b6.m mVarB = ce0.c.b();
                FontWeight fontWeight = new FontWeight(700);
                long jU0 = ce0.a.u0();
                j.Companion companion3 = i6.j.INSTANCE;
                C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarB, null, l6.x.e(0.2d), null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 0, 0, 131070);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_filters_search_empty_subtext, interfaceC3901q, 6);
                long jG3 = l6.x.g(16);
                long jG4 = l6.x.g(24);
                C3423nc.o(strB2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, companion3.a(), 0, jG4, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 0, 0, 131070);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
            } else {
                interfaceC3901q2.Y(-666944287);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(final Facet facet, SnapshotStateList snapshotStateList, final z30.p pVar, v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-591317329, i11, -1, "nl.kruidvat.customer.ui.compose.product.ProductListFilterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductListFilterSheet.kt:262)");
            }
            String code = facet.getCode();
            boolean zE = kotlin.jvm.internal.s.e(facet.getMultiSelect(), Boolean.TRUE);
            o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(facet);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: se0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i0.t0(pVar, facet, (Value) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            U(mVarH, code, snapshotStateList, zE, (z30.l) objE, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t0(z30.p pVar, Facet facet, Value it) {
        kotlin.jvm.internal.s.i(it, "it");
        pVar.invoke(it, facet);
        e90.a aVar = e90.a.f25306a;
        String name = facet.getName();
        if (name == null) {
            name = "";
        }
        String name2 = it.getName();
        aVar.a(new FilterItemSearchEvent(name, name2 != null ? name2 : ""));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u0(z30.a aVar, z30.a aVar2) {
        aVar.invoke();
        if (aVar2 != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v0(ProductFiltersUiState productFiltersUiState, z30.l lVar, z30.l lVar2, z30.a aVar, z30.p pVar, z30.a aVar2, z30.a aVar3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        a0(productFiltersUiState, lVar, lVar2, aVar, pVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
