package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lo3/s;", "Landroidx/compose/ui/window/u;", "Lo4/e;", "handleReferencePoint", "Lo3/v;", "positionProvider", "<init>", "(Lo4/e;Lo3/v;)V", "Ll6/q;", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "Ll6/o;", "a", "(Ll6/q;JLl6/u;J)J", "Lo4/e;", "b", "Lo3/v;", "Lu4/e;", "c", "J", "prevPosition", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s implements androidx.compose.ui.window.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o4.e handleReferencePoint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v positionProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long prevPosition = u4.e.INSTANCE.c();

    public s(o4.e eVar, v vVar) {
        this.handleReferencePoint = eVar;
        this.positionProvider = vVar;
    }

    @Override // androidx.compose.ui.window.u
    public long a(l6.q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        long jA = this.positionProvider.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.prevPosition;
        }
        this.prevPosition = jA;
        return l6.o.m(l6.o.m(anchorBounds.k(), l6.p.d(jA)), this.handleReferencePoint.a(popupContentSize, l6.s.INSTANCE.a(), layoutDirection));
    }
}
