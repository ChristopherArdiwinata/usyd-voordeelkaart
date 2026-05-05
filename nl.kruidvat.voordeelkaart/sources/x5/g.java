package x5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: AnnotatedString.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u001aG\u0010\u0007\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u0013\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u0000*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\t*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0018\u00010\u0000\"\u0004\b\u0000\u0010\u00172\u0016\u0010\u0018\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\"\"\u0014\u0010%\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"", "Lx5/e$d;", "Lx5/g3;", "spanStyles", "Lx5/d0;", "paragraphStyles", "Lx5/e$a;", "e", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lx5/e;", "defaultParagraphStyle", "k", "(Lx5/e;Lx5/d0;)Ljava/util/List;", "", "start", "end", "Lkotlin/Function1;", "", "predicate", "h", "(Lx5/e;IILz30/l;)Ljava/util/List;", "l", "(Lx5/e;II)Lx5/e;", "T", "ranges", "g", "(Ljava/util/List;II)Ljava/util/List;", "lStart", "lEnd", "rStart", "rEnd", "j", "(IIII)Z", "f", "()Lx5/e;", "a", "Lx5/e;", "EmptyAnnotatedString", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f85865a = new e("", null, 2, 0 == true ? 1 : 0);

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((e.Range) t11).h()), Integer.valueOf(((e.Range) t12).h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<e.Range<? extends e.a>> e(List<e.Range<SpanStyle>> list, List<e.Range<ParagraphStyle>> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(list.get(i11));
        }
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            arrayList.add(list2.get(i12));
        }
        return arrayList;
    }

    public static final e f() {
        return f85865a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<e.Range<T>> g(List<? extends e.Range<? extends T>> list, int i11, int i12) {
        if (!(i11 <= i12)) {
            d6.a.a("start (" + i11 + ") should be less than or equal to end (" + i12 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            e.Range<? extends T> range = list.get(i13);
            if (j(i11, i12, range.h(), range.f())) {
                arrayList.add(new e.Range(range.g(), Math.max(i11, range.h()) - i11, Math.min(i12, range.f()) - i11, range.getTag()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List<e.Range<? extends e.a>> h(e eVar, int i11, int i12, z30.l<? super e.a, Boolean> lVar) {
        List<e.Range<? extends e.a>> listC;
        if (i11 == i12 || (listC = eVar.c()) == null) {
            return null;
        }
        if (i11 != 0 || i12 < eVar.getText().length()) {
            ArrayList arrayList = new ArrayList(listC.size());
            int size = listC.size();
            for (int i13 = 0; i13 < size; i13++) {
                e.Range<? extends e.a> range = listC.get(i13);
                if ((lVar != null ? lVar.invoke(range.g()).booleanValue() : true) && j(i11, i12, range.h(), range.f())) {
                    arrayList.add(new e.Range(range.g(), f40.k.n(range.h(), i11, i12) - i11, f40.k.n(range.f(), i11, i12) - i11, range.getTag()));
                }
            }
            return arrayList;
        }
        if (lVar == null) {
            return listC;
        }
        ArrayList arrayList2 = new ArrayList(listC.size());
        int size2 = listC.size();
        for (int i14 = 0; i14 < size2; i14++) {
            e.Range<? extends e.a> range2 = listC.get(i14);
            if (lVar.invoke(range2.g()).booleanValue()) {
                arrayList2.add(range2);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ List i(e eVar, int i11, int i12, z30.l lVar, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            lVar = null;
        }
        return h(eVar, i11, i12, lVar);
    }

    public static final boolean j(int i11, int i12, int i13, int i14) {
        return ((i11 < i14) & (i13 < i12)) | (((i11 == i12) | (i13 == i14)) & (i11 == i13));
    }

    public static final List<e.Range<ParagraphStyle>> k(e eVar, ParagraphStyle d0Var) {
        List listN;
        List<e.Range<ParagraphStyle>> listF = eVar.f();
        if (listF == null || (listN = kotlin.collections.u.Y0(listF, new a())) == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        kotlin.collections.m mVar = new kotlin.collections.m();
        int size = listN.size();
        int iF = 0;
        for (int i11 = 0; i11 < size; i11++) {
            e.Range range = (e.Range) listN.get(i11);
            e.Range rangeE = e.Range.e(range, d0Var.l((ParagraphStyle) range.g()), 0, 0, null, 14, null);
            while (iF < rangeE.h() && !mVar.isEmpty()) {
                e.Range range2 = (e.Range) mVar.last();
                if (rangeE.h() < range2.f()) {
                    arrayList.add(new e.Range(range2.g(), iF, rangeE.h()));
                    iF = rangeE.h();
                } else {
                    arrayList.add(new e.Range(range2.g(), iF, range2.f()));
                    iF = range2.f();
                    while (!mVar.isEmpty() && iF == ((e.Range) mVar.last()).f()) {
                        mVar.removeLast();
                    }
                }
            }
            if (iF < rangeE.h()) {
                arrayList.add(new e.Range(d0Var, iF, rangeE.h()));
                iF = rangeE.h();
            }
            e.Range range3 = (e.Range) mVar.m();
            if (range3 == null) {
                mVar.add(new e.Range(rangeE.g(), rangeE.h(), rangeE.f()));
            } else if (range3.h() == rangeE.h() && range3.f() == rangeE.f()) {
                mVar.removeLast();
                mVar.add(new e.Range(((ParagraphStyle) range3.g()).l((ParagraphStyle) rangeE.g()), rangeE.h(), rangeE.f()));
            } else if (range3.h() == range3.f()) {
                arrayList.add(new e.Range(range3.g(), range3.h(), range3.f()));
                mVar.removeLast();
                mVar.add(new e.Range(rangeE.g(), rangeE.h(), rangeE.f()));
            } else {
                if (range3.f() < rangeE.f()) {
                    throw new IllegalArgumentException();
                }
                mVar.add(new e.Range(((ParagraphStyle) range3.g()).l((ParagraphStyle) rangeE.g()), rangeE.h(), rangeE.f()));
            }
        }
        while (iF <= eVar.getText().length() && !mVar.isEmpty()) {
            e.Range range4 = (e.Range) mVar.last();
            arrayList.add(new e.Range(range4.g(), iF, range4.f()));
            iF = range4.f();
            while (!mVar.isEmpty() && iF == ((e.Range) mVar.last()).f()) {
                mVar.removeLast();
            }
        }
        if (iF < eVar.getText().length()) {
            arrayList.add(new e.Range(d0Var, iF, eVar.getText().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new e.Range(d0Var, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l(e eVar, int i11, int i12) {
        String strSubstring;
        if (i11 != i12) {
            strSubstring = eVar.getText().substring(i11, i12);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List<e.Range<? extends e.a>> listH = h(eVar, i11, i12, new z30.l() { // from class: x5.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.m((e.a) obj));
            }
        });
        if (listH == null) {
            listH = kotlin.collections.u.n();
        }
        return new e(strSubstring, listH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(e.a aVar) {
        return !(aVar instanceof ParagraphStyle);
    }
}
