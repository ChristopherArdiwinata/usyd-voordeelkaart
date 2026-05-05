package h5;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003J%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\"8\u0006¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'¨\u0006)"}, d2 = {"Lh5/l;", "", "<init>", "()V", "Lf2/a0;", "Lh5/z;", "changes", "Ll5/a0;", "parentCoordinates", "Lh5/g;", "internalPointerEvent", "", "isInBounds", "a", "(Lf2/a0;Ll5/a0;Lh5/g;Z)Z", "f", "e", "(Lh5/g;)Z", "Ll30/j0;", "d", "Lo4/m$c;", "pointerInputModifierNode", "i", "(Lo4/m$c;)V", "c", "", "pointerIdValue", "Lf2/q0;", "Lh5/k;", "hitNodes", "h", "(JLf2/q0;)V", "b", "(Lh5/g;)V", "Lb4/c;", "Lb4/c;", "g", "()Lb4/c;", "children", "Lf2/q0;", "removeMatchingPointerInputModifierNodeList", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b4.c<Node> children = new b4.c<>(new Node[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f2.q0<l> removeMatchingPointerInputModifierNodeList = new f2.q0<>(10);

    public boolean a(f2.a0<PointerInputChange> changes, InterfaceC2371a0 parentCoordinates, g internalPointerEvent, boolean isInBounds) {
        b4.c<Node> cVar = this.children;
        Node[] kVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            z11 = kVarArr[i11].a(changes, parentCoordinates, internalPointerEvent, isInBounds) || z11;
        }
        return z11;
    }

    public void b(g internalPointerEvent) {
        int size = this.children.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (this.children.content[size].getPointerIds().f()) {
                this.children.r(size);
            }
        }
    }

    public final void c() {
        this.children.h();
    }

    public void d() {
        b4.c<Node> cVar = this.children;
        Node[] kVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            kVarArr[i11].d();
        }
    }

    public boolean e(g internalPointerEvent) {
        b4.c<Node> cVar = this.children;
        Node[] kVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            z11 = kVarArr[i11].e(internalPointerEvent) || z11;
        }
        b(internalPointerEvent);
        return z11;
    }

    public boolean f(f2.a0<PointerInputChange> changes, InterfaceC2371a0 parentCoordinates, g internalPointerEvent, boolean isInBounds) {
        b4.c<Node> cVar = this.children;
        Node[] kVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            z11 = kVarArr[i11].f(changes, parentCoordinates, internalPointerEvent, isInBounds) || z11;
        }
        return z11;
    }

    public final b4.c<Node> g() {
        return this.children;
    }

    public void h(long pointerIdValue, f2.q0<Node> hitNodes) {
        b4.c<Node> cVar = this.children;
        Node[] kVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            kVarArr[i11].h(pointerIdValue, hitNodes);
        }
    }

    public void i(m.c pointerInputModifierNode) {
        this.removeMatchingPointerInputModifierNodeList.u();
        this.removeMatchingPointerInputModifierNodeList.n(this);
        while (this.removeMatchingPointerInputModifierNodeList.h()) {
            l lVarB = this.removeMatchingPointerInputModifierNodeList.B(r0.get_size() - 1);
            int i11 = 0;
            while (i11 < lVarB.children.getSize()) {
                Node kVar = lVarB.children.content[i11];
                if (kotlin.jvm.internal.s.e(kVar.getModifierNode(), pointerInputModifierNode)) {
                    lVarB.children.p(kVar);
                    kVar.d();
                } else {
                    this.removeMatchingPointerInputModifierNodeList.n(kVar);
                    i11++;
                }
            }
        }
    }
}
