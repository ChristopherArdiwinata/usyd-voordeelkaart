package n5;

import com.adyen.threeds2.R;
import kotlin.C2402i;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2398h;
import kotlin.InterfaceC2406j;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import o4.m;
import v4.a3;

/* JADX INFO: compiled from: DelegatableNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u000b¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010\"\u001a\u00020!*\u00020\u000b¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010%\u001a\u00020$*\u00020\u000b¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010(\u001a\u00020'*\u00020\u000b¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010,\u001a\u00020\b*\u00020\u000b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u0004\u0018\u00010.*\u00020\u000b¢\u0006\u0004\b/\u00100\u001a\u0015\u00102\u001a\u0004\u0018\u000101*\u00020\u0006H\u0000¢\u0006\u0004\b2\u00103\u001a\u001d\u00104\u001a\u0004\u0018\u00010\u0006*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b4\u00105\"\u0018\u00108\u001a\u00020\u0001*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Ln5/j0;", "", "zOrder", "Lb4/c;", "g", "(Ln5/j0;Z)Lb4/c;", "Lo4/m$c;", "node", "Ll30/j0;", "c", "(Lb4/c;Lo4/m$c;Z)V", "Ln5/j;", "Ln5/h1;", "type", "h", "(Ln5/j;I)Z", "kind", "Ln5/f1;", "l", "(Ln5/j;I)Ln5/f1;", "q", "(Ln5/j;)Ln5/j0;", "Lu5/s;", "s", "(Ln5/j;)Lu5/s;", "Ln5/q1;", "r", "(Ln5/j;)Ln5/q1;", "k", "(Ln5/j;)V", "Ll6/e;", "m", "(Ln5/j;)Ll6/e;", "Lv4/a3;", "n", "(Ln5/j;)Lv4/a3;", "Ll6/u;", "p", "(Ln5/j;)Ll6/u;", "Ll5/a0;", "o", "(Ln5/j;)Ll5/a0;", "Lu4/e;", "delta", "e", "(Ln5/j;J)V", "Ll5/h;", "f", "(Ln5/j;)Ll5/h;", "Ln5/e0;", "d", "(Lo4/m$c;)Ln5/e0;", "j", "(Lb4/c;)Lo4/m$c;", "i", "(Ln5/j;)Z", "isDelegationRoot", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(b4.c<m.c> cVar, m.c cVar2, boolean z11) {
        b4.c<j0> cVarG = g(q(cVar2), z11);
        int iL = cVarG.getSize() - 1;
        j0[] j0VarArr = cVarG.content;
        if (iL < j0VarArr.length) {
            while (iL >= 0) {
                cVar.b(j0VarArr[iL].getNodes().getHead());
                iL--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final e0 d(m.c cVar) {
        if ((h1.a(2) & cVar.getKindSet()) != 0) {
            if (cVar instanceof e0) {
                return (e0) cVar;
            }
            if (cVar instanceof m) {
                m.c cVarA3 = ((m) cVar).getDelegate();
                while (cVarA3 != 0) {
                    if (cVarA3 instanceof e0) {
                        return (e0) cVarA3;
                    }
                    cVarA3 = (!(cVarA3 instanceof m) || (h1.a(2) & cVarA3.getKindSet()) == 0) ? cVarA3.getChild() : ((m) cVarA3).getDelegate();
                }
            }
        }
        return null;
    }

    public static final void e(j jVar, long j11) {
        r(jVar).l(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final InterfaceC2398h f(j jVar) {
        d1 nodes;
        ?? r62;
        int iA = h1.a(8388608) | h1.a(32);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = jVar.getNode().getParent();
        j0 j0VarQ = q(jVar);
        while (j0VarQ != null) {
            ?? parent2 = parent;
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent2 != 0) {
                    if ((parent2.getKindSet() & iA) != 0) {
                        if ((h1.a(8388608) & parent2.getKindSet()) != 0) {
                            if (!(parent2 instanceof InterfaceC2406j)) {
                                if (parent2 instanceof m) {
                                    m.c cVarA3 = ((m) parent2).getDelegate();
                                    parent2 = 0;
                                    while (cVarA3 != null) {
                                        if (cVarA3 instanceof InterfaceC2406j) {
                                            parent2 = cVarA3;
                                        }
                                        cVarA3 = cVarA3.getChild();
                                        parent2 = parent2;
                                    }
                                } else {
                                    parent2 = 0;
                                }
                            }
                            InterfaceC2406j interfaceC2406j = (InterfaceC2406j) parent2;
                            if (interfaceC2406j != null) {
                                return interfaceC2406j.W1();
                            }
                            return null;
                        }
                        if ((h1.a(32) & parent2.getKindSet()) == 0) {
                            continue;
                        } else {
                            if (parent2 instanceof m5.h) {
                                r62 = parent2;
                            } else if (parent2 instanceof m) {
                                m.c cVarA32 = ((m) parent2).getDelegate();
                                r62 = 0;
                                while (cVarA32 != null) {
                                    if (cVarA32 instanceof m5.h) {
                                        r62 = cVarA32;
                                    }
                                    cVarA32 = cVarA32.getChild();
                                    r62 = r62;
                                }
                            } else {
                                r62 = 0;
                            }
                            m5.h hVar = (m5.h) r62;
                            if (hVar != null && hVar.A0().a(C2402i.a())) {
                                return (InterfaceC2398h) hVar.A0().b(C2402i.a());
                            }
                        }
                    }
                    parent2 = parent2.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    private static final b4.c<j0> g(j0 j0Var, boolean z11) {
        return z11 ? j0Var.J0() : j0Var.K0();
    }

    public static final boolean h(j jVar, int i11) {
        return (jVar.getNode().getAggregateChildKindSet() & i11) != 0;
    }

    public static final boolean i(j jVar) {
        return jVar.getNode() == jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m.c j(b4.c<m.c> cVar) {
        if (cVar == null || cVar.getSize() == 0) {
            return null;
        }
        return cVar.r(cVar.getSize() - 1);
    }

    public static final void k(j jVar) {
        q(jVar).C1();
    }

    public static final f1 l(j jVar, int i11) {
        f1 coordinator = jVar.getNode().getCoordinator();
        kotlin.jvm.internal.s.f(coordinator);
        if (coordinator.X2() != jVar || !i1.i(i11)) {
            return coordinator;
        }
        f1 f1VarZ2 = coordinator.getWrapped();
        kotlin.jvm.internal.s.f(f1VarZ2);
        return f1VarZ2;
    }

    public static final l6.e m(j jVar) {
        return q(jVar).getDensity();
    }

    public static final a3 n(j jVar) {
        return r(jVar).getGraphicsContext();
    }

    public static final InterfaceC2371a0 o(j jVar) {
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        InterfaceC2371a0 interfaceC2371a0D = l(jVar, h1.a(2)).D();
        if (!interfaceC2371a0D.d()) {
            k5.a.c("LayoutCoordinates is not attached.");
        }
        return interfaceC2371a0D;
    }

    public static final l6.u p(j jVar) {
        return q(jVar).getLayoutDirection();
    }

    public static final j0 q(j jVar) {
        f1 coordinator = jVar.getNode().getCoordinator();
        if (coordinator != null) {
            return coordinator.getLayoutNode();
        }
        k5.a.d("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new KotlinNothingValueException();
    }

    public static final q1 r(j jVar) {
        q1 owner = q(jVar).getOwner();
        if (owner != null) {
            return owner;
        }
        k5.a.d("This node does not have an owner.");
        throw new KotlinNothingValueException();
    }

    public static final u5.s s(j jVar) {
        return q(jVar);
    }
}
