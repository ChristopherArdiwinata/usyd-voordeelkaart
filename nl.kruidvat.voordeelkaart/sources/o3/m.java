package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.x3;
import kotlin.y3;
import o3.m;
import x5.TextLayoutResult;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000e\n\u0002\b\u0005\b!\u0018\u0000 e*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001%B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0017H\u0004¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0017H\u0004¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010\u0010J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010\u0010J\r\u00100\u001a\u00028\u0000¢\u0006\u0004\b0\u0010\u0010J\r\u00101\u001a\u00028\u0000¢\u0006\u0004\b1\u0010\u0010J!\u00104\u001a\u00028\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'02¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00028\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020'02¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00020\u0017¢\u0006\u0004\b7\u0010!J\r\u00108\u001a\u00020\u0017¢\u0006\u0004\b8\u0010!J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010!J\r\u0010:\u001a\u00028\u0000¢\u0006\u0004\b:\u0010\u0010J\r\u0010;\u001a\u00028\u0000¢\u0006\u0004\b;\u0010\u0010J\r\u0010<\u001a\u00028\u0000¢\u0006\u0004\b<\u0010\u0010J\r\u0010=\u001a\u00028\u0000¢\u0006\u0004\b=\u0010\u0010J\u000f\u0010>\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b@\u0010?J\r\u0010A\u001a\u00028\u0000¢\u0006\u0004\bA\u0010\u0010J\r\u0010B\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00028\u0000¢\u0006\u0004\bC\u0010\u0010J\r\u0010D\u001a\u00028\u0000¢\u0006\u0004\bD\u0010\u0010J\u000f\u0010E\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bE\u0010?J\r\u0010F\u001a\u00028\u0000¢\u0006\u0004\bF\u0010\u0010J\u000f\u0010G\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bG\u0010?J\r\u0010H\u001a\u00028\u0000¢\u0006\u0004\bH\u0010\u0010J\r\u0010I\u001a\u00028\u0000¢\u0006\u0004\bI\u0010\u0010J\r\u0010J\u001a\u00028\u0000¢\u0006\u0004\bJ\u0010\u0010J\r\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0001\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\bN\u0010OR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b6\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\"\u0010]\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00101\u001a\u0004\bZ\u0010O\"\u0004\b[\u0010\\R\"\u0010`\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010K\u001a\u0004\bV\u0010M\"\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c¨\u0006f"}, d2 = {"Lo3/m;", "T", "", "Lx5/e;", "originalText", "Lx5/z3;", "originalSelection", "Lx5/s3;", "layoutResult", "Lc6/i0;", "offsetMapping", "Lo3/h3;", "state", "<init>", "(Lx5/e;JLx5/s3;Lc6/i0;Lo3/h3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "G", "()Lo3/m;", m20.a.f49006c, "F", "I", "", "y", "()Z", "", "currentOffset", "n", "(Lx5/s3;I)I", "s", "j", "g", "linesAmount", "z", "W", "()I", "Y", "X", "offset", "a", "(I)I", "Ll30/j0;", "U", "(I)V", "start", "end", "V", "(II)V", m20.a.f49005b, "d", "B", "J", "Lkotlin/Function1;", "or", "b", "(Lz30/l;)Lo3/m;", "c", "r", "q", "l", "M", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "C", "K", "m", "()Ljava/lang/Integer;", "u", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "E", "R", "A", "i", "Q", "f", "N", "O", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Lx5/e;", "getOriginalText", "()Lx5/e;", "getOriginalSelection-d9O1mEE", "()J", "Lx5/s3;", "getLayoutResult", "()Lx5/s3;", "Lc6/i0;", "p", "()Lc6/i0;", "e", "Lo3/h3;", "w", "()Lo3/h3;", "v", "setSelection-5zc-tL8", "(J)V", "selection", "setAnnotatedString", "(Lx5/e;)V", "annotatedString", "", "x", "()Ljava/lang/String;", "text", "h", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class m<T extends m<T>> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f55863i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x5.e originalText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long originalSelection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextLayoutResult layoutResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c6.i0 offsetMapping;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h3 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long selection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private x5.e annotatedString;

    public /* synthetic */ m(x5.e eVar, long j11, TextLayoutResult textLayoutResult, c6.i0 i0Var, h3 h3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11, textLayoutResult, i0Var, h3Var);
    }

    private final T D() {
        int iL;
        getState().b();
        if (x().length() > 0 && (iL = l()) != -1) {
            U(iL);
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T F() {
        Integer numM;
        getState().b();
        if (x().length() > 0 && (numM = m()) != null) {
            U(numM.intValue());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T G() {
        int iQ;
        getState().b();
        if (x().length() > 0 && (iQ = q()) != -1) {
            U(iQ);
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T I() {
        Integer numU;
        getState().b();
        if (x().length() > 0 && (numU = u()) != null) {
            U(numU.intValue());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final int W() {
        return this.offsetMapping.b(z3.i(this.selection));
    }

    private final int X() {
        return this.offsetMapping.b(z3.k(this.selection));
    }

    private final int Y() {
        return this.offsetMapping.b(z3.l(this.selection));
    }

    private final int a(int offset) {
        return f40.k.j(offset, x().length() - 1);
    }

    private final int g(TextLayoutResult textLayoutResult, int i11) {
        return this.offsetMapping.a(textLayoutResult.o(textLayoutResult.q(i11), true));
    }

    static /* synthetic */ int h(m mVar, TextLayoutResult textLayoutResult, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i12 & 1) != 0) {
            i11 = mVar.X();
        }
        return mVar.g(textLayoutResult, i11);
    }

    private final int j(TextLayoutResult textLayoutResult, int i11) {
        return this.offsetMapping.a(textLayoutResult.u(textLayoutResult.q(i11)));
    }

    static /* synthetic */ int k(m mVar, TextLayoutResult textLayoutResult, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i12 & 1) != 0) {
            i11 = mVar.Y();
        }
        return mVar.j(textLayoutResult, i11);
    }

    private final int n(TextLayoutResult textLayoutResult, int i11) {
        while (i11 < this.originalText.length()) {
            long jC = textLayoutResult.C(a(i11));
            if (z3.i(jC) > i11) {
                return this.offsetMapping.a(z3.i(jC));
            }
            i11++;
        }
        return this.originalText.length();
    }

    static /* synthetic */ int o(m mVar, TextLayoutResult textLayoutResult, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i12 & 1) != 0) {
            i11 = mVar.W();
        }
        return mVar.n(textLayoutResult, i11);
    }

    private final int s(TextLayoutResult textLayoutResult, int i11) {
        while (i11 > 0) {
            long jC = textLayoutResult.C(a(i11));
            if (z3.n(jC) < i11) {
                return this.offsetMapping.a(z3.n(jC));
            }
            i11--;
        }
        return 0;
    }

    static /* synthetic */ int t(m mVar, TextLayoutResult textLayoutResult, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i12 & 1) != 0) {
            i11 = mVar.W();
        }
        return mVar.s(textLayoutResult, i11);
    }

    private final boolean y() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.y(W()) : null) != i6.i.Rtl;
    }

    private final int z(TextLayoutResult textLayoutResult, int i11) {
        int iW = W();
        if (this.state.getCachedX() == null) {
            this.state.c(Float.valueOf(textLayoutResult.e(iW).getLeft()));
        }
        int iQ = textLayoutResult.q(iW) + i11;
        if (iQ < 0) {
            return 0;
        }
        if (iQ >= textLayoutResult.n()) {
            return x().length();
        }
        float fM = textLayoutResult.m(iQ) - 1;
        Float cachedX = this.state.getCachedX();
        kotlin.jvm.internal.s.f(cachedX);
        float fFloatValue = cachedX.floatValue();
        if ((y() && fFloatValue >= textLayoutResult.t(iQ)) || (!y() && fFloatValue <= textLayoutResult.s(iQ))) {
            return textLayoutResult.o(iQ, true);
        }
        return this.offsetMapping.a(textLayoutResult.x(u4.e.e((((long) Float.floatToRawIntBits(cachedX.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fM)) & 4294967295L))));
    }

    public final T A() {
        TextLayoutResult textLayoutResult;
        if (x().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            U(z(textLayoutResult, 1));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T B() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                G();
            } else {
                D();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T C() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                I();
            } else {
                F();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T E() {
        getState().b();
        if (x().length() > 0) {
            int iA = x3.a(x(), z3.k(this.selection));
            if (iA == z3.k(this.selection) && iA != x().length()) {
                iA = x3.a(x(), iA + 1);
            }
            U(iA);
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T H() {
        getState().b();
        if (x().length() > 0) {
            int iB = x3.b(x(), z3.l(this.selection));
            if (iB == z3.l(this.selection) && iB != 0) {
                iB = x3.b(x(), iB - 1);
            }
            U(iB);
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T J() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                D();
            } else {
                G();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T K() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                F();
            } else {
                I();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T L() {
        getState().b();
        if (x().length() > 0) {
            U(x().length());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T M() {
        getState().b();
        if (x().length() > 0) {
            U(0);
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T N() {
        Integer numF;
        getState().b();
        if (x().length() > 0 && (numF = f()) != null) {
            U(numF.intValue());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T O() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                Q();
            } else {
                N();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T P() {
        getState().b();
        if (x().length() > 0) {
            if (y()) {
                N();
            } else {
                Q();
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T Q() {
        Integer numI;
        getState().b();
        if (x().length() > 0 && (numI = i()) != null) {
            U(numI.intValue());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T R() {
        TextLayoutResult textLayoutResult;
        if (x().length() > 0 && (textLayoutResult = this.layoutResult) != null) {
            U(z(textLayoutResult, -1));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T S() {
        getState().b();
        if (x().length() > 0) {
            V(0, x().length());
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T T() {
        if (x().length() > 0) {
            this.selection = a4.b(z3.n(this.originalSelection), z3.i(this.selection));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    protected final void U(int offset) {
        V(offset, offset);
    }

    protected final void V(int start, int end) {
        this.selection = a4.b(start, end);
    }

    public final T b(z30.l<? super T, l30.j0> or2) {
        getState().b();
        if (x().length() > 0) {
            if (z3.h(this.selection)) {
                kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                or2.invoke(this);
            } else if (y()) {
                U(z3.l(this.selection));
            } else {
                U(z3.k(this.selection));
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T c(z30.l<? super T, l30.j0> or2) {
        getState().b();
        if (x().length() > 0) {
            if (z3.h(this.selection)) {
                kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
                or2.invoke(this);
            } else if (y()) {
                U(z3.k(this.selection));
            } else {
                U(z3.l(this.selection));
            }
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final T d() {
        getState().b();
        if (x().length() > 0) {
            U(z3.i(this.selection));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final x5.e getAnnotatedString() {
        return this.annotatedString;
    }

    public final Integer f() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(h(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    public final Integer i() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(k(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    public final int l() {
        return y3.c(this.annotatedString.getText(), z3.i(this.selection));
    }

    public final Integer m() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(o(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final c6.i0 getOffsetMapping() {
        return this.offsetMapping;
    }

    public final int q() {
        return y3.d(this.annotatedString.getText(), z3.i(this.selection));
    }

    public final int r() {
        return y3.b(this.annotatedString.getText(), z3.i(this.selection), -1);
    }

    public final Integer u() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult != null) {
            return Integer.valueOf(t(this, textLayoutResult, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final h3 getState() {
        return this.state;
    }

    public final String x() {
        return this.annotatedString.getText();
    }

    private m(x5.e eVar, long j11, TextLayoutResult textLayoutResult, c6.i0 i0Var, h3 h3Var) {
        this.originalText = eVar;
        this.originalSelection = j11;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = i0Var;
        this.state = h3Var;
        this.selection = j11;
        this.annotatedString = eVar;
    }
}
