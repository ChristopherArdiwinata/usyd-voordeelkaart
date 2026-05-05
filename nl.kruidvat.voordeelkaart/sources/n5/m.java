package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: DelegatingNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0010¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0007H\u0010¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\"\u0010\u0003R \u0010(\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0015¨\u0006/"}, d2 = {"Ln5/m;", "Lo4/m$c;", "<init>", "()V", "", "delegateKindSet", "delegateNode", "Ll30/j0;", "e3", "(ILo4/m$c;)V", "newKindSet", "", "recalculateOwner", "d3", "(IZ)V", "Ln5/f1;", "coordinator", "Y2", "(Ln5/f1;)V", "owner", "P2", "(Lo4/m$c;)V", "Ln5/j;", "T", "delegatableNode", "Z2", "(Ln5/j;)Ln5/j;", "instance", "c3", "(Ln5/j;)V", "G2", "M2", "N2", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21755p, "L2", "p", "I", "b3", "()I", "getSelfKindSet$ui$annotations", "selfKindSet", "q", "Lo4/m$c;", "a3", "()Lo4/m$c;", "setDelegate$ui", "delegate", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class m extends m.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int selfKindSet = i1.g(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private m.c delegate;

    private final void d3(int newKindSet, boolean recalculateOwner) {
        m.c child;
        int kindSet = getKindSet();
        T2(newKindSet);
        if (kindSet != newKindSet) {
            if (k.i(this)) {
                O2(newKindSet);
            }
            if (getIsAttached()) {
                m.c node = getNode();
                m.c parent = this;
                while (parent != null) {
                    newKindSet |= parent.getKindSet();
                    parent.T2(newKindSet);
                    if (parent == node) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (recalculateOwner && parent == node) {
                    newKindSet = i1.h(node);
                    node.T2(newKindSet);
                }
                int aggregateChildKindSet = newKindSet | ((parent == null || (child = parent.getChild()) == null) ? 0 : child.getAggregateChildKindSet());
                while (parent != null) {
                    aggregateChildKindSet |= parent.getKindSet();
                    parent.O2(aggregateChildKindSet);
                    parent = parent.getParent();
                }
            }
        }
    }

    private final void e3(int delegateKindSet, m.c delegateNode) {
        int kindSet = getKindSet();
        if ((delegateKindSet & h1.a(2)) == 0 || (h1.a(2) & kindSet) == 0 || (this instanceof e0)) {
            return;
        }
        k5.a.c("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + delegateNode);
    }

    @Override // o4.m.c
    public void G2() {
        super.G2();
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.Y2(getCoordinator());
            if (!delegate.getIsAttached()) {
                delegate.G2();
            }
        }
    }

    @Override // o4.m.c
    public void H2() {
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.H2();
        }
        super.H2();
    }

    @Override // o4.m.c
    public void L2() {
        super.L2();
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.L2();
        }
    }

    @Override // o4.m.c
    public void M2() {
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.M2();
        }
        super.M2();
    }

    @Override // o4.m.c
    public void N2() {
        super.N2();
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.N2();
        }
    }

    @Override // o4.m.c
    public void P2(m.c owner) {
        super.P2(owner);
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.P2(owner);
        }
    }

    @Override // o4.m.c
    public void Y2(f1 coordinator) {
        super.Y2(coordinator);
        for (m.c delegate = getDelegate(); delegate != null; delegate = delegate.getChild()) {
            delegate.Y2(coordinator);
        }
    }

    protected final <T extends j> T Z2(T delegatableNode) {
        m.c node = delegatableNode.getNode();
        if (node != delegatableNode) {
            m.c cVar = delegatableNode instanceof m.c ? (m.c) delegatableNode : null;
            m.c parent = cVar != null ? cVar.getParent() : null;
            if (node == getNode() && kotlin.jvm.internal.s.e(parent, this)) {
                return delegatableNode;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (node.getIsAttached()) {
            k5.a.c("Cannot delegate to an already attached node");
        }
        node.P2(getNode());
        int kindSet = getKindSet();
        int iH = i1.h(node);
        node.T2(iH);
        e3(iH, node);
        node.Q2(this.delegate);
        this.delegate = node;
        node.V2(this);
        d3(getKindSet() | iH, false);
        if (getIsAttached()) {
            if ((iH & h1.a(2)) == 0 || (kindSet & h1.a(2)) != 0) {
                Y2(getCoordinator());
            } else {
                d1 nodes = k.q(this).getNodes();
                getNode().Y2(null);
                nodes.C();
            }
            node.G2();
            node.M2();
            i1.a(node);
        }
        return delegatableNode;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final m.c getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final int getSelfKindSet() {
        return this.selfKindSet;
    }

    protected final void c3(j instance) {
        m.c cVar = null;
        for (m.c child = this.delegate; child != null; child = child.getChild()) {
            if (child == instance) {
                if (child.getIsAttached()) {
                    i1.d(child);
                    child.N2();
                    child.H2();
                }
                child.P2(child);
                child.O2(0);
                if (cVar == null) {
                    this.delegate = child.getChild();
                } else {
                    cVar.Q2(child.getChild());
                }
                child.Q2(null);
                child.V2(null);
                int kindSet = getKindSet();
                int iH = i1.h(this);
                d3(iH, true);
                if (getIsAttached() && (kindSet & h1.a(2)) != 0 && (h1.a(2) & iH) == 0) {
                    d1 nodes = k.q(this).getNodes();
                    getNode().Y2(null);
                    nodes.C();
                    return;
                }
                return;
            }
            cVar = child;
        }
        throw new IllegalStateException(("Could not find delegate: " + instance).toString());
    }
}
