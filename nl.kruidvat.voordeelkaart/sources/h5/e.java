package h5;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: HitPathTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u001a\u0010.\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lh5/e;", "", "Ll5/a0;", "rootCoordinates", "<init>", "(Ll5/a0;)V", "Lo4/m$c;", "pointerInputNode", "Ll30/j0;", "g", "(Lo4/m$c;)V", "", "pointerId", "Lf2/q0;", "Lh5/k;", "hitNodes", "f", "(JLf2/q0;)V", "Lh5/y;", "", "pointerInputNodes", "", "prunePointerIdsAndChangesNotInNodesList", "b", "(JLjava/util/List;Z)V", "Lh5/g;", "internalPointerEvent", "isInBounds", "d", "(Lh5/g;Z)Z", "c", "()V", "e", "a", "Ll5/a0;", "Z", "dispatchingEvent", "dispatchCancelAfterDispatchedEvent", "clearNodeCacheAfterDispatchedEvent", "removeSpecificNodesAfterDispatchedEvent", "Lf2/q0;", "nodesToRemove", "Lh5/l;", "Lh5/l;", "getRoot$ui", "()Lh5/l;", "root", "Lf2/m0;", "h", "Lf2/m0;", "hitPointerIdsAndNodesForPruningNonMatches", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2371a0 rootCoordinates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchingEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean dispatchCancelAfterDispatchedEvent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean clearNodeCacheAfterDispatchedEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean removeSpecificNodesAfterDispatchedEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f2.q0<m.c> nodesToRemove = new f2.q0<>(0, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l root = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f2.m0<f2.q0<Node>> hitPointerIdsAndNodesForPruningNonMatches = new f2.m0<>(10);

    /* JADX INFO: compiled from: HitPathTracker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m.c f34362c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m.c cVar) {
            super(0);
            this.f34362c = cVar;
        }

        public final void a() {
            e.this.g(this.f34362c);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public e(InterfaceC2371a0 interfaceC2371a0) {
        this.rootCoordinates = interfaceC2371a0;
    }

    private final void f(long pointerId, f2.q0<Node> hitNodes) {
        this.root.h(pointerId, hitNodes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(m.c pointerInputNode) {
        if (!this.dispatchingEvent) {
            this.root.i(pointerInputNode);
        } else {
            this.removeSpecificNodesAfterDispatchedEvent = true;
            this.nodesToRemove.n(pointerInputNode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r18, java.util.List<? extends o4.m.c> r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h5.e.b(long, java.util.List, boolean):void");
    }

    public final void c() {
        if (this.clearNodeCacheAfterDispatchedEvent) {
            this.clearNodeCacheAfterDispatchedEvent = true;
        } else {
            this.root.c();
        }
    }

    public final boolean d(g internalPointerEvent, boolean isInBounds) {
        if (!this.root.a(internalPointerEvent.b(), this.rootCoordinates, internalPointerEvent, isInBounds)) {
            return false;
        }
        boolean z11 = true;
        this.dispatchingEvent = true;
        boolean zF = this.root.f(internalPointerEvent.b(), this.rootCoordinates, internalPointerEvent, isInBounds);
        if (!this.root.e(internalPointerEvent) && !zF) {
            z11 = false;
        }
        this.dispatchingEvent = false;
        if (this.removeSpecificNodesAfterDispatchedEvent) {
            this.removeSpecificNodesAfterDispatchedEvent = false;
            int i11 = this.nodesToRemove.get_size();
            for (int i12 = 0; i12 < i11; i12++) {
                g(this.nodesToRemove.d(i12));
            }
            this.nodesToRemove.u();
        }
        if (this.dispatchCancelAfterDispatchedEvent) {
            this.dispatchCancelAfterDispatchedEvent = false;
            e();
        }
        if (this.clearNodeCacheAfterDispatchedEvent) {
            this.clearNodeCacheAfterDispatchedEvent = false;
            c();
        }
        return z11;
    }

    public final void e() {
        if (this.dispatchingEvent) {
            this.dispatchCancelAfterDispatchedEvent = true;
        } else {
            this.root.d();
            c();
        }
    }
}
