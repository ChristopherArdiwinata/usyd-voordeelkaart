package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: TraversableNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Ln5/j;", "", "key", "Ln5/i2;", "a", "(Ln5/j;Ljava/lang/Object;)Ln5/i2;", "T", "b", "(Ln5/i2;)Ln5/i2;", "Lkotlin/Function1;", "", "block", "Ll30/j0;", "c", "(Ln5/j;Ljava/lang/Object;Lz30/l;)V", "d", "(Ln5/i2;Lz30/l;)V", "Ln5/h2;", "e", "f", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static final i2 a(j jVar, Object obj) {
        d1 nodes;
        int iA = h1.a(262144);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = jVar.getNode().getParent();
        j0 j0VarQ = k.q(jVar);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof i2) {
                                i2 i2Var = (i2) cVarJ;
                                if (kotlin.jvm.internal.s.e(obj, i2Var.getTraverseKey())) {
                                    return i2Var;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c delegate = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    public static final <T extends i2> T b(T t11) {
        d1 nodes;
        int iA = h1.a(262144);
        if (!t11.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = t11.getNode().getParent();
        j0 j0VarQ = k.q(t11);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof i2) {
                                T t12 = (T) cVarJ;
                                if (kotlin.jvm.internal.s.e(t11.getTraverseKey(), t12.getTraverseKey()) && o4.d.a(t11, t12)) {
                                    return t12;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c delegate = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    public static final void c(j jVar, Object obj, z30.l<? super i2, Boolean> lVar) {
        d1 nodes;
        int iA = h1.a(262144);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = jVar.getNode().getParent();
        j0 j0VarQ = k.q(jVar);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof i2) {
                                i2 i2Var = (i2) cVarJ;
                                if (!(kotlin.jvm.internal.s.e(obj, i2Var.getTraverseKey()) ? lVar.invoke(i2Var).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((cVarJ.getKindSet() & iA) != 0) && (cVarJ instanceof m)) {
                                    m.c delegate = ((m) cVarJ).getDelegate();
                                    int i11 = 0;
                                    cVarJ = cVarJ;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != 0) {
                                                    cVar.b(cVarJ);
                                                    cVarJ = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarJ = cVarJ;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                            }
                            cVarJ = k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    public static final <T extends i2> void d(T t11, z30.l<? super T, Boolean> lVar) {
        d1 nodes;
        int iA = h1.a(262144);
        if (!t11.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = t11.getNode().getParent();
        j0 j0VarQ = k.q(t11);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            boolean zBooleanValue = true;
                            if (cVarJ instanceof i2) {
                                i2 i2Var = (i2) cVarJ;
                                if (kotlin.jvm.internal.s.e(t11.getTraverseKey(), i2Var.getTraverseKey()) && o4.d.a(t11, i2Var)) {
                                    zBooleanValue = lVar.invoke(i2Var).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((cVarJ.getKindSet() & iA) != 0) && (cVarJ instanceof m)) {
                                    m.c delegate = ((m) cVarJ).getDelegate();
                                    int i11 = 0;
                                    cVarJ = cVarJ;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != 0) {
                                                    cVar.b(cVarJ);
                                                    cVarJ = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarJ = cVarJ;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                            }
                            cVarJ = k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    public static final void e(j jVar, Object obj, z30.l<? super i2, ? extends h2> lVar) {
        int iA = h1.a(262144);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitSubtreeIf called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = jVar.getNode().getChild();
        if (child == null) {
            k.c(cVar, jVar.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVar2 = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVar2.getAggregateChildKindSet() & iA) != 0) {
                for (m.c child2 = cVar2; child2 != null && child2.getIsAttached(); child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iA) != 0) {
                        m.c cVarJ = child2;
                        b4.c cVar3 = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof i2) {
                                i2 i2Var = (i2) cVarJ;
                                h2 h2VarInvoke = kotlin.jvm.internal.s.e(obj, i2Var.getTraverseKey()) ? lVar.invoke(i2Var) : h2.ContinueTraversal;
                                if (h2VarInvoke == h2.CancelTraversal) {
                                    return;
                                }
                                if (h2VarInvoke == h2.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c delegate = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar3.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = k.j(cVar3);
                        }
                    }
                }
            }
            k.c(cVar, cVar2, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public static final <T extends i2> void f(T t11, z30.l<? super T, ? extends h2> lVar) {
        int iA = h1.a(262144);
        if (!t11.getNode().getIsAttached()) {
            k5.a.c("visitSubtreeIf called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = t11.getNode().getChild();
        if (child == null) {
            k.c(cVar, t11.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVar2 = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVar2.getAggregateChildKindSet() & iA) != 0) {
                for (m.c child2 = cVar2; child2 != null && child2.getIsAttached(); child2 = child2.getChild()) {
                    if ((child2.getKindSet() & iA) != 0) {
                        m.c cVarJ = child2;
                        b4.c cVar3 = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof i2) {
                                i2 i2Var = (i2) cVarJ;
                                h2 h2VarInvoke = (kotlin.jvm.internal.s.e(t11.getTraverseKey(), i2Var.getTraverseKey()) && o4.d.a(t11, i2Var)) ? lVar.invoke(i2Var) : h2.ContinueTraversal;
                                if (h2VarInvoke == h2.CancelTraversal) {
                                    return;
                                }
                                if (h2VarInvoke == h2.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c delegate = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar3.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = k.j(cVar3);
                        }
                    }
                }
            }
            k.c(cVar, cVar2, false);
        }
    }
}
