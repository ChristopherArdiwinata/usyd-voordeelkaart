package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;
import x5.SpanStyle;
import x5.e;
import x5.l;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, d2 = {"Lc3/b4;", "", "Lx5/e;", "initialText", "<init>", "(Lx5/e;)V", "Lx5/e$d;", "Lx5/l;", "linkRange", "Lx5/g3;", "newStyle", "Ll30/j0;", "c", "(Lx5/e$d;Lx5/g3;)V", "a", "Lx5/e;", "b", "()Lx5/e;", "setStyledText", "styledText", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e initialText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e styledText;

    public b4(e eVar) {
        this.initialText = eVar;
        this.styledText = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.Range d(j0 j0Var, e.Range range, SpanStyle spanStyle, e.Range range2) {
        e.Range range3;
        e.Range range4;
        if (j0Var.f45117a && (range2.g() instanceof SpanStyle) && range2.h() == range.h() && range2.f() == range.f()) {
            range3 = new e.Range(spanStyle == null ? new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65535, null) : spanStyle, range2.h(), range2.f());
            range4 = range2;
        } else {
            range3 = range2;
            range4 = range3;
        }
        j0Var.f45117a = s.e(range, range4);
        return range3;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final e getStyledText() {
        return this.styledText;
    }

    public final void c(final e.Range<l> linkRange, final SpanStyle newStyle) {
        final j0 j0Var = new j0();
        this.styledText = this.initialText.p(new z30.l() { // from class: c3.a4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return b4.d(j0Var, linkRange, newStyle, (e.Range) obj);
            }
        });
    }
}
