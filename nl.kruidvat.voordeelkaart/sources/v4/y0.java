package v4;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidShader.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001a\u001a\u00020\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001b*\n\u0010\u001c\"\u00020\n2\u00020\n¨\u0006\u001d"}, d2 = {"Lu4/e;", "from", "to", "", "Lv4/r1;", "colors", "", "colorStops", "Lv4/j4;", "tileMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "a", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "", "b", "(Ljava/util/List;)I", "numTransparentColors", "", "c", "(Ljava/util/List;I)[I", "stops", "", "d", "(Ljava/util/List;Ljava/util/List;I)[F", "Ll30/j0;", "e", "(Ljava/util/List;Ljava/util/List;)V", "Shader", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {
    public static final Shader a(long j11, long j12, List<r1> list, List<Float> list2, int i11) {
        e(list, list2);
        int iB = b(list);
        return new LinearGradient(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), c(list, iB), d(list2, list, iB), z0.a(i11));
    }

    public static final int b(List<r1> list) {
        int i11 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int iP = kotlin.collections.u.p(list);
        for (int i12 = 1; i12 < iP; i12++) {
            if (r1.q(list.get(i12).getValue()) == 0.0f) {
                i11++;
            }
        }
        return i11;
    }

    public static final int[] c(List<r1> list, int i11) {
        int i12;
        int i13 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i13 < size) {
                iArr[i13] = t1.j(list.get(i13).getValue());
                i13++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i11];
        int iP = kotlin.collections.u.p(list);
        int size2 = list.size();
        int i14 = 0;
        while (i13 < size2) {
            long value = list.get(i13).getValue();
            if (r1.q(value) == 0.0f) {
                if (i13 == 0) {
                    i12 = i14 + 1;
                    iArr2[i14] = t1.j(r1.n(list.get(1).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i13 == iP) {
                    i12 = i14 + 1;
                    iArr2[i14] = t1.j(r1.n(list.get(i13 - 1).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i15 = i14 + 1;
                    iArr2[i14] = t1.j(r1.n(list.get(i13 - 1).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i14 += 2;
                    iArr2[i15] = t1.j(r1.n(list.get(i13 + 1).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                i14 = i12;
            } else {
                iArr2[i14] = t1.j(value);
                i14++;
            }
            i13++;
        }
        return iArr2;
    }

    public static final float[] d(List<Float> list, List<r1> list2, int i11) {
        if (i11 == 0) {
            if (list != null) {
                return kotlin.collections.u.h1(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i11];
        fArr[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int iP = kotlin.collections.u.p(list2);
        int i12 = 1;
        for (int i13 = 1; i13 < iP; i13++) {
            long value = list2.get(i13).getValue();
            float fFloatValue = list != null ? list.get(i13).floatValue() : i13 / kotlin.collections.u.p(list2);
            int i14 = i12 + 1;
            fArr[i12] = fFloatValue;
            if (r1.q(value) == 0.0f) {
                i12 += 2;
                fArr[i14] = fFloatValue;
            } else {
                i12 = i14;
            }
        }
        fArr[i12] = list != null ? list.get(kotlin.collections.u.p(list2)).floatValue() : 1.0f;
        return fArr;
    }

    private static final void e(List<r1> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
