package androidx.compose.ui.window;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.s;

/* JADX INFO: compiled from: Popup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/window/a;", "Landroidx/compose/ui/window/u;", "Lo4/e;", "alignment", "Ll6/o;", "offset", "<init>", "(Lo4/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/q;", "anchorBounds", "Ll6/s;", "windowSize", "Ll6/u;", "layoutDirection", "popupContentSize", "a", "(Ll6/q;JLl6/u;J)J", "Lo4/e;", "getAlignment", "()Lo4/e;", "b", "J", "getOffset-nOcc-ac", "()J", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o4.e alignment;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long offset;

    public /* synthetic */ a(o4.e eVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11);
    }

    @Override // androidx.compose.ui.window.u
    public long a(l6.q anchorBounds, long windowSize, l6.u layoutDirection, long popupContentSize) {
        o4.e eVar = this.alignment;
        s.Companion companion = l6.s.INSTANCE;
        long jA = eVar.a(companion.a(), anchorBounds.i(), layoutDirection);
        return l6.o.m(l6.o.m(l6.o.m(anchorBounds.k(), jA), l6.o.o(this.alignment.a(companion.a(), popupContentSize, layoutDirection))), l6.o.d((((long) (l6.o.i(this.offset) * (layoutDirection == l6.u.Ltr ? 1 : -1))) << 32) | (((long) l6.o.j(this.offset)) & 4294967295L)));
    }

    private a(o4.e eVar, long j11) {
        this.alignment = eVar;
        this.offset = j11;
    }
}
