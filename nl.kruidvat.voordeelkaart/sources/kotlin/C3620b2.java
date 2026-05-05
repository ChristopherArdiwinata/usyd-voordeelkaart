package kotlin;

import com.adyen.threeds2.R;
import f2.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import z30.l;

/* JADX INFO: renamed from: x2.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u001a\u007f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0015\u001a\u00020\u0003*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lx2/a1;", "T", "Lx2/d3;", "", "firstVisibleItemIndex", "lastVisibleItemIndex", "", "positionedItems", "Lf2/o;", "stickyItems", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "Lkotlin/Function1;", "getAndMeasure", "", "b", "(Lx2/d3;IILjava/util/List;Lf2/o;IIIILz30/l;)Ljava/util/List;", "c", "(Lx2/a1;)I", "mainAxisOffset", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3620b2 {
    public static final <T extends InterfaceC3614a1> List<T> b(InterfaceC3631d3 interfaceC3631d3, int i11, int i12, List<T> list, o oVar, int i13, int i14, int i15, int i16, l<? super Integer, ? extends T> lVar) {
        InterfaceC3631d3 interfaceC3631d32 = interfaceC3631d3;
        if (interfaceC3631d32 == null || list.isEmpty() || oVar._size == 0) {
            return u.n();
        }
        o oVarB = interfaceC3631d32.b(i11, i12, oVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            T t11 = list.get(i17);
            if (oVar.c(t11.getIndex())) {
                arrayList2.add(t11);
            }
        }
        int[] iArr = oVarB.content;
        int i18 = oVarB._size;
        int i19 = 0;
        while (i19 < i18) {
            int i21 = iArr[i19];
            Iterator<T> it = list.iterator();
            int i22 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i22 = -1;
                    break;
                }
                if (it.next().getIndex() == i21) {
                    break;
                }
                i22++;
            }
            T tInvoke = i22 == -1 ? lVar.invoke(Integer.valueOf(i21)) : list.remove(i22);
            ArrayList arrayList3 = arrayList2;
            T t12 = tInvoke;
            int iA = interfaceC3631d32.a(arrayList3, i21, tInvoke.j(), i22 == -1 ? Integer.MIN_VALUE : c(tInvoke), i13, i14, i15, i16);
            t12.e(true);
            t12.i(iA, 0, i15, i16);
            arrayList.add(t12);
            i19++;
            interfaceC3631d32 = interfaceC3631d3;
            arrayList2 = arrayList3;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(InterfaceC3614a1 interfaceC3614a1) {
        long jL = interfaceC3614a1.l(0);
        return interfaceC3614a1.g() ? l6.o.j(jL) : l6.o.i(jL);
    }
}
