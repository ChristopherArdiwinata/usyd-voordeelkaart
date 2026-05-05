package u5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsSort.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aO\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00000\tj\b\u0012\u0004\u0012\u00020\u0000`\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u001b\u001a\u00020\u00022:\u0010\u0019\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u00160\tj\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u0016`\n2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00000\u001ej\b\u0012\u0004\u0012\u00020\u0000`\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006'"}, d2 = {"Lu5/x;", "Lkotlin/Function1;", "", "isVisible", "isFocusableContainer", "", "listToSort", "f", "(Lu5/x;Lz30/l;Lz30/l;Ljava/util/List;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "geometryList", "Lf2/j0;", "containerMapToChildren", "Ll30/j0;", "b", "(Lu5/x;Ljava/util/ArrayList;Lz30/l;Lz30/l;Lf2/j0;)V", "parentListToSort", "Lf2/q;", "containerChildrenMapping", "d", "(Lu5/x;Ljava/util/List;Lz30/l;Lf2/q;)Ljava/util/List;", "Ll30/s;", "Lu4/g;", "", "rowGroupings", "node", "c", "(Ljava/util/ArrayList;Lu5/x;)Z", "", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "a", "[Ljava/util/Comparator;", "semanticComparators", "Lkotlin/Function2;", "", "Lz30/p;", "UnmergedConfigComparator", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<x>[] f75199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.p<x, x, Integer> f75200b;

    /* JADX INFO: compiled from: SemanticsSort.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0004"}, d2 = {"Lu5/x;", "a", "b", "", "(Lu5/x;Lu5/x;)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.p<x, x, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f75201b = new a();

        /* JADX INFO: renamed from: u5.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SemanticsSort.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C1125a extends kotlin.jvm.internal.u implements z30.a<Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C1125a f75202b = new C1125a();

            C1125a() {
                super(0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* JADX INFO: compiled from: SemanticsSort.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.jvm.internal.u implements z30.a<Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f75203b = new b();

            b() {
                super(0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(x xVar, x xVar2) {
            q unmergedConfig = xVar.getUnmergedConfig();
            d0 d0Var = d0.f75112a;
            return Integer.valueOf(Float.compare(((Number) unmergedConfig.l(d0Var.O(), C1125a.f75202b)).floatValue(), ((Number) xVar2.getUnmergedConfig().l(d0Var.O(), b.f75203b)).floatValue()));
        }
    }

    /* JADX INFO: compiled from: SemanticsSort.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f75204b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "K", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f75205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f75206b;

        public c(Comparator comparator, Comparator comparator2) {
            this.f75205a = comparator;
            this.f75206b = comparator2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f75205a.compare(t11, t12);
            return iCompare != 0 ? iCompare : this.f75206b.compare(((x) t11).getLayoutNode(), ((x) t12).getLayoutNode());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f75207a;

        public d(Comparator comparator) {
            this.f75207a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iCompare = this.f75207a.compare(t11, t12);
            return iCompare != 0 ? iCompare : o30.a.e(Integer.valueOf(((x) t11).getId()), Integer.valueOf(((x) t12).getId()));
        }
    }

    static {
        Comparator<x>[] comparatorArr = new Comparator[2];
        int i11 = 0;
        while (i11 < 2) {
            comparatorArr[i11] = new d(new c(i11 == 0 ? m.f75198a : j.f75180a, n5.j0.INSTANCE.b()));
            i11++;
        }
        f75199a = comparatorArr;
        f75200b = a.f75201b;
    }

    private static final void b(x xVar, ArrayList<x> arrayList, z30.l<? super x, Boolean> lVar, z30.l<? super x, Boolean> lVar2, f2.j0<List<x>> j0Var) {
        boolean zBooleanValue = ((Boolean) xVar.getUnmergedConfig().l(d0.f75112a.x(), b.f75204b)).booleanValue();
        if ((zBooleanValue || lVar2.invoke(xVar).booleanValue()) && lVar.invoke(xVar).booleanValue()) {
            arrayList.add(xVar);
        }
        if (zBooleanValue) {
            j0Var.r(xVar.getId(), f(xVar, lVar, lVar2, xVar.m()));
            return;
        }
        List<x> listM = xVar.m();
        int size = listM.size();
        for (int i11 = 0; i11 < size; i11++) {
            b(listM.get(i11), arrayList, lVar, lVar2, j0Var);
        }
    }

    private static final boolean c(ArrayList<l30.s<u4.g, List<x>>> arrayList, x xVar) {
        float top = xVar.l().getTop();
        float bottom = xVar.l().getBottom();
        boolean z11 = top >= bottom;
        int iP = kotlin.collections.u.p(arrayList);
        if (iP >= 0) {
            int i11 = 0;
            while (true) {
                u4.g gVarC = arrayList.get(i11).c();
                boolean z12 = gVarC.getTop() >= gVarC.getBottom();
                if (!z11 && !z12 && Math.max(top, gVarC.getTop()) < Math.min(bottom, gVarC.getBottom())) {
                    arrayList.set(i11, new l30.s<>(gVarC.m(0.0f, top, Float.POSITIVE_INFINITY, bottom), arrayList.get(i11).d()));
                    arrayList.get(i11).d().add(xVar);
                    return true;
                }
                if (i11 == iP) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public static final List<x> d(x xVar, List<x> list, z30.l<? super x, Boolean> lVar, f2.q<List<x>> qVar) {
        int size = 0;
        char c11 = xVar.r().getLayoutDirection() == l6.u.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iP = kotlin.collections.u.p(list);
        if (iP >= 0) {
            int i11 = 0;
            while (true) {
                x xVar2 = list.get(i11);
                if (i11 == 0 || !c(arrayList, xVar2)) {
                    arrayList.add(new l30.s(xVar2.l(), kotlin.collections.u.t(xVar2)));
                }
                if (i11 == iP) {
                    break;
                }
                i11++;
            }
        }
        kotlin.collections.u.C(arrayList, n0.f75211a);
        ArrayList arrayList2 = new ArrayList();
        Comparator<x> comparator = f75199a[c11 ^ 1];
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            l30.s sVar = (l30.s) arrayList.get(i12);
            kotlin.collections.u.C((List) sVar.d(), comparator);
            arrayList2.addAll((Collection) sVar.d());
        }
        final z30.p<x, x, Integer> pVar = f75200b;
        kotlin.collections.u.C(arrayList2, new Comparator() { // from class: u5.l0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m0.e(pVar, obj, obj2);
            }
        });
        while (size <= kotlin.collections.u.p(arrayList2)) {
            List<x> listB = qVar.b(((x) arrayList2.get(size)).getId());
            if (listB != null) {
                if (lVar.invoke(arrayList2.get(size)).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, listB);
                size += listB.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(z30.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    public static final List<x> f(x xVar, z30.l<? super x, Boolean> lVar, z30.l<? super x, Boolean> lVar2, List<x> list) {
        f2.j0 j0VarC = f2.r.c();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            b(list.get(i11), arrayList, lVar, lVar2, j0VarC);
        }
        return d(xVar, arrayList, lVar2, j0VarC);
    }
}
