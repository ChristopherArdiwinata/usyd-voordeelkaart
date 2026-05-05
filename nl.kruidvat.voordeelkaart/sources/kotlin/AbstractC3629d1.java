package kotlin;

import com.adyen.threeds2.R;
import f2.j0;
import f2.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC3614a1;
import kotlin.Metadata;

/* JADX INFO: renamed from: x2.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Lx2/d1;", "Lx2/a1;", "T", "", "<init>", "()V", "", "index", "lane", "span", "Ll6/c;", "constraints", "a", "(IIIJ)Lx2/a1;", "Lx2/y0;", "", "Ll5/s1;", "b", "(Lx2/y0;IJ)Ljava/util/List;", "Lf2/j0;", "Lf2/j0;", "placeablesCache", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3629d1<T extends InterfaceC3614a1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0<List<AbstractC2444s1>> placeablesCache = r.c();

    public abstract T a(int index, int lane, int span, long constraints);

    public final List<AbstractC2444s1> b(InterfaceC3715y0 interfaceC3715y0, int i11, long j11) {
        List<AbstractC2444s1> listB = this.placeablesCache.b(i11);
        if (listB != null) {
            return listB;
        }
        List<InterfaceC2451u0> listA2 = interfaceC3715y0.a2(i11);
        int size = listA2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(listA2.get(i12).n0(j11));
        }
        this.placeablesCache.r(i11, arrayList);
        return arrayList;
    }
}
