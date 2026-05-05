package w2;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3689r2;
import kotlin.InterfaceC3848i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import t2.j;

/* JADX INFO: compiled from: LazyGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aÙ\u0002\u00105\u001a\u0002042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2$\u0010+\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0*0\u001d0)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000)2\b\u0010.\u001a\u0004\u0018\u00010-2*\u00103\u001a&\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010)\u0012\u0004\u0012\u0002020/H\u0000¢\u0006\u0004\b5\u00106\u001aM\u0010;\u001a\b\u0012\u0004\u0012\u0002080\u001d2\u0006\u00107\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00102\f\u00109\u001a\b\u0012\u0004\u0012\u0002080\u001d2\b\u0010:\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0093\u0001\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0E2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002080\u001d2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bF\u0010G\u001a-\u0010K\u001a\u000201\"\u0004\b\u0000\u0010H*\b\u0012\u0004\u0012\u00028\u00000E2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000IH\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"", "itemsCount", "Lw2/s0;", "measuredLineProvider", "Lw2/q0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "", "scrollToBeConsumed", "Ll6/c;", "constraints", "", "isVertical", "Lt2/j$m;", "verticalArrangement", "Lt2/j$e;", "horizontalArrangement", "reverseLayout", "Ll6/e;", "density", "Lx2/e0;", "Lw2/p0;", "itemAnimator", "slotsPerLine", "", "pinnedItems", "isInLookaheadScope", "isLookingAhead", "Lw2/h0;", "approachLayoutInfo", "Lf70/o0;", "coroutineScope", "Lx2/r2;", "placementScopeInvalidator", "Lv4/a3;", "graphicsContext", "Lkotlin/Function1;", "Ll30/s;", "prefetchInfoRetriever", "lineIndexProvider", "Lx2/d3;", "stickyItemsScrollBehavior", "Lkotlin/Function3;", "Ll5/s1$a;", "Ll30/j0;", "Ll5/w0;", "layout", "Lw2/o0;", "i", "(ILw2/s0;Lw2/q0;IIIIIIFJZLt2/j$m;Lt2/j$e;ZLl6/e;Lx2/e0;ILjava/util/List;ZZLw2/h0;Lf70/o0;Lz3/i2;Lv4/a3;Lz30/l;Lz30/l;Lx2/d3;Lz30/q;)Lw2/o0;", "lastVisibleItemIndex", "Lw2/r0;", "visibleLines", "lastApproachLayoutInfo", "h", "(IILw2/s0;ZLjava/util/List;Lw2/h0;)Ljava/util/List;", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "", "f", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLt2/j$m;Lt2/j$e;ZLl6/e;)Ljava/util/List;", "T", "", "arr", "e", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {
    private static final <T> void e(List<T> list, T[] tArr) {
        for (T t11 : tArr) {
            list.add(t11);
        }
    }

    private static final List<p0> f(List<r0> list, List<p0> list2, List<p0> list3, int i11, int i12, int i13, int i14, int i15, boolean z11, j.m mVar, j.e eVar, boolean z12, l6.e eVar2) {
        int i16 = z11 ? i12 : i11;
        boolean z13 = i13 < Math.min(i16, i14);
        if (z13) {
            if (!(i15 == 0)) {
                s2.e.c("non-zero firstLineScrollOffset");
            }
        }
        int size = list.size();
        int length = 0;
        for (int i17 = 0; i17 < size; i17++) {
            length += list.get(i17).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (z13) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                s2.e.a("no items");
            }
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i18 = 0; i18 < size2; i18++) {
                iArr[i18] = list.get(g(i18, z12, size2)).getMainAxisSize();
            }
            int[] iArr2 = new int[size2];
            if (z11) {
                if (mVar == null) {
                    s2.e.b("null verticalArrangement");
                    throw new KotlinNothingValueException();
                }
                mVar.b(eVar2, i16, iArr, iArr2);
            } else {
                if (eVar == null) {
                    s2.e.b("null horizontalArrangement");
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
                    int mainAxisSize = iArr2[first];
                    r0 r0Var = list.get(g(first, z12, size2));
                    if (z12) {
                        mainAxisSize = (i16 - mainAxisSize) - r0Var.getMainAxisSize();
                    }
                    e(arrayList, r0Var.f(mainAxisSize, i11, i12));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size() - 1;
            if (size3 >= 0) {
                int mainAxisSizeWithSpacings = i15;
                while (true) {
                    int i19 = size3 - 1;
                    p0 p0Var = list2.get(size3);
                    mainAxisSizeWithSpacings -= p0Var.getMainAxisSizeWithSpacings();
                    p0Var.i(mainAxisSizeWithSpacings, 0, i11, i12);
                    arrayList.add(p0Var);
                    if (i19 < 0) {
                        break;
                    }
                    size3 = i19;
                }
            }
            int size4 = list.size();
            int mainAxisSizeWithSpacings2 = i15;
            for (int i21 = 0; i21 < size4; i21++) {
                r0 r0Var2 = list.get(i21);
                e(arrayList, r0Var2.f(mainAxisSizeWithSpacings2, i11, i12));
                mainAxisSizeWithSpacings2 += r0Var2.getMainAxisSizeWithSpacings();
            }
            int size5 = list3.size();
            for (int i22 = 0; i22 < size5; i22++) {
                p0 p0Var2 = list3.get(i22);
                p0Var2.i(mainAxisSizeWithSpacings2, 0, i11, i12);
                arrayList.add(p0Var2);
                mainAxisSizeWithSpacings2 += p0Var2.getMainAxisSizeWithSpacings();
            }
        }
        return arrayList;
    }

    private static final int g(int i11, boolean z11, int i12) {
        return !z11 ? i11 : (i12 - i11) - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8 A[LOOP:1: B:25:0x0070->B:39:0x00a8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab A[EDGE_INSN: B:49:0x00ab->B:40:0x00ab BREAK  A[LOOP:1: B:25:0x0070->B:39:0x00a8], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.List<w2.r0> h(int r6, int r7, w2.s0 r8, boolean r9, java.util.List<w2.r0> r10, w2.h0 r11) {
        /*
            r0 = 0
            if (r9 == 0) goto Lab
            if (r11 == 0) goto Lab
            java.util.List r9 = r11.k()
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto Lab
            java.util.List r9 = r11.k()
            int r1 = r9.size()
            int r1 = r1 + (-1)
        L19:
            r2 = -1
            if (r2 >= r1) goto L42
            java.lang.Object r2 = r9.get(r1)
            w2.q r2 = (w2.q) r2
            int r2 = r2.getIndex()
            if (r2 <= r6) goto L3f
            if (r1 == 0) goto L38
            int r2 = r1 + (-1)
            java.lang.Object r2 = r9.get(r2)
            w2.q r2 = (w2.q) r2
            int r2 = r2.getIndex()
            if (r2 > r6) goto L3f
        L38:
            java.lang.Object r6 = r9.get(r1)
            w2.q r6 = (w2.q) r6
            goto L43
        L3f:
            int r1 = r1 + (-1)
            goto L19
        L42:
            r6 = r0
        L43:
            java.util.List r9 = r11.k()
            java.lang.Object r9 = kotlin.collections.u.E0(r9)
            w2.q r9 = (w2.q) r9
            java.lang.Object r10 = kotlin.collections.u.G0(r10)
            w2.r0 r10 = (w2.r0) r10
            r11 = 0
            if (r10 == 0) goto L5d
            int r10 = r10.getIndex()
            int r10 = r10 + 1
            goto L5e
        L5d:
            r10 = r11
        L5e:
            if (r6 == 0) goto Lab
            int r6 = r6.getIndex()
            int r9 = r9.getIndex()
            int r7 = r7 + (-1)
            int r7 = java.lang.Math.min(r9, r7)
            if (r6 > r7) goto Lab
        L70:
            if (r0 == 0) goto L96
            int r9 = r0.size()
            r1 = r11
        L77:
            if (r1 >= r9) goto L96
            java.lang.Object r2 = r0.get(r1)
            w2.r0 r2 = (w2.r0) r2
            w2.p0[] r2 = r2.getItems()
            int r3 = r2.length
            r4 = r11
        L85:
            if (r4 >= r3) goto L93
            r5 = r2[r4]
            int r5 = r5.getIndex()
            if (r5 != r6) goto L90
            goto La6
        L90:
            int r4 = r4 + 1
            goto L85
        L93:
            int r1 = r1 + 1
            goto L77
        L96:
            if (r0 != 0) goto L9d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L9d:
            w2.r0 r9 = r8.c(r10)
            int r10 = r10 + 1
            r0.add(r9)
        La6:
            if (r6 == r7) goto Lab
            int r6 = r6 + 1
            goto L70
        Lab:
            if (r0 != 0) goto Lb2
            java.util.List r6 = kotlin.collections.u.n()
            return r6
        Lb2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.n0.h(int, int, w2.s0, boolean, java.util.List, w2.h0):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0412  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final w2.o0 i(int r56, final w2.s0 r57, final w2.q0 r58, int r59, int r60, int r61, int r62, int r63, int r64, float r65, long r66, boolean r68, t2.j.m r69, t2.j.e r70, boolean r71, l6.e r72, kotlin.C3633e0<w2.p0> r73, int r74, java.util.List<java.lang.Integer> r75, boolean r76, final boolean r77, w2.h0 r78, f70.o0 r79, final kotlin.InterfaceC3848i2<l30.j0> r80, v4.a3 r81, z30.l<? super java.lang.Integer, ? extends java.util.List<l30.s<java.lang.Integer, l6.c>>> r82, z30.l<? super java.lang.Integer, java.lang.Integer> r83, kotlin.InterfaceC3631d3 r84, z30.q<? super java.lang.Integer, ? super java.lang.Integer, ? super z30.l<? super kotlin.AbstractC2444s1.a, l30.j0>, ? extends kotlin.InterfaceC2458w0> r85) {
        /*
            Method dump skipped, instruction units count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.n0.i(int, w2.s0, w2.q0, int, int, int, int, int, int, float, long, boolean, t2.j$m, t2.j$e, boolean, l6.e, x2.e0, int, java.util.List, boolean, boolean, w2.h0, f70.o0, z3.i2, v4.a3, z30.l, z30.l, x2.d3, z30.q):w2.o0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(AbstractC2444s1.a aVar) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 k(s0 s0Var, q0 q0Var, int i11) {
        int iE = s0Var.e(i11);
        return q0Var.a(i11, 0, iE, s0Var.a(0, iE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(InterfaceC3848i2 interfaceC3848i2, final List list, final List list2, final boolean z11, AbstractC2444s1.a aVar) {
        aVar.n0(new z30.l() { // from class: w2.j0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n0.m(list, list2, z11, (AbstractC2444s1.a) obj);
            }
        });
        C3689r2.a(interfaceC3848i2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(List list, List list2, boolean z11, AbstractC2444s1.a aVar) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((p0) list.get(i11)).t(aVar, z11);
        }
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            ((p0) list2.get(i12)).t(aVar, z11);
        }
        return l30.j0.f45804a;
    }
}
