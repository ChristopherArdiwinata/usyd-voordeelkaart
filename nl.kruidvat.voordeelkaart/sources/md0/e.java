package md0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import da0.GroupOption;
import h4.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C3387l6;
import kotlin.C3402m6;
import kotlin.C3423nc;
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
import kotlin.collections.u;
import kotlin.ed;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import ld0.ProductFiltersUiState;
import n2.j;
import n5.g;
import o4.k;
import s5.f;
import t2.e3;
import t2.f0;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: ProductListSortingSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lld0/b;", "filtersUiState", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "Ll30/j0;", "onSortingSelected", "Lkotlin/Function0;", "onDismiss", "e", "(Lld0/b;Lz30/l;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void e(final ProductFiltersUiState filtersUiState, final l<? super SortType, j0> onSortingSelected, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(filtersUiState, "filtersUiState");
        s.i(onSortingSelected, "onSortingSelected");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1614656225);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(filtersUiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onSortingSelected) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1614656225, i12, -1, "nl.kruidvat.customer.app.ui.plp.sorting.ProductListSortingSheet (ProductListSortingSheet.kt:39)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901qJ, 6), null, ce0.a.J(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, m.e(-511642647, true, new r() { // from class: md0.a
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return e.f(filtersUiState, onSortingSelected, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24576, ((i12 << 9) & 458752) | 6, 6, 1014763);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: md0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(filtersUiState, onSortingSelected, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(ProductFiltersUiState productFiltersUiState, final l lVar, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        Object next;
        String code;
        s.i(modifier, "modifier");
        int i12 = (i11 & 6) == 0 ? i11 | (interfaceC3901q.X(modifier) ? 4 : 2) : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-511642647, i12, -1, "nl.kruidvat.customer.app.ui.plp.sorting.ProductListSortingSheet.<anonymous> (ProductListSortingSheet.kt:46)");
            }
            o4.m mVarD = j.d(x3.h(modifier, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, mVarD);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.plp_sort_bottomsheet_header, interfaceC3901q, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null);
            float f11 = 16;
            o4.m mVarP = e3.p(e3.r(o4.m.INSTANCE, 0.0f, 0.0f, 0.0f, i.j(32), 7, null), i.j(f11), 0.0f, 2, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: md0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e.g((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            int i13 = i12;
            C3423nc.o(strB, w.d(mVarP, false, (l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.Y(1578157209);
            List<SortType> listM = productFiltersUiState.m();
            ArrayList<SortType> arrayList = new ArrayList();
            for (Object obj : listM) {
                SortType sortType = (SortType) obj;
                String name = sortType.getName();
                if (name != null && name.length() != 0 && (code = sortType.getCode()) != null && code.length() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
            for (SortType sortType2 : arrayList) {
                String name2 = sortType2.getName();
                s.f(name2);
                arrayList2.add(new GroupOption(sortType2, name2, null, null, null, null, null, null, 252, null));
            }
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((SortType) ((GroupOption) next).b()).getSelected(), Boolean.TRUE)) {
                    break;
                }
            }
            GroupOption groupOption = (GroupOption) next;
            float fJ = i.j(40);
            float fJ2 = i.j(f11);
            C3387l6 c3387l6B = C3402m6.f78674a.b(ce0.a.O(), ce0.a.h(), 0L, 0L, interfaceC3901q, (C3402m6.f78675b << 12) | 54, 12);
            i iVarD = i.d(fJ);
            boolean zX = interfaceC3901q.X(lVar) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: md0.d
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return e.h(lVar, aVar, (SortType) obj2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            ed.q(null, arrayList2, groupOption, true, true, c3387l6B, null, iVarD, fJ2, (l) objE2, interfaceC3901q, 113273856, 65);
            j0 j0Var2 = j0.f45804a;
            interfaceC3901q.R();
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
    public static final j0 g(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(l lVar, z30.a aVar, SortType it) {
        s.i(it, "it");
        lVar.invoke(it);
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(ProductFiltersUiState productFiltersUiState, l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(productFiltersUiState, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
