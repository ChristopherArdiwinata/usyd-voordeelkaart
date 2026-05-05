package v2;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC3646h;
import kotlin.C2615w2;
import kotlin.C3632e;
import kotlin.C3633e0;
import kotlin.C3656j1;
import kotlin.C3660k1;
import kotlin.C3668m1;
import kotlin.C3682q;
import kotlin.C3688r1;
import kotlin.C3689r2;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2462x1;
import kotlin.InterfaceC2465y1;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3676o1;
import kotlin.InterfaceC3685q2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v2.z0;

/* JADX INFO: compiled from: LazyListState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0002\u008d\u0001\b\u0007\u0018\u0000 <2\u00020\u0001:\u00015B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0017\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ<\u0010$\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001fH\u0096@¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010'J$\u0010*\u001a\u00020\u000e2\b\b\u0001\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b*\u0010\u0018J)\u0010.\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020\u0019H\u0000¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u00022\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0002H\u0000¢\u0006\u0004\b3\u00104R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u0010>\u001a\u00020\u00192\u0006\u00109\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R(\u0010C\u001a\u0004\u0018\u00010\u00112\b\u00109\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00110I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010JR\u001a\u0010Q\u001a\u00020L8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR$\u0010V\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010]\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bZ\u00107\u001a\u0004\b[\u0010\\R\"\u0010b\u001a\u00020\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010;\u001a\u0004\b_\u0010=\"\u0004\b`\u0010aR(\u0010h\u001a\u0004\u0018\u00010c2\b\u00109\u001a\u0004\u0018\u00010c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010n\u001a\u00020i8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010t\u001a\u00020o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR \u0010{\u001a\b\u0012\u0004\u0012\u00020v0u8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u001c\u0010\u0081\u0001\u001a\u00020|8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0088\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0017\n\u0005\b*\u0010\u0083\u0001\u0012\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0017\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u008e\u0001R\u001f\u0010\u0094\u0001\u001a\u00030\u0090\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0005\bS\u0010\u0093\u0001R\u001e\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\br\u0010J\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R.\u0010\u009b\u0001\u001a\u00020\u00192\u0007\u0010\u0099\u0001\u001a\u00020\u00198V@RX\u0096\u008e\u0002¢\u0006\u0013\n\u0004\b\u007f\u0010J\u001a\u0004\bF\u0010=\"\u0005\b\u009a\u0001\u0010aR/\u0010\u009e\u0001\u001a\u00020\u00192\u0007\u0010\u0099\u0001\u001a\u00020\u00198V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u009c\u0001\u0010J\u001a\u0004\b?\u0010=\"\u0005\b\u009d\u0001\u0010aR\u001f\u0010¡\u0001\u001a\u00030\u0095\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010J\u001a\u0006\b \u0001\u0010\u0097\u0001R\u0018\u0010¥\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0012\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\\R\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\\R\u0013\u0010\r\u001a\u00020\f8G¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010ª\u0001\u001a\u00030¨\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010©\u0001R!\u0010°\u0001\u001a\u00030«\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u00ad\u0001*\u0006\b®\u0001\u0010¯\u0001R\u0015\u0010±\u0001\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010=R\u0016\u0010³\u0001\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010U¨\u0006´\u0001"}, d2 = {"Lv2/z0;", "Lp2/u2;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Lv2/o0;", "prefetchStrategy", "<init>", "(IILv2/o0;)V", "(II)V", "", "delta", "Lv2/c0;", "layoutInfo", "Ll30/j0;", "M", "(FLv2/c0;)V", "Lv2/j0;", "measureResult", "V", "(Lv2/j0;)V", "index", "scrollOffset", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "U", "(IIZ)V", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/f2;", "Lkotlin/coroutines/Continuation;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(F)F", "distance", "N", "q", "result", "isLookingAhead", "visibleItemsStayedTheSame", "s", "(Lv2/j0;ZZ)V", "Lv2/s;", "itemProvider", "firstItemIndex", "W", "(Lv2/s;I)I", "a", "Lv2/o0;", "I", "()Lv2/o0;", "value", "b", "Z", "z", "()Z", "hasLookaheadOccurred", "c", "Lv2/j0;", "getApproachLayoutInfo$foundation", "()Lv2/j0;", "approachLayoutInfo", "executeRequestsInHighPriorityMode", "Lv2/s0;", "e", "Lv2/s0;", "scrollPosition", "Lz3/i2;", "Lz3/i2;", "layoutInfoState", "Lr2/m;", "g", "Lr2/m;", "A", "()Lr2/m;", "internalInteractionSource", "h", "F", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()F", "scrollToBeConsumed", "i", "Lp2/u2;", "scrollableState", "j", "getNumMeasurePasses$foundation", "()I", "numMeasurePasses", "k", "getPrefetchingEnabled$foundation", "setPrefetchingEnabled$foundation", "(Z)V", "prefetchingEnabled", "Ll5/x1;", "l", "Ll5/x1;", "getRemeasurement$foundation", "()Ll5/x1;", "remeasurement", "Ll5/y1;", "m", "Ll5/y1;", "J", "()Ll5/y1;", "remeasurementModifier", "Lx2/e;", "n", "Lx2/e;", "u", "()Lx2/e;", "awaitLayoutModifier", "Lx2/e0;", "Lv2/k0;", "o", "Lx2/e0;", "B", "()Lx2/e0;", "itemAnimator", "Lx2/q;", "p", "Lx2/q;", "v", "()Lx2/q;", "beyondBoundsInfo", "Lx2/k1;", "Lx2/k1;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lx2/k1;", "getPrefetchState$foundation$annotations", "()V", "prefetchState", "Lv2/n0;", "r", "Lv2/n0;", "prefetchScope", "v2/z0$b", "Lv2/z0$b;", "_scrollIndicatorState", "Lx2/j1;", "t", "Lx2/j1;", "()Lx2/j1;", "pinnedItems", "Lx2/r2;", m20.a.f49006c, "()Lz3/i2;", "measurementScopeInvalidator", "<set-?>", "T", "canScrollForward", "w", m20.a.f49005b, "canScrollBackward", "x", "G", "placementScopeInvalidator", "Lx2/m1;", "y", "Lx2/m1;", "_lazyLayoutScrollDeltaBetweenPasses", "C", "()Lv2/c0;", "Ll6/e;", "()Ll6/e;", "density", "Lf40/g;", "E", "()Lf40/g;", "getNearestRange$foundation$delegate", "(Lv2/z0;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "K", "scrollDeltaBetweenPasses", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 implements InterfaceC2607u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o0 prefetchStrategy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j0 approachLayoutInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean executeRequestsInHighPriorityMode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final s0 scrollPosition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<j0> layoutInfoState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final r2.m internalInteractionSource;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float scrollToBeConsumed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2607u2 scrollableState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int numMeasurePasses;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2462x1 remeasurement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2465y1 remeasurementModifier;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final C3632e awaitLayoutModifier;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final C3633e0<k0> itemAnimator;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final C3682q beyondBoundsInfo;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C3660k1 prefetchState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final n0 prefetchScope;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final b _scrollIndicatorState;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final C3656j1 pinnedItems;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<l30.j0> measurementScopeInvalidator;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 canScrollForward;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 canScrollBackward;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<l30.j0> placementScopeInvalidator;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final C3668m1 _lazyLayoutScrollDeltaBetweenPasses;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k4.v<z0, ?> A = k4.b.b(new z30.p() { // from class: v2.v0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return z0.k((k4.z) obj, (z0) obj2);
        }
    }, new z30.l() { // from class: v2.w0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return z0.l((List) obj);
        }
    });

    /* JADX INFO: renamed from: v2.z0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv2/z0$a;", "", "<init>", "()V", "Lk4/v;", "Lv2/z0;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k4.v<z0, ?> a() {
            return z0.A;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"v2/z0$b", "", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", f = "LazyListState.kt", l = {583}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<InterfaceC2541f2, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f77377b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f77379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f77380e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i11, int i12, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f77379d = i11;
            this.f77380e = i12;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super l30.j0> continuation) {
            return ((c) create(interfaceC2541f2, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = z0.this.new c(this.f77379d, this.f77380e, continuation);
            cVar.f77377b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f77376a;
            if (i11 == 0) {
                l30.v.b(obj);
                InterfaceC3676o1 interfaceC3676o1A = t0.a(z0.this, (InterfaceC2541f2) this.f77377b);
                int i12 = this.f77379d;
                int i13 = this.f77380e;
                l6.e eVarW = z0.this.w();
                this.f77376a = 1;
                if (C3688r1.c(interfaceC3676o1A, i12, i13, 100, eVarW, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"v2/z0$d", "Lv2/n0;", "", "index", "Lkotlin/Function1;", "", "Ll30/j0;", "onPrefetchFinished", "Lx2/k1$b;", "b", "(ILz30/l;)Lx2/k1$b;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements n0 {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 d(z30.l lVar, int i11, j0 j0Var, C3660k1.c cVar) {
            if (lVar != null) {
                int iC = cVar.c();
                int iE = 0;
                for (int i12 = 0; i12 < iC; i12++) {
                    iE += (int) (j0Var.getOrientation() == EnumC2622y1.Vertical ? cVar.e(i12) & 4294967295L : cVar.e(i12) >> 32);
                }
                lVar.invoke(new m0(i11, iE));
            }
            return l30.j0.f45804a;
        }

        @Override // v2.n0
        public C3660k1.b b(final int index, final z30.l<Object, l30.j0> onPrefetchFinished) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            z0 z0Var = z0.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                final j0 j0Var = (j0) z0Var.layoutInfoState.getValue();
                companion.l(gVarD, gVarE, lVarG);
                return z0.this.getPrefetchState().i(index, j0Var.getChildConstraints(), z0.this.executeRequestsInHighPriorityMode, new z30.l() { // from class: v2.a1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return z0.d.d(onPrefetchFinished, index, j0Var, (C3660k1.c) obj);
                    }
                });
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"v2/z0$e", "Ll5/y1;", "Ll5/x1;", "remeasurement", "Ll30/j0;", "j", "(Ll5/x1;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC2465y1 {
        e() {
        }

        @Override // kotlin.InterfaceC2465y1
        public void j(InterfaceC2462x1 remeasurement) {
            z0.this.remeasurement = remeasurement;
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", l = {462, 464}, m = "scroll", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f77383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f77384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f77385c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f77387e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f77385c = obj;
            this.f77387e |= Integer.MIN_VALUE;
            return z0.this.d(null, null, this);
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<InterfaceC2541f2, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77388a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f77390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f77391d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(int i11, int i12, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f77390c = i11;
            this.f77391d = i12;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super l30.j0> continuation) {
            return ((g) create(interfaceC2541f2, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z0.this.new g(this.f77390c, this.f77391d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f77388a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            z0.this.U(this.f77390c, this.f77391d, true);
            return l30.j0.f45804a;
        }
    }

    public z0() {
        this(0, 0, null, 7, null);
    }

    private final void M(float delta, c0 layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.d(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(z0 z0Var, int i11, InterfaceC3685q2 interfaceC3685q2) {
        o0 o0Var = z0Var.prefetchStrategy;
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        companion.l(gVarD, companion.e(gVarD), gVarD != null ? gVarD.g() : null);
        o0Var.a(interfaceC3685q2, i11);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ Object Q(z0 z0Var, int i11, int i12, Continuation continuation, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return z0Var.P(i11, i12, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(z0 z0Var, float f11) {
        return -z0Var.N(-f11);
    }

    private void S(boolean z11) {
        this.canScrollBackward.setValue(Boolean.valueOf(z11));
    }

    private void T(boolean z11) {
        this.canScrollForward.setValue(Boolean.valueOf(z11));
    }

    private final void V(j0 measureResult) {
        k0 k0Var = (k0) kotlin.collections.u.u0(measureResult.k());
        k0 k0Var2 = (k0) kotlin.collections.u.G0(measureResult.k());
        n6.a.a("firstVisibleItem:index", k0Var != null ? k0Var.getIndex() : -1L);
        n6.a.a("lastVisibleItem:index", k0Var2 != null ? k0Var2.getIndex() : -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(k4.z zVar, z0 z0Var) {
        return kotlin.collections.u.q(Integer.valueOf(z0Var.x()), Integer.valueOf(z0Var.y()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0 l(List list) {
        return new z0(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* synthetic */ Object r(z0 z0Var, int i11, int i12, Continuation continuation, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return z0Var.q(i11, i12, continuation);
    }

    public static /* synthetic */ void t(z0 z0Var, j0 j0Var, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        z0Var.s(j0Var, z11, z12);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final r2.m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final C3633e0<k0> B() {
        return this.itemAnimator;
    }

    public final c0 C() {
        return this.layoutInfoState.getValue();
    }

    public final InterfaceC3848i2<l30.j0> D() {
        return this.measurementScopeInvalidator;
    }

    public final f40.g E() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final C3656j1 getPinnedItems() {
        return this.pinnedItems;
    }

    public final InterfaceC3848i2<l30.j0> G() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final C3660k1 getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final o0 getPrefetchStrategy() {
        return this.prefetchStrategy;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final InterfaceC2465y1 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    public final float K() {
        return this._lazyLayoutScrollDeltaBetweenPasses.b();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    public final float N(float distance) {
        j0 j0Var;
        if ((distance < 0.0f && !e()) || (distance > 0.0f && !c())) {
            return 0.0f;
        }
        if (!(Math.abs(this.scrollToBeConsumed) <= 0.5f)) {
            s2.e.c("entered drag with non-zero pending scroll");
        }
        this.executeRequestsInHighPriorityMode = true;
        float f11 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f11;
        if (Math.abs(f11) > 0.5f) {
            float f12 = this.scrollToBeConsumed;
            int iRound = Math.round(f12);
            j0 j0VarO = this.layoutInfoState.getValue().o(iRound, !this.hasLookaheadOccurred);
            if (j0VarO != null && (j0Var = this.approachLayoutInfo) != null) {
                j0 j0VarO2 = j0Var != null ? j0Var.o(iRound, true) : null;
                if (j0VarO2 != null) {
                    this.approachLayoutInfo = j0VarO2;
                } else {
                    j0VarO = null;
                }
            }
            if (j0VarO != null) {
                s(j0VarO, this.hasLookaheadOccurred, true);
                C3689r2.d(this.placementScopeInvalidator);
                M(f12 - this.scrollToBeConsumed, j0VarO);
            } else {
                InterfaceC2462x1 interfaceC2462x1 = this.remeasurement;
                if (interfaceC2462x1 != null) {
                    interfaceC2462x1.h();
                }
                M(f12 - this.scrollToBeConsumed, C());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f13 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f13;
    }

    public final Object P(int i11, int i12, Continuation<? super l30.j0> continuation) {
        Object objA = InterfaceC2607u2.a(this, null, new g(i11, i12, null), continuation, 1, null);
        return objA == q30.b.f() ? objA : l30.j0.f45804a;
    }

    public final void U(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.a() != index || this.scrollPosition.c() != scrollOffset) {
            this.itemAnimator.p();
            Object obj = this.prefetchStrategy;
            AbstractC3646h abstractC3646h = obj instanceof AbstractC3646h ? (AbstractC3646h) obj : null;
            if (abstractC3646h != null) {
                abstractC3646h.t();
            }
        }
        this.scrollPosition.d(index, scrollOffset);
        if (!forceRemeasure) {
            C3689r2.d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC2462x1 interfaceC2462x1 = this.remeasurement;
        if (interfaceC2462x1 != null) {
            interfaceC2462x1.h();
        }
    }

    public final int W(s itemProvider, int firstItemIndex) {
        return this.scrollPosition.j(itemProvider, firstItemIndex);
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean b() {
        return this.scrollableState.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC2607u2
    public boolean c() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r8.d(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC2607u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(n2.b2 r6, z30.p<? super kotlin.InterfaceC2541f2, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof v2.z0.f
            if (r0 == 0) goto L13
            r0 = r8
            v2.z0$f r0 = (v2.z0.f) r0
            int r1 = r0.f77387e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77387e = r1
            goto L18
        L13:
            v2.z0$f r0 = new v2.z0$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f77385c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f77387e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r8)
            goto L6f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f77384b
            r7 = r6
            z30.p r7 = (z30.p) r7
            java.lang.Object r6 = r0.f77383a
            n2.b2 r6 = (n2.b2) r6
            l30.v.b(r8)
            goto L5f
        L41:
            l30.v.b(r8)
            z3.i2<v2.j0> r8 = r5.layoutInfoState
            java.lang.Object r8 = r8.getValue()
            v2.j0 r2 = v2.c1.b()
            if (r8 != r2) goto L5f
            x2.e r8 = r5.awaitLayoutModifier
            r0.f77383a = r6
            r0.f77384b = r7
            r0.f77387e = r4
            java.lang.Object r8 = r8.w(r0)
            if (r8 != r1) goto L5f
            goto L6e
        L5f:
            p2.u2 r8 = r5.scrollableState
            r2 = 0
            r0.f77383a = r2
            r0.f77384b = r2
            r0.f77387e = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L6f
        L6e:
            return r1
        L6f:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.z0.d(n2.b2, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC2607u2
    public boolean e() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public float f(float delta) {
        return this.scrollableState.f(delta);
    }

    public final Object q(int i11, int i12, Continuation<? super l30.j0> continuation) {
        Object objA = InterfaceC2607u2.a(this, null, new c(i11, i12, null), continuation, 1, null);
        return objA == q30.b.f() ? objA : l30.j0.f45804a;
    }

    public final void s(j0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        k0 k0VarV;
        this.prefetchState.j(result.k().size());
        if (isLookingAhead || !this.hasLookaheadOccurred) {
            if (isLookingAhead) {
                this.hasLookaheadOccurred = true;
            }
            S(result.p());
            T(result.getCanScrollForward());
            this.scrollToBeConsumed -= result.getConsumedScroll();
            this.layoutInfoState.setValue(result);
            if (visibleItemsStayedTheSame) {
                this.scrollPosition.i(result.getFirstVisibleItemScrollOffset());
            } else {
                V(result);
                this.scrollPosition.h(result);
                if (this.prefetchingEnabled) {
                    this.prefetchStrategy.c(this.prefetchScope, result);
                }
            }
            if (isLookingAhead) {
                this._lazyLayoutScrollDeltaBetweenPasses.e(result.getScrollBackAmount(), result.getDensity(), result.getCoroutineScope());
            }
            this.numMeasurePasses++;
            return;
        }
        this.approachLayoutInfo = result;
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (this._lazyLayoutScrollDeltaBetweenPasses.c() && (k0VarV = result.getFirstVisibleItem()) != null && k0VarV.getIndex() == this.scrollPosition.a() && result.getFirstVisibleItemScrollOffset() == this.scrollPosition.c()) {
                this._lazyLayoutScrollDeltaBetweenPasses.d();
            }
            l30.j0 j0Var = l30.j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final C3632e getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final C3682q getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    public final l6.e w() {
        return this.layoutInfoState.getValue().getDensity();
    }

    public final int x() {
        return this.scrollPosition.a();
    }

    public final int y() {
        return this.scrollPosition.c();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getHasLookaheadOccurred() {
        return this.hasLookaheadOccurred;
    }

    public z0(final int i11, int i12, o0 o0Var) {
        this.prefetchStrategy = o0Var;
        s0 s0Var = new s0(i11, i12);
        this.scrollPosition = s0Var;
        this.layoutInfoState = C3837g5.i(c1.f77207a, C3837g5.k());
        this.internalInteractionSource = r2.l.a();
        this.scrollableState = C2615w2.b(new z30.l() { // from class: v2.x0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Float.valueOf(z0.R(this.f77329a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new e();
        this.awaitLayoutModifier = new C3632e();
        this.itemAnimator = new C3633e0<>();
        this.beyondBoundsInfo = new C3682q();
        this.prefetchState = new C3660k1(o0Var.b(), new z30.l() { // from class: v2.y0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z0.O(this.f77330a, i11, (InterfaceC3685q2) obj);
            }
        });
        this.prefetchScope = new d();
        this._scrollIndicatorState = new b();
        this.pinnedItems = new C3656j1();
        s0Var.getNearestRangeState();
        this.measurementScopeInvalidator = C3689r2.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C3886n5.e(bool, null, 2, null);
        this.canScrollBackward = C3886n5.e(bool, null, 2, null);
        this.placementScopeInvalidator = C3689r2.c(null, 1, null);
        this._lazyLayoutScrollDeltaBetweenPasses = new C3668m1();
    }

    public /* synthetic */ z0(int i11, int i12, o0 o0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? p0.b(0, 1, null) : o0Var);
    }

    public /* synthetic */ z0(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12);
    }

    public z0(int i11, int i12) {
        this(i11, i12, p0.b(0, 1, null));
    }
}
