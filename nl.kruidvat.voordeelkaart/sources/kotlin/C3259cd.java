package kotlin;

import androidx.compose.ui.window.u;
import com.adyen.threeds2.R;
import kotlin.C3483rc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.o;
import l6.q;

/* JADX INFO: renamed from: v3.cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0015J-\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lv3/cd;", "Landroidx/compose/ui/window/u;", "Lv3/rc;", "type", "", "tooltipAnchorSpacing", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/q;", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "Ll6/o;", "a", "(Ll6/q;JLl6/u;J)J", "f", "(Ll6/q;J)J", "g", "(Ll6/q;JJ)J", "b", "c", "h", "(Ll6/u;Ll6/q;JJ)J", "d", "I", "e", "()I", "getTooltipAnchorSpacing", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3259cd implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int tooltipAnchorSpacing;

    public /* synthetic */ C3259cd(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12);
    }

    @Override // androidx.compose.ui.window.u
    public long a(q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        int i11 = this.type;
        C3483rc.Companion companion = C3483rc.INSTANCE;
        return C3483rc.h(i11, companion.d()) ? f(anchorBounds, popupContentSize) : C3483rc.h(i11, companion.e()) ? g(anchorBounds, popupContentSize, windowSize) : C3483rc.h(i11, companion.a()) ? b(anchorBounds, popupContentSize, windowSize) : C3483rc.h(i11, companion.b()) ? c(anchorBounds, popupContentSize, windowSize) : C3483rc.h(i11, companion.f()) ? h(layoutDirection, anchorBounds, popupContentSize, windowSize) : C3483rc.h(i11, companion.c()) ? d(layoutDirection, anchorBounds, popupContentSize, windowSize) : b(anchorBounds, popupContentSize, windowSize);
    }

    public final long b(q anchorBounds, long popupContentSize, long windowSize) {
        int i11 = (int) (popupContentSize >> 32);
        int left = anchorBounds.getLeft() + ((anchorBounds.l() - i11) / 2);
        if (left < 0) {
            left = anchorBounds.getLeft();
        } else if (left + i11 > ((int) (windowSize >> 32))) {
            left = anchorBounds.getRight() - i11;
        }
        int top = (anchorBounds.getTop() - ((int) (popupContentSize & 4294967295L))) - this.tooltipAnchorSpacing;
        if (top < 0) {
            top = anchorBounds.getBottom() + this.tooltipAnchorSpacing;
        }
        return o.d((((long) left) << 32) | (((long) top) & 4294967295L));
    }

    public final long c(q anchorBounds, long popupContentSize, long windowSize) {
        int i11 = (int) (popupContentSize >> 32);
        int left = anchorBounds.getLeft() + ((anchorBounds.l() - i11) / 2);
        if (left < 0) {
            left = anchorBounds.getLeft();
        } else if (left + i11 > ((int) (windowSize >> 32))) {
            left = anchorBounds.getRight() - i11;
        }
        int bottom = anchorBounds.getBottom() + this.tooltipAnchorSpacing;
        int i12 = (int) (popupContentSize & 4294967295L);
        if (bottom + i12 > ((int) (windowSize & 4294967295L))) {
            bottom = (anchorBounds.getTop() - i12) - this.tooltipAnchorSpacing;
        }
        return o.d((((long) left) << 32) | (((long) bottom) & 4294967295L));
    }

    public final long d(l6.u layoutDirection, q anchorBounds, long popupContentSize, long windowSize) {
        return layoutDirection == l6.u.Ltr ? g(anchorBounds, popupContentSize, windowSize) : f(anchorBounds, popupContentSize);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final long f(q anchorBounds, long popupContentSize) {
        int left = anchorBounds.getLeft() - (((int) (popupContentSize >> 32)) + this.tooltipAnchorSpacing);
        if (left < 0) {
            left = anchorBounds.getRight() + this.tooltipAnchorSpacing;
        }
        return o.d((((long) left) << 32) | (((long) (((anchorBounds.getTop() + anchorBounds.getBottom()) - ((int) (popupContentSize & 4294967295L))) / 2)) & 4294967295L));
    }

    public final long g(q anchorBounds, long popupContentSize, long windowSize) {
        int right = anchorBounds.getRight() + this.tooltipAnchorSpacing;
        int i11 = (int) (popupContentSize >> 32);
        if (right + i11 > ((int) (windowSize >> 32))) {
            right = anchorBounds.getLeft() - (i11 + this.tooltipAnchorSpacing);
        }
        return o.d((((long) right) << 32) | (((long) (((anchorBounds.getTop() + anchorBounds.getBottom()) - ((int) (popupContentSize & 4294967295L))) / 2)) & 4294967295L));
    }

    public final long h(l6.u layoutDirection, q anchorBounds, long popupContentSize, long windowSize) {
        return layoutDirection == l6.u.Ltr ? f(anchorBounds, popupContentSize) : g(anchorBounds, popupContentSize, windowSize);
    }

    private C3259cd(int i11, int i12) {
        this.type = i11;
        this.tooltipAnchorSpacing = i12;
    }
}
