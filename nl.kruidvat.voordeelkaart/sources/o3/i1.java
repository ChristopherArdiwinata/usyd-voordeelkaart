package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o3.Selection;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\b*\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lx5/s3;", "layoutResult", "", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Lx5/z3;", "previousSelectionRange", "", "isStartOfSelection", "isStartHandle", "Lo3/g1;", "b", "(Lx5/s3;IIIJZZ)Lo3/g1;", "Lo3/l0;", "layout", "c", "(Lo3/l0;Lo3/g1;)Z", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1 {
    public static final g1 b(TextLayoutResult textLayoutResult, int i11, int i12, int i13, long j11, boolean z11, boolean z12) {
        return new SingleSelectionLayout(z12, 1, 1, z11 ? null : new Selection(new Selection.AnchorInfo(f1.a(textLayoutResult, z3.n(j11)), z3.n(j11), 1L), new Selection.AnchorInfo(f1.a(textLayoutResult, z3.i(j11)), z3.i(j11), 1L), z3.m(j11)), new j0(1L, 1, i11, i12, i13, textLayoutResult));
    }

    public static final boolean c(Selection selection, g1 g1Var) {
        if (selection == null || g1Var == null) {
            return true;
        }
        if (selection.getStart().getSelectableId() == selection.getEnd().getSelectableId()) {
            return selection.getStart().getOffset() == selection.getEnd().getOffset();
        }
        if ((selection.getHandlesCrossed() ? selection.getStart() : selection.getEnd()).getOffset() != 0) {
            return false;
        }
        if (g1Var.d().l() != (selection.getHandlesCrossed() ? selection.getEnd() : selection.getStart()).getOffset()) {
            return false;
        }
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        j0Var.f45117a = true;
        g1Var.i(new z30.l() { // from class: o3.h1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i1.d(j0Var, (j0) obj);
            }
        });
        return j0Var.f45117a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(kotlin.jvm.internal.j0 j0Var, j0 j0Var2) {
        if (j0Var2.c().length() > 0) {
            j0Var.f45117a = false;
        }
        return l30.j0.f45804a;
    }
}
