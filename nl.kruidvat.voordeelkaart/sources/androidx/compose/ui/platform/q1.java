package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.adyen.threeds2.R;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusFinderCompat.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R'\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00050&j\b\u0012\u0004\u0012\u00020\u0005`'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R'\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u00050&j\b\u0012\u0004\u0012\u00020\u0005`'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+¨\u00060"}, d2 = {"Landroidx/compose/ui/platform/q1;", "", "<init>", "()V", "", "Landroid/view/View;", "views", "Landroid/view/ViewGroup;", "root", "", "isRtl", "Ll30/j0;", "d", "([Landroid/view/View;Landroid/view/ViewGroup;Z)V", "Lf2/q0;", "Landroid/graphics/Rect;", "b", "Lf2/q0;", "getRectPool", "()Lf2/q0;", "rectPool", "", "c", "I", "getLastPoolIndex", "()I", "setLastPoolIndex", "(I)V", "lastPoolIndex", "getRtlMult", "setRtlMult", "rtlMult", "Lf2/t0;", "e", "Lf2/t0;", "getRectByView", "()Lf2/t0;", "rectByView", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "f", "Ljava/util/Comparator;", "getTopsComparator", "()Ljava/util/Comparator;", "topsComparator", "g", "getSidesComparator", "sidesComparator", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static int lastPoolIndex;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f4694a = new q1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final f2.q0<Rect> rectPool = new f2.q0<>(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static int rtlMult = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final f2.t0<View, Rect> rectByView = f2.g1.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final Comparator<View> topsComparator = new Comparator() { // from class: androidx.compose.ui.platform.o1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return q1.e((View) obj, (View) obj2);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final Comparator<View> sidesComparator = new Comparator() { // from class: androidx.compose.ui.platform.p1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return q1.c((View) obj, (View) obj2);
        }
    };

    private q1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        f2.t0<View, Rect> t0Var = rectByView;
        Rect rectE = t0Var.e(view);
        kotlin.jvm.internal.s.f(rectE);
        Rect rect = rectE;
        Rect rectE2 = t0Var.e(view2);
        kotlin.jvm.internal.s.f(rectE2);
        Rect rect2 = rectE2;
        int i11 = rect.left - rect2.left;
        return i11 == 0 ? (rect.right - rect2.right) * rtlMult : i11 * rtlMult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        f2.t0<View, Rect> t0Var = rectByView;
        Rect rectE = t0Var.e(view);
        kotlin.jvm.internal.s.f(rectE);
        Rect rect = rectE;
        Rect rectE2 = t0Var.e(view2);
        kotlin.jvm.internal.s.f(rectE2);
        Rect rect2 = rectE2;
        int i11 = rect.top - rect2.top;
        return i11 == 0 ? rect.bottom - rect2.bottom : i11;
    }

    public final void d(View[] views, ViewGroup root, boolean isRtl) {
        int length = views.length;
        if (length < 2) {
            return;
        }
        int i11 = length - rectPool.get_size();
        for (int i12 = 0; i12 < i11; i12++) {
            rectPool.n(new Rect());
        }
        for (View view : views) {
            f2.q0<Rect> q0Var = rectPool;
            int i13 = lastPoolIndex;
            lastPoolIndex = i13 + 1;
            Rect rectD = q0Var.d(i13);
            view.getDrawingRect(rectD);
            root.offsetDescendantRectToMyCoords(view, rectD);
            rectByView.x(view, rectD);
        }
        kotlin.collections.n.P(views, topsComparator);
        Rect rectE = rectByView.e(views[0]);
        kotlin.jvm.internal.s.f(rectE);
        int iMax = rectE.bottom;
        rtlMult = isRtl ? -1 : 1;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            Rect rectE2 = rectByView.e(views[i15]);
            kotlin.jvm.internal.s.f(rectE2);
            Rect rect = rectE2;
            if (rect.top >= iMax) {
                if (i15 - i14 > 1) {
                    kotlin.collections.n.Q(views, sidesComparator, i14, i15);
                }
                iMax = rect.bottom;
                i14 = i15;
            } else {
                iMax = Math.max(iMax, rect.bottom);
            }
        }
        if (length - i14 > 1) {
            kotlin.collections.n.Q(views, sidesComparator, i14, length);
        }
        lastPoolIndex = 0;
        rectByView.k();
    }
}
