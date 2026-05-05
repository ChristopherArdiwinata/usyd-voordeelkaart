package de0;

import androidx.compose.ui.window.u;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.s;
import l6.t;

/* JADX INFO: compiled from: TooltipPopup.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lde0/b;", "Landroidx/compose/ui/window/u;", "Lo4/e;", "alignment", "Ll6/o;", "offset", "", "centerPositionX", "horizontalPaddingInPx", "Lkotlin/Function1;", "Ll30/j0;", "onArrowPositionX", "<init>", "(Lo4/e;JFFLz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/q;", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "a", "(Ll6/q;JLl6/u;J)J", "Lo4/e;", "getAlignment", "()Lo4/e;", "b", "J", "getOffset-nOcc-ac", "()J", "c", "F", "getCenterPositionX", "()F", "d", "getHorizontalPaddingInPx", "e", "Lz30/l;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o4.e alignment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long offset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float centerPositionX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float horizontalPaddingInPx;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Float, j0> onArrowPositionX;

    public /* synthetic */ b(o4.e eVar, long j11, float f11, float f12, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11, f11, f12, lVar);
    }

    @Override // androidx.compose.ui.window.u
    public long a(l6.q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        kotlin.jvm.internal.s.i(anchorBounds, "anchorBounds");
        kotlin.jvm.internal.s.i(layoutDirection, "layoutDirection");
        long j11 = 0;
        long j12 = j11 << 32;
        long jD = l6.o.d((j11 & 4294967295L) | j12);
        o4.e eVar = this.alignment;
        s.Companion companion = l6.s.INSTANCE;
        long jA = eVar.a(companion.a(), l6.s.c((((long) anchorBounds.f()) & 4294967295L) | (((long) anchorBounds.l()) << 32)), layoutDirection);
        int i11 = (int) (popupContentSize >> 32);
        long jA2 = this.alignment.a(companion.a(), l6.s.c((((long) i11) << 32) | (((long) ((int) (popupContentSize & 4294967295L))) & 4294967295L)), layoutDirection);
        long jM = l6.o.m(l6.o.l(l6.o.m(l6.o.m(jD, l6.o.d((((long) anchorBounds.getTop()) & 4294967295L) | (((long) anchorBounds.getLeft()) << 32))), jA), l6.o.d((((long) l6.o.j(jA2)) & 4294967295L) | (((long) l6.o.i(jA2)) << 32))), l6.o.d((((long) l6.o.j(this.offset)) & 4294967295L) | (((long) (l6.o.i(this.offset) * (layoutDirection == l6.u.Ltr ? 1 : -1))) << 32)));
        float f11 = this.centerPositionX;
        float f12 = this.horizontalPaddingInPx;
        float f13 = f11 - f12;
        float f14 = (int) (windowSize >> 32);
        float f15 = (f14 - f11) - f12;
        int i12 = l6.o.i(t.b(popupContentSize));
        float f16 = this.horizontalPaddingInPx * 2;
        float f17 = f14 - f16;
        float f18 = i12;
        if (f18 <= f13 && f18 <= f15) {
            long jD2 = l6.o.d((((long) (((int) this.centerPositionX) - i12)) << 32) | (((long) l6.o.j(jM)) & 4294967295L));
            this.onArrowPositionX.invoke(Float.valueOf(f18 - this.horizontalPaddingInPx));
            return jD2;
        }
        if (i11 >= f17) {
            long jD3 = l6.o.d((((long) (l6.o.i(t.b(windowSize)) - i12)) << 32) | (((long) l6.o.j(jM)) & 4294967295L));
            this.onArrowPositionX.invoke(Float.valueOf((this.centerPositionX - l6.o.i(jD3)) - this.horizontalPaddingInPx));
            return jD3;
        }
        if (f18 > f15) {
            long jD4 = l6.o.d((((long) l6.o.j(jM)) & 4294967295L) | (((long) ((int) this.centerPositionX)) << 32));
            this.onArrowPositionX.invoke(Float.valueOf((f18 + (f18 - f15)) - f16));
            return jD4;
        }
        if (f18 <= f13) {
            this.onArrowPositionX.invoke(Float.valueOf(this.centerPositionX));
            return jM;
        }
        long jD5 = l6.o.d(j12 | (((long) l6.o.j(jM)) & 4294967295L));
        this.onArrowPositionX.invoke(Float.valueOf(this.centerPositionX - this.horizontalPaddingInPx));
        return jD5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b(o4.e alignment, long j11, float f11, float f12, z30.l<? super Float, j0> onArrowPositionX) {
        kotlin.jvm.internal.s.i(alignment, "alignment");
        kotlin.jvm.internal.s.i(onArrowPositionX, "onArrowPositionX");
        this.alignment = alignment;
        this.offset = j11;
        this.centerPositionX = f11;
        this.horizontalPaddingInPx = f12;
        this.onArrowPositionX = onArrowPositionX;
    }
}
