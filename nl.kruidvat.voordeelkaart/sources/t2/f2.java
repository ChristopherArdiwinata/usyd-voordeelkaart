package t2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC2454v;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lt2/f2;", "", "<init>", "()V", "", "Ll5/v;", "measurables", "", "availableHeight", "mainAxisSpacing", "d", "(Ljava/util/List;II)I", "h", "availableWidth", "c", "g", "b", "f", "a", "e", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f2 f70560a = new f2();

    private f2() {
    }

    public final int a(List<? extends InterfaceC2454v> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i11);
            float fE = m3.e(m3.c(interfaceC2454v));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC2454v.m0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2454v.s(iMin2));
            } else if (fE > 0.0f) {
                f11 += fE;
            }
        }
        int iRound = f11 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f11);
        int size2 = measurables.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC2454v interfaceC2454v2 = measurables.get(i12);
            float fE2 = m3.e(m3.c(interfaceC2454v2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2454v2.s(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int b(List<? extends InterfaceC2454v> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i11 = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i12);
            float fE = m3.e(m3.c(interfaceC2454v));
            int iM0 = interfaceC2454v.m0(availableHeight);
            if (fE == 0.0f) {
                i11 += iM0;
            } else if (fE > 0.0f) {
                f11 += fE;
                iMax = Math.max(iMax, Math.round(iM0 / fE));
            }
        }
        return Math.round(iMax * f11) + i11 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int c(List<? extends InterfaceC2454v> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i11);
            float fE = m3.e(m3.c(interfaceC2454v));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC2454v.m0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2454v.W(iMin2));
            } else if (fE > 0.0f) {
                f11 += fE;
            }
        }
        int iRound = f11 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f11);
        int size2 = measurables.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC2454v interfaceC2454v2 = measurables.get(i12);
            float fE2 = m3.e(m3.c(interfaceC2454v2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2454v2.W(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int d(List<? extends InterfaceC2454v> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i11 = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i12);
            float fE = m3.e(m3.c(interfaceC2454v));
            int iJ0 = interfaceC2454v.j0(availableHeight);
            if (fE == 0.0f) {
                i11 += iJ0;
            } else if (fE > 0.0f) {
                f11 += fE;
                iMax = Math.max(iMax, Math.round(iJ0 / fE));
            }
        }
        return Math.round(iMax * f11) + i11 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int e(List<? extends InterfaceC2454v> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i11 = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i12);
            float fE = m3.e(m3.c(interfaceC2454v));
            int iS = interfaceC2454v.s(availableWidth);
            if (fE == 0.0f) {
                i11 += iS;
            } else if (fE > 0.0f) {
                f11 += fE;
                iMax = Math.max(iMax, Math.round(iS / fE));
            }
        }
        return Math.round(iMax * f11) + i11 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int f(List<? extends InterfaceC2454v> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i11);
            float fE = m3.e(m3.c(interfaceC2454v));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC2454v.s(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2454v.m0(iMin2));
            } else if (fE > 0.0f) {
                f11 += fE;
            }
        }
        int iRound = f11 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f11);
        int size2 = measurables.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC2454v interfaceC2454v2 = measurables.get(i12);
            float fE2 = m3.e(m3.c(interfaceC2454v2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2454v2.m0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int g(List<? extends InterfaceC2454v> measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i11 = 0;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i12);
            float fE = m3.e(m3.c(interfaceC2454v));
            int iW = interfaceC2454v.W(availableWidth);
            if (fE == 0.0f) {
                i11 += iW;
            } else if (fE > 0.0f) {
                f11 += fE;
                iMax = Math.max(iMax, Math.round(iW / fE));
            }
        }
        return Math.round(iMax * f11) + i11 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    public final int h(List<? extends InterfaceC2454v> measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        int iMax = 0;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2454v interfaceC2454v = measurables.get(i11);
            float fE = m3.e(m3.c(interfaceC2454v));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC2454v.s(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2454v.j0(iMin2));
            } else if (fE > 0.0f) {
                f11 += fE;
            }
        }
        int iRound = f11 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f11);
        int size2 = measurables.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC2454v interfaceC2454v2 = measurables.get(i12);
            float fE2 = m3.e(m3.c(interfaceC2454v2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2454v2.j0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}
