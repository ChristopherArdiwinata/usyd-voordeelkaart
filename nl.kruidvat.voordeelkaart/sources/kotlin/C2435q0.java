package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n5.j0;
import n5.t0;

/* JADX INFO: renamed from: l5.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LookaheadLayoutCoordinates.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Ln5/t0;", "a", "(Ln5/t0;)Ln5/t0;", "rootLookaheadDelegate", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2435q0 {
    public static final t0 a(t0 t0Var) {
        j0 layoutNode = t0Var.getLayoutNode();
        while (true) {
            j0 j0VarC0 = layoutNode.C0();
            if ((j0VarC0 != null ? j0VarC0.getLookaheadRoot() : null) == null) {
                t0 lookaheadDelegate = layoutNode.y0().getLookaheadDelegate();
                s.f(lookaheadDelegate);
                return lookaheadDelegate;
            }
            j0 j0VarC02 = layoutNode.C0();
            j0 lookaheadRoot = j0VarC02 != null ? j0VarC02.getLookaheadRoot() : null;
            s.f(lookaheadRoot);
            if (lookaheadRoot.getIsVirtualLookaheadRoot()) {
                layoutNode = layoutNode.C0();
                s.f(layoutNode);
            } else {
                j0 j0VarC03 = layoutNode.C0();
                s.f(j0VarC03);
                layoutNode = j0VarC03.getLookaheadRoot();
                s.f(layoutNode);
            }
        }
    }
}
