package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: NodeChain.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d*\u0001D\b\u0001\u0018\u00002\u00020\u0001:\u0002AEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u000bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0000¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\r\u00107\u001a\u00020\f¢\u0006\u0004\b7\u0010\u000eJ\u000f\u00108\u001a\u00020\fH\u0000¢\u0006\u0004\b8\u0010\u000eJ\u000f\u00109\u001a\u00020\fH\u0000¢\u0006\u0004\b9\u0010\u000eJ\u001b\u0010<\u001a\u00020\u00162\n\u0010;\u001a\u0006\u0012\u0002\b\u00030:H\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b1\u0010CR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u0010S\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010 \u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010\bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bW\u0010U\u001a\u0004\bX\u0010\bR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010YR\u001e\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u0002000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001c\u0010_\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010^R\u0014\u0010a\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010`R\u0014\u0010d\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c¨\u0006e"}, d2 = {"Ln5/d1;", "", "Ln5/j0;", "layoutNode", "<init>", "(Ln5/j0;)V", "Lo4/m$c;", "u", "()Lo4/m$c;", "paddedHead", m20.a.f49006c, "(Lo4/m$c;)Lo4/m$c;", "Ll30/j0;", "B", "()V", "head", "", "offset", "Lb4/c;", "Lo4/m$b;", "before", "after", "", "shouldAttachOnInsert", "Ln5/d1$a;", "j", "(Lo4/m$c;ILb4/c;Lb4/c;Z)Ln5/d1$a;", "start", "Ln5/f1;", "coordinator", "v", "(Lo4/m$c;Ln5/f1;)V", "tail", "A", "(ILb4/c;Lb4/c;Lo4/m$c;Z)V", "node", "h", "w", "element", "parent", "g", "(Lo4/m$b;Lo4/m$c;)Lo4/m$c;", "q", "(Lo4/m$c;Lo4/m$c;)Lo4/m$c;", "prev", "next", "F", "(Lo4/m$b;Lo4/m$b;Lo4/m$c;)V", "Lo4/m;", "m", "E", "(Lo4/m;)V", "x", "C", "s", "y", "t", "z", "Ln5/h1;", "type", "p", "(I)Z", "", "toString", "()Ljava/lang/String;", "a", "Ln5/j0;", "()Ln5/j0;", "n5/d1$c", "b", "Ln5/d1$c;", "sentinelHead", "Ln5/y;", "c", "Ln5/y;", "l", "()Ln5/y;", "innerCoordinator", "value", "d", "Ln5/f1;", "n", "()Ln5/f1;", "outerCoordinator", "e", "Lo4/m$c;", "o", "f", "k", "Lb4/c;", "current", "buffer", "i", "stack", "Ln5/d1$a;", "cachedDiffer", "()I", "aggregateChildKindSet", "r", "()Z", "isUpdating", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c sentinelHead;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final y innerCoordinator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private f1 outerCoordinator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m.c tail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private m.c head;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b4.c<m.b> current;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private b4.c<m.b> buffer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b4.c<o4.m> stack;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a cachedDiffer;

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010#\u001a\u0004\b(\u0010%\"\u0004\b\u0019\u0010'R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Ln5/d1$a;", "Ln5/q;", "Lo4/m$c;", "node", "", "offset", "Lb4/c;", "Lo4/m$b;", "before", "after", "", "shouldAttachOnInsert", "<init>", "(Ln5/d1;Lo4/m$c;ILb4/c;Lb4/c;Z)V", "oldIndex", "newIndex", "c", "(II)Z", "Ll30/j0;", "d", "(I)V", "atIndex", "b", "(II)V", "e", "a", "Lo4/m$c;", "getNode", "()Lo4/m$c;", "g", "(Lo4/m$c;)V", "I", "getOffset", "()I", "h", "Lb4/c;", "getBefore", "()Lb4/c;", "f", "(Lb4/c;)V", "getAfter", "Z", "getShouldAttachOnInsert", "()Z", "i", "(Z)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private m.c node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int offset;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private b4.c<m.b> before;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private b4.c<m.b> after;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean shouldAttachOnInsert;

        public a(m.c cVar, int i11, b4.c<m.b> cVar2, b4.c<m.b> cVar3, boolean z11) {
            this.node = cVar;
            this.offset = i11;
            this.before = cVar2;
            this.after = cVar3;
            this.shouldAttachOnInsert = z11;
        }

        public final void a(b4.c<m.b> cVar) {
            this.after = cVar;
        }

        @Override // n5.q
        public void b(int atIndex, int oldIndex) {
            m.c child = this.node.getChild();
            kotlin.jvm.internal.s.f(child);
            d1.d(d1.this);
            if ((h1.a(2) & child.getKindSet()) != 0) {
                f1 coordinator = child.getCoordinator();
                kotlin.jvm.internal.s.f(coordinator);
                f1 f1VarA3 = coordinator.getWrappedBy();
                f1 f1VarZ2 = coordinator.getWrapped();
                kotlin.jvm.internal.s.f(f1VarZ2);
                if (f1VarA3 != null) {
                    f1VarA3.K3(f1VarZ2);
                }
                f1VarZ2.L3(f1VarA3);
                d1.this.v(this.node, f1VarZ2);
            }
            this.node = d1.this.h(child);
        }

        @Override // n5.q
        public boolean c(int oldIndex, int newIndex) {
            b4.c<m.b> cVar = this.before;
            int i11 = this.offset;
            return e1.c(cVar.content[oldIndex + i11], this.after.content[i11 + newIndex]) != 0;
        }

        @Override // n5.q
        public void d(int newIndex) {
            int i11 = this.offset + newIndex;
            this.node = d1.this.g(this.after.content[i11], this.node);
            d1.d(d1.this);
            if (!this.shouldAttachOnInsert) {
                this.node.S2(true);
                return;
            }
            m.c child = this.node.getChild();
            kotlin.jvm.internal.s.f(child);
            f1 coordinator = child.getCoordinator();
            kotlin.jvm.internal.s.f(coordinator);
            e0 e0VarD = k.d(this.node);
            if (e0VarD != null) {
                f0 f0Var = new f0(d1.this.getLayoutNode(), e0VarD);
                this.node.Y2(f0Var);
                d1.this.v(this.node, f0Var);
                f0Var.L3(coordinator.getWrappedBy());
                f0Var.K3(coordinator);
                coordinator.L3(f0Var);
            } else {
                this.node.Y2(coordinator);
            }
            this.node.G2();
            this.node.M2();
            i1.a(this.node);
        }

        @Override // n5.q
        public void e(int oldIndex, int newIndex) {
            m.c child = this.node.getChild();
            kotlin.jvm.internal.s.f(child);
            this.node = child;
            b4.c<m.b> cVar = this.before;
            int i11 = this.offset;
            m.b bVar = cVar.content[oldIndex + i11];
            m.b bVar2 = this.after.content[i11 + newIndex];
            if (kotlin.jvm.internal.s.e(bVar, bVar2)) {
                d1.d(d1.this);
            } else {
                d1.this.F(bVar, bVar2, this.node);
                d1.d(d1.this);
            }
        }

        public final void f(b4.c<m.b> cVar) {
            this.before = cVar;
        }

        public final void g(m.c cVar) {
            this.node = cVar;
        }

        public final void h(int i11) {
            this.offset = i11;
        }

        public final void i(boolean z11) {
            this.shouldAttachOnInsert = z11;
        }
    }

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Ln5/d1$b;", "", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {
    }

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"n5/d1$c", "Lo4/m$c;", "", "toString", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends m.c {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public d1(j0 j0Var) {
        this.layoutNode = j0Var;
        c cVar = new c();
        cVar.O2(-1);
        this.sentinelHead = cVar;
        y yVar = new y(j0Var);
        this.innerCoordinator = yVar;
        this.outerCoordinator = yVar;
        e2 e2VarZ3 = yVar.X2();
        this.tail = e2VarZ3;
        this.head = e2VarZ3;
        this.stack = new b4.c<>(new o4.m[16], 0);
    }

    private final void A(int offset, b4.c<m.b> before, b4.c<m.b> after, m.c tail, boolean shouldAttachOnInsert) {
        c1.e(before.getSize() - offset, after.getSize() - offset, j(tail, offset, before, after, shouldAttachOnInsert));
        B();
    }

    private final void B() {
        int kindSet = 0;
        for (m.c parent = this.tail.getParent(); parent != null && parent != this.sentinelHead; parent = parent.getParent()) {
            kindSet |= parent.getKindSet();
            parent.O2(kindSet);
        }
    }

    private final m.c D(m.c paddedHead) {
        if (!(paddedHead == this.sentinelHead)) {
            k5.a.c("trimChain called on already trimmed chain");
        }
        m.c child = this.sentinelHead.getChild();
        if (child == null) {
            child = this.tail;
        }
        child.V2(null);
        this.sentinelHead.Q2(null);
        this.sentinelHead.O2(-1);
        this.sentinelHead.Y2(null);
        if (!(child != this.sentinelHead)) {
            k5.a.c("trimChain did not update the head");
        }
        return child;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(m.b prev, m.b next, m.c node) {
        if ((prev instanceof z0) && (next instanceof z0)) {
            e1.e((z0) next, node);
            if (node.getIsAttached()) {
                i1.e(node);
                return;
            } else {
                node.W2(true);
                return;
            }
        }
        if (!(node instanceof n5.c)) {
            k5.a.c("Unknown Modifier.Node type");
            return;
        }
        ((n5.c) node).e3(next);
        if (node.getIsAttached()) {
            i1.e(node);
        } else {
            node.W2(true);
        }
    }

    public static final /* synthetic */ b d(d1 d1Var) {
        d1Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m.c g(m.b element, m.c parent) {
        m.c cVar;
        if (element instanceof z0) {
            cVar = ((z0) element).a();
            cVar.T2(i1.h(cVar));
        } else {
            cVar = new n5.c(element);
        }
        if (cVar.getIsAttached()) {
            k5.a.c("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVar.S2(true);
        return q(cVar, parent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m.c h(m.c node) {
        if (node.getIsAttached()) {
            i1.d(node);
            node.N2();
            node.H2();
        }
        return w(node);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i() {
        return this.head.getAggregateChildKindSet();
    }

    private final a j(m.c head, int offset, b4.c<m.b> before, b4.c<m.b> after, boolean shouldAttachOnInsert) {
        a aVar = this.cachedDiffer;
        if (aVar == null) {
            a aVar2 = new a(head, offset, before, after, shouldAttachOnInsert);
            this.cachedDiffer = aVar2;
            return aVar2;
        }
        aVar.g(head);
        aVar.h(offset);
        aVar.f(before);
        aVar.a(after);
        aVar.i(shouldAttachOnInsert);
        return aVar;
    }

    private final m.c q(m.c node, m.c parent) {
        m.c child = parent.getChild();
        if (child != null) {
            child.V2(node);
            node.Q2(child);
        }
        parent.Q2(node);
        node.V2(parent);
        return node;
    }

    private final m.c u() {
        if (!(this.head != this.sentinelHead)) {
            k5.a.c("padChain called on already padded chain");
        }
        m.c cVar = this.head;
        cVar.V2(this.sentinelHead);
        this.sentinelHead.Q2(cVar);
        return this.sentinelHead;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(m.c start, f1 coordinator) {
        for (m.c parent = start.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.sentinelHead) {
                j0 j0VarC0 = this.layoutNode.C0();
                coordinator.L3(j0VarC0 != null ? j0VarC0.a0() : null);
                this.outerCoordinator = coordinator;
                return;
            } else {
                if ((h1.a(2) & parent.getKindSet()) != 0) {
                    return;
                }
                parent.Y2(coordinator);
            }
        }
    }

    private final m.c w(m.c node) {
        m.c child = node.getChild();
        m.c parent = node.getParent();
        if (child != null) {
            child.V2(parent);
            node.Q2(null);
        }
        if (parent != null) {
            parent.Q2(child);
            node.V2(null);
        }
        kotlin.jvm.internal.s.f(parent);
        return parent;
    }

    public final void C() {
        f1 f0Var;
        f1 f1Var = this.innerCoordinator;
        for (m.c parent = this.tail.getParent(); parent != null; parent = parent.getParent()) {
            e0 e0VarD = k.d(parent);
            if (e0VarD != null) {
                if (parent.getCoordinator() != null) {
                    f1 coordinator = parent.getCoordinator();
                    kotlin.jvm.internal.s.g(coordinator, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    f0Var = (f0) coordinator;
                    e0 e0VarA4 = f0Var.getLayoutModifierNode();
                    f0Var.e4(e0VarD);
                    if (e0VarA4 != parent) {
                        f0Var.p3();
                    }
                } else {
                    f0Var = new f0(this.layoutNode, e0VarD);
                    parent.Y2(f0Var);
                }
                f1Var.L3(f0Var);
                f0Var.K3(f1Var);
                f1Var = f0Var;
            } else {
                parent.Y2(f1Var);
            }
        }
        j0 j0VarC0 = this.layoutNode.C0();
        f1Var.L3(j0VarC0 != null ? j0VarC0.a0() : null);
        this.outerCoordinator = f1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r6 >= r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r7 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r9 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        r5 = r13;
        r5.A(r6, r7, r8, r9, !r13.layoutNode.N());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        k5.a.d("structuralUpdate requires a non-null tail");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        k5.a.d("expected prior modifier list to be non-empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r5 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(o4.m r14) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.d1.E(o4.m):void");
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final m.c getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final y getInnerCoordinator() {
        return this.innerCoordinator;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final f1 getOuterCoordinator() {
        return this.outerCoordinator;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final m.c getTail() {
        return this.tail;
    }

    public final boolean p(int type) {
        return (type & i()) != 0;
    }

    public final boolean r() {
        return this.sentinelHead.getChild() != null;
    }

    public final void s() {
        for (m.c head = getHead(); head != null; head = head.getChild()) {
            head.G2();
        }
    }

    public final void t() {
        for (m.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.H2();
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        if (this.head == this.tail) {
            sb2.append("]");
        } else {
            m.c head = getHead();
            while (true) {
                if (head == null || head == getTail()) {
                    break;
                }
                sb2.append(String.valueOf(head));
                if (head.getChild() == this.tail) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
                head = head.getChild();
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public final void x() {
        for (m.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.L2();
            }
        }
        z();
        t();
    }

    public final void y() {
        for (m.c head = getHead(); head != null; head = head.getChild()) {
            head.M2();
            if (head.getInsertedNodeAwaitingAttachForInvalidation()) {
                i1.a(head);
            }
            if (head.getUpdatedNodeAwaitingAttachForInvalidation()) {
                i1.e(head);
            }
            head.S2(false);
            head.W2(false);
        }
    }

    public final void z() {
        for (m.c tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.N2();
            }
        }
    }
}
