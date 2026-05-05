package n5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import n5.j0;
import n5.v0;

/* JADX INFO: compiled from: LayoutTreeConsistencyChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001b"}, d2 = {"Ln5/q0;", "", "Ln5/j0;", "root", "Ln5/p;", "relayoutNodes", "", "Ln5/v0$a;", "postponedMeasureRequests", "<init>", "(Ln5/j0;Ln5/p;Ljava/util/List;)V", "node", "", "c", "(Ln5/j0;)Z", "b", "", "f", "(Ln5/j0;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ll30/j0;", "a", "()V", "Ln5/j0;", "Ln5/p;", "Ljava/util/List;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p relayoutNodes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<v0.a> postponedMeasureRequests;

    public q0(j0 j0Var, p pVar, List<v0.a> list) {
        this.root = j0Var;
        this.relayoutNodes = pVar;
        this.postponedMeasureRequests = list;
    }

    private final boolean b(j0 j0Var) {
        v0.a aVar;
        j0 j0VarC0 = j0Var.C0();
        v0.a aVar2 = null;
        j0.e eVarJ0 = j0VarC0 != null ? j0VarC0.j0() : null;
        if (j0Var.F() || (j0Var.D0() != Integer.MAX_VALUE && j0VarC0 != null && j0VarC0.F())) {
            if (j0Var.q0()) {
                List<v0.a> list = this.postponedMeasureRequests;
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        aVar = null;
                        break;
                    }
                    aVar = list.get(i11);
                    v0.a aVar3 = aVar;
                    if (kotlin.jvm.internal.s.e(aVar3.getNode(), j0Var) && !aVar3.getIsLookahead()) {
                        break;
                    }
                    i11++;
                }
                if (aVar != null) {
                    return true;
                }
            }
            if (j0Var.getIsDeactivated()) {
                return true;
            }
            if (j0Var.q0()) {
                return this.relayoutNodes.e(j0Var) || j0Var.j0() == j0.e.LookaheadMeasuring || (j0VarC0 != null && j0VarC0.q0()) || ((j0VarC0 != null && j0VarC0.l0()) || eVarJ0 == j0.e.Measuring);
            }
            if (j0Var.i0()) {
                if (!this.relayoutNodes.e(j0Var) && j0VarC0 != null && !j0VarC0.q0() && !j0VarC0.i0() && eVarJ0 != j0.e.Measuring && eVarJ0 != j0.e.LayingOut) {
                    List<v0.a> list2 = this.postponedMeasureRequests;
                    int size2 = list2.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            if (j0Var.j0() == j0.e.Measuring || j0Var.j0() == j0.e.LayingOut) {
                                break;
                            }
                            return false;
                        }
                        if (kotlin.jvm.internal.s.e(list2.get(i12).getNode(), j0Var)) {
                            break;
                        }
                        i12++;
                    }
                }
                return true;
            }
        }
        if (kotlin.jvm.internal.s.e(j0Var.Y0(), Boolean.TRUE)) {
            if (j0Var.l0()) {
                List<v0.a> list3 = this.postponedMeasureRequests;
                int size3 = list3.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        break;
                    }
                    v0.a aVar4 = list3.get(i13);
                    v0.a aVar5 = aVar4;
                    if (kotlin.jvm.internal.s.e(aVar5.getNode(), j0Var) && aVar5.getIsLookahead()) {
                        aVar2 = aVar4;
                        break;
                    }
                    i13++;
                }
                if (aVar2 != null) {
                    return true;
                }
            }
            if (j0Var.l0()) {
                return this.relayoutNodes.f(j0Var, true) || (j0VarC0 != null && j0VarC0.l0()) || eVarJ0 == j0.e.LookaheadMeasuring || (j0VarC0 != null && j0VarC0.q0() && kotlin.jvm.internal.s.e(j0Var.getLookaheadRoot(), j0Var));
            }
            if (j0Var.k0() && !this.relayoutNodes.f(j0Var, true) && j0VarC0 != null && !j0VarC0.l0() && !j0VarC0.k0() && eVarJ0 != j0.e.LookaheadMeasuring && eVarJ0 != j0.e.LookaheadLayingOut && (!j0VarC0.i0() || !kotlin.jvm.internal.s.e(j0Var.getLookaheadRoot(), j0Var))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(j0 node) {
        if (!b(node)) {
            return false;
        }
        List<j0> listR = node.R();
        int size = listR.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!c(listR.get(i11))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tree state:");
        kotlin.jvm.internal.s.h(sb2, "append(...)");
        sb2.append('\n');
        kotlin.jvm.internal.s.h(sb2, "append(...)");
        e(this, sb2, this.root, 0);
        return sb2.toString();
    }

    private static final void e(q0 q0Var, StringBuilder sb2, j0 j0Var, int i11) {
        String strF = q0Var.f(j0Var);
        if (strF.length() > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append("..");
            }
            sb2.append(strF);
            kotlin.jvm.internal.s.h(sb2, "append(...)");
            sb2.append('\n');
            kotlin.jvm.internal.s.h(sb2, "append(...)");
            i11++;
        }
        List<j0> listR = j0Var.R();
        int size = listR.size();
        for (int i13 = 0; i13 < size; i13++) {
            e(q0Var, sb2, listR.get(i13), i11);
        }
    }

    private final String f(j0 node) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(node);
        StringBuilder sb3 = new StringBuilder();
        sb3.append('[');
        sb3.append(node.j0());
        sb3.append(']');
        sb2.append(sb3.toString());
        if (!node.F()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + node.s0() + ']');
        if (!b(node)) {
            sb2.append("[INCONSISTENT]");
        }
        return sb2.toString();
    }

    public final void a() {
        if (c(this.root)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
