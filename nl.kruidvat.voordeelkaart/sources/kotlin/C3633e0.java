package kotlin;

import com.adyen.threeds2.R;
import f2.g1;
import f2.i1;
import f2.t0;
import f2.u0;
import f70.o0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.InterfaceC3614a1;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.o;
import n5.t;
import n5.u;
import n5.z0;
import o30.a;
import o4.m;
import v4.a3;

/* JADX INFO: renamed from: x2.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003947B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0005J3\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\b\u0002\u0010\u000f\u001a\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\f*\u00020\u00162\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0089\u0001\u0010,\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u0005J\u001f\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b1\u00102R*\u00106\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010@R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u0002000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0017\u0010Q\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b\u0010\u0010O\u001a\u0004\bK\u0010PR\u0018\u0010S\u001a\u00020\u0012*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010RR\u0018\u0010\r\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010TR\u0018\u0010U\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010TR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bH\u0010W¨\u0006Y"}, d2 = {"Lx2/e0;", "Lx2/a1;", "T", "", "<init>", "()V", "key", "Ll30/j0;", "o", "(Ljava/lang/Object;)V", "n", "item", "", "mainAxisOffset", "Lx2/e0$c;", "itemInfo", "k", "(Lx2/a1;ILx2/e0$c;)V", "", "isMovingAway", "q", "(Lx2/a1;Z)V", "", "s", "([ILx2/a1;)I", "consumedScroll", "layoutWidth", "layoutHeight", "", "positionedItems", "Lx2/q0;", "keyIndexMap", "Lx2/d1;", "itemProvider", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "Lf70/o0;", "coroutineScope", "Lv4/a3;", "graphicsContext", "m", "(IIILjava/util/List;Lx2/q0;Lx2/d1;ZZIZIILf70/o0;Lv4/a3;)V", "p", "placeableIndex", "Lx2/z;", "e", "(Ljava/lang/Object;I)Lx2/z;", "Lf2/t0;", "a", "Lf2/t0;", "keyToItemInfoMap", "b", "Lx2/q0;", "c", "I", "firstVisibleIndex", "Lf2/u0;", "d", "Lf2/u0;", "movingAwayKeys", "Ljava/util/List;", "movingInFromStartBound", "f", "movingInFromEndBound", "g", "movingAwayToStartBound", "h", "movingAwayToEndBound", "i", "disappearingItems", "Ln5/t;", "j", "Ln5/t;", "displayingNode", "Lo4/m;", "Lo4/m;", "()Lo4/m;", "modifier", "(Lx2/a1;)Z", "hasAnimations", "(Lx2/a1;)I", "crossAxisOffset", "Ll6/s;", "()J", "minSizeToFitDisappearingItems", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3633e0<T extends InterfaceC3614a1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3683q0 keyIndexMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int firstVisibleIndex;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private t displayingNode;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, C3633e0<T>.c> keyToItemInfoMap = g1.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final u0<Object> movingAwayKeys = i1.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingInFromStartBound = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingInFromEndBound = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingAwayToStartBound = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<T> movingAwayToEndBound = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<C3718z> disappearingItems = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final m modifier = new DisplayingDisappearingItemsElement(this);

    /* JADX INFO: renamed from: x2.e0$a, reason: from toString */
    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lx2/e0$a;", "Ln5/z0;", "Lx2/e0$b;", "Lx2/e0;", "animator", "<init>", "(Lx2/e0;)V", "c", "()Lx2/e0$b;", "node", "Ll30/j0;", "g", "(Lx2/e0$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx2/e0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class DisplayingDisappearingItemsElement extends z0<DisplayingDisappearingItemsNode> {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final C3633e0<?> animator;

        public DisplayingDisappearingItemsElement(C3633e0<?> c3633e0) {
            this.animator = c3633e0;
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DisplayingDisappearingItemsNode a() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && s.e(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(DisplayingDisappearingItemsNode node) {
            node.Z2(this.animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }
    }

    /* JADX INFO: renamed from: x2.e0$b, reason: from toString */
    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lx2/e0$b;", "Lo4/m$c;", "Ln5/t;", "Lx2/e0;", "animator", "<init>", "(Lx2/e0;)V", "Lx4/c;", "Ll30/j0;", "l", "(Lx4/c;)V", "I2", "()V", "J2", "Z2", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "p", "Lx2/e0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class DisplayingDisappearingItemsNode extends m.c implements t {

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
        private C3633e0<?> animator;

        public DisplayingDisappearingItemsNode(C3633e0<?> c3633e0) {
            this.animator = c3633e0;
        }

        @Override // o4.m.c
        public void I2() {
            ((C3633e0) this.animator).displayingNode = this;
        }

        @Override // o4.m.c
        public void J2() {
            this.animator.p();
        }

        public final void Z2(C3633e0<?> animator) {
            if (s.e(this.animator, animator) || !getNode().getIsAttached()) {
                return;
            }
            this.animator.p();
            ((C3633e0) animator).displayingNode = this;
            this.animator = animator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsNode) && s.e(this.animator, ((DisplayingDisappearingItemsNode) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // n5.t
        public void l(x4.c cVar) {
            List list = ((C3633e0) this.animator).disappearingItems;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                C3718z c3718z = (C3718z) list.get(i11);
                y4.c cVarP = c3718z.getLayer();
                if (cVarP != null) {
                    float fI = o.i(c3718z.getFinalOffset());
                    float fI2 = fI - o.i(cVarP.getTopLeft());
                    float fJ = o.j(c3718z.getFinalOffset()) - o.j(cVarP.getTopLeft());
                    cVar.getDrawContext().getTransform().d(fI2, fJ);
                    try {
                        y4.e.a(cVar, cVarP);
                    } finally {
                        cVar.getDrawContext().getTransform().d(-fI2, -fJ);
                    }
                }
            }
            cVar.q2();
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2.e0$c */
    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR4\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010&\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b*\u0010!R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lx2/e0$c;", "", "<init>", "(Lx2/e0;)V", "positionedItem", "Lf70/o0;", "coroutineScope", "Lv4/a3;", "graphicsContext", "", "layoutMinOffset", "layoutMaxOffset", "crossAxisOffset", "Ll30/j0;", "l", "(Lx2/a1;Lf70/o0;Lv4/a3;III)V", "", "Lx2/z;", "value", "a", "[Lx2/z;", "b", "()[Lx2/z;", "animations", "Ll6/c;", "Ll6/c;", "c", "()Ll6/c;", "setConstraints-_Sx5XlM", "(Ll6/c;)V", "constraints", "I", "d", "()I", "setCrossAxisOffset", "(I)V", "e", "j", "lane", "h", "k", "span", "f", "g", "", "i", "()Z", "isRunningPlacement", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private l6.c constraints;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int crossAxisOffset;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int lane;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int layoutMinOffset;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private int layoutMaxOffset;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private C3718z[] animations = C3643g0.f85404a;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int span = 1;

        public c() {
        }

        private final boolean i() {
            for (C3718z c3718z : this.animations) {
                if (c3718z != null && c3718z.getIsRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void m(c cVar, InterfaceC3614a1 interfaceC3614a1, o0 o0Var, a3 a3Var, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 32) != 0) {
                i13 = C3633e0.this.f(interfaceC3614a1);
            }
            cVar.l(interfaceC3614a1, o0Var, a3Var, i11, i12, i13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(C3633e0 c3633e0) {
            t tVar = c3633e0.displayingNode;
            if (tVar != null) {
                u.a(tVar);
            }
            return j0.f45804a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final C3718z[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final l6.c getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLane() {
            return this.lane;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getSpan() {
            return this.span;
        }

        public final void j(int i11) {
            this.lane = i11;
        }

        public final void k(int i11) {
            this.span = i11;
        }

        public final void l(T positionedItem, o0 coroutineScope, a3 graphicsContext, int layoutMinOffset, int layoutMaxOffset, int crossAxisOffset) {
            if (!i()) {
                this.layoutMinOffset = layoutMinOffset;
                this.layoutMaxOffset = layoutMaxOffset;
            }
            int length = this.animations.length;
            for (int iC = positionedItem.c(); iC < length; iC++) {
                C3718z c3718z = this.animations[iC];
                if (c3718z != null) {
                    c3718z.y();
                }
            }
            if (this.animations.length != positionedItem.c()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, positionedItem.c());
                s.h(objArrCopyOf, "copyOf(...)");
                this.animations = (C3718z[]) objArrCopyOf;
            }
            this.constraints = l6.c.a(positionedItem.getConstraints());
            this.crossAxisOffset = crossAxisOffset;
            this.lane = positionedItem.getLane();
            this.span = positionedItem.getSpan();
            int iC2 = positionedItem.c();
            for (int i11 = 0; i11 < iC2; i11++) {
                C3643g0.c(positionedItem.k(i11));
                C3718z c3718z2 = this.animations[i11];
                if (c3718z2 != null) {
                    c3718z2.y();
                }
                this.animations[i11] = null;
            }
        }
    }

    /* JADX INFO: renamed from: x2.e0$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3683q0 f85379a;

        public d(InterfaceC3683q0 interfaceC3683q0) {
            this.f85379a = interfaceC3683q0;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return a.e(Integer.valueOf(this.f85379a.c(((InterfaceC3614a1) t11).getKey())), Integer.valueOf(this.f85379a.c(((InterfaceC3614a1) t12).getKey())));
        }
    }

    /* JADX INFO: renamed from: x2.e0$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class e<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3683q0 f85380a;

        public e(InterfaceC3683q0 interfaceC3683q0) {
            this.f85380a = interfaceC3683q0;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return a.e(Integer.valueOf(this.f85380a.c(((InterfaceC3614a1) t11).getKey())), Integer.valueOf(this.f85380a.c(((InterfaceC3614a1) t12).getKey())));
        }
    }

    /* JADX INFO: renamed from: x2.e0$f */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class f<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3683q0 f85381a;

        public f(InterfaceC3683q0 interfaceC3683q0) {
            this.f85381a = interfaceC3683q0;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return a.e(Integer.valueOf(this.f85381a.c(((InterfaceC3614a1) t12).getKey())), Integer.valueOf(this.f85381a.c(((InterfaceC3614a1) t11).getKey())));
        }
    }

    /* JADX INFO: renamed from: x2.e0$g */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class g<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3683q0 f85382a;

        public g(InterfaceC3683q0 interfaceC3683q0) {
            this.f85382a = interfaceC3683q0;
        }

        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return a.e(Integer.valueOf(this.f85382a.c(((InterfaceC3614a1) t12).getKey())), Integer.valueOf(this.f85382a.c(((InterfaceC3614a1) t11).getKey())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f(InterfaceC3614a1 interfaceC3614a1) {
        long jL = interfaceC3614a1.l(0);
        return !interfaceC3614a1.getIsVertical() ? o.j(jL) : o.i(jL);
    }

    private final boolean g(T t11) {
        int iC = t11.c();
        for (int i11 = 0; i11 < iC; i11++) {
            C3643g0.c(t11.k(i11));
        }
        return false;
    }

    private final int h(InterfaceC3614a1 interfaceC3614a1) {
        long jL = interfaceC3614a1.l(0);
        return interfaceC3614a1.getIsVertical() ? o.j(jL) : o.i(jL);
    }

    private final void k(T item, int mainAxisOffset, C3633e0<T>.c itemInfo) {
        int i11 = 0;
        long jL = item.l(0);
        long jF = item.getIsVertical() ? o.f(jL, 0, mainAxisOffset, 1, null) : o.f(jL, mainAxisOffset, 0, 2, null);
        C3718z[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i12 = 0;
        while (i11 < length) {
            C3718z c3718z = animations[i11];
            int i13 = i12 + 1;
            if (c3718z != null) {
                c3718z.J(o.m(jF, o.l(item.l(i12), jL)));
            }
            i11++;
            i12 = i13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l(C3633e0 c3633e0, InterfaceC3614a1 interfaceC3614a1, int i11, c cVar, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            C3633e0<T>.c cVarE = c3633e0.keyToItemInfoMap.e(interfaceC3614a1.getKey());
            s.f(cVarE);
            cVar = cVarE;
        }
        c3633e0.k(interfaceC3614a1, i11, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void n() {
        /*
            r14 = this;
            f2.t0<java.lang.Object, x2.e0<T>$c> r0 = r14.keyToItemInfoMap
            boolean r0 = r0.i()
            if (r0 == 0) goto L63
            f2.t0<java.lang.Object, x2.e0<T>$c> r0 = r14.keyToItemInfoMap
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5e
            r3 = 0
            r4 = r3
        L15:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L59
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2f:
            if (r9 >= r7) goto L57
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L53
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            x2.e0$c r10 = (kotlin.C3633e0.c) r10
            x2.z[] r10 = r10.getAnimations()
            int r11 = r10.length
            r12 = r3
        L47:
            if (r12 >= r11) goto L53
            r13 = r10[r12]
            if (r13 == 0) goto L50
            r13.y()
        L50:
            int r12 = r12 + 1
            goto L47
        L53:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2f
        L57:
            if (r7 != r8) goto L5e
        L59:
            if (r4 == r2) goto L5e
            int r4 = r4 + 1
            goto L15
        L5e:
            f2.t0<java.lang.Object, x2.e0<T>$c> r0 = r14.keyToItemInfoMap
            r0.k()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3633e0.n():void");
    }

    private final void o(Object key) {
        C3718z[] animations;
        C3633e0<T>.c cVarU = this.keyToItemInfoMap.u(key);
        if (cVarU == null || (animations = cVarU.getAnimations()) == null) {
            return;
        }
        for (C3718z c3718z : animations) {
            if (c3718z != null) {
                c3718z.y();
            }
        }
    }

    private final void q(T item, boolean isMovingAway) {
        C3633e0<T>.c cVarE = this.keyToItemInfoMap.e(item.getKey());
        s.f(cVarE);
        C3718z[] animations = cVarE.getAnimations();
        int length = animations.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C3718z c3718z = animations[i11];
            int i13 = i12 + 1;
            if (c3718z != null) {
                long jL = item.l(i12);
                long jS = c3718z.getRawOffset();
                if (!o.h(jS, C3718z.INSTANCE.a()) && !o.h(jS, jL)) {
                    c3718z.m(o.l(jL, jS), isMovingAway);
                }
                c3718z.J(jL);
            }
            i11++;
            i12 = i13;
        }
    }

    static /* synthetic */ void r(C3633e0 c3633e0, InterfaceC3614a1 interfaceC3614a1, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        c3633e0.q(interfaceC3614a1, z11);
    }

    private final int s(int[] iArr, T t11) {
        int iM = t11.getLane();
        int iF = t11.getSpan() + iM;
        int iMax = 0;
        while (iM < iF) {
            int iJ = iArr[iM] + t11.getMainAxisSizeWithSpacings();
            iArr[iM] = iJ;
            iMax = Math.max(iMax, iJ);
            iM++;
        }
        return iMax;
    }

    public final C3718z e(Object key, int placeableIndex) {
        C3718z[] animations;
        C3633e0<T>.c cVarE = this.keyToItemInfoMap.e(key);
        if (cVarE == null || (animations = cVarE.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    public final long i() {
        long jA = l6.s.INSTANCE.a();
        List<C3718z> list = this.disappearingItems;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3718z c3718z = list.get(i11);
            y4.c cVarP = c3718z.getLayer();
            if (cVarP != null) {
                int iMax = Math.max((int) (jA >> 32), o.i(c3718z.getRawOffset()) + ((int) (cVarP.getSize() >> 32)));
                jA = l6.s.c((((long) Math.max((int) (jA & 4294967295L), o.j(c3718z.getRawOffset()) + ((int) (cVarP.getSize() & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32));
            }
        }
        return jA;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final m getModifier() {
        return this.modifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25, types: [x2.e0$c] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r33v1, types: [x2.e0$c] */
    /* JADX WARN: Type inference failed for: r44v0, types: [java.util.Collection, java.util.List, java.util.List<T extends x2.a1>] */
    public final void m(int consumedScroll, int layoutWidth, int layoutHeight, List<T> positionedItems, InterfaceC3683q0 keyIndexMap, AbstractC3629d1<T> itemProvider, boolean isVertical, boolean isLookingAhead, int laneCount, boolean hasLookaheadOccurred, int layoutMinOffset, int layoutMaxOffset, o0 coroutineScope, a3 graphicsContext) {
        int i11;
        int i12;
        int i13;
        Object[] objArr;
        long[] jArr;
        int i14;
        Object[] objArr2;
        long[] jArr2;
        int i15;
        C3718z[] c3718zArr;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        long[] jArr3;
        long[] jArr4;
        int i22;
        int i23 = laneCount;
        InterfaceC3683q0 interfaceC3683q0 = this.keyIndexMap;
        this.keyIndexMap = keyIndexMap;
        int size = positionedItems.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size) {
                if (this.keyToItemInfoMap.h()) {
                    n();
                    return;
                }
            } else if (g((InterfaceC3614a1) positionedItems.get(i24))) {
                break;
            } else {
                i24++;
            }
        }
        int i25 = this.firstVisibleIndex;
        InterfaceC3614a1 interfaceC3614a1 = (InterfaceC3614a1) kotlin.collections.u.u0(positionedItems);
        this.firstVisibleIndex = interfaceC3614a1 != null ? interfaceC3614a1.getIndex() : 0;
        long jD = isVertical ? o.d((((long) consumedScroll) & 4294967295L) | (((long) 0) << 32)) : o.d((((long) consumedScroll) << 32) | (((long) 0) & 4294967295L));
        boolean z11 = isLookingAhead || !hasLookaheadOccurred;
        t0<Object, C3633e0<T>.c> t0Var = this.keyToItemInfoMap;
        Object[] objArr3 = t0Var.keys;
        long[] jArr5 = t0Var.metadata;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i26 = 0;
            while (true) {
                long j11 = jArr5[i26];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i27 = 8 - ((~(i26 - length)) >>> 31);
                    int i28 = 0;
                    while (i28 < i27) {
                        if ((j11 & 255) < 128) {
                            jArr4 = jArr5;
                            i22 = i28;
                            this.movingAwayKeys.h(objArr3[(i26 << 3) + i28]);
                        } else {
                            jArr4 = jArr5;
                            i22 = i28;
                        }
                        j11 >>= 8;
                        i28 = i22 + 1;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    if (i27 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                }
                if (i26 == length) {
                    break;
                }
                i26++;
                jArr5 = jArr3;
            }
        }
        int size2 = positionedItems.size();
        int i29 = 0;
        while (i29 < size2) {
            InterfaceC3614a1 interfaceC3614a12 = (InterfaceC3614a1) positionedItems.get(i29);
            this.movingAwayKeys.y(interfaceC3614a12.getKey());
            if (g(interfaceC3614a12)) {
                C3633e0<T>.c cVarE = this.keyToItemInfoMap.e(interfaceC3614a12.getKey());
                int iC = interfaceC3683q0 != null ? interfaceC3683q0.c(interfaceC3614a12.getKey()) : -1;
                boolean z12 = iC == -1 && interfaceC3683q0 != null;
                if (cVarE == null) {
                    C3633e0<T>.c cVar = new c();
                    c.m(cVar, interfaceC3614a12, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    i16 = size2;
                    this.keyToItemInfoMap.x(interfaceC3614a12.getKey(), cVar);
                    if (interfaceC3614a12.getIndex() == iC || iC == -1) {
                        long jL = interfaceC3614a12.l(0);
                        k(interfaceC3614a12, interfaceC3614a12.getIsVertical() ? o.j(jL) : o.i(jL), cVar);
                        if (z12) {
                            C3718z[] animations = cVar.getAnimations();
                            for (C3718z c3718z : animations) {
                                if (c3718z != null) {
                                    c3718z.k();
                                    j0 j0Var = j0.f45804a;
                                }
                            }
                        }
                        j0 j0Var2 = j0.f45804a;
                    } else if (iC < i25) {
                        this.movingInFromStartBound.add((T) interfaceC3614a12);
                    } else {
                        this.movingInFromEndBound.add((T) interfaceC3614a12);
                    }
                    i17 = i25;
                    i18 = i29;
                } else {
                    i16 = size2;
                    if (z11) {
                        c.m(cVarE, interfaceC3614a12, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                        C3718z[] animations2 = cVarE.getAnimations();
                        int length2 = animations2.length;
                        int i31 = 0;
                        while (i31 < length2) {
                            C3718z c3718z2 = animations2[i31];
                            C3718z[] c3718zArr2 = animations2;
                            int i32 = i25;
                            if (c3718z2 != null) {
                                i19 = i29;
                                i21 = length2;
                                if (!o.h(c3718z2.getRawOffset(), C3718z.INSTANCE.a())) {
                                    c3718z2.J(o.m(c3718z2.getRawOffset(), jD));
                                }
                            } else {
                                i19 = i29;
                                i21 = length2;
                            }
                            i31++;
                            animations2 = c3718zArr2;
                            i25 = i32;
                            i29 = i19;
                            length2 = i21;
                        }
                        i17 = i25;
                        i18 = i29;
                        if (z12) {
                            for (C3718z c3718z3 : cVarE.getAnimations()) {
                                if (c3718z3 != null) {
                                    if (c3718z3.v()) {
                                        this.disappearingItems.remove(c3718z3);
                                        t tVar = this.displayingNode;
                                        if (tVar != null) {
                                            u.a(tVar);
                                            j0 j0Var3 = j0.f45804a;
                                        }
                                    }
                                    c3718z3.k();
                                }
                            }
                        }
                        r(this, interfaceC3614a12, false, 2, null);
                    } else {
                        i17 = i25;
                        i18 = i29;
                    }
                    j0 j0Var4 = j0.f45804a;
                }
            } else {
                i16 = size2;
                i17 = i25;
                i18 = i29;
                o(interfaceC3614a12.getKey());
                j0 j0Var5 = j0.f45804a;
            }
            i29 = i18 + 1;
            i25 = i17;
            size2 = i16;
        }
        int i33 = 2;
        int[] iArr = new int[i23];
        if (!z11 || interfaceC3683q0 == null) {
            i11 = 2;
        } else {
            if (this.movingInFromStartBound.isEmpty()) {
                i11 = 2;
            } else {
                List<T> list = this.movingInFromStartBound;
                if (list.size() > 1) {
                    kotlin.collections.u.C(list, new f(interfaceC3683q0));
                }
                List<T> list2 = this.movingInFromStartBound;
                int size3 = list2.size();
                int i34 = 0;
                while (i34 < size3) {
                    T t11 = list2.get(i34);
                    int i35 = i33;
                    l(this, t11, layoutMinOffset - s(iArr, t11), null, 4, null);
                    r(this, t11, false, i35, null);
                    i34++;
                    i33 = i35;
                }
                i11 = i33;
                n.A(iArr, 0, 0, 0, 6, null);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<T> list3 = this.movingInFromEndBound;
                if (list3.size() > 1) {
                    kotlin.collections.u.C(list3, new d(interfaceC3683q0));
                }
                List<T> list4 = this.movingInFromEndBound;
                int size4 = list4.size();
                for (int i36 = 0; i36 < size4; i36++) {
                    T t12 = list4.get(i36);
                    l(this, t12, (layoutMaxOffset + s(iArr, t12)) - t12.getMainAxisSizeWithSpacings(), null, 4, null);
                    r(this, t12, false, i11, null);
                }
                n.A(iArr, 0, 0, 0, 6, null);
            }
        }
        u0<Object> u0Var = this.movingAwayKeys;
        Object[] objArr4 = u0Var.elements;
        long[] jArr6 = u0Var.metadata;
        int length3 = jArr6.length - i11;
        if (length3 >= 0) {
            int i37 = 0;
            while (true) {
                long j12 = jArr6[i37];
                long[] jArr7 = jArr6;
                Object[] objArr5 = objArr4;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i38 = 8 - ((~(i37 - length3)) >>> 31);
                    int i39 = 0;
                    while (i39 < i38) {
                        if ((j12 & 255) < 128) {
                            Object obj = objArr5[(i37 << 3) + i39];
                            i14 = i39;
                            C3633e0<T>.c cVarE2 = this.keyToItemInfoMap.e(obj);
                            if (cVarE2 != 0) {
                                objArr2 = objArr5;
                                int iC2 = keyIndexMap.c(obj);
                                jArr2 = jArr7;
                                cVarE2.k(Math.min(i23, cVarE2.getSpan()));
                                cVarE2.j(Math.min(i23 - cVarE2.getSpan(), cVarE2.getLane()));
                                if (iC2 == -1) {
                                    C3718z[] animations3 = cVarE2.getAnimations();
                                    int length4 = animations3.length;
                                    int i41 = 0;
                                    boolean z13 = false;
                                    int i42 = 0;
                                    ?? r22 = cVarE2;
                                    while (i41 < length4) {
                                        ?? r33 = r22;
                                        C3718z c3718z4 = animations3[i41];
                                        int i43 = i42 + 1;
                                        if (c3718z4 == null) {
                                            c3718zArr = animations3;
                                        } else if (c3718z4.v()) {
                                            j0 j0Var6 = j0.f45804a;
                                            c3718zArr = animations3;
                                            z13 = true;
                                        } else if (c3718z4.u()) {
                                            c3718z4.y();
                                            r33.getAnimations()[i42] = null;
                                            c3718zArr = animations3;
                                            this.disappearingItems.remove(c3718z4);
                                            t tVar2 = this.displayingNode;
                                            if (tVar2 != null) {
                                                u.a(tVar2);
                                                j0 j0Var7 = j0.f45804a;
                                            }
                                        } else {
                                            c3718zArr = animations3;
                                            if (c3718z4.getLayer() != null) {
                                                c3718z4.l();
                                            }
                                            if (c3718z4.v()) {
                                                this.disappearingItems.add(c3718z4);
                                                t tVar3 = this.displayingNode;
                                                if (tVar3 != null) {
                                                    u.a(tVar3);
                                                    j0 j0Var8 = j0.f45804a;
                                                }
                                                z13 = true;
                                            } else {
                                                c3718z4.y();
                                                r33.getAnimations()[i42] = null;
                                            }
                                            j0 j0Var9 = j0.f45804a;
                                            i41++;
                                            i42 = i43;
                                            animations3 = c3718zArr;
                                            r22 = r33;
                                        }
                                        i41++;
                                        i42 = i43;
                                        animations3 = c3718zArr;
                                        r22 = r33;
                                    }
                                    if (!z13) {
                                        o(obj);
                                    }
                                    j0 j0Var10 = j0.f45804a;
                                } else {
                                    l6.c constraints = cVarE2.getConstraints();
                                    s.f(constraints);
                                    InterfaceC3614a1 interfaceC3614a1A = itemProvider.a(iC2, cVarE2.getLane(), cVarE2.getSpan(), constraints.getValue());
                                    interfaceC3614a1A.e(true);
                                    C3718z[] animations4 = cVarE2.getAnimations();
                                    int length5 = animations4.length;
                                    int i44 = 0;
                                    while (true) {
                                        if (i44 < length5) {
                                            C3718z c3718z5 = animations4[i44];
                                            int i45 = i44;
                                            if (c3718z5 != null) {
                                                boolean zW = c3718z5.w();
                                                i15 = length5;
                                                if (zW) {
                                                    break;
                                                }
                                            } else {
                                                i15 = length5;
                                            }
                                            i44 = i45 + 1;
                                            length5 = i15;
                                        } else {
                                            if (interfaceC3683q0 == null || iC2 != interfaceC3683q0.c(obj)) {
                                                break;
                                            }
                                            o(obj);
                                            j0 j0Var11 = j0.f45804a;
                                        }
                                    }
                                    cVarE2.l(interfaceC3614a1A, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, cVarE2.getCrossAxisOffset());
                                    if (iC2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add((T) interfaceC3614a1A);
                                    } else {
                                        this.movingAwayToEndBound.add((T) interfaceC3614a1A);
                                    }
                                }
                            }
                            j12 >>= 8;
                            i23 = laneCount;
                            i39 = i14 + 1;
                            jArr7 = jArr2;
                            objArr5 = objArr2;
                        } else {
                            i14 = i39;
                        }
                        objArr2 = objArr5;
                        jArr2 = jArr7;
                        j12 >>= 8;
                        i23 = laneCount;
                        i39 = i14 + 1;
                        jArr7 = jArr2;
                        objArr5 = objArr2;
                    }
                    objArr = objArr5;
                    jArr = jArr7;
                    if (i38 != 8) {
                        break;
                    }
                } else {
                    objArr = objArr5;
                    jArr = jArr7;
                }
                if (i37 == length3) {
                    break;
                }
                i37++;
                objArr4 = objArr;
                i23 = laneCount;
                jArr6 = jArr;
            }
        }
        if (this.movingAwayToStartBound.isEmpty()) {
            i12 = layoutWidth;
            i13 = layoutHeight;
        } else {
            List<T> list5 = this.movingAwayToStartBound;
            if (list5.size() > 1) {
                kotlin.collections.u.C(list5, new g(keyIndexMap));
            }
            List<T> list6 = this.movingAwayToStartBound;
            int size5 = list6.size();
            for (int i46 = 0; i46 < size5; i46++) {
                T t13 = list6.get(i46);
                C3633e0<T>.c cVarE3 = this.keyToItemInfoMap.e(t13.getKey());
                s.f(cVarE3);
                C3633e0<T>.c cVar2 = cVarE3;
                t13.i((isLookingAhead ? h((InterfaceC3614a1) kotlin.collections.u.s0(positionedItems)) : cVar2.getLayoutMinOffset()) - s(iArr, t13), cVar2.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z11) {
                    q(t13, true);
                }
            }
            i12 = layoutWidth;
            i13 = layoutHeight;
            n.A(iArr, 0, 0, 0, 6, null);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<T> list7 = this.movingAwayToEndBound;
            if (list7.size() > 1) {
                kotlin.collections.u.C(list7, new e(keyIndexMap));
            }
            List<T> list8 = this.movingAwayToEndBound;
            int size6 = list8.size();
            for (int i47 = 0; i47 < size6; i47++) {
                T t14 = list8.get(i47);
                C3633e0<T>.c cVarE4 = this.keyToItemInfoMap.e(t14.getKey());
                s.f(cVarE4);
                C3633e0<T>.c cVar3 = cVarE4;
                t14.i((cVar3.getLayoutMaxOffset() - t14.getMainAxisSizeWithSpacings()) + s(iArr, t14), cVar3.getCrossAxisOffset(), i12, i13);
                if (z11) {
                    q(t14, true);
                }
            }
        }
        List<T> list9 = this.movingAwayToStartBound;
        kotlin.collections.u.a0(list9);
        j0 j0Var12 = j0.f45804a;
        positionedItems.addAll(0, list9);
        positionedItems.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.m();
    }

    public final void p() {
        n();
        this.keyIndexMap = null;
        this.firstVisibleIndex = -1;
    }
}
