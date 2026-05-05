package u4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RoundRect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"", "left", "top", "right", "bottom", "radiusX", "radiusY", "Lu4/i;", "a", "(FFFFFF)Lu4/i;", "Lu4/a;", "cornerRadius", "c", "(FFFFJ)Lu4/i;", "Lu4/g;", "rect", "topLeft", "topRight", "bottomRight", "bottomLeft", "b", "(Lu4/g;JJJJ)Lu4/i;", "d", "(Lu4/i;)Lu4/g;", "boundingRect", "", "e", "(Lu4/i;)Z", "isSimple", "ui-geometry"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final i a(float f11, float f12, float f13, float f14, float f15, float f16) {
        long jB = a.b((((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L));
        return new i(f11, f12, f13, f14, jB, jB, jB, jB, null);
    }

    public static final i b(g gVar, long j11, long j12, long j13, long j14) {
        return new i(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom(), j11, j12, j13, j14, null);
    }

    public static final i c(float f11, float f12, float f13, float f14, long j11) {
        return a(f11, f12, f13, f14, Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public static final g d(i iVar) {
        return new g(iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
    }

    public static final boolean e(i iVar) {
        long topLeftCornerRadius = iVar.getTopLeftCornerRadius();
        return (topLeftCornerRadius >>> 32) == (topLeftCornerRadius & 4294967295L) && iVar.getTopLeftCornerRadius() == iVar.getTopRightCornerRadius() && iVar.getTopLeftCornerRadius() == iVar.getBottomRightCornerRadius() && iVar.getTopLeftCornerRadius() == iVar.getBottomLeftCornerRadius();
    }
}
