package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.y3;
import o3.Selection;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: SelectionAdjustment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\t*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\"\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lo3/g1;", "Lo3/j0;", "info", "Lo3/l0$a;", "previousSelectionAnchor", "l", "(Lo3/g1;Lo3/j0;Lo3/l0$a;)Lo3/l0$a;", "", "currentRawOffset", "", "isStart", "j", "(Lo3/j0;IZ)Z", "currentLine", "currentOffset", "otherOffset", "crossed", "k", "(Lo3/j0;IIIZZ)Lo3/l0$a;", "layout", "Lo3/n;", "boundaryFunction", "Lo3/l0;", "e", "(Lo3/g1;Lo3/n;)Lo3/l0;", "slot", "f", "(Lo3/j0;ZZILo3/n;)Lo3/l0$a;", "h", "(Lo3/l0;Lo3/g1;)Lo3/l0;", "i", "newOffset", "g", "(Lo3/l0$a;Lo3/j0;I)Lo3/l0$a;", "currentRawLine", "anchorSnappedToWordBoundary", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection e(g1 g1Var, n nVar) {
        boolean z11 = g1Var.f() == p.CROSSED;
        return new Selection(f(g1Var.k(), z11, true, g1Var.getStartSlot(), nVar), f(g1Var.j(), z11, false, g1Var.getEndSlot(), nVar), z11);
    }

    private static final Selection.AnchorInfo f(j0 j0Var, boolean z11, boolean z12, int i11, n nVar) {
        int rawStartHandleOffset = z12 ? j0Var.getRawStartHandleOffset() : j0Var.getRawEndHandleOffset();
        if (i11 != j0Var.getSlot()) {
            return j0Var.a(rawStartHandleOffset);
        }
        long jA = nVar.a(j0Var, rawStartHandleOffset);
        return j0Var.a(z11 ^ z12 ? z3.n(jA) : z3.i(jA));
    }

    private static final Selection.AnchorInfo g(Selection.AnchorInfo anchorInfo, j0 j0Var, int i11) {
        return Selection.AnchorInfo.b(anchorInfo, j0Var.getTextLayoutResult().c(i11), i11, 0L, 4, null);
    }

    public static final Selection h(Selection selection, g1 g1Var) {
        if (i1.c(selection, g1Var)) {
            return (g1Var.a() > 1 || g1Var.getPreviousSelection() == null || g1Var.getInfo().c().length() == 0) ? selection : i(selection, g1Var);
        }
        return selection;
    }

    private static final Selection i(Selection selection, g1 g1Var) {
        j0 j0VarC = g1Var.getInfo();
        String strC = j0VarC.c();
        int rawStartHandleOffset = j0VarC.getRawStartHandleOffset();
        int length = strC.length();
        if (rawStartHandleOffset == 0) {
            int iC = y3.c(strC, 0);
            return g1Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), j0VarC, iC), null, true, 2, null) : Selection.b(selection, null, g(selection.getEnd(), j0VarC, iC), false, 1, null);
        }
        if (rawStartHandleOffset == length) {
            int iD = y3.d(strC, length);
            return g1Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), j0VarC, iD), null, false, 2, null) : Selection.b(selection, null, g(selection.getEnd(), j0VarC, iD), true, 1, null);
        }
        Selection selectionH = g1Var.getPreviousSelection();
        boolean z11 = selectionH != null && selectionH.getHandlesCrossed();
        int iD2 = g1Var.getIsStartHandle() ^ z11 ? y3.d(strC, rawStartHandleOffset) : y3.c(strC, rawStartHandleOffset);
        return g1Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), j0VarC, iD2), null, z11, 2, null) : Selection.b(selection, null, g(selection.getEnd(), j0VarC, iD2), z11, 1, null);
    }

    private static final boolean j(j0 j0Var, int i11, boolean z11) {
        if (j0Var.getRawPreviousHandleOffset() == -1) {
            return true;
        }
        if (i11 == j0Var.getRawPreviousHandleOffset()) {
            return false;
        }
        return z11 ^ (j0Var.d() == p.CROSSED) ? i11 < j0Var.getRawPreviousHandleOffset() : i11 > j0Var.getRawPreviousHandleOffset();
    }

    private static final Selection.AnchorInfo k(j0 j0Var, int i11, int i12, int i13, boolean z11, boolean z12) {
        long jC = j0Var.getTextLayoutResult().C(i12);
        int iN = j0Var.getTextLayoutResult().q(z3.n(jC)) == i11 ? z3.n(jC) : i11 >= j0Var.getTextLayoutResult().n() ? j0Var.getTextLayoutResult().u(j0Var.getTextLayoutResult().n() - 1) : j0Var.getTextLayoutResult().u(i11);
        int i14 = j0Var.getTextLayoutResult().q(z3.i(jC)) == i11 ? z3.i(jC) : i11 >= j0Var.getTextLayoutResult().n() ? TextLayoutResult.p(j0Var.getTextLayoutResult(), j0Var.getTextLayoutResult().n() - 1, false, 2, null) : TextLayoutResult.p(j0Var.getTextLayoutResult(), i11, false, 2, null);
        if (iN == i13) {
            return j0Var.a(i14);
        }
        if (i14 == i13) {
            return j0Var.a(iN);
        }
        if (!(z11 ^ z12) ? i12 >= iN : i12 > i14) {
            iN = i14;
        }
        return j0Var.a(iN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection.AnchorInfo l(final g1 g1Var, final j0 j0Var, Selection.AnchorInfo anchorInfo) {
        final int rawStartHandleOffset = g1Var.getIsStartHandle() ? j0Var.getRawStartHandleOffset() : j0Var.getRawEndHandleOffset();
        if ((g1Var.getIsStartHandle() ? g1Var.getStartSlot() : g1Var.getEndSlot()) != j0Var.getSlot()) {
            return j0Var.a(rawStartHandleOffset);
        }
        l30.q qVar = l30.q.NONE;
        final l30.m mVarA = l30.n.a(qVar, new z30.a() { // from class: o3.s0
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(u0.m(j0Var, rawStartHandleOffset));
            }
        });
        final int rawEndHandleOffset = g1Var.getIsStartHandle() ? j0Var.getRawEndHandleOffset() : j0Var.getRawStartHandleOffset();
        l30.m mVarA2 = l30.n.a(qVar, new z30.a() { // from class: o3.t0
            @Override // z30.a
            public final Object invoke() {
                return u0.o(j0Var, rawStartHandleOffset, rawEndHandleOffset, g1Var, mVarA);
            }
        });
        if (j0Var.getSelectableId() != anchorInfo.getSelectableId()) {
            return p(mVarA2);
        }
        int rawPreviousHandleOffset = j0Var.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return anchorInfo;
        }
        if (n(mVarA) != j0Var.getTextLayoutResult().q(rawPreviousHandleOffset)) {
            return p(mVarA2);
        }
        int offset = anchorInfo.getOffset();
        long jC = j0Var.getTextLayoutResult().C(offset);
        return !j(j0Var, rawStartHandleOffset, g1Var.getIsStartHandle()) ? j0Var.a(rawStartHandleOffset) : (offset == z3.n(jC) || offset == z3.i(jC)) ? p(mVarA2) : j0Var.a(rawStartHandleOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(j0 j0Var, int i11) {
        return j0Var.getTextLayoutResult().q(i11);
    }

    private static final int n(l30.m<Integer> mVar) {
        return mVar.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection.AnchorInfo o(j0 j0Var, int i11, int i12, g1 g1Var, l30.m mVar) {
        return k(j0Var, n(mVar), i11, i12, g1Var.getIsStartHandle(), g1Var.f() == p.CROSSED);
    }

    private static final Selection.AnchorInfo p(l30.m<Selection.AnchorInfo> mVar) {
        return mVar.getValue();
    }
}
