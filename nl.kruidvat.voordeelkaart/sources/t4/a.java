package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.InterfaceC2398h;
import kotlin.Metadata;
import n5.d1;
import n5.h1;
import o4.m;
import t4.g;

/* JADX INFO: compiled from: BeyondBoundsLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Lt4/o0;", "Lt4/g;", "direction", "Lkotlin/Function1;", "Ll5/h$a;", "block", "a", "(Lt4/o0;ILz30/l;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final <T> T a(o0 o0Var, int i11, z30.l<? super InterfaceC2398h.a, ? extends T> lVar) {
        m.c cVarJ;
        InterfaceC2398h interfaceC2398hJ3;
        int iC;
        d1 nodes;
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = o0Var.getNode().getParent();
        n5.j0 j0VarQ = n5.k.q(o0Var);
        loop0: while (true) {
            if (j0VarQ == null) {
                cVarJ = null;
                break;
            }
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                break loop0;
                            }
                            if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i12 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar.b(delegate);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        o0 o0Var2 = (o0) cVarJ;
        if ((o0Var2 != null && kotlin.jvm.internal.s.e(o0Var2.j3(), o0Var.j3())) || (interfaceC2398hJ3 = o0Var.j3()) == null) {
            return null;
        }
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.h())) {
            iC = InterfaceC2398h.b.INSTANCE.a();
        } else if (g.l(i11, companion.a())) {
            iC = InterfaceC2398h.b.INSTANCE.d();
        } else if (g.l(i11, companion.d())) {
            iC = InterfaceC2398h.b.INSTANCE.e();
        } else if (g.l(i11, companion.g())) {
            iC = InterfaceC2398h.b.INSTANCE.f();
        } else if (g.l(i11, companion.e())) {
            iC = InterfaceC2398h.b.INSTANCE.b();
        } else {
            if (!g.l(i11, companion.f())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iC = InterfaceC2398h.b.INSTANCE.c();
        }
        return (T) interfaceC2398hJ3.S(iC, lVar);
    }
}
