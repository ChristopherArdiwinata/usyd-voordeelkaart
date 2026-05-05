package w2;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2555i1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n2.h2;
import t2.h3;
import t2.j;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lw2/b;", "columns", "Lo4/m;", "modifier", "Lw2/i1;", "state", "Lt2/h3;", "contentPadding", "", "reverseLayout", "Lt2/j$m;", "verticalArrangement", "Lt2/j$e;", "horizontalArrangement", "Lp2/i1;", "flingBehavior", "userScrollEnabled", "Ln2/h2;", "overscrollEffect", "Lkotlin/Function1;", "Lw2/x0;", "Ll30/j0;", "content", "c", "(Lw2/b;Lo4/m;Lw2/i1;Lt2/h3;ZLt2/j$m;Lt2/j$e;Lp2/i1;ZLn2/h2;Lz30/l;Lz3/q;III)V", "Lw2/a1;", "g", "(Lw2/b;Lt2/j$e;Lz3/q;I)Lw2/a1;", "", "gridSize", "slotCount", "spacing", "", "f", "(III)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final w2.b r31, o4.m r32, w2.i1 r33, t2.h3 r34, boolean r35, t2.j.m r36, t2.j.e r37, kotlin.InterfaceC2555i1 r38, boolean r39, n2.h2 r40, final z30.l<? super w2.x0, l30.j0> r41, kotlin.InterfaceC3901q r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.i.c(w2.b, o4.m, w2.i1, t2.h3, boolean, t2.j$m, t2.j$e, p2.i1, boolean, n2.h2, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(b bVar, o4.m mVar, i1 i1Var, h3 h3Var, boolean z11, j.m mVar2, j.e eVar, InterfaceC2555i1 interfaceC2555i1, boolean z12, h2 h2Var, z30.l lVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c(bVar, mVar, i1Var, h3Var, z11, mVar2, eVar, interfaceC2555i1, z12, h2Var, lVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> f(int i11, int i12, int i13) {
        int i14 = i11 - (i13 * (i12 - 1));
        int i15 = i14 / i12;
        int i16 = i14 % i12;
        ArrayList arrayList = new ArrayList(i12);
        int i17 = 0;
        while (i17 < i12) {
            arrayList.add(Integer.valueOf((i17 < i16 ? 1 : 0) + i15));
            i17++;
        }
        return arrayList;
    }

    private static final a1 g(final b bVar, final j.e eVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-76500289, i11, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:221)");
        }
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(bVar)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(eVar)) || (i11 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new d(new z30.p() { // from class: w2.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.h(bVar, eVar, (l6.e) obj, (l6.c) obj2);
                }
            });
            interfaceC3901q.w(objE);
        }
        a1 a1Var = (a1) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return a1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0 h(b bVar, j.e eVar, l6.e eVar2, l6.c cVar) {
        if (!(l6.c.l(cVar.getValue()) != Integer.MAX_VALUE)) {
            s2.e.a("LazyVerticalGrid's width should be bound by parent.");
        }
        int iL = l6.c.l(cVar.getValue());
        int[] iArrJ1 = kotlin.collections.u.j1(bVar.a(eVar2, iL, eVar2.O0(eVar.getSpacing())));
        int[] iArr = new int[iArrJ1.length];
        eVar.c(eVar2, iL, iArrJ1, l6.u.Ltr, iArr);
        return new z0(iArrJ1, iArr);
    }
}
