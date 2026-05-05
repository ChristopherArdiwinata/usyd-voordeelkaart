package u5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2399h0;
import kotlin.Metadata;
import n5.a2;
import n5.b2;
import n5.d1;
import n5.f1;
import n5.h1;
import o4.m;

/* JADX INFO: compiled from: SemanticsNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u0014*\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b!\u0010\"J-\u0010(\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00140%H\u0002¢\u0006\u0004\b(\u0010)J9\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b+\u0010,J3\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b.\u0010/J\u0011\u00101\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0000H\u0000¢\u0006\u0004\b3\u00104R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010>\u001a\u0004\b?\u0010@R\"\u0010D\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010ER\u0017\u0010K\u001a\u00020G8\u0006¢\u0006\f\n\u0004\b\u001c\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010:R\u0014\u0010O\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bN\u0010:R\u0011\u0010S\u001a\u00020P8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0011\u0010V\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0011\u0010Z\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0011\u0010\\\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b[\u0010UR\u0011\u0010_\u001a\u00020]8F¢\u0006\u0006\u001a\u0004\b^\u0010YR\u0011\u0010a\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b`\u0010UR\u0014\u0010c\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010UR\u0014\u0010e\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010:R\u0011\u0010g\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bf\u0010@R\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8F¢\u0006\u0006\u001a\u0004\bh\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0013\u0010n\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\bm\u00104¨\u0006o"}, d2 = {"Lu5/x;", "", "Lo4/m$c;", "outerSemanticsNode", "", "mergingEnabled", "Ln5/j0;", "layoutNode", "Lu5/q;", "unmergedConfig", "<init>", "(Lo4/m$c;ZLn5/j0;Lu5/q;)V", "Ll5/a0;", "nodeCoordinates", "Lu4/g;", "a", "(Ll5/a0;)Lu4/g;", "", "unmergedChildren", "mergedConfig", "Ll30/j0;", m20.a.f49006c, "(Ljava/util/List;Lu5/q;)V", "list", "includeDeactivatedNodes", "e", "(Ln5/j0;Ljava/util/List;Z)V", "", "g", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Ln5/a2;", "i", "()Ln5/a2;", "c", "(Ljava/util/List;)V", "Lu5/l;", "role", "Lkotlin/Function1;", "Lu5/i0;", "properties", "d", "(Lu5/l;Lz30/l;)Lu5/x;", "includeFakeNodes", "E", "(Ljava/util/List;ZZ)Ljava/util/List;", "includeReplacedSemantics", "n", "(ZZZ)Ljava/util/List;", "Ln5/f1;", "f", "()Ln5/f1;", "b", "()Lu5/x;", "Lo4/m$c;", "getOuterSemanticsNode$ui", "()Lo4/m$c;", "Z", "getMergingEnabled", "()Z", "Ln5/j0;", "s", "()Ln5/j0;", "Lu5/q;", "y", "()Lu5/q;", "z", "setFake$ui", "(Z)V", "isFake", "Lu5/x;", "fakeNodeParent", "", "I", "q", "()I", "id", "A", "isMergingSemanticsOfDescendants", "C", "isUnmergedLeafNode", "Ll5/h0;", "r", "()Ll5/h0;", "layoutInfo", "x", "()Lu4/g;", "touchBoundsInRoot", "Ll6/s;", "w", "()J", "size", "k", "boundsInRoot", "Lu4/e;", "u", "positionInRoot", "l", "boundsInWindow", "j", "boundsInParent", "B", "isTransparent", "p", "config", "m", "()Ljava/util/List;", "children", "v", "replacedChildren", "t", "parent", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m.c outerSemanticsNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean mergingEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n5.j0 layoutNode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q unmergedConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFake;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private x fakeNodeParent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int id;

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f75254b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar) {
            super(1);
            this.f75254b = lVar;
        }

        public final void a(i0 i0Var) {
            g0.p0(i0Var, this.f75254b.getValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f75255b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f75255b = str;
        }

        public final void a(i0 i0Var) {
            g0.b0(i0Var, this.f75255b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"u5/x$c", "Ln5/a2;", "Lo4/m$c;", "Lu5/i0;", "Ll30/j0;", "s2", "(Lu5/i0;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends m.c implements a2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l<i0, l30.j0> f75256p;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super i0, l30.j0> lVar) {
            this.f75256p = lVar;
        }

        @Override // n5.a2
        public void s2(i0 i0Var) {
            this.f75256p.invoke(i0Var);
        }
    }

    public x(m.c cVar, boolean z11, n5.j0 j0Var, q qVar) {
        this.outerSemanticsNode = cVar;
        this.mergingEnabled = z11;
        this.layoutNode = j0Var;
        this.unmergedConfig = qVar;
        this.id = j0Var.getSemanticsId();
    }

    private final boolean A() {
        return this.mergingEnabled && this.unmergedConfig.getIsMergingSemanticsOfDescendants();
    }

    private final void D(List<x> unmergedChildren, q mergedConfig) {
        if (this.unmergedConfig.getIsClearingSemantics()) {
            return;
        }
        F(this, unmergedChildren, false, false, 6, null);
        int size = unmergedChildren.size();
        for (int size2 = unmergedChildren.size(); size2 < size; size2++) {
            x xVar = unmergedChildren.get(size2);
            if (!xVar.A()) {
                mergedConfig.q(xVar.unmergedConfig);
                xVar.D(unmergedChildren, mergedConfig);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List F(x xVar, List list, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return xVar.E(list, z11, z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7 */
    private final u4.g a(InterfaceC2371a0 nodeCoordinates) {
        ?? J;
        x xVarT = t();
        if (xVarT == null) {
            return u4.g.INSTANCE.a();
        }
        d1 nodes = xVarT.layoutNode.getNodes();
        int iA = h1.a(8);
        if ((nodes.i() & iA) != 0) {
            loop0: for (m.c head = nodes.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    J = head;
                    b4.c cVar = null;
                    while (J != 0) {
                        if (J instanceof a2) {
                            if (((a2) J).Q()) {
                                break loop0;
                            }
                        } else if ((J.getKindSet() & iA) != 0 && (J instanceof n5.m)) {
                            m.c delegate = ((n5.m) J).getDelegate();
                            int i11 = 0;
                            J = J;
                            while (delegate != null) {
                                if ((delegate.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        J = delegate;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (J != 0) {
                                            cVar.b(J);
                                            J = 0;
                                        }
                                        cVar.b(delegate);
                                    }
                                }
                                delegate = delegate.getChild();
                                J = J;
                            }
                            if (i11 == 1) {
                            }
                        }
                        J = n5.k.j(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    break;
                }
            }
            J = 0;
        } else {
            J = 0;
        }
        a2 a2Var = (a2) J;
        f1 f1VarL = a2Var != null ? n5.k.l(a2Var, h1.a(8)) : null;
        return f1VarL == null ? xVarT.a(nodeCoordinates) : InterfaceC2371a0.U(f1VarL, nodeCoordinates, false, 2, null);
    }

    private final void c(List<x> unmergedChildren) {
        l lVarF = y.f(this);
        if (lVarF != null && this.unmergedConfig.getIsMergingSemanticsOfDescendants() && !unmergedChildren.isEmpty()) {
            unmergedChildren.add(d(lVarF, new a(lVarF)));
        }
        q qVar = this.unmergedConfig;
        d0 d0Var = d0.f75112a;
        if (qVar.d(d0Var.d()) && !unmergedChildren.isEmpty() && this.unmergedConfig.getIsMergingSemanticsOfDescendants()) {
            List list = (List) r.a(this.unmergedConfig, d0Var.d());
            String str = list != null ? (String) kotlin.collections.u.u0(list) : null;
            if (str != null) {
                unmergedChildren.add(0, d(null, new b(str)));
            }
        }
    }

    private final x d(l role, z30.l<? super i0, l30.j0> properties) {
        q qVar = new q();
        qVar.t(false);
        qVar.r(false);
        properties.invoke(qVar);
        x xVar = new x(new c(properties), false, new n5.j0(true, role != null ? y.g(this) : y.e(this)), qVar);
        xVar.isFake = true;
        xVar.fakeNodeParent = this;
        return xVar;
    }

    private final void e(n5.j0 j0Var, List<x> list, boolean z11) {
        b4.c<n5.j0> cVarJ0 = j0Var.J0();
        n5.j0[] j0VarArr = cVarJ0.content;
        int size = cVarJ0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            n5.j0 j0Var2 = j0VarArr[i11];
            if (j0Var2.d() && (z11 || !j0Var2.getIsDeactivated())) {
                if (j0Var2.getNodes().p(h1.a(8))) {
                    list.add(y.a(j0Var2, this.mergingEnabled));
                } else {
                    e(j0Var2, list, z11);
                }
            }
        }
    }

    private final List<x> g(List<x> unmergedChildren, List<x> list) {
        F(this, unmergedChildren, false, false, 6, null);
        int size = unmergedChildren.size();
        for (int size2 = unmergedChildren.size(); size2 < size; size2++) {
            x xVar = unmergedChildren.get(size2);
            if (xVar.A()) {
                list.add(xVar);
            } else if (!xVar.unmergedConfig.getIsClearingSemantics()) {
                xVar.g(unmergedChildren, list);
            }
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List h(x xVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list2 = new ArrayList();
        }
        return xVar.g(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [o4.m$c] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    private final a2 i() {
        ?? J;
        ?? r52 = 0;
        r52 = 0;
        r52 = 0;
        r52 = 0;
        if (this.unmergedConfig.getIsMergingSemanticsOfDescendants()) {
            d1 nodes = this.layoutNode.getNodes();
            int iA = h1.a(8);
            if ((nodes.i() & iA) != 0) {
                m.c head = nodes.getHead();
                J = 0;
                while (head != null) {
                    if ((head.getKindSet() & iA) != 0) {
                        ?? J2 = head;
                        b4.c cVar = null;
                        while (J2 != 0) {
                            if (J2 instanceof a2) {
                                a2 a2Var = (a2) J2;
                                if (a2Var.Q()) {
                                    if (a2Var.getMergeDescendants()) {
                                        return a2Var;
                                    }
                                    if (J == 0) {
                                        J = a2Var;
                                    }
                                }
                            } else if ((J2.getKindSet() & iA) != 0 && (J2 instanceof n5.m)) {
                                m.c delegate = ((n5.m) J2).getDelegate();
                                int i11 = 0;
                                J2 = J2;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            J2 = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (J2 != 0) {
                                                cVar.b(J2);
                                                J2 = 0;
                                            }
                                            cVar.b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    J2 = J2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            J2 = n5.k.j(cVar);
                        }
                    }
                    if ((head.getAggregateChildKindSet() & iA) == 0) {
                        break;
                    }
                    head = head.getChild();
                    J = J;
                }
                r52 = J;
            }
        } else {
            d1 nodes2 = this.layoutNode.getNodes();
            int iA2 = h1.a(8);
            if ((nodes2.i() & iA2) != 0) {
                loop3: for (m.c head2 = nodes2.getHead(); head2 != null; head2 = head2.getChild()) {
                    if ((head2.getKindSet() & iA2) != 0) {
                        J = head2;
                        b4.c cVar2 = null;
                        while (J != 0) {
                            if (J instanceof a2) {
                                if (((a2) J).Q()) {
                                    r52 = J;
                                }
                            } else if ((J.getKindSet() & iA2) != 0 && (J instanceof n5.m)) {
                                m.c delegate2 = ((n5.m) J).getDelegate();
                                int i12 = 0;
                                J = J;
                                while (delegate2 != null) {
                                    if ((delegate2.getKindSet() & iA2) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            J = delegate2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new b4.c(new m.c[16], 0);
                                            }
                                            if (J != 0) {
                                                cVar2.b(J);
                                                J = 0;
                                            }
                                            cVar2.b(delegate2);
                                        }
                                    }
                                    delegate2 = delegate2.getChild();
                                    J = J;
                                }
                                if (i12 == 1) {
                                }
                            }
                            J = n5.k.j(cVar2);
                        }
                    }
                    if ((head2.getAggregateChildKindSet() & iA2) == 0) {
                        break;
                    }
                }
            }
        }
        return (a2) r52;
    }

    public static /* synthetic */ List o(x xVar, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = !xVar.mergingEnabled;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            z13 = false;
        }
        return xVar.n(z11, z12, z13);
    }

    public final boolean B() {
        f1 f1VarF = f();
        if (f1VarF != null) {
            return f1VarF.m3();
        }
        return false;
    }

    public final boolean C() {
        if (this.isFake || !v().isEmpty()) {
            return false;
        }
        n5.j0 j0VarC0 = this.layoutNode.C0();
        while (true) {
            if (j0VarC0 == null) {
                j0VarC0 = null;
                break;
            }
            q qVarI = j0VarC0.i();
            if (qVarI != null && qVarI.getIsMergingSemanticsOfDescendants()) {
                break;
            }
            j0VarC0 = j0VarC0.C0();
        }
        return j0VarC0 == null;
    }

    public final List<x> E(List<x> unmergedChildren, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (this.isFake) {
            return kotlin.collections.u.n();
        }
        e(this.layoutNode, unmergedChildren, includeDeactivatedNodes);
        if (includeFakeNodes) {
            c(unmergedChildren);
        }
        return unmergedChildren;
    }

    public final x b() {
        return new x(this.outerSemanticsNode, true, this.layoutNode, this.unmergedConfig);
    }

    public final f1 f() {
        f1 f1VarL;
        if (!this.isFake) {
            a2 a2VarI = i();
            return (a2VarI == null || (f1VarL = n5.k.l(a2VarI, h1.a(8))) == null) ? this.layoutNode.a0() : f1VarL;
        }
        x xVarT = t();
        if (xVarT != null) {
            return xVarT.f();
        }
        return null;
    }

    public final u4.g j() {
        InterfaceC2371a0 interfaceC2371a0D;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.d()) {
                f1VarF = null;
            }
            if (f1VarF != null && (interfaceC2371a0D = f1VarF.D()) != null) {
                return a(interfaceC2371a0D);
            }
        }
        return u4.g.INSTANCE.a();
    }

    public final u4.g k() {
        u4.g gVarB;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.d()) {
                f1VarF = null;
            }
            if (f1VarF != null && (gVarB = C2375b0.b(f1VarF)) != null) {
                return gVarB;
            }
        }
        return u4.g.INSTANCE.a();
    }

    public final u4.g l() {
        u4.g gVarE;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.d()) {
                f1VarF = null;
            }
            if (f1VarF != null && (gVarE = C2375b0.e(f1VarF, false, 1, null)) != null) {
                return gVarE;
            }
        }
        return u4.g.INSTANCE.a();
    }

    public final List<x> m() {
        return o(this, false, false, false, 7, null);
    }

    public final List<x> n(boolean includeReplacedSemantics, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (!includeReplacedSemantics && this.unmergedConfig.getIsClearingSemantics()) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        return A() ? h(this, arrayList, null, 2, null) : E(arrayList, includeFakeNodes, includeDeactivatedNodes);
    }

    public final q p() {
        if (!A()) {
            return this.unmergedConfig;
        }
        q qVarG = this.unmergedConfig.g();
        D(new ArrayList(), qVarG);
        return qVarG;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final InterfaceC2399h0 r() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final n5.j0 getLayoutNode() {
        return this.layoutNode;
    }

    public final x t() {
        n5.j0 j0VarC0;
        x xVar = this.fakeNodeParent;
        if (xVar != null) {
            return xVar;
        }
        if (this.mergingEnabled) {
            j0VarC0 = this.layoutNode.C0();
            while (j0VarC0 != null) {
                q qVarI = j0VarC0.i();
                if (qVarI != null && qVarI.getIsMergingSemanticsOfDescendants()) {
                    break;
                }
                j0VarC0 = j0VarC0.C0();
            }
            j0VarC0 = null;
        } else {
            j0VarC0 = null;
        }
        if (j0VarC0 == null) {
            j0VarC0 = this.layoutNode.C0();
            while (true) {
                if (j0VarC0 == null) {
                    j0VarC0 = null;
                    break;
                }
                if (j0VarC0.getNodes().p(h1.a(8))) {
                    break;
                }
                j0VarC0 = j0VarC0.C0();
            }
        }
        if (j0VarC0 == null) {
            return null;
        }
        return y.a(j0VarC0, this.mergingEnabled);
    }

    public final long u() {
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.d()) {
                f1VarF = null;
            }
            if (f1VarF != null) {
                return C2375b0.h(f1VarF);
            }
        }
        return u4.e.INSTANCE.c();
    }

    public final List<x> v() {
        return o(this, false, true, false, 4, null);
    }

    public final long w() {
        f1 f1VarF = f();
        return f1VarF != null ? f1VarF.b() : l6.s.INSTANCE.a();
    }

    public final u4.g x() {
        a2 a2VarI = i();
        return a2VarI == null ? this.layoutNode.a0().R3() : b2.c(a2VarI.getNode(), b2.a(this.unmergedConfig));
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final q getUnmergedConfig() {
        return this.unmergedConfig;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsFake() {
        return this.isFake;
    }
}
