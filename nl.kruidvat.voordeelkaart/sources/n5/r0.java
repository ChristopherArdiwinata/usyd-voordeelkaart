package n5;

import com.adyen.threeds2.R;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0010*\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ln5/r0;", "Ln5/a;", "Ln5/b;", "alignmentLinesOwner", "<init>", "(Ln5/b;)V", "Ln5/f1;", "Ll5/a;", "alignmentLine", "", "i", "(Ln5/f1;Ll5/a;)I", "Lu4/e;", "position", "d", "(Ln5/f1;J)J", "", "e", "(Ln5/f1;)Ljava/util/Map;", "alignmentLinesMap", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 extends a {
    public r0(b bVar) {
        super(bVar, null);
    }

    @Override // n5.a
    protected long d(f1 f1Var, long j11) {
        t0 lookaheadDelegate = f1Var.getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        long position = lookaheadDelegate.getPosition();
        return u4.e.q(u4.e.e((((long) Float.floatToRawIntBits(l6.o.i(position))) << 32) | (((long) Float.floatToRawIntBits(l6.o.j(position))) & 4294967295L)), j11);
    }

    @Override // n5.a
    protected Map<AbstractC2370a, Integer> e(f1 f1Var) {
        t0 lookaheadDelegate = f1Var.getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.x1().l();
    }

    @Override // n5.a
    protected int i(f1 f1Var, AbstractC2370a abstractC2370a) {
        t0 lookaheadDelegate = f1Var.getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.P(abstractC2370a);
    }
}
