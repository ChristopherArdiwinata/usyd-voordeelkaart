package m3;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.ui.platform.h3;
import c6.CommitTextCommand;
import c6.DeleteSurroundingTextCommand;
import c6.SetSelectionCommand;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.n3;
import kotlin.y5;
import o3.g2;
import v4.w3;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.a4;
import x5.l3;
import x5.p3;
import x5.z3;

/* JADX INFO: compiled from: HandwritingGesture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0016\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001b\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010 \u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\"\u0010#JA\u0010'\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b'\u0010(J9\u0010*\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b*\u0010+JA\u0010-\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020,2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b-\u0010.J3\u00101\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u0015\u001a\u0002002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b1\u00102J5\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b5\u00106J;\u00109\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00108\u001a\u0002072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b9\u0010:J+\u0010<\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020;2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010?\u001a\u00020>*\u00020\rH\u0002¢\u0006\u0004\b?\u0010@JC\u0010A\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0006\u001a\u00020;2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0000¢\u0006\u0004\bA\u0010BJ/\u0010F\u001a\u000207*\u00020\u00042\u0006\u0010\u0006\u001a\u00020C2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010E\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lm3/z0;", "", "<init>", "()V", "Lc3/n3;", "Landroid/view/inputmethod/SelectGesture;", "gesture", "Lo3/g2;", "textSelectionManager", "Lkotlin/Function1;", "Lc6/j;", "Ll30/j0;", "editCommandConsumer", "", "m", "(Lc3/n3;Landroid/view/inputmethod/SelectGesture;Lo3/g2;Lz30/l;)I", "textFieldSelectionManager", "t", "(Lc3/n3;Landroid/view/inputmethod/SelectGesture;Lo3/g2;)V", "Landroid/view/inputmethod/DeleteGesture;", "Lx5/e;", "text", "d", "(Lc3/n3;Landroid/view/inputmethod/DeleteGesture;Lx5/e;Lz30/l;)I", "p", "(Lc3/n3;Landroid/view/inputmethod/DeleteGesture;Lo3/g2;)V", "Landroid/view/inputmethod/SelectRangeGesture;", "n", "(Lc3/n3;Landroid/view/inputmethod/SelectRangeGesture;Lo3/g2;Lz30/l;)I", "u", "(Lc3/n3;Landroid/view/inputmethod/SelectRangeGesture;Lo3/g2;)V", "Landroid/view/inputmethod/DeleteRangeGesture;", "e", "(Lc3/n3;Landroid/view/inputmethod/DeleteRangeGesture;Lx5/e;Lz30/l;)I", "q", "(Lc3/n3;Landroid/view/inputmethod/DeleteRangeGesture;Lo3/g2;)V", "Landroid/view/inputmethod/JoinOrSplitGesture;", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "j", "(Lc3/n3;Landroid/view/inputmethod/JoinOrSplitGesture;Lx5/e;Landroidx/compose/ui/platform/h3;Lz30/l;)I", "Landroid/view/inputmethod/InsertGesture;", "h", "(Lc3/n3;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/ui/platform/h3;Lz30/l;)I", "Landroid/view/inputmethod/RemoveSpaceGesture;", "k", "(Lc3/n3;Landroid/view/inputmethod/RemoveSpaceGesture;Lx5/e;Landroidx/compose/ui/platform/h3;Lz30/l;)I", "offset", "", "i", "(ILjava/lang/String;Lz30/l;)V", "Lx5/z3;", "range", "o", "(JLo3/g2;Lz30/l;)V", "", "adjustRange", "f", "(JLx5/e;ZLz30/l;)V", "Landroid/view/inputmethod/HandwritingGesture;", "c", "(Landroid/view/inputmethod/HandwritingGesture;Lz30/l;)I", "Lx5/l3;", "v", "(I)I", "g", "(Lc3/n3;Landroid/view/inputmethod/HandwritingGesture;Lo3/g2;Landroidx/compose/ui/platform/h3;Lz30/l;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "r", "(Lc3/n3;Landroid/view/inputmethod/PreviewableHandwritingGesture;Lo3/g2;Landroid/os/CancellationSignal;)Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f49141a = new z0();

    private z0() {
    }

    private final int c(HandwritingGesture gesture, z30.l<? super c6.j, l30.j0> editCommandConsumer) {
        String fallbackText = gesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        editCommandConsumer.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    private final int d(n3 n3Var, DeleteGesture deleteGesture, x5.e eVar, z30.l<? super c6.j, l30.j0> lVar) {
        int iV = v(deleteGesture.getGranularity());
        long jR = a1.r(n3Var, w3.f(deleteGesture.getDeletionArea()), iV, p3.INSTANCE.h());
        if (z3.h(jR)) {
            return f49141a.c(deleteGesture, lVar);
        }
        f(jR, eVar, l3.d(iV, l3.INSTANCE.b()), lVar);
        return 1;
    }

    private final int e(n3 n3Var, DeleteRangeGesture deleteRangeGesture, x5.e eVar, z30.l<? super c6.j, l30.j0> lVar) {
        int iV = v(deleteRangeGesture.getGranularity());
        long jS = a1.s(n3Var, w3.f(deleteRangeGesture.getDeletionStartArea()), w3.f(deleteRangeGesture.getDeletionEndArea()), iV, p3.INSTANCE.h());
        if (z3.h(jS)) {
            return f49141a.c(deleteRangeGesture, lVar);
        }
        f(jS, eVar, l3.d(iV, l3.INSTANCE.b()), lVar);
        return 1;
    }

    private final void f(long range, x5.e text, boolean adjustRange, z30.l<? super c6.j, l30.j0> editCommandConsumer) {
        if (adjustRange) {
            range = a1.j(range, text);
        }
        editCommandConsumer.invoke(a1.k(new SetSelectionCommand(z3.i(range), z3.i(range)), new DeleteSurroundingTextCommand(z3.j(range), 0)));
    }

    private final int h(n3 n3Var, InsertGesture insertGesture, h3 h3Var, z30.l<? super c6.j, l30.j0> lVar) {
        y5 y5VarN;
        TextLayoutResult value;
        if (h3Var == null) {
            return c(insertGesture, lVar);
        }
        int iN = a1.n(n3Var, a1.z(insertGesture.getInsertionPoint()), h3Var);
        if (iN == -1 || !((y5VarN = n3Var.n()) == null || (value = y5VarN.getValue()) == null || !a1.t(value, iN))) {
            return c(insertGesture, lVar);
        }
        i(iN, insertGesture.getTextToInsert(), lVar);
        return 1;
    }

    private final void i(int offset, String text, z30.l<? super c6.j, l30.j0> editCommandConsumer) {
        editCommandConsumer.invoke(a1.k(new SetSelectionCommand(offset, offset), new CommitTextCommand(text, 1)));
    }

    private final int j(n3 n3Var, JoinOrSplitGesture joinOrSplitGesture, x5.e eVar, h3 h3Var, z30.l<? super c6.j, l30.j0> lVar) {
        y5 y5VarN;
        TextLayoutResult value;
        if (h3Var == null) {
            return c(joinOrSplitGesture, lVar);
        }
        int iN = a1.n(n3Var, a1.z(joinOrSplitGesture.getJoinOrSplitPoint()), h3Var);
        if (iN == -1 || !((y5VarN = n3Var.n()) == null || (value = y5VarN.getValue()) == null || !a1.t(value, iN))) {
            return c(joinOrSplitGesture, lVar);
        }
        long jY = a1.y(eVar, iN);
        if (z3.h(jY)) {
            i(z3.n(jY), " ", lVar);
        } else {
            f(jY, eVar, false, lVar);
        }
        return 1;
    }

    private final int k(n3 n3Var, RemoveSpaceGesture removeSpaceGesture, x5.e eVar, h3 h3Var, z30.l<? super c6.j, l30.j0> lVar) {
        y5 y5VarN = n3Var.n();
        long jP = a1.p(y5VarN != null ? y5VarN.getValue() : null, a1.z(removeSpaceGesture.getStartPoint()), a1.z(removeSpaceGesture.getEndPoint()), n3Var.m(), h3Var);
        if (z3.h(jP)) {
            return f49141a.c(removeSpaceGesture, lVar);
        }
        final kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        l0Var.f45121a = -1;
        final kotlin.jvm.internal.l0 l0Var2 = new kotlin.jvm.internal.l0();
        l0Var2.f45121a = -1;
        String strL = new x60.o("\\s+").l(a4.e(eVar, jP), new z30.l() { // from class: m3.y0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z0.l(l0Var, l0Var2, (x60.k) obj);
            }
        });
        if (l0Var.f45121a == -1 || l0Var2.f45121a == -1) {
            return c(removeSpaceGesture, lVar);
        }
        int iN = z3.n(jP) + l0Var.f45121a;
        int iN2 = z3.n(jP) + l0Var2.f45121a;
        String strSubstring = strL.substring(l0Var.f45121a, strL.length() - (z3.j(jP) - l0Var2.f45121a));
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        lVar.invoke(a1.k(new SetSelectionCommand(iN, iN2), new CommitTextCommand(strSubstring, 1)));
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(kotlin.jvm.internal.l0 l0Var, kotlin.jvm.internal.l0 l0Var2, x60.k kVar) {
        if (l0Var.f45121a == -1) {
            l0Var.f45121a = kVar.c().getFirst();
        }
        l0Var2.f45121a = kVar.c().getLast() + 1;
        return "";
    }

    private final int m(n3 n3Var, SelectGesture selectGesture, g2 g2Var, z30.l<? super c6.j, l30.j0> lVar) {
        long jR = a1.r(n3Var, w3.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), p3.INSTANCE.h());
        if (z3.h(jR)) {
            return f49141a.c(selectGesture, lVar);
        }
        o(jR, g2Var, lVar);
        return 1;
    }

    private final int n(n3 n3Var, SelectRangeGesture selectRangeGesture, g2 g2Var, z30.l<? super c6.j, l30.j0> lVar) {
        long jS = a1.s(n3Var, w3.f(selectRangeGesture.getSelectionStartArea()), w3.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), p3.INSTANCE.h());
        if (z3.h(jS)) {
            return f49141a.c(selectRangeGesture, lVar);
        }
        o(jS, g2Var, lVar);
        return 1;
    }

    private final void o(long range, g2 textSelectionManager, z30.l<? super c6.j, l30.j0> editCommandConsumer) {
        editCommandConsumer.invoke(new SetSelectionCommand(z3.n(range), z3.i(range)));
        if (textSelectionManager != null) {
            textSelectionManager.M(true);
        }
    }

    private final void p(n3 n3Var, DeleteGesture deleteGesture, g2 g2Var) {
        if (g2Var != null) {
            g2Var.C0(a1.r(n3Var, w3.f(deleteGesture.getDeletionArea()), v(deleteGesture.getGranularity()), p3.INSTANCE.h()));
        }
    }

    private final void q(n3 n3Var, DeleteRangeGesture deleteRangeGesture, g2 g2Var) {
        if (g2Var != null) {
            g2Var.C0(a1.s(n3Var, w3.f(deleteRangeGesture.getDeletionStartArea()), w3.f(deleteRangeGesture.getDeletionEndArea()), v(deleteRangeGesture.getGranularity()), p3.INSTANCE.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(g2 g2Var) {
        if (g2Var != null) {
            g2Var.B();
        }
    }

    private final void t(n3 n3Var, SelectGesture selectGesture, g2 g2Var) {
        if (g2Var != null) {
            g2Var.P0(a1.r(n3Var, w3.f(selectGesture.getSelectionArea()), v(selectGesture.getGranularity()), p3.INSTANCE.h()));
        }
    }

    private final void u(n3 n3Var, SelectRangeGesture selectRangeGesture, g2 g2Var) {
        if (g2Var != null) {
            g2Var.P0(a1.s(n3Var, w3.f(selectRangeGesture.getSelectionStartArea()), w3.f(selectRangeGesture.getSelectionEndArea()), v(selectRangeGesture.getGranularity()), p3.INSTANCE.h()));
        }
    }

    private final int v(int i11) {
        return i11 != 1 ? i11 != 2 ? l3.INSTANCE.a() : l3.INSTANCE.a() : l3.INSTANCE.b();
    }

    public final int g(n3 n3Var, HandwritingGesture handwritingGesture, g2 g2Var, h3 h3Var, z30.l<? super c6.j, l30.j0> lVar) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        x5.e untransformedText = n3Var.getUntransformedText();
        if (untransformedText == null) {
            return 3;
        }
        y5 y5VarN = n3Var.n();
        if (!kotlin.jvm.internal.s.e(untransformedText, (y5VarN == null || (value = y5VarN.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return 3;
        }
        if (j0.a(handwritingGesture)) {
            return m(n3Var, s0.a(handwritingGesture), g2Var, lVar);
        }
        if (t0.a(handwritingGesture)) {
            return d(n3Var, u0.a(handwritingGesture), untransformedText, lVar);
        }
        if (v0.a(handwritingGesture)) {
            return n(n3Var, w0.a(handwritingGesture), g2Var, lVar);
        }
        if (k0.a(handwritingGesture)) {
            return e(n3Var, l0.a(handwritingGesture), untransformedText, lVar);
        }
        if (m0.a(handwritingGesture)) {
            return j(n3Var, n0.a(handwritingGesture), untransformedText, h3Var, lVar);
        }
        if (o0.a(handwritingGesture)) {
            return h(n3Var, p0.a(handwritingGesture), h3Var, lVar);
        }
        if (q0.a(handwritingGesture)) {
            return k(n3Var, r0.a(handwritingGesture), untransformedText, h3Var, lVar);
        }
        return 2;
    }

    public final boolean r(n3 n3Var, PreviewableHandwritingGesture previewableHandwritingGesture, final g2 g2Var, CancellationSignal cancellationSignal) {
        TextLayoutResult value;
        TextLayoutInput layoutInput;
        x5.e untransformedText = n3Var.getUntransformedText();
        if (untransformedText == null) {
            return false;
        }
        y5 y5VarN = n3Var.n();
        if (!kotlin.jvm.internal.s.e(untransformedText, (y5VarN == null || (value = y5VarN.getValue()) == null || (layoutInput = value.getLayoutInput()) == null) ? null : layoutInput.getText())) {
            return false;
        }
        if (j0.a(previewableHandwritingGesture)) {
            t(n3Var, s0.a(previewableHandwritingGesture), g2Var);
        } else if (t0.a(previewableHandwritingGesture)) {
            p(n3Var, u0.a(previewableHandwritingGesture), g2Var);
        } else if (v0.a(previewableHandwritingGesture)) {
            u(n3Var, w0.a(previewableHandwritingGesture), g2Var);
        } else {
            if (!k0.a(previewableHandwritingGesture)) {
                return false;
            }
            q(n3Var, l0.a(previewableHandwritingGesture), g2Var);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: m3.x0
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                z0.s(g2Var);
            }
        });
        return true;
    }
}
