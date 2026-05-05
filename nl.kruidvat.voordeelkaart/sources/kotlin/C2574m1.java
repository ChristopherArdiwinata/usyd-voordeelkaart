package kotlin;

import com.adyen.threeds2.R;
import e5.IndirectPointerInputChange;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import u4.e;

/* JADX INFO: renamed from: p2.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lp2/m1;", "", "<init>", "()V", "Le5/f;", "change", "Lu4/e;", "a", "(Le5/f;)J", "", "I", "eventRotatingIndex", "", "b", "Ljava/util/List;", "eventRotatingArray", "c", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2574m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f59792d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int eventRotatingIndex;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<IndirectPointerInputChange> eventRotatingArray = new ArrayList();

    public final long a(IndirectPointerInputChange change) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (change.getPosition() & 4294967295L));
        if (C2570l1.i(change)) {
            this.eventRotatingIndex = 0;
            this.eventRotatingArray.clear();
        }
        if (!C2570l1.j(change) && !C2570l1.i(change)) {
            if (this.eventRotatingArray.size() == 3) {
                List<IndirectPointerInputChange> list = this.eventRotatingArray;
                int i11 = this.eventRotatingIndex;
                this.eventRotatingIndex = i11 + 1;
                list.set(i11, change);
            } else {
                this.eventRotatingArray.add(change);
            }
            if (this.eventRotatingIndex == 3) {
                this.eventRotatingIndex = 0;
            }
            List<IndirectPointerInputChange> list2 = this.eventRotatingArray;
            ArrayList arrayList = new ArrayList(list2.size());
            int size = list2.size();
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(Float.valueOf(Float.intBitsToFloat((int) (list2.get(i12).getPosition() >> 32))));
            }
            fIntBitsToFloat = (float) u.f0(arrayList);
            List<IndirectPointerInputChange> list3 = this.eventRotatingArray;
            ArrayList arrayList2 = new ArrayList(list3.size());
            int size2 = list3.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (list3.get(i13).getPosition() & 4294967295L))));
            }
            fIntBitsToFloat2 = (float) u.f0(arrayList2);
        }
        return e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }
}
