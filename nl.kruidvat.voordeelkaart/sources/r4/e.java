package r4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.d0;
import n5.h2;
import n5.i2;
import n5.j;
import n5.j2;
import n5.k;
import o4.m;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DragAndDropNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00032\u00020\u0004:\u00019B?\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001aR*\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\"\u0010\u0011\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0013R\u0014\u00107\u001a\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lr4/e;", "Lo4/m$c;", "Ln5/i2;", "", "Lr4/g;", "Lkotlin/Function2;", "Lu4/e;", "Ll30/j0;", "onStartTransfer", "Lkotlin/Function1;", "Lr4/c;", "onDropTargetValidate", "<init>", "(Lz30/p;Lz30/l;)V", "J2", "()V", "Ll6/s;", "size", "h", "(J)V", "startEvent", "", "Z2", "(Lr4/c;)Z", "event", "T", "(Lr4/c;)V", "w0", "Y", "F0", "n1", "B0", "p", "Lz30/p;", "q", "Lz30/l;", "r", "Ljava/lang/Object;", "U", "()Ljava/lang/Object;", "traverseKey", "x", "Lr4/e;", "lastChildDragAndDropModifierNode", "y", "Lr4/g;", "thisDragAndDropTarget", "A", "J", "g3", "()J", "setSize-ozmzZPI$ui", "Lr4/d;", "f3", "()Lr4/d;", "dragAndDropManager", "B", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends m.c implements i2, j, g, d0 {
    private static final a B = new a(null);
    public static final int C = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private p<Object, ? super u4.e, j0> onStartTransfer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l<r4.c, g> onDropTargetValidate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private e lastChildDragAndDropModifierNode;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private g thisDragAndDropTarget;

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lr4/e$a;", "", "<init>", "()V", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: r4.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragAndDropNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lr4/e$a$a;", "", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        private static final class C1003a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C1003a f64485a = new C1003a();

            private C1003a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lr4/e;", "currentNode", "Ln5/h2;", "a", "(Lr4/e;)Ln5/h2;"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<e, h2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r4.c f64486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f64487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.j0 f64488d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r4.c cVar, e eVar, kotlin.jvm.internal.j0 j0Var) {
            super(1);
            this.f64486b = cVar;
            this.f64487c = eVar;
            this.f64488d = j0Var;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h2 invoke(e eVar) {
            if (!eVar.getIsAttached()) {
                return h2.SkipSubtreeAndContinueTraversal;
            }
            if (!(eVar.thisDragAndDropTarget == null)) {
                k5.a.c("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            l lVar = eVar.onDropTargetValidate;
            eVar.thisDragAndDropTarget = lVar != null ? (g) lVar.invoke(this.f64486b) : null;
            boolean z11 = eVar.thisDragAndDropTarget != null;
            if (z11) {
                this.f64487c.f3().b(eVar);
            }
            kotlin.jvm.internal.j0 j0Var = this.f64488d;
            j0Var.f45117a = j0Var.f45117a || z11;
            return h2.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lr4/e;", "currentNode", "Ln5/h2;", "a", "(Lr4/e;)Ln5/h2;"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements l<e, h2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r4.c f64489b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r4.c cVar) {
            super(1);
            this.f64489b = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h2 invoke(e eVar) {
            if (!eVar.getNode().getIsAttached()) {
                return h2.SkipSubtreeAndContinueTraversal;
            }
            g gVar = eVar.thisDragAndDropTarget;
            if (gVar != null) {
                gVar.B0(this.f64489b);
            }
            eVar.thisDragAndDropTarget = null;
            eVar.lastChildDragAndDropModifierNode = null;
            return h2.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/i2;", "T", "child", "Ln5/h2;", "a", "(Ln5/i2;)Ln5/h2;"}, k = 3, mv = {2, 0, 0})
    public static final class d extends u implements l<e, h2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f64490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f64491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r4.c f64492d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n0 n0Var, e eVar, r4.c cVar) {
            super(1);
            this.f64490b = n0Var;
            this.f64491c = eVar;
            this.f64492d = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h2 invoke(e eVar) {
            e eVar2 = eVar;
            if (!this.f64491c.f3().a(eVar2) || !f.d(eVar2, i.a(this.f64492d))) {
                return h2.ContinueTraversal;
            }
            this.f64490b.f45123a = eVar;
            return h2.CancelTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r4.d f3() {
        return k.r(this).getDragAndDropManager();
    }

    @Override // r4.g
    public void B0(r4.c event) {
        f.f(this, new c(event));
    }

    @Override // r4.g
    public void F0(r4.c event) {
        g gVar = this.thisDragAndDropTarget;
        if (gVar != null) {
            gVar.F0(event);
        }
        e eVar = this.lastChildDragAndDropModifierNode;
        if (eVar != null) {
            eVar.F0(event);
        }
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // o4.m.c
    public void J2() {
        this.thisDragAndDropTarget = null;
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // r4.g
    public void T(r4.c event) {
        g gVar = this.thisDragAndDropTarget;
        if (gVar != null) {
            gVar.T(event);
            return;
        }
        e eVar = this.lastChildDragAndDropModifierNode;
        if (eVar != null) {
            eVar.T(event);
        }
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // r4.g
    public void Y(r4.c event) {
        i2 i2Var;
        e eVar;
        e eVar2 = this.lastChildDragAndDropModifierNode;
        if (eVar2 == null || !f.d(eVar2, i.a(event))) {
            if (getNode().getIsAttached()) {
                n0 n0Var = new n0();
                j2.f(this, new d(n0Var, this, event));
                i2Var = (i2) n0Var.f45123a;
            } else {
                i2Var = null;
            }
            eVar = (e) i2Var;
        } else {
            eVar = eVar2;
        }
        if (eVar != null && eVar2 == null) {
            f.e(eVar, event);
            g gVar = this.thisDragAndDropTarget;
            if (gVar != null) {
                gVar.F0(event);
            }
        } else if (eVar == null && eVar2 != null) {
            g gVar2 = this.thisDragAndDropTarget;
            if (gVar2 != null) {
                f.e(gVar2, event);
            }
            eVar2.F0(event);
        } else if (!s.e(eVar, eVar2)) {
            if (eVar != null) {
                f.e(eVar, event);
            }
            if (eVar2 != null) {
                eVar2.F0(event);
            }
        } else if (eVar != null) {
            eVar.Y(event);
        } else {
            g gVar3 = this.thisDragAndDropTarget;
            if (gVar3 != null) {
                gVar3.Y(event);
            }
        }
        this.lastChildDragAndDropModifierNode = eVar;
    }

    public boolean Z2(r4.c startEvent) {
        kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        f.f(this, new b(startEvent, this, j0Var));
        return j0Var.f45117a;
    }

    /* JADX INFO: renamed from: g3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // n5.d0
    public void h(long size) {
        this.size = size;
    }

    @Override // r4.g
    public boolean n1(r4.c event) {
        e eVar = this.lastChildDragAndDropModifierNode;
        if (eVar != null) {
            return eVar.n1(event);
        }
        g gVar = this.thisDragAndDropTarget;
        if (gVar != null) {
            return gVar.n1(event);
        }
        return false;
    }

    @Override // r4.g
    public void w0(r4.c event) {
        g gVar = this.thisDragAndDropTarget;
        if (gVar != null) {
            gVar.w0(event);
            return;
        }
        e eVar = this.lastChildDragAndDropModifierNode;
        if (eVar != null) {
            eVar.w0(event);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(p<Object, ? super u4.e, j0> pVar, l<? super r4.c, ? extends g> lVar) {
        this.onStartTransfer = pVar;
        this.onDropTargetValidate = lVar;
        this.traverseKey = a.C1003a.f64485a;
        this.size = l6.s.INSTANCE.a();
    }

    public /* synthetic */ e(p pVar, l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : pVar, (i11 & 2) != 0 ? null : lVar);
    }
}
