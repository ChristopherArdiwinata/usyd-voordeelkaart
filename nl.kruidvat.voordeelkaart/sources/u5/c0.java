package u5;

import android.os.Trace;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC2399h0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e\"\u001e\u0010\u0013\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0010\u0010\u0003¨\u0006\u0014"}, d2 = {"Lu5/x;", "", "d", "(Lu5/x;)Z", "Lu5/b0;", "", "customRootNodeId", "Lkotlin/Function1;", "shouldIgnoreNode", "Lf2/q;", "Lu5/z;", "a", "(Lu5/b0;ILz30/l;)Lf2/q;", "Lu4/g;", "Lu4/g;", "DefaultFakeNodeBounds", "c", "isHidden$annotations", "(Lu5/x;)V", "isHidden", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u4.g f75109a = new u4.g(0.0f, 0.0f, 10.0f, 10.0f);

    public static final f2.q<z> a(b0 b0Var, int i11, z30.l<? super x, Boolean> lVar) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            x xVarD = b0Var.d();
            if (xVarD.getLayoutNode().F() && xVarD.getLayoutNode().d()) {
                f2.j0 j0Var = new f2.j0(48);
                j0 j0VarA = k0.a();
                j0VarA.b(l6.r.b(xVarD.k()));
                b(j0VarA, xVarD, i11, j0Var, lVar, xVarD, k0.a());
                return j0Var;
            }
            return f2.r.a();
        } finally {
            Trace.endSection();
        }
    }

    private static final void b(j0 j0Var, x xVar, int i11, f2.j0<z> j0Var2, z30.l<? super x, Boolean> lVar, x xVar2, j0 j0Var3) {
        InterfaceC2399h0 interfaceC2399h0R;
        j0 j0Var4 = j0Var3;
        boolean z11 = (xVar2.getLayoutNode().F() && xVar2.getLayoutNode().d()) ? false : true;
        if (!j0Var.isEmpty() || xVar2.getId() == xVar.getId()) {
            if (!z11 || xVar2.getIsFake()) {
                l6.q qVarB = l6.r.b(xVar2.x());
                j0Var4.b(qVarB);
                int id2 = xVar2.getId() == xVar.getId() ? i11 : xVar2.getId();
                if (!j0Var4.a(j0Var)) {
                    if (xVar2.getIsFake()) {
                        x xVarT = xVar2.t();
                        j0Var2.r(id2, new z(xVar2, l6.r.b((xVarT == null || (interfaceC2399h0R = xVarT.r()) == null || !interfaceC2399h0R.F()) ? f75109a : xVarT.k())));
                        return;
                    } else {
                        if (id2 == i11) {
                            j0Var2.r(id2, new z(xVar2, j0Var3.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                j0Var2.r(id2, new z(xVar2, j0Var4.getBounds()));
                List<x> listV = xVar2.v();
                int size = listV.size() - 1;
                while (-1 < size) {
                    if (!lVar.invoke(listV.get(size)).booleanValue()) {
                        b(j0Var, xVar, i11, j0Var2, lVar, listV.get(size), j0Var4);
                    }
                    size--;
                    j0Var4 = j0Var3;
                }
                if (d(xVar2)) {
                    j0Var.c(qVarB);
                }
            }
        }
    }

    public static final boolean c(x xVar) {
        if (xVar.B()) {
            return true;
        }
        q unmergedConfig = xVar.getUnmergedConfig();
        d0 d0Var = d0.f75112a;
        return unmergedConfig.d(d0Var.l()) || xVar.getUnmergedConfig().d(d0Var.q());
    }

    public static final boolean d(x xVar) {
        if (c(xVar)) {
            return false;
        }
        return xVar.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || xVar.getUnmergedConfig().f();
    }
}
