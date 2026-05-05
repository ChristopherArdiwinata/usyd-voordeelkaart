package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2370a;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Lt2/d;", "Ln5/e0;", "Lo4/m$c;", "Ll5/a;", "alignmentLine", "Ll6/i;", "before", "after", "<init>", "(Ll5/a;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Ll5/a;", "getAlignmentLine", "()Ll5/a;", "a3", "(Ll5/a;)V", "q", "F", "getBefore-D9Ej5fM", "()F", "b3", "(F)V", "r", "getAfter-D9Ej5fM", "Z2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d extends m.c implements n5.e0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private AbstractC2370a alignmentLine;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float before;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float after;

    public /* synthetic */ d(AbstractC2370a abstractC2370a, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2370a, f11, f12);
    }

    public final void Z2(float f11) {
        this.after = f11;
    }

    public final void a3(AbstractC2370a abstractC2370a) {
        this.alignmentLine = abstractC2370a;
    }

    public final void b3(float f11) {
        this.before = f11;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        return b.c(interfaceC2461x0, this.alignmentLine, this.before, this.after, interfaceC2451u0, j11);
    }

    private d(AbstractC2370a abstractC2370a, float f11, float f12) {
        this.alignmentLine = abstractC2370a;
        this.before = f11;
        this.after = f12;
    }
}
