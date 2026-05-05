package o3;

import c6.CommitTextCommand;
import c6.SetSelectionCommand;
import c6.TextFieldValue;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.y5;
import x5.z3;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u001c¨\u0006#"}, d2 = {"Lo3/d2;", "Lo3/m;", "Lc6/t0;", "currentValue", "Lc6/i0;", "offsetMapping", "Lc3/y5;", "layoutResultProxy", "Lo3/h3;", "state", "<init>", "(Lc6/t0;Lc6/i0;Lc3/y5;Lo3/h3;)V", "", "pagesAmount", "b0", "(Lc3/y5;I)I", "Lkotlin/Function1;", "Lc6/j;", "or", "", "Z", "(Lz30/l;)Ljava/util/List;", "d0", "()Lo3/d2;", "c0", "j", "Lc6/t0;", "getCurrentValue", "()Lc6/t0;", "k", "Lc3/y5;", "getLayoutResultProxy", "()Lc3/y5;", "a0", "value", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d2 extends m<d2> {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final TextFieldValue currentValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final y5 layoutResultProxy;

    public d2(TextFieldValue textFieldValue, c6.i0 i0Var, y5 y5Var, h3 h3Var) {
        super(textFieldValue.getText(), textFieldValue.getSelection(), y5Var != null ? y5Var.getValue() : null, i0Var, h3Var, null);
        this.currentValue = textFieldValue;
        this.layoutResultProxy = y5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int b0(kotlin.y5 r9, int r10) {
        /*
            r8 = this;
            l5.a0 r0 = r9.getInnerTextFieldCoordinates()
            if (r0 == 0) goto L15
            l5.a0 r1 = r9.getDecorationBoxCoordinates()
            r2 = 0
            if (r1 == 0) goto L13
            r3 = 0
            r4 = 2
            u4.g r2 = kotlin.InterfaceC2371a0.U(r1, r0, r3, r4, r2)
        L13:
            if (r2 != 0) goto L1b
        L15:
            u4.g$a r0 = u4.g.INSTANCE
            u4.g r2 = r0.a()
        L1b:
            c6.i0 r0 = r8.getOffsetMapping()
            c6.t0 r1 = r8.currentValue
            long r3 = r1.getSelection()
            int r1 = x5.z3.i(r3)
            int r0 = r0.b(r1)
            x5.s3 r1 = r9.getValue()
            u4.g r0 = r1.e(r0)
            float r1 = r0.getLeft()
            float r0 = r0.getTop()
            long r2 = r2.j()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r10 = (float) r10
            float r2 = r2 * r10
            float r0 = r0 + r2
            c6.i0 r10 = r8.getOffsetMapping()
            x5.s3 r9 = r9.getValue()
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r0
            r0 = 32
            long r0 = r1 << r0
            long r2 = r6 & r4
            long r0 = r0 | r2
            long r0 = u4.e.e(r0)
            int r9 = r9.x(r0)
            int r9 = r10.a(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.d2.b0(c3.y5, int):int");
    }

    public final List<c6.j> Z(z30.l<? super d2, ? extends c6.j> or2) {
        if (!z3.h(getSelection())) {
            return kotlin.collections.u.q(new CommitTextCommand("", 0), new SetSelectionCommand(z3.l(getSelection()), z3.l(getSelection())));
        }
        c6.j jVarInvoke = or2.invoke(this);
        if (jVarInvoke != null) {
            return kotlin.collections.u.e(jVarInvoke);
        }
        return null;
    }

    public final TextFieldValue a0() {
        return TextFieldValue.h(this.currentValue, getAnnotatedString(), getSelection(), null, 4, null);
    }

    public final d2 c0() {
        y5 y5Var;
        if (x().length() > 0 && (y5Var = this.layoutResultProxy) != null) {
            U(b0(y5Var, 1));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final d2 d0() {
        y5 y5Var;
        if (x().length() > 0 && (y5Var = this.layoutResultProxy) != null) {
            U(b0(y5Var, -1));
        }
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }
}
