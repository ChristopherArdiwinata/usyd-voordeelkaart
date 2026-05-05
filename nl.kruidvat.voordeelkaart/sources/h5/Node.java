package h5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import n5.h1;
import n5.w1;
import o4.m;

/* JADX INFO: renamed from: h5.k, reason: from toString */
/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001d\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109¨\u0006>"}, d2 = {"Lh5/k;", "Lh5/l;", "Lo4/m$c;", "modifierNode", "<init>", "(Lo4/m$c;)V", "Lh5/n;", "oldEvent", "newEvent", "", "m", "(Lh5/n;Lh5/n;)Z", "Ll30/j0;", "j", "()V", "", "pointerIdValue", "Lf2/q0;", "hitNodes", "h", "(JLf2/q0;)V", "Lf2/a0;", "Lh5/z;", "changes", "Ll5/a0;", "parentCoordinates", "Lh5/g;", "internalPointerEvent", "isInBounds", "f", "(Lf2/a0;Ll5/a0;Lh5/g;Z)Z", "e", "(Lh5/g;)Z", "a", "d", "n", "b", "(Lh5/g;)V", "", "toString", "()Ljava/lang/String;", "c", "Lo4/m$c;", "k", "()Lo4/m$c;", "Li5/e;", "Li5/e;", "l", "()Li5/e;", "pointerIds", "Lf2/a0;", "relevantChanges", "Ll5/a0;", "coordinates", "g", "Lh5/n;", "pointerEvent", "Z", "wasIn", "i", "isIn", "hasExited", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Node extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final m.c modifierNode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2371a0 coordinates;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private n pointerEvent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean wasIn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final i5.e pointerIds = new i5.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f2.a0<PointerInputChange> relevantChanges = new f2.a0<>(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isIn = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean hasExited = true;

    public Node(m.c cVar) {
        this.modifierNode = cVar;
    }

    private final void j() {
        this.relevantChanges.a();
        this.coordinates = null;
    }

    private final boolean m(n oldEvent, n newEvent) {
        if (oldEvent == null || oldEvent.c().size() != newEvent.c().size()) {
            return true;
        }
        int size = newEvent.c().size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!u4.e.j(oldEvent.c().get(i11).getPosition(), newEvent.c().get(i11).getPosition())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0259  */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // h5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(f2.a0<h5.PointerInputChange> r46, kotlin.InterfaceC2371a0 r47, h5.g r48, boolean r49) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.Node.a(f2.a0, l5.a0, h5.g, boolean):boolean");
    }

    @Override // h5.l
    public void b(g internalPointerEvent) {
        super.b(internalPointerEvent);
        n nVar = this.pointerEvent;
        if (nVar == null) {
            return;
        }
        this.wasIn = this.isIn;
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            PointerInputChange pointerInputChange = listC.get(i11);
            boolean pressed = pointerInputChange.getPressed();
            boolean zA = internalPointerEvent.a(pointerInputChange.getId());
            boolean z11 = this.isIn;
            if ((!pressed && !zA) || (!pressed && !z11)) {
                this.pointerIds.g(pointerInputChange.getId());
            }
        }
        this.isIn = false;
        this.hasExited = q.i(nVar.getType(), q.INSTANCE.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // h5.l
    public void d() {
        b4.c<Node> cVarG = g();
        Node[] nodeArr = cVarG.content;
        int size = cVarG.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            nodeArr[i11].d();
        }
        m.c cVarJ = this.modifierNode;
        int iA = h1.a(16);
        b4.c cVar = null;
        while (cVarJ != 0) {
            if (cVarJ instanceof w1) {
                ((w1) cVarJ).E1();
            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                m.c delegate = ((n5.m) cVarJ).getDelegate();
                int i12 = 0;
                cVarJ = cVarJ;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iA) != 0) {
                        i12++;
                        if (i12 == 1) {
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
                if (i12 == 1) {
                }
            }
            cVarJ = n5.k.j(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // h5.l
    public boolean e(g internalPointerEvent) {
        boolean z11 = false;
        z11 = false;
        if (!this.relevantChanges.i() && this.modifierNode.getIsAttached()) {
            n nVar = this.pointerEvent;
            kotlin.jvm.internal.s.f(nVar);
            InterfaceC2371a0 interfaceC2371a0 = this.coordinates;
            kotlin.jvm.internal.s.f(interfaceC2371a0);
            long jB = interfaceC2371a0.b();
            m.c cVarJ = this.modifierNode;
            int iA = h1.a(16);
            b4.c cVar = null;
            while (cVarJ != 0) {
                if (cVarJ instanceof w1) {
                    ((w1) cVarJ).h0(nVar, p.Final, jB);
                } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                    m.c delegate = ((n5.m) cVarJ).getDelegate();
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
                cVarJ = n5.k.j(cVar);
            }
            if (this.modifierNode.getIsAttached()) {
                b4.c<Node> cVarG = g();
                Node[] nodeArr = cVarG.content;
                int size = cVarG.getSize();
                for (int i12 = 0; i12 < size; i12++) {
                    nodeArr[i12].e(internalPointerEvent);
                }
            }
            z11 = true;
        }
        b(internalPointerEvent);
        j();
        return z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // h5.l
    public boolean f(f2.a0<PointerInputChange> changes, InterfaceC2371a0 parentCoordinates, g internalPointerEvent, boolean isInBounds) {
        if (this.relevantChanges.i() || !this.modifierNode.getIsAttached()) {
            return false;
        }
        n nVar = this.pointerEvent;
        kotlin.jvm.internal.s.f(nVar);
        InterfaceC2371a0 interfaceC2371a0 = this.coordinates;
        kotlin.jvm.internal.s.f(interfaceC2371a0);
        long jB = interfaceC2371a0.b();
        m.c cVarJ = this.modifierNode;
        int iA = h1.a(16);
        b4.c cVar = null;
        while (cVarJ != 0) {
            if (cVarJ instanceof w1) {
                ((w1) cVarJ).h0(nVar, p.Initial, jB);
            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                m.c delegate = ((n5.m) cVarJ).getDelegate();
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
            cVarJ = n5.k.j(cVar);
        }
        if (this.modifierNode.getIsAttached()) {
            b4.c<Node> cVarG = g();
            Node[] nodeArr = cVarG.content;
            int size = cVarG.getSize();
            for (int i12 = 0; i12 < size; i12++) {
                Node node = nodeArr[i12];
                f2.a0<PointerInputChange> a0Var = this.relevantChanges;
                InterfaceC2371a0 interfaceC2371a02 = this.coordinates;
                kotlin.jvm.internal.s.f(interfaceC2371a02);
                node.f(a0Var, interfaceC2371a02, internalPointerEvent, isInBounds);
            }
        }
        if (this.modifierNode.getIsAttached()) {
            m.c cVarJ2 = this.modifierNode;
            int iA2 = h1.a(16);
            b4.c cVar2 = null;
            while (cVarJ2 != 0) {
                if (cVarJ2 instanceof w1) {
                    ((w1) cVarJ2).h0(nVar, p.Main, jB);
                } else if ((cVarJ2.getKindSet() & iA2) != 0 && (cVarJ2 instanceof n5.m)) {
                    m.c delegate2 = ((n5.m) cVarJ2).getDelegate();
                    int i13 = 0;
                    cVarJ2 = cVarJ2;
                    while (delegate2 != null) {
                        if ((delegate2.getKindSet() & iA2) != 0) {
                            i13++;
                            if (i13 == 1) {
                                cVarJ2 = delegate2;
                            } else {
                                if (cVar2 == null) {
                                    cVar2 = new b4.c(new m.c[16], 0);
                                }
                                if (cVarJ2 != 0) {
                                    cVar2.b(cVarJ2);
                                    cVarJ2 = 0;
                                }
                                cVar2.b(delegate2);
                            }
                        }
                        delegate2 = delegate2.getChild();
                        cVarJ2 = cVarJ2;
                    }
                    if (i13 == 1) {
                    }
                }
                cVarJ2 = n5.k.j(cVar2);
            }
        }
        return true;
    }

    @Override // h5.l
    public void h(long pointerIdValue, f2.q0<Node> hitNodes) {
        if (this.pointerIds.c(pointerIdValue) && !hitNodes.a(this)) {
            this.pointerIds.g(pointerIdValue);
            this.relevantChanges.l(pointerIdValue);
        }
        b4.c<Node> cVarG = g();
        Node[] nodeArr = cVarG.content;
        int size = cVarG.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            nodeArr[i11].h(pointerIdValue, hitNodes);
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final m.c getModifierNode() {
        return this.modifierNode;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final i5.e getPointerIds() {
        return this.pointerIds;
    }

    public final void n() {
        this.isIn = true;
    }

    public String toString() {
        return "Node(modifierNode=" + this.modifierNode + ", children=" + g() + ", pointerIds=" + this.pointerIds + ')';
    }
}
