package w2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridMeasuredLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b \u0010\u001a¨\u0006'"}, d2 = {"Lw2/r0;", "", "", "index", "", "Lw2/p0;", "items", "Lw2/z0;", "slots", "", "Lw2/c;", "spans", "", "isVertical", "mainAxisSpacing", "<init>", "(I[Lw2/p0;Lw2/z0;Ljava/util/List;ZI)V", "e", "()Z", "offset", "layoutWidth", "layoutHeight", "f", "(III)[Lw2/p0;", "a", "I", "()I", "b", "[Lw2/p0;", "()[Lw2/p0;", "c", "Lw2/z0;", "d", "Ljava/util/List;", "Z", "g", "mainAxisSize", "h", "mainAxisSizeWithSpacings", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p0[] items;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z0 slots;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<c> spans;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSpacing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    public r0(int i11, p0[] p0VarArr, z0 z0Var, List<c> list, boolean z11, int i12) {
        this.index = i11;
        this.items = p0VarArr;
        this.slots = z0Var;
        this.spans = list;
        this.isVertical = z11;
        this.mainAxisSpacing = i12;
        int iMax = 0;
        for (p0 p0Var : p0VarArr) {
            iMax = Math.max(iMax, p0Var.getMainAxisSize());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = f40.k.f(iMax + this.mainAxisSpacing, 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final p0[] getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    public final boolean e() {
        return this.items.length == 0;
    }

    public final p0[] f(int offset, int layoutWidth, int layoutHeight) {
        int i11;
        int i12;
        int i13;
        int i14;
        p0[] p0VarArr = this.items;
        int length = p0VarArr.length;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < length) {
            p0 p0Var = p0VarArr[i15];
            int i18 = i16 + 1;
            int iD = c.d(this.spans.get(i16).getPackedValue());
            int i19 = this.slots.getPositions()[i17];
            boolean z11 = this.isVertical;
            int i21 = z11 ? this.index : i17;
            if (z11) {
                i11 = i17;
                i14 = offset;
                i12 = layoutWidth;
                i13 = layoutHeight;
            } else {
                i11 = this.index;
                i12 = layoutWidth;
                i13 = layoutHeight;
                i14 = offset;
            }
            p0Var.u(i14, i19, i12, i13, i21, i11);
            l30.j0 j0Var = l30.j0.f45804a;
            i17 += iD;
            i15++;
            i16 = i18;
        }
        return this.items;
    }
}
