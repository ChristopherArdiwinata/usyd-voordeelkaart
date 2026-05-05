package r5;

import b4.c;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.t;
import n5.d1;
import n5.h1;
import n5.j;
import n5.k;
import o4.m;
import u4.g;
import u4.l;

/* JADX INFO: compiled from: BringIntoViewModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ln5/j;", "Lkotlin/Function0;", "Lu4/g;", "bounds", "Ll30/j0;", "a", "(Ln5/j;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: BringIntoViewModifierNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu4/g;", "a", "()Lu4/g;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<g> f64500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2371a0 f64501c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<g> aVar, InterfaceC2371a0 interfaceC2371a0) {
            super(0);
            this.f64500b = aVar;
            this.f64501c = interfaceC2371a0;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            g gVarInvoke;
            z30.a<g> aVar = this.f64500b;
            if (aVar != null && (gVarInvoke = aVar.invoke()) != null) {
                return gVarInvoke;
            }
            InterfaceC2371a0 interfaceC2371a0 = this.f64501c;
            if (!interfaceC2371a0.d()) {
                interfaceC2371a0 = null;
            }
            if (interfaceC2371a0 != null) {
                return l.c(t.e(interfaceC2371a0.b()));
            }
            return null;
        }
    }

    public static final Object a(j jVar, z30.a<g> aVar, Continuation<? super j0> continuation) {
        Object obj;
        d1 nodes;
        if (!jVar.getNode().getIsAttached()) {
            return j0.f45804a;
        }
        int iA = h1.a(524288);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = jVar.getNode().getParent();
        n5.j0 j0VarQ = k.q(jVar);
        loop0: while (true) {
            obj = null;
            if (j0VarQ == null) {
                break;
            }
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        c cVar = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof r5.a) {
                                obj = cVarJ;
                                break loop0;
                            }
                            if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                kotlin.coroutines.jvm.internal.b.a(cVar.b(cVarJ));
                                                cVarJ = null;
                                            }
                                            kotlin.coroutines.jvm.internal.b.a(cVar.b(delegate));
                                        }
                                    }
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
        r5.a aVar2 = (r5.a) obj;
        if (aVar2 == null) {
            return j0.f45804a;
        }
        InterfaceC2371a0 interfaceC2371a0O = k.o(jVar);
        Object objA1 = aVar2.A1(interfaceC2371a0O, new a(aVar, interfaceC2371a0O), continuation);
        return objA1 == q30.b.f() ? objA1 : j0.f45804a;
    }

    public static /* synthetic */ Object b(j jVar, z30.a aVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        return a(jVar, aVar, continuation);
    }
}
