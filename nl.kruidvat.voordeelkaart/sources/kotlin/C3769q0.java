package kotlin;

import com.adyen.threeds2.R;
import f2.j0;
import f40.k;
import f70.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3689r2;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC3715y0;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l6.c;
import l6.d;
import l6.e;
import o4.e;
import q2.o;
import q2.p;
import t2.j;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: y2.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0003\u001a\u0085\u0002\u0010-\u001a\u00020,*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2*\u0010(\u001a&\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$\u0012\u0004\u0012\u00020'0#2\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00190)H\u0000¢\u0006\u0004\b-\u0010.\u001aO\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00192\u0006\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002010$H\u0002¢\u0006\u0004\b3\u00104\u001aG\u00106\u001a\b\u0012\u0004\u0012\u0002010\u00192\u0006\u00105\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002010$H\u0002¢\u0006\u0004\b6\u00107\u001aO\u0010;\u001a\u0004\u0018\u0001012\u0006\u00108\u001a\u00020\u00012\f\u00109\u001a\b\u0012\u0004\u0012\u0002010\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b;\u0010<\u001a{\u0010A\u001a\u000201*\u00020\u00002\u0006\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00012\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00190)H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0093\u0001\u0010L\u001a\b\u0012\u0004\u0012\u0002010K*\u00020\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u0002010\u00192\f\u0010D\u001a\b\u0012\u0004\u0012\u0002010\u00192\f\u0010E\u001a\b\u0012\u0004\u0012\u0002010\u00192\u0006\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lx2/y0;", "", "pageCount", "Ly2/k0;", "pagerItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "Ll6/c;", "constraints", "Lp2/y1;", "orientation", "Lo4/e$c;", "verticalAlignment", "Lo4/e$b;", "horizontalAlignment", "", "reverseLayout", "Ll6/o;", "visualPageOffset", "pageAvailableSize", "beyondViewportPageCount", "", "pinnedPages", "Lq2/o;", "snapPosition", "Lx2/r2;", "placementScopeInvalidator", "Lf70/o0;", "coroutineScope", "Ll6/e;", "density", "Lkotlin/Function3;", "Lkotlin/Function1;", "Ll5/s1$a;", "Ll30/j0;", "Ll5/w0;", "layout", "Lf2/j0;", "Ll5/s1;", "placeablesCache", "Ly2/t0;", "l", "(Lx2/y0;ILy2/k0;IIIIIIJLp2/y1;Lo4/e$c;Lo4/e$b;ZJIILjava/util/List;Lq2/o;Lz3/i2;Lf70/o0;Ll6/e;Lz30/q;Lf2/j0;)Ly2/t0;", "currentLastPage", "pagesCount", "Ly2/m;", "getAndMeasure", "i", "(IIILjava/util/List;Lz30/l;)Ljava/util/List;", "currentFirstPage", "j", "(IILjava/util/List;Lz30/l;)Ljava/util/List;", "viewportSize", "visiblePagesInfo", "itemSize", "f", "(ILjava/util/List;IIILq2/o;I)Ly2/m;", "index", "childConstraints", "Ll6/u;", "layoutDirection", "k", "(Lx2/y0;IJLy2/k0;JLp2/y1;Lo4/e$b;Lo4/e$c;Ll6/u;ZILf2/j0;)Ly2/m;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "", "g", "(Lx2/y0;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILp2/y1;ZLl6/e;II)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3769q0 {
    private static final C3758m f(int i11, List<C3758m> list, int i12, int i13, int i14, o oVar, int i15) {
        C3758m c3758m;
        if (list.isEmpty()) {
            c3758m = null;
        } else {
            C3758m c3758m2 = list.get(0);
            C3758m c3758m3 = c3758m2;
            float f11 = -Math.abs(p.a(i11, i12, i13, i14, c3758m3.getOffset(), c3758m3.getIndex(), oVar, i15));
            int iP = u.p(list);
            if (1 <= iP) {
                int i16 = 1;
                while (true) {
                    C3758m c3758m4 = list.get(i16);
                    C3758m c3758m5 = c3758m4;
                    float f12 = -Math.abs(p.a(i11, i12, i13, i14, c3758m5.getOffset(), c3758m5.getIndex(), oVar, i15));
                    if (Float.compare(f11, f12) < 0) {
                        f11 = f12;
                        c3758m2 = c3758m4;
                    }
                    if (i16 == iP) {
                        break;
                    }
                    i16++;
                }
            }
            c3758m = c3758m2;
        }
        return c3758m;
    }

    private static final List<C3758m> g(InterfaceC3715y0 interfaceC3715y0, List<C3758m> list, List<C3758m> list2, List<C3758m> list3, int i11, int i12, int i13, int i14, int i15, EnumC2622y1 enumC2622y1, boolean z11, e eVar, int i16, int i17) {
        int i18 = i15;
        int i19 = i17 + i16;
        int i21 = enumC2622y1 == EnumC2622y1.Vertical ? i12 : i11;
        int i22 = 0;
        boolean z12 = i13 < Math.min(i21, i14);
        if (z12) {
            if (!(i18 == 0)) {
                s2.e.c("non-zero pagesScrollOffset=" + i18);
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (z12) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                s2.e.a("No extra pages");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i22 < size) {
                iArr[i22] = i17;
                i22++;
            }
            int[] iArr2 = new int[size];
            j.f fVarC = j.a.f70631a.c(interfaceC3715y0.I1(i16));
            if (enumC2622y1 == EnumC2622y1.Vertical) {
                fVarC.b(eVar, i21, iArr, iArr2);
            } else {
                fVarC.c(eVar, i21, iArr, l6.u.Ltr, iArr2);
            }
            f40.e eVarM0 = n.m0(iArr2);
            if (z11) {
                eVarM0 = k.u(eVarM0);
            }
            int first = eVarM0.getFirst();
            int last = eVarM0.getLast();
            int step = eVarM0.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size2 = iArr2[first];
                    C3758m c3758m = list.get(h(first, z11, size));
                    if (z11) {
                        size2 = (i21 - size2) - c3758m.getSize();
                    }
                    c3758m.h(size2, i11, i12);
                    arrayList.add(c3758m);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int i23 = i18;
            for (int i24 = 0; i24 < size3; i24++) {
                C3758m c3758m2 = list2.get(i24);
                i23 -= i19;
                c3758m2.h(i23, i11, i12);
                arrayList.add(c3758m2);
            }
            int size4 = list.size();
            for (int i25 = 0; i25 < size4; i25++) {
                C3758m c3758m3 = list.get(i25);
                c3758m3.h(i18, i11, i12);
                arrayList.add(c3758m3);
                i18 += i19;
            }
            int size5 = list3.size();
            while (i22 < size5) {
                C3758m c3758m4 = list3.get(i22);
                c3758m4.h(i18, i11, i12);
                arrayList.add(c3758m4);
                i18 += i19;
                i22++;
            }
        }
        return arrayList;
    }

    private static final int h(int i11, boolean z11, int i12) {
        return !z11 ? i11 : (i12 - i11) - 1;
    }

    private static final List<C3758m> i(int i11, int i12, int i13, List<Integer> list, l<? super Integer, C3758m> lVar) {
        int iMin = Math.min(i13, (i12 - i11) - 1) + i11;
        int i14 = i11 + 1;
        ArrayList arrayList = null;
        if (i14 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.invoke(Integer.valueOf(i14)));
                if (i14 == iMin) {
                    break;
                }
                i14++;
            }
        }
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            int iIntValue = list.get(i15).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i12) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? u.n() : arrayList;
    }

    private static final List<C3758m> j(int i11, int i12, List<Integer> list, l<? super Integer, C3758m> lVar) {
        int iMax = Math.max(0, i11 - i12);
        int i13 = i11 - 1;
        ArrayList arrayList = null;
        if (iMax <= i13) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.invoke(Integer.valueOf(i13)));
                if (i13 == iMax) {
                    break;
                }
                i13--;
            }
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iIntValue = list.get(i14).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? u.n() : arrayList;
    }

    private static final C3758m k(InterfaceC3715y0 interfaceC3715y0, int i11, long j11, C3753k0 c3753k0, long j12, EnumC2622y1 enumC2622y1, e.b bVar, e.c cVar, l6.u uVar, boolean z11, int i12, j0<List<AbstractC2444s1>> j0Var) {
        List<AbstractC2444s1> list;
        Object objD = c3753k0.d(i11);
        List<AbstractC2444s1> listB = j0Var.b(i11);
        if (listB != null) {
            list = listB;
        } else {
            List<InterfaceC2451u0> listA2 = interfaceC3715y0.a2(i11);
            int size = listA2.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i13 = 0; i13 < size; i13++) {
                arrayList.add(listA2.get(i13).n0(j11));
            }
            j0Var.r(i11, arrayList);
            list = arrayList;
        }
        return new C3758m(i11, i12, list, j12, objD, enumC2622y1, bVar, cVar, uVar, z11, null);
    }

    public static final C3775t0 l(final InterfaceC3715y0 interfaceC3715y0, int i11, final C3753k0 c3753k0, int i12, int i13, int i14, int i15, int i16, int i17, long j11, final EnumC2622y1 enumC2622y1, final e.c cVar, final e.b bVar, final boolean z11, final long j12, final int i18, int i19, List<Integer> list, o oVar, final InterfaceC3848i2<l30.j0> interfaceC3848i2, o0 o0Var, l6.e eVar, q<? super Integer, ? super Integer, ? super l<? super AbstractC2444s1.a, l30.j0>, ? extends InterfaceC2458w0> qVar, final j0<List<AbstractC2444s1>> j0Var) {
        int i21;
        boolean z12;
        int iMax;
        int i22;
        int i23;
        int i24;
        C3758m c3758m;
        List<C3758m> list2;
        List arrayList;
        List arrayList2;
        int i25;
        if (!(i13 >= 0)) {
            s2.e.a("negative beforeContentPadding");
        }
        if (!(i14 >= 0)) {
            s2.e.a("negative afterContentPadding");
        }
        int iF = k.f(i18 + i15, 0);
        int iJ = k.j(i19, i11);
        EnumC2622y1 enumC2622y12 = EnumC2622y1.Vertical;
        final long jB = d.b(0, enumC2622y1 == enumC2622y12 ? c.l(j11) : i18, 0, enumC2622y1 != enumC2622y12 ? c.k(j11) : i18, 5, null);
        if (i11 <= 0) {
            return new C3775t0(u.n(), i18, i15, i14, enumC2622y1, -i13, i12 + i14, false, iJ, null, null, 0.0f, 0, false, oVar, qVar.invoke(Integer.valueOf(c.n(j11)), Integer.valueOf(c.m(j11)), new l() { // from class: y2.m0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3769q0.q((AbstractC2444s1.a) obj);
                }
            }), false, null, null, o0Var, eVar, jB, 393216, null);
        }
        int i26 = iJ;
        int i27 = i16;
        int i28 = i17;
        while (i27 > 0 && i28 > 0) {
            i27--;
            i28 -= iF;
        }
        int i29 = i28 * (-1);
        if (i27 >= i11) {
            i27 = i11 - 1;
            i29 = 0;
        }
        m mVar = new m();
        int i31 = -i13;
        int i32 = (i15 < 0 ? i15 : 0) + i31;
        int i33 = i29 + i32;
        int iMax2 = 0;
        while (i33 < 0 && i27 > 0) {
            int i34 = i27 - 1;
            C3758m c3758mK = k(interfaceC3715y0, i34, jB, c3753k0, j12, enumC2622y1, bVar, cVar, interfaceC3715y0.getLayoutDirection(), z11, i18, j0Var);
            mVar.add(0, c3758mK);
            iMax2 = Math.max(iMax2, c3758mK.getCrossAxisSize());
            i33 += iF;
            i27 = i34;
        }
        if (i33 < i32) {
            i33 = i32;
        }
        int i35 = i33 - i32;
        int i36 = i12 + i14;
        int i37 = i27;
        int iF2 = k.f(i36, 0);
        int i38 = -i35;
        int i39 = i37;
        int i41 = 0;
        boolean z13 = false;
        while (i41 < mVar.size()) {
            if (i38 >= iF2) {
                mVar.remove(i41);
                l30.j0 j0Var2 = l30.j0.f45804a;
                z13 = true;
            } else {
                i39++;
                i38 += iF;
                i41++;
            }
        }
        int i42 = i35;
        int i43 = i39;
        boolean z14 = z13;
        while (i43 < i11 && (i38 < iF2 || i38 <= 0 || mVar.isEmpty())) {
            int i44 = iF2;
            int i45 = i43;
            int iMax3 = iMax2;
            C3758m c3758mK2 = k(interfaceC3715y0, i45, jB, c3753k0, j12, enumC2622y1, bVar, cVar, interfaceC3715y0.getLayoutDirection(), z11, i18, j0Var);
            int i46 = i42;
            int i47 = i11 - 1;
            i38 += i45 == i47 ? i18 : iF;
            if (i38 > i32 || i45 == i47) {
                iMax3 = Math.max(iMax3, c3758mK2.getCrossAxisSize());
                mVar.add(c3758mK2);
                i25 = i37;
                i42 = i46;
            } else {
                i25 = i45 + 1;
                i42 = i46 - iF;
                l30.j0 j0Var3 = l30.j0.f45804a;
                z14 = true;
            }
            iMax2 = iMax3;
            i43 = i45 + 1;
            i37 = i25;
            iF2 = i44;
        }
        int i48 = iMax2;
        int i49 = i43;
        int i51 = i42;
        if (i38 < i12) {
            int i52 = i12 - i38;
            i22 = i51 - i52;
            i38 += i52;
            iMax = i48;
            i23 = i37;
            while (i22 < i13 && i23 > 0) {
                int i53 = i23 - 1;
                C3758m c3758mK3 = k(interfaceC3715y0, i53, jB, c3753k0, j12, enumC2622y1, bVar, cVar, interfaceC3715y0.getLayoutDirection(), z11, i18, j0Var);
                mVar.add(0, c3758mK3);
                iMax = Math.max(iMax, c3758mK3.getCrossAxisSize());
                i22 += iF;
                i49 = i49;
                i23 = i53;
            }
            i21 = i49;
            z12 = false;
            if (i22 < 0) {
                i38 += i22;
                i22 = 0;
            }
        } else {
            i21 = i49;
            z12 = false;
            iMax = i48;
            i22 = i51;
            i23 = i37;
        }
        if (!(i22 >= 0 ? true : z12)) {
            s2.e.a("invalid currentFirstPageScrollOffset");
        }
        int i54 = iMax;
        int i55 = -i22;
        C3758m c3758m2 = (C3758m) mVar.first();
        if (i13 > 0 || i15 < 0) {
            int size = mVar.size();
            i24 = i55;
            int i56 = 0;
            while (i56 < size && i22 != 0 && iF <= i22 && i56 != u.p(mVar)) {
                i22 -= iF;
                i56++;
                c3758m2 = (C3758m) mVar.get(i56);
            }
        } else {
            i24 = i55;
        }
        int i57 = i22;
        C3758m c3758m3 = c3758m2;
        List<C3758m> listJ = j(i23, i26, list, new l() { // from class: y2.n0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3769q0.m(interfaceC3715y0, jB, c3753k0, j12, enumC2622y1, bVar, cVar, z11, i18, j0Var, ((Integer) obj).intValue());
            }
        });
        int size2 = listJ.size();
        int iMax4 = i54;
        int i58 = 0;
        while (i58 < size2) {
            iMax4 = Math.max(iMax4, listJ.get(i58).getCrossAxisSize());
            i58++;
            listJ = listJ;
        }
        List<C3758m> list3 = listJ;
        List<C3758m> listI = i(((C3758m) mVar.last()).getIndex(), i11, i26, list, new l() { // from class: y2.o0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3769q0.n(interfaceC3715y0, jB, c3753k0, j12, enumC2622y1, bVar, cVar, z11, i18, j0Var, ((Integer) obj).intValue());
            }
        });
        int size3 = listI.size();
        int i59 = 0;
        while (i59 < size3) {
            iMax4 = Math.max(iMax4, listI.get(i59).getCrossAxisSize());
            i59++;
            i26 = i26;
        }
        int i61 = i26;
        boolean z15 = s.e(c3758m3, mVar.first()) && list3.isEmpty() && listI.isEmpty();
        EnumC2622y1 enumC2622y13 = EnumC2622y1.Vertical;
        int iG = d.g(j11, enumC2622y1 == enumC2622y13 ? iMax4 : i38);
        if (enumC2622y1 == enumC2622y13) {
            iMax4 = i38;
        }
        int iF3 = d.f(j11, iMax4);
        int i62 = iF;
        int i63 = i21;
        int i64 = i38;
        final List<C3758m> listG = g(interfaceC3715y0, mVar, list3, listI, iG, iF3, i64, i12, i24, enumC2622y1, z11, interfaceC3715y0, i15, i18);
        if (z15) {
            c3758m = c3758m3;
            list2 = listG;
        } else {
            ArrayList arrayList3 = new ArrayList(listG.size());
            int size4 = listG.size();
            int i65 = 0;
            while (i65 < size4) {
                C3758m c3758m4 = listG.get(i65);
                C3758m c3758m5 = c3758m4;
                C3758m c3758m6 = c3758m3;
                int i66 = i62;
                if (c3758m5.getIndex() >= ((C3758m) mVar.first()).getIndex() && c3758m5.getIndex() <= ((C3758m) mVar.last()).getIndex()) {
                    arrayList3.add(c3758m4);
                }
                i65++;
                i62 = i66;
                c3758m3 = c3758m6;
            }
            c3758m = c3758m3;
            list2 = arrayList3;
        }
        int i67 = i62;
        if (list3.isEmpty()) {
            arrayList = u.n();
        } else {
            arrayList = new ArrayList(listG.size());
            int size5 = listG.size();
            for (int i68 = 0; i68 < size5; i68++) {
                C3758m c3758m7 = listG.get(i68);
                if (c3758m7.getIndex() < ((C3758m) mVar.first()).getIndex()) {
                    arrayList.add(c3758m7);
                }
            }
        }
        List list4 = arrayList;
        if (listI.isEmpty()) {
            arrayList2 = u.n();
        } else {
            arrayList2 = new ArrayList(listG.size());
            int size6 = listG.size();
            for (int i69 = 0; i69 < size6; i69++) {
                C3758m c3758m8 = listG.get(i69);
                if (c3758m8.getIndex() > ((C3758m) mVar.last()).getIndex()) {
                    arrayList2.add(c3758m8);
                }
            }
        }
        List list5 = arrayList2;
        C3758m c3758mF = f(i12 + i13 + i14, list2, i13, i14, i18, oVar, i11);
        return new C3775t0(list2, i18, i15, i14, enumC2622y1, i31, i36, z11, i61, c3758m, c3758mF, i67 == 0 ? 0.0f : k.m((oVar.a(r0, i18, i13, i14, c3758mF != null ? c3758mF.getIndex() : 0, i11) - (c3758mF != null ? c3758mF.getOffset() : 0)) / i67, -0.5f, 0.5f), i57, i63 < i11 || i64 > i12, oVar, qVar.invoke(Integer.valueOf(iG), Integer.valueOf(iF3), new l() { // from class: y2.p0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3769q0.o(interfaceC3848i2, listG, (AbstractC2444s1.a) obj);
            }
        }), z14, list4, list5, o0Var, eVar, jB, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3758m m(InterfaceC3715y0 interfaceC3715y0, long j11, C3753k0 c3753k0, long j12, EnumC2622y1 enumC2622y1, e.b bVar, e.c cVar, boolean z11, int i11, j0 j0Var, int i12) {
        return k(interfaceC3715y0, i12, j11, c3753k0, j12, enumC2622y1, bVar, cVar, interfaceC3715y0.getLayoutDirection(), z11, i11, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3758m n(InterfaceC3715y0 interfaceC3715y0, long j11, C3753k0 c3753k0, long j12, EnumC2622y1 enumC2622y1, e.b bVar, e.c cVar, boolean z11, int i11, j0 j0Var, int i12) {
        return k(interfaceC3715y0, i12, j11, c3753k0, j12, enumC2622y1, bVar, cVar, interfaceC3715y0.getLayoutDirection(), z11, i11, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(InterfaceC3848i2 interfaceC3848i2, final List list, AbstractC2444s1.a aVar) {
        aVar.n0(new l() { // from class: y2.l0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3769q0.p(list, (AbstractC2444s1.a) obj);
            }
        });
        C3689r2.a(interfaceC3848i2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(List list, AbstractC2444s1.a aVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C3758m) list.get(i11)).g(aVar);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }
}
