package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import u4.e;

/* JADX INFO: renamed from: p2.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u0010"}, d2 = {"Lp2/w1;", "", "<init>", "()V", "Lu4/e;", "offset", "b", "(J)J", "Ll30/j0;", "a", "", "I", "eventRotatingIndex", "", "Ljava/util/List;", "eventRotatingArray", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2614w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int eventRotatingIndex;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<e> eventRotatingArray = new ArrayList();

    public final void a() {
        this.eventRotatingIndex = 0;
        this.eventRotatingArray.clear();
    }

    public final long b(long offset) {
        if (this.eventRotatingArray.size() == 3) {
            List<e> list = this.eventRotatingArray;
            int i11 = this.eventRotatingIndex;
            this.eventRotatingIndex = i11 + 1;
            list.set(i11, e.d(offset));
        } else {
            this.eventRotatingArray.add(e.d(offset));
        }
        if (this.eventRotatingIndex == 3) {
            this.eventRotatingIndex = 0;
        }
        List<e> list2 = this.eventRotatingArray;
        ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(Float.valueOf(Float.intBitsToFloat((int) (list2.get(i12).getPackedValue() >> 32))));
        }
        float fF0 = (float) u.f0(arrayList);
        List<e> list3 = this.eventRotatingArray;
        ArrayList arrayList2 = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (4294967295L & list3.get(i13).getPackedValue()))));
        }
        return e.e((((long) Float.floatToRawIntBits((float) u.f0(arrayList2))) & 4294967295L) | (Float.floatToRawIntBits(fF0) << 32));
    }
}
