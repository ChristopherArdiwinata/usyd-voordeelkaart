package o2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: ContextMenuPopupPositionProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nB/\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\fJ/\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R(\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lo2/n;", "Landroidx/compose/ui/window/u;", "Lkotlin/Function0;", "Ll6/o;", "anchorPositionBlock", "Lkotlin/Function2;", "Ll6/q;", "Ll30/j0;", "onPositionCalculated", "<init>", "(Lz30/a;Lz30/p;)V", "anchorPosition", "(JLz30/p;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "a", "(Ll6/q;JLl6/u;J)J", "Lz30/a;", "b", "Lz30/p;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l6.o> anchorPositionBlock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.p<l6.o, l6.q, j0> onPositionCalculated;

    public /* synthetic */ n(long j11, z30.p pVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, (z30.p<? super l6.o, ? super l6.q, j0>) pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.o c(long j11) {
        return l6.o.c(j11);
    }

    @Override // androidx.compose.ui.window.u
    public long a(l6.q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        long packedValue = this.anchorPositionBlock.invoke().getPackedValue();
        long jD = l6.o.d((((long) o.b(anchorBounds.getLeft() + l6.o.i(packedValue), (int) (popupContentSize >> 32), (int) (windowSize >> 32), layoutDirection == l6.u.Ltr)) << 32) | (4294967295L & ((long) o.c(anchorBounds.getTop() + l6.o.j(packedValue), (int) (popupContentSize & 4294967295L), (int) (windowSize & 4294967295L), false, 8, null))));
        z30.p<l6.o, l6.q, j0> pVar = this.onPositionCalculated;
        if (pVar != null) {
            pVar.invoke(l6.o.c(packedValue), l6.r.a(jD, popupContentSize));
        }
        return jD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(z30.a<l6.o> aVar, z30.p<? super l6.o, ? super l6.q, j0> pVar) {
        this.anchorPositionBlock = aVar;
        this.onPositionCalculated = pVar;
    }

    public /* synthetic */ n(z30.a aVar, z30.p pVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((z30.a<l6.o>) aVar, (z30.p<? super l6.o, ? super l6.q, j0>) ((i11 & 2) != 0 ? null : pVar));
    }

    public /* synthetic */ n(long j11, z30.p pVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, (i11 & 2) != 0 ? null : pVar, null);
    }

    private n(final long j11, z30.p<? super l6.o, ? super l6.q, j0> pVar) {
        this((z30.a<l6.o>) new z30.a() { // from class: o2.m
            @Override // z30.a
            public final Object invoke() {
                return n.c(j11);
            }
        }, pVar);
    }
}
