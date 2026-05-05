package v2;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3689r2;
import kotlin.InterfaceC3848i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import t2.j;

/* JADX INFO: compiled from: LazyListMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0011\u001a\u008d\u0002\u0010.\u001a\u00020-2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2*\u0010,\u001a&\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(\u0012\u0004\u0012\u00020+0'H\u0000¢\u0006\u0004\b.\u0010/\u001aI\u00102\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u0018002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001bH\u0002¢\u0006\u0004\b2\u00103\u001a;\u00105\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u00104\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001bH\u0002¢\u0006\u0004\b5\u00106\u001a\u0093\u0001\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0018002\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@¨\u0006A"}, d2 = {"", "itemsCount", "Lv2/l0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "scrollToBeConsumed", "Ll6/c;", "constraints", "", "isVertical", "Lt2/j$m;", "verticalArrangement", "Lt2/j$e;", "horizontalArrangement", "reverseLayout", "Ll6/e;", "density", "Lx2/e0;", "Lv2/k0;", "itemAnimator", "beyondBoundsItemCount", "", "pinnedItems", "hasLookaheadOccurred", "isLookingAhead", "Lf70/o0;", "coroutineScope", "Lx2/r2;", "placementScopeInvalidator", "Lv4/a3;", "graphicsContext", "Lx2/d3;", "stickyItemsPlacement", "Lkotlin/Function3;", "Lkotlin/Function1;", "Ll5/s1$a;", "Ll30/j0;", "Ll5/w0;", "layout", "Lv2/j0;", "i", "(ILv2/l0;IIIIIIFJZLt2/j$m;Lt2/j$e;ZLl6/e;Lx2/e0;ILjava/util/List;ZZLf70/o0;Lz3/i2;Lv4/a3;Lx2/d3;Lz30/q;)Lv2/j0;", "", "visibleItems", "g", "(Ljava/util/List;Lv2/l0;IILjava/util/List;)Ljava/util/List;", "currentFirstItemIndex", "h", "(ILv2/l0;ILjava/util/List;)Ljava/util/List;", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "e", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLt2/j$m;Lt2/j$e;ZLl6/e;)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    private static final List<k0> e(List<k0> list, List<k0> list2, List<k0> list3, int i11, int i12, int i13, int i14, int i15, boolean z11, j.m mVar, j.e eVar, boolean z12, l6.e eVar2) {
        int i16 = z11 ? i12 : i11;
        int i17 = 0;
        boolean z13 = i13 < Math.min(i16, i14);
        if (z13) {
            if (!(i15 == 0)) {
                s2.e.c("non-zero itemsScrollOffset");
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (z13) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                s2.e.a("no extra items");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i17 < size) {
                iArr[i17] = list.get(f(i17, z12, size)).getSize();
                i17++;
            }
            int[] iArr2 = new int[size];
            if (z11) {
                if (mVar == null) {
                    s2.e.b("null verticalArrangement when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                mVar.b(eVar2, i16, iArr, iArr2);
            } else {
                if (eVar == null) {
                    s2.e.b("null horizontalArrangement when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                eVar.c(eVar2, i16, iArr, l6.u.Ltr, iArr2);
            }
            f40.e eVarM0 = kotlin.collections.n.m0(iArr2);
            if (z12) {
                eVarM0 = f40.k.u(eVarM0);
            }
            int first = eVarM0.getFirst();
            int last = eVarM0.getLast();
            int step = eVarM0.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size2 = iArr2[first];
                    k0 k0Var = list.get(f(first, z12, size));
                    if (z12) {
                        size2 = (i16 - size2) - k0Var.getSize();
                    }
                    k0Var.r(size2, i11, i12);
                    arrayList.add(k0Var);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int mainAxisSizeWithSpacings = i15;
            for (int i18 = 0; i18 < size3; i18++) {
                k0 k0Var2 = list2.get(i18);
                mainAxisSizeWithSpacings -= k0Var2.getMainAxisSizeWithSpacings();
                k0Var2.r(mainAxisSizeWithSpacings, i11, i12);
                arrayList.add(k0Var2);
            }
            int size4 = list.size();
            int mainAxisSizeWithSpacings2 = i15;
            for (int i19 = 0; i19 < size4; i19++) {
                k0 k0Var3 = list.get(i19);
                k0Var3.r(mainAxisSizeWithSpacings2, i11, i12);
                arrayList.add(k0Var3);
                mainAxisSizeWithSpacings2 += k0Var3.getMainAxisSizeWithSpacings();
            }
            int size5 = list3.size();
            while (i17 < size5) {
                k0 k0Var4 = list3.get(i17);
                k0Var4.r(mainAxisSizeWithSpacings2, i11, i12);
                arrayList.add(k0Var4);
                mainAxisSizeWithSpacings2 += k0Var4.getMainAxisSizeWithSpacings();
                i17++;
            }
        }
        return arrayList;
    }

    private static final int f(int i11, boolean z11, int i12) {
        return !z11 ? i11 : (i12 - i11) - 1;
    }

    private static final List<k0> g(List<k0> list, l0 l0Var, int i11, int i12, List<Integer> list2) {
        l0 l0Var2;
        l0 l0Var3;
        int iMin = Math.min(((k0) kotlin.collections.u.E0(list)).getIndex() + i12, i11 - 1);
        int index = ((k0) kotlin.collections.u.E0(list)).getIndex() + 1;
        ArrayList arrayList = null;
        if (index <= iMin) {
            int i13 = index;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                l0Var2 = l0Var;
                arrayList.add(l0.f(l0Var2, i13, 0L, 2, null));
                if (i13 == iMin) {
                    break;
                }
                i13++;
                l0Var = l0Var2;
            }
        } else {
            l0Var2 = l0Var;
        }
        if (arrayList != null && ((k0) kotlin.collections.u.E0(arrayList)).getIndex() > iMin) {
            iMin = ((k0) kotlin.collections.u.E0(arrayList)).getIndex();
        }
        int size = list2.size();
        int i14 = 0;
        while (i14 < size) {
            int iIntValue = list2.get(i14).intValue();
            if (iIntValue > iMin) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                l0Var3 = l0Var2;
                arrayList.add(l0.f(l0Var3, iIntValue, 0L, 2, null));
            } else {
                l0Var3 = l0Var2;
            }
            i14++;
            l0Var2 = l0Var3;
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    private static final List<k0> h(int i11, l0 l0Var, int i12, List<Integer> list) {
        l0 l0Var2;
        int iMax = Math.max(0, i11 - i12);
        int i13 = i11 - 1;
        ArrayList arrayList = null;
        if (iMax <= i13) {
            int i14 = i13;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                l0Var2 = l0Var;
                arrayList.add(l0.f(l0Var2, i14, 0L, 2, null));
                if (i14 == iMax) {
                    break;
                }
                i14--;
                l0Var = l0Var2;
            }
        } else {
            l0Var2 = l0Var;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i15 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(l0.f(l0Var2, iIntValue, 0L, 2, null));
                }
                if (i15 < 0) {
                    break;
                }
                size = i15;
            }
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x02b2, code lost:
    
        r48 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final v2.j0 i(int r41, final v2.l0 r42, int r43, int r44, int r45, int r46, int r47, int r48, float r49, long r50, boolean r52, t2.j.m r53, t2.j.e r54, boolean r55, l6.e r56, kotlin.C3633e0<v2.k0> r57, int r58, java.util.List<java.lang.Integer> r59, boolean r60, final boolean r61, f70.o0 r62, final kotlin.InterfaceC3848i2<l30.j0> r63, v4.a3 r64, kotlin.InterfaceC3631d3 r65, z30.q<? super java.lang.Integer, ? super java.lang.Integer, ? super z30.l<? super kotlin.AbstractC2444s1.a, l30.j0>, ? extends kotlin.InterfaceC2458w0> r66) {
        /*
            Method dump skipped, instruction units count: 1181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.i0.i(int, v2.l0, int, int, int, int, int, int, float, long, boolean, t2.j$m, t2.j$e, boolean, l6.e, x2.e0, int, java.util.List, boolean, boolean, f70.o0, z3.i2, v4.a3, x2.d3, z30.q):v2.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 k(l0 l0Var, int i11) {
        return l0.f(l0Var, i11, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(InterfaceC3848i2 interfaceC3848i2, final List list, final List list2, final boolean z11, AbstractC2444s1.a aVar) {
        aVar.n0(new z30.l() { // from class: v2.e0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i0.m(list, list2, z11, (AbstractC2444s1.a) obj);
            }
        });
        C3689r2.a(interfaceC3848i2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(List list, List list2, boolean z11, AbstractC2444s1.a aVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((k0) list.get(i11)).q(aVar, z11);
        }
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            ((k0) list2.get(i12)).q(aVar, z11);
        }
        return l30.j0.f45804a;
    }
}
