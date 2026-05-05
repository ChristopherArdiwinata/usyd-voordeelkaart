package k70;

import com.adyen.threeds2.R;
import f70.s0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lk70/o;", "", "<init>", "()V", "Lk70/y;", "u", "()Lk70/y;", "Lkotlinx/coroutines/internal/Node;", "current", "j", "(Lk70/o;)Lk70/o;", "next", "Ll30/j0;", "k", "(Lk70/o;)V", "i", "()Lk70/o;", "node", "", "g", "(Lk70/o;)Z", "", "permissionsBitmask", "c", "(Lk70/o;I)Z", "forbiddenElementsBit", "h", "(I)V", "f", "(Lk70/o;Lk70/o;)Z", "s", "()Z", "t", "", "toString", "()Ljava/lang/String;", "r", "isRemoved", "l", "()Ljava/lang/Object;", "m", "nextNode", "n", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f43406a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f43407b = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f43408c = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (androidx.concurrent.futures.b.a(k70.o.f43406a, r3, r2, ((k70.y) r4).f43433a) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final k70.o i() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p()
            java.lang.Object r0 = r0.get(r7)
            k70.o r0 = (k70.o) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = o()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p()
            boolean r0 = androidx.concurrent.futures.b.a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.r()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof k70.y
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = o()
            k70.y r4 = (k70.y) r4
            k70.o r4 = r4.ref
            boolean r2 = androidx.concurrent.futures.b.a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = p()
            java.lang.Object r2 = r4.get(r2)
            k70.o r2 = (k70.o) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.s.g(r4, r3)
            r3 = r4
            k70.o r3 = (k70.o) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: k70.o.i():k70.o");
    }

    private final o j(o current) {
        while (current.r()) {
            current = (o) f43407b.get(current);
        }
        return current;
    }

    private final void k(o next) {
        o oVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43407b;
        do {
            oVar = (o) atomicReferenceFieldUpdater.get(next);
            if (l() != next) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f43407b, next, oVar, this));
        if (r()) {
            next.i();
        }
    }

    private final y u() {
        y yVar = (y) f43408c.get(this);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(this);
        f43408c.set(this, yVar2);
        return yVar2;
    }

    public final boolean c(o node, int permissionsBitmask) {
        o oVarN;
        do {
            oVarN = n();
            if (oVarN instanceof m) {
                return (((m) oVarN).forbiddenElementsBitmask & permissionsBitmask) == 0 && oVarN.c(node, permissionsBitmask);
            }
        } while (!oVarN.f(node, this));
        return true;
    }

    public final boolean f(o node, o next) {
        f43407b.set(node, this);
        f43406a.set(node, next);
        if (!androidx.concurrent.futures.b.a(f43406a, this, next, node)) {
            return false;
        }
        node.k(next);
        return true;
    }

    public final boolean g(o node) {
        f43407b.set(node, this);
        f43406a.set(node, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f43406a, this, this, node)) {
                node.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int forbiddenElementsBit) {
        c(new m(forbiddenElementsBit), forbiddenElementsBit);
    }

    public final Object l() {
        return f43406a.get(this);
    }

    public final o m() {
        o oVar;
        Object objL = l();
        y yVar = objL instanceof y ? (y) objL : null;
        if (yVar != null && (oVar = yVar.ref) != null) {
            return oVar;
        }
        kotlin.jvm.internal.s.g(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (o) objL;
    }

    public final o n() {
        o oVarI = i();
        return oVarI == null ? j((o) f43407b.get(this)) : oVarI;
    }

    public boolean r() {
        return l() instanceof y;
    }

    public boolean s() {
        return t() == null;
    }

    public final o t() {
        Object objL;
        o oVar;
        do {
            objL = l();
            if (objL instanceof y) {
                return ((y) objL).ref;
            }
            if (objL == this) {
                return (o) objL;
            }
            kotlin.jvm.internal.s.g(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            oVar = (o) objL;
        } while (!androidx.concurrent.futures.b.a(f43406a, this, objL, oVar.u()));
        oVar.i();
        return null;
    }

    public String toString() {
        return new kotlin.jvm.internal.d0(this) { // from class: k70.o.a
            @Override // g40.m
            public Object get() {
                return s0.a(this.receiver);
            }
        } + '@' + s0.b(this);
    }
}
