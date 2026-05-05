package w2;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC3646h;
import kotlin.C2615w2;
import kotlin.C3632e;
import kotlin.C3633e0;
import kotlin.C3656j1;
import kotlin.C3660k1;
import kotlin.C3668m1;
import kotlin.C3682q;
import kotlin.C3689r2;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2462x1;
import kotlin.InterfaceC2465y1;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3685q2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import w2.i1;

/* JADX INFO: compiled from: LazyGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u0089\u0001\b\u0007\u0018\u0000 v2\u00020\u0001:\u00011B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J<\u0010 \u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u001f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bH\u0096@¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0000¢\u0006\u0004\b%\u0010#J)\u0010*\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00152\b\b\u0002\u0010)\u001a\u00020\u0015H\u0000¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0002H\u0000¢\u0006\u0004\b/\u00100R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u0010:\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010?\u001a\u0004\u0018\u00010&2\b\u00105\u001a\u0004\u0018\u00010&8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00107R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020&0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u0010R\u001a\u00020\n2\u0006\u00105\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010Z\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\"\u0010_\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u00107\u001a\u0004\b\\\u00109\"\u0004\b]\u0010^R(\u0010e\u001a\u0004\u0018\u00010`2\b\u00105\u001a\u0004\u0018\u00010`8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010k\u001a\u00020f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010q\u001a\u00020l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR \u0010x\u001a\b\u0012\u0004\u0012\u00020s0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010~\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R%\u0010\u0084\u0001\u001a\u00020\u007f8\u0000X\u0080\u0004¢\u0006\u0016\n\u0005\b*\u0010\u0080\u0001\u0012\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\bO\u0010\u0081\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008b\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b=\u0010\u008a\u0001R\u001f\u0010\u0090\u0001\u001a\u00030\u008c\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bo\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\b|\u0010F\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001f\u0010\u0097\u0001\u001a\u00030\u0091\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u0095\u0001\u0010F\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R/\u0010\u009b\u0001\u001a\u00020\u00152\u0007\u0010\u0098\u0001\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u0099\u0001\u0010F\u001a\u0004\bB\u00109\"\u0005\b\u009a\u0001\u0010^R.\u0010\u009d\u0001\u001a\u00020\u00152\u0007\u0010\u0098\u0001\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0013\n\u0004\b8\u0010F\u001a\u0004\b;\u00109\"\u0005\b\u009c\u0001\u0010^R\u0017\u0010 \u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u009f\u0001R\u0012\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010YR\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010YR\u0013\u0010\r\u001a\u00020\f8G¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R!\u0010¨\u0001\u001a\u00030£\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010¥\u0001*\u0006\b¦\u0001\u0010§\u0001R\u0015\u0010©\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00109R\u0015\u0010ª\u0001\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010Q¨\u0006«\u0001"}, d2 = {"Lw2/i1;", "Lp2/u2;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Lw2/v0;", "prefetchStrategy", "<init>", "(IILw2/v0;)V", "(II)V", "", "delta", "Lw2/h0;", "layoutInfo", "Ll30/j0;", "K", "(FLw2/h0;)V", "index", "scrollOffset", "N", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", m20.a.f49005b, "(IIZ)V", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/f2;", "Lkotlin/coroutines/Continuation;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(F)F", "distance", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lw2/o0;", "result", "isLookingAhead", "visibleItemsStayedTheSame", "q", "(Lw2/o0;ZZ)V", "Lw2/s;", "itemProvider", "firstItemIndex", "T", "(Lw2/s;I)I", "a", "Lw2/v0;", "G", "()Lw2/v0;", "value", "b", "Z", "x", "()Z", "hasLookaheadOccurred", "c", "Lw2/o0;", "s", "()Lw2/o0;", "approachLayoutInfo", "executeRequestsInHighPriorityMode", "Lw2/y0;", "e", "Lw2/y0;", "scrollPosition", "Lz3/i2;", "Lz3/i2;", "layoutInfoState", "Lr2/m;", "g", "Lr2/m;", "y", "()Lr2/m;", "internalInteractionSource", "h", "F", "J", "()F", "scrollToBeConsumed", "i", "Lp2/u2;", "scrollableState", "j", "I", "getNumMeasurePasses$foundation", "()I", "numMeasurePasses", "k", "getPrefetchingEnabled$foundation", "setPrefetchingEnabled$foundation", "(Z)V", "prefetchingEnabled", "Ll5/x1;", "l", "Ll5/x1;", "getRemeasurement$foundation", "()Ll5/x1;", "remeasurement", "Ll5/y1;", "m", "Ll5/y1;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Ll5/y1;", "remeasurementModifier", "Lx2/e;", "n", "Lx2/e;", "t", "()Lx2/e;", "awaitLayoutModifier", "Lx2/e0;", "Lw2/p0;", "o", "Lx2/e0;", "z", "()Lx2/e0;", "itemAnimator", "Lx2/q;", "p", "Lx2/q;", "u", "()Lx2/q;", "beyondBoundsInfo", "Lx2/k1;", "Lx2/k1;", "()Lx2/k1;", "getPrefetchState$foundation$annotations", "()V", "prefetchState", "Lw2/u0;", "r", "Lw2/u0;", "prefetchScope", "w2/i1$b", "Lw2/i1$b;", "_scrollIndicatorState", "Lx2/j1;", "Lx2/j1;", m20.a.f49006c, "()Lx2/j1;", "pinnedItems", "Lx2/r2;", "E", "()Lz3/i2;", "placementScopeInvalidator", "v", "B", "measurementScopeInvalidator", "<set-?>", "w", "R", "canScrollForward", "Q", "canScrollBackward", "Lx2/m1;", "Lx2/m1;", "_lazyLayoutScrollDeltaBetweenPasses", "A", "()Lw2/h0;", "Lf40/g;", "C", "()Lf40/g;", "getNearestRange$foundation$delegate", "(Lw2/i1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "scrollDeltaBetweenPasses", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1 implements InterfaceC2607u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v0 prefetchStrategy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private o0 approachLayoutInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean executeRequestsInHighPriorityMode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final y0 scrollPosition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<o0> layoutInfoState;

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
    private final C3633e0<p0> itemAnimator;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final C3682q beyondBoundsInfo;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C3660k1 prefetchState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final u0 prefetchScope;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final b _scrollIndicatorState;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final C3656j1 pinnedItems;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<l30.j0> placementScopeInvalidator;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<l30.j0> measurementScopeInvalidator;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 canScrollForward;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 canScrollBackward;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final C3668m1 _lazyLayoutScrollDeltaBetweenPasses;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k4.v<i1, ?> A = k4.b.b(new z30.p() { // from class: w2.g1
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return i1.k((k4.z) obj, (i1) obj2);
        }
    }, new z30.l() { // from class: w2.h1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return i1.l((List) obj);
        }
    });

    /* JADX INFO: renamed from: w2.i1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lw2/i1$a;", "", "<init>", "()V", "Lk4/v;", "Lw2/i1;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k4.v<i1, ?> a() {
            return i1.A;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"w2/i1$b", "", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        b() {
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"w2/i1$c", "Lw2/u0;", "", "lineIndex", "", "Lx2/k1$b;", "a", "(I)Ljava/util/List;", "Lkotlin/Function1;", "", "Ll30/j0;", "onPrefetchFinished", "c", "(ILz30/l;)Ljava/util/List;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements u0 {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 d(List list, kotlin.jvm.internal.l0 l0Var, List list2, z30.l lVar, int i11, o0 o0Var, C3660k1.c cVar) {
            int iC = cVar.c();
            int iE = 0;
            for (int i12 = 0; i12 < iC; i12++) {
                iE += (int) (o0Var.getOrientation() == EnumC2622y1.Vertical ? cVar.e(i12) & 4294967295L : cVar.e(i12) >> 32);
            }
            if (list != null) {
                list.add(Integer.valueOf(iE));
            }
            if (l0Var.f45121a != list2.size()) {
                l0Var.f45121a++;
            } else if (lVar != null && list != null) {
                lVar.invoke(new t0(i11, list));
            }
            return l30.j0.f45804a;
        }

        @Override // w2.u0
        public List<C3660k1.b> a(int lineIndex) {
            return c(lineIndex, null);
        }

        public List<C3660k1.b> c(final int lineIndex, final z30.l<Object, l30.j0> onPrefetchFinished) {
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = onPrefetchFinished == null ? null : new ArrayList();
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            i1 i1Var = i1.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                final o0 approachLayoutInfo = i1Var.getHasLookaheadOccurred() ? i1Var.getApproachLayoutInfo() : (o0) i1Var.layoutInfoState.getValue();
                if (approachLayoutInfo != null) {
                    final kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
                    l0Var.f45121a = 1;
                    final List<l30.s<Integer, l6.c>> listInvoke = approachLayoutInfo.w().invoke(Integer.valueOf(lineIndex));
                    int size = listInvoke.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        l30.s<Integer, l6.c> sVar = listInvoke.get(i11);
                        arrayList.add(i1Var.getPrefetchState().i(sVar.c().intValue(), sVar.d().getValue(), i1Var.executeRequestsInHighPriorityMode, new z30.l() { // from class: w2.j1
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return i1.c.d(arrayList2, l0Var, listInvoke, onPrefetchFinished, lineIndex, approachLayoutInfo, (C3660k1.c) obj);
                            }
                        }));
                    }
                    l30.j0 j0Var = l30.j0.f45804a;
                }
                companion.l(gVarD, gVarE, lVarG);
                return arrayList;
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"w2/i1$d", "Ll5/y1;", "Ll5/x1;", "remeasurement", "Ll30/j0;", "j", "(Ll5/x1;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements InterfaceC2465y1 {
        d() {
        }

        @Override // kotlin.InterfaceC2465y1
        public void j(InterfaceC2462x1 remeasurement) {
            i1.this.remeasurement = remeasurement;
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.grid.LazyGridState", f = "LazyGridState.kt", l = {496, 498}, m = "scroll", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f82321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f82322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f82323c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f82325e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f82323c = obj;
            this.f82325e |= Integer.MIN_VALUE;
            return i1.this.d(null, null, this);
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<InterfaceC2541f2, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82326a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f82328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f82329d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i11, int i12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f82328c = i11;
            this.f82329d = i12;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super l30.j0> continuation) {
            return ((f) create(interfaceC2541f2, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return i1.this.new f(this.f82328c, this.f82329d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f82326a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            i1.this.S(this.f82328c, this.f82329d, true);
            return l30.j0.f45804a;
        }
    }

    public i1() {
        this(0, 0, null, 7, null);
    }

    private final void K(float delta, h0 layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.c(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(i1 i1Var, int i11, InterfaceC3685q2 interfaceC3685q2) {
        v0 v0Var = i1Var.prefetchStrategy;
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        companion.l(gVarD, companion.e(gVarD), gVarD != null ? gVarD.g() : null);
        v0Var.a(interfaceC3685q2, i11);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ Object O(i1 i1Var, int i11, int i12, Continuation continuation, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return i1Var.N(i11, i12, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float P(i1 i1Var, float f11) {
        return -i1Var.L(-f11);
    }

    private void Q(boolean z11) {
        this.canScrollBackward.setValue(Boolean.valueOf(z11));
    }

    private void R(boolean z11) {
        this.canScrollForward.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(k4.z zVar, i1 i1Var) {
        return kotlin.collections.u.q(Integer.valueOf(i1Var.v()), Integer.valueOf(i1Var.w()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 l(List list) {
        return new i1(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static /* synthetic */ void r(i1 i1Var, o0 o0Var, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        i1Var.q(o0Var, z11, z12);
    }

    public final h0 A() {
        return this.layoutInfoState.getValue();
    }

    public final InterfaceC3848i2<l30.j0> B() {
        return this.measurementScopeInvalidator;
    }

    public final f40.g C() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final C3656j1 getPinnedItems() {
        return this.pinnedItems;
    }

    public final InterfaceC3848i2<l30.j0> E() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final C3660k1 getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final v0 getPrefetchStrategy() {
        return this.prefetchStrategy;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final InterfaceC2465y1 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    public final float I() {
        return this._lazyLayoutScrollDeltaBetweenPasses.b();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    public final float L(float distance) {
        o0 o0Var;
        if ((distance < 0.0f && !e()) || (distance > 0.0f && !c())) {
            return 0.0f;
        }
        if (!(Math.abs(this.scrollToBeConsumed) <= 0.5f)) {
            s2.e.c("entered drag with non-zero pending scroll");
        }
        float f11 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f11;
        if (Math.abs(f11) > 0.5f) {
            float f12 = this.scrollToBeConsumed;
            int iE = b40.a.e(f12);
            o0 o0VarO = this.layoutInfoState.getValue().o(iE, !this.hasLookaheadOccurred);
            if (o0VarO != null && (o0Var = this.approachLayoutInfo) != null) {
                o0 o0VarO2 = o0Var != null ? o0Var.o(iE, true) : null;
                if (o0VarO2 != null) {
                    this.approachLayoutInfo = o0VarO2;
                } else {
                    o0VarO = null;
                }
            }
            if (o0VarO != null) {
                q(o0VarO, this.hasLookaheadOccurred, true);
                C3689r2.d(this.placementScopeInvalidator);
                K(f12 - this.scrollToBeConsumed, o0VarO);
            } else {
                InterfaceC2462x1 interfaceC2462x1 = this.remeasurement;
                if (interfaceC2462x1 != null) {
                    interfaceC2462x1.h();
                }
                K(f12 - this.scrollToBeConsumed, A());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f13 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f13;
    }

    public final Object N(int i11, int i12, Continuation<? super l30.j0> continuation) {
        Object objA = InterfaceC2607u2.a(this, null, new f(i11, i12, null), continuation, 1, null);
        return objA == q30.b.f() ? objA : l30.j0.f45804a;
    }

    public final void S(int index, int scrollOffset, boolean forceRemeasure) {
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

    public final int T(s itemProvider, int firstItemIndex) {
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
            boolean r0 = r8 instanceof w2.i1.e
            if (r0 == 0) goto L13
            r0 = r8
            w2.i1$e r0 = (w2.i1.e) r0
            int r1 = r0.f82325e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82325e = r1
            goto L18
        L13:
            w2.i1$e r0 = new w2.i1$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f82323c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f82325e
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
            java.lang.Object r6 = r0.f82322b
            r7 = r6
            z30.p r7 = (z30.p) r7
            java.lang.Object r6 = r0.f82321a
            n2.b2 r6 = (n2.b2) r6
            l30.v.b(r8)
            goto L5f
        L41:
            l30.v.b(r8)
            z3.i2<w2.o0> r8 = r5.layoutInfoState
            java.lang.Object r8 = r8.getValue()
            w2.o0 r2 = w2.n1.f()
            if (r8 != r2) goto L5f
            x2.e r8 = r5.awaitLayoutModifier
            r0.f82321a = r6
            r0.f82322b = r7
            r0.f82325e = r4
            java.lang.Object r8 = r8.w(r0)
            if (r8 != r1) goto L5f
            goto L6e
        L5f:
            p2.u2 r8 = r5.scrollableState
            r2 = 0
            r0.f82321a = r2
            r0.f82322b = r2
            r0.f82325e = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L6f
        L6e:
            return r1
        L6f:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.i1.d(n2.b2, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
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

    public final void q(o0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        this.prefetchState.j(result.k().size());
        if (!isLookingAhead && this.hasLookaheadOccurred) {
            this.approachLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadOccurred = true;
        }
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        Q(result.p());
        R(result.getCanScrollForward());
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.i(result.getFirstVisibleLineScrollOffset());
        } else {
            this.scrollPosition.h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.d(this.prefetchScope, result);
            }
        }
        if (isLookingAhead) {
            this._lazyLayoutScrollDeltaBetweenPasses.e(result.getScrollBackAmount(), result.getDensity(), result.getCoroutineScope());
        }
        this.numMeasurePasses++;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final o0 getApproachLayoutInfo() {
        return this.approachLayoutInfo;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final C3632e getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final C3682q getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    public final int v() {
        return this.scrollPosition.a();
    }

    public final int w() {
        return this.scrollPosition.c();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getHasLookaheadOccurred() {
        return this.hasLookaheadOccurred;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final r2.m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final C3633e0<p0> z() {
        return this.itemAnimator;
    }

    public i1(final int i11, int i12, v0 v0Var) {
        this.prefetchStrategy = v0Var;
        y0 y0Var = new y0(i11, i12);
        this.scrollPosition = y0Var;
        this.layoutInfoState = C3837g5.i(n1.f82355a, C3837g5.k());
        this.internalInteractionSource = r2.l.a();
        this.scrollableState = C2615w2.b(new z30.l() { // from class: w2.e1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Float.valueOf(i1.P(this.f82248a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new d();
        this.awaitLayoutModifier = new C3632e();
        this.itemAnimator = new C3633e0<>();
        this.beyondBoundsInfo = new C3682q();
        this.prefetchState = new C3660k1(v0Var.b(), new z30.l() { // from class: w2.f1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i1.M(this.f82254a, i11, (InterfaceC3685q2) obj);
            }
        });
        this.prefetchScope = new c();
        this._scrollIndicatorState = new b();
        this.pinnedItems = new C3656j1();
        y0Var.getNearestRangeState();
        this.placementScopeInvalidator = C3689r2.c(null, 1, null);
        this.measurementScopeInvalidator = C3689r2.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C3886n5.e(bool, null, 2, null);
        this.canScrollBackward = C3886n5.e(bool, null, 2, null);
        this._lazyLayoutScrollDeltaBetweenPasses = new C3668m1();
    }

    public /* synthetic */ i1(int i11, int i12, v0 v0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? w0.b(0, 1, null) : v0Var);
    }

    public i1(int i11, int i12) {
        this(i11, i12, w0.b(0, 1, null));
    }
}
