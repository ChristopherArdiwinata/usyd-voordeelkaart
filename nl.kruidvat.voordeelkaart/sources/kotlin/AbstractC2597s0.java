package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import e5.g;
import f70.o0;
import f70.p0;
import h5.PointerInputChange;
import h5.h0;
import h5.m0;
import h5.n;
import h5.o;
import h5.t0;
import h5.v0;
import h5.y;
import h70.j;
import h70.k;
import java.util.List;
import kotlin.AbstractC2554i0;
import kotlin.AbstractC2559j0;
import kotlin.AbstractC2597s0;
import kotlin.C2375b0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.a0;
import n2.q0;
import n5.h;
import n5.m;
import n5.w1;
import u4.e;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p2.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010\u001cJ3\u00107\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u001a2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001aH\u0002¢\u0006\u0004\b;\u0010\u001cJ'\u0010=\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u0010<\u001a\u00020\u0017H\u0002¢\u0006\u0004\b=\u0010>J'\u0010A\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010D\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010@\u001a\u00020CH\u0002¢\u0006\u0004\bD\u0010EJ'\u0010G\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010@\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010J\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010@\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010O\u001a\u00020\u001a2\u0006\u0010L\u001a\u0002002\u0006\u0010M\u001a\u0002002\u0006\u0010N\u001a\u000204H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u001a2\u0006\u0010Q\u001a\u0002002\u0006\u0010R\u001a\u000204H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u001a2\u0006\u0010Q\u001a\u000200H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u001aH\u0002¢\u0006\u0004\bW\u0010\u001cJ@\u0010]\u001a\u00020\u001a2.\u0010\\\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u001a0\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0Z\u0012\u0006\u0012\u0004\u0018\u00010[0XH¦@¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u001a2\u0006\u0010_\u001a\u000204H&¢\u0006\u0004\b`\u0010:J\u0017\u0010a\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020$H&¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0007H&¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u001aH\u0016¢\u0006\u0004\be\u0010\u001cJ'\u0010h\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u001f\u0010k\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020j2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u001aH\u0016¢\u0006\u0004\bm\u0010\u001cJ\u000f\u0010n\u001a\u00020\u001aH\u0016¢\u0006\u0004\bn\u0010\u001cJ\r\u0010o\u001a\u00020\u001a¢\u0006\u0004\bo\u0010\u001cJO\u0010q\u001a\u00020\u001a2\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010p\u001a\u00020\u0007¢\u0006\u0004\bq\u0010rJ\u0015\u0010s\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0014¢\u0006\u0004\bs\u0010tR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR<\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR&\u0010\t\u001a\u00020\u00072\u0006\u0010{\u001a\u00020\u00078\u0004@BX\u0084\u000e¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010k\u001a\u0005\b\u0081\u0001\u0010dR,\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010{\u001a\u0004\u0018\u00010\n8\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\"\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010}R!\u0010\u008a\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R'\u0010\u0093\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u008f\u0001\u0010k\u001a\u0005\b\u0090\u0001\u0010d\"\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0097\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0094\u0001\u0010k\u001a\u0005\b\u0095\u0001\u0010d\"\u0006\b\u0096\u0001\u0010\u0092\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010\u00ad\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010<\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bk\u0010®\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010´\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¬\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0017\u0010º\u0001\u001a\u00020?8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0017\u0010½\u0001\u001a\u00020I8BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0017\u0010À\u0001\u001a\u00020C8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0017\u0010Ã\u0001\u001a\u00020F8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001¨\u0006Ä\u0001"}, d2 = {"Lp2/s0;", "Ln5/m;", "Ln5/w1;", "Le5/g;", "Ln5/h;", "Lkotlin/Function1;", "Lh5/m0;", "", "canDrag", "enabled", "Lr2/m;", "interactionSource", "Lp2/y1;", "orientationLock", "<init>", "(Lz30/l;ZLr2/m;Lp2/y1;)V", "Li5/g;", "R3", "()Li5/g;", "Lh70/g;", "Lp2/j0;", "P3", "()Lh70/g;", "Lp2/f3;", "Q3", "()Lp2/f3;", "Ll30/j0;", "Y3", "()V", "Lh5/v0;", "x3", "()Lh5/v0;", "Lp2/j0$c;", "event", "K3", "(Lp2/j0$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/j0$d;", "L3", "(Lp2/j0$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "O3", "(Lh5/n;Lh5/p;)V", "S3", "Lh5/z;", "initialDown", "Lh5/y;", "pointerId", "Lu4/e;", "initialTouchSlopPositionChange", "verifyConsumptionInFinalPass", "B3", "(Lh5/z;JJZ)V", "D3", "(J)V", "z3", "touchSlopDetector", "A3", "(Lh5/z;JLp2/f3;)V", "Lp2/i0$a;", "state", "N3", "(Lh5/n;Lh5/p;Lp2/i0$a;)V", "Lp2/i0$c;", "I3", "(Lh5/n;Lh5/p;Lp2/i0$c;)V", "Lp2/i0$b;", i.f21756q, "(Lh5/n;Lh5/p;Lp2/i0$b;)V", "Lp2/i0$d;", "M3", "(Lh5/n;Lh5/p;Lp2/i0$d;)V", "down", "slopTriggerChange", "overSlopOffset", "V3", "(Lh5/z;Lh5/z;J)V", "change", "dragAmount", "U3", "(Lh5/z;J)V", "W3", "(Lh5/z;)V", "T3", "Lkotlin/Function2;", "Lp2/j0$b;", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "p3", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "F3", "G3", "(Lp2/j0$d;)V", "X3", "()Z", "J2", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "Le5/c;", "Z", "(Le5/c;Lh5/p;)V", "P1", "E1", "o3", "shouldResetPointerInputHandling", "Z3", "(Lz30/l;ZLr2/m;Lp2/y1;Z)V", "E3", "(Lp2/j0;)V", "r", "Lp2/y1;", "w3", "()Lp2/y1;", "setOrientationLock", "(Lp2/y1;)V", "value", "x", "Lz30/l;", "t3", "()Lz30/l;", "y", "v3", "A", "Lr2/m;", "getInteractionSource", "()Lr2/m;", "B", "_canDrag", "C", "Lh70/g;", "channel", "Lr2/b;", m20.a.f49006c, "Lr2/b;", "dragInteraction", "E", "y3", "setListeningForEvents$foundation", "(Z)V", "isListeningForEvents", "F", "isListeningForPointerInputEvents$foundation", "setListeningForPointerInputEvents$foundation", "isListeningForPointerInputEvents", i.f21753n, "Lp2/i0$a;", "_awaitDownState", i.f21760u, "Lp2/i0$d;", "_draggingState", "M", "Lp2/i0$c;", "_awaitTouchSlopState", "N", "Lp2/i0$b;", "_awaitGesturePickupState", "Lp2/i0;", "Q", "Lp2/i0;", "currentDragState", "X", "Li5/g;", "velocityTracker", "Y", "J", "previousPositionOnScreen", "Lp2/f3;", "Lp2/k1;", "d1", "Lp2/k1;", "indirectPointerInputDragCycleDetector", "s1", "nodeOffset", "x1", "Lh5/v0;", "pointerInputNode", "q3", "()Lp2/i0$a;", "awaitDownState", "u3", "()Lp2/i0$d;", "draggingState", "s3", "()Lp2/i0$c;", "awaitTouchSlopState", "r3", "()Lp2/i0$b;", "awaitGesturePickupState", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2597s0 extends m implements w1, g, h {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private r2.m interactionSource;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final l<m0, Boolean> _canDrag = new l() { // from class: p2.r0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Boolean.valueOf(AbstractC2597s0.g3(this.f59908a, (m0) obj));
        }
    };

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private h70.g<AbstractC2559j0> channel;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private r2.b dragInteraction;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean isListeningForEvents;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private boolean isListeningForPointerInputEvents;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private AbstractC2554i0.a _awaitDownState;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private AbstractC2554i0.d _draggingState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private AbstractC2554i0.c _awaitTouchSlopState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private AbstractC2554i0.b _awaitGesturePickupState;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private AbstractC2554i0 currentDragState;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private i5.g velocityTracker;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private long previousPositionOnScreen;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private C2542f3 touchSlopDetector;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private C2565k1 indirectPointerInputDragCycleDetector;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientationLock;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private long nodeOffset;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private l<? super m0, Boolean> canDrag;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private v0 pointerInputNode;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: p2.s0$a */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59973a;

        static {
            int[] iArr = new int[AbstractC2554i0.a.EnumC0923a.values().length];
            try {
                iArr[AbstractC2554i0.a.EnumC0923a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f59973a = iArr;
        }
    }

    /* JADX INFO: renamed from: p2.s0$b */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: p2.s0$b$a */
        /* JADX INFO: compiled from: Draggable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1", f = "Draggable.kt", l = {624}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59975a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59976b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h0 f59977c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AbstractC2597s0 f59978d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ q<PointerInputChange, PointerInputChange, u4.e, j0> f59979e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ l<PointerInputChange, j0> f59980f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ z30.a<j0> f59981g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ z30.a<Boolean> f59982h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ p<PointerInputChange, u4.e, j0> f59983i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(h0 h0Var, AbstractC2597s0 abstractC2597s0, q<? super PointerInputChange, ? super PointerInputChange, ? super u4.e, j0> qVar, l<? super PointerInputChange, j0> lVar, z30.a<j0> aVar, z30.a<Boolean> aVar2, p<? super PointerInputChange, ? super u4.e, j0> pVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59977c = h0Var;
                this.f59978d = abstractC2597s0;
                this.f59979e = qVar;
                this.f59980f = lVar;
                this.f59981g = aVar;
                this.f59982h = aVar2;
                this.f59983i = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59977c, this.f59978d, this.f59979e, this.f59980f, this.f59981g, this.f59982h, this.f59983i, continuation);
                aVar.f59976b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r11.f59975a
                    r2 = 1
                    if (r1 == 0) goto L21
                    if (r1 != r2) goto L19
                    java.lang.Object r0 = r11.f59976b
                    r1 = r0
                    f70.o0 r1 = (f70.o0) r1
                    l30.v.b(r12)     // Catch: java.util.concurrent.CancellationException -> L15
                    r10 = r11
                    goto L64
                L15:
                    r0 = move-exception
                    r12 = r0
                    r10 = r11
                    goto L4d
                L19:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L21:
                    l30.v.b(r12)
                    java.lang.Object r12 = r11.f59976b
                    r1 = r12
                    f70.o0 r1 = (f70.o0) r1
                    h5.h0 r3 = r11.f59977c     // Catch: java.util.concurrent.CancellationException -> L4a
                    p2.s0 r12 = r11.f59978d     // Catch: java.util.concurrent.CancellationException -> L4a
                    p2.y1 r4 = r12.getOrientationLock()     // Catch: java.util.concurrent.CancellationException -> L4a
                    z30.q<h5.z, h5.z, u4.e, l30.j0> r5 = r11.f59979e     // Catch: java.util.concurrent.CancellationException -> L4a
                    z30.l<h5.z, l30.j0> r6 = r11.f59980f     // Catch: java.util.concurrent.CancellationException -> L4a
                    z30.a<l30.j0> r7 = r11.f59981g     // Catch: java.util.concurrent.CancellationException -> L4a
                    z30.a<java.lang.Boolean> r8 = r11.f59982h     // Catch: java.util.concurrent.CancellationException -> L4a
                    z30.p<h5.z, u4.e, l30.j0> r9 = r11.f59983i     // Catch: java.util.concurrent.CancellationException -> L4a
                    r11.f59976b = r1     // Catch: java.util.concurrent.CancellationException -> L4a
                    r11.f59975a = r2     // Catch: java.util.concurrent.CancellationException -> L4a
                    r10 = r11
                    java.lang.Object r12 = kotlin.C2589q0.k(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> L47
                    if (r12 != r0) goto L64
                    return r0
                L47:
                    r0 = move-exception
                L48:
                    r12 = r0
                    goto L4d
                L4a:
                    r0 = move-exception
                    r10 = r11
                    goto L48
                L4d:
                    p2.s0 r0 = r10.f59978d
                    h70.g r0 = kotlin.AbstractC2597s0.h3(r0)
                    if (r0 == 0) goto L5e
                    p2.j0$a r2 = kotlin.AbstractC2559j0.a.f59690a
                    java.lang.Object r0 = r0.a(r2)
                    h70.k.b(r0)
                L5e:
                    boolean r0 = f70.p0.h(r1)
                    if (r0 == 0) goto L67
                L64:
                    l30.j0 r12 = l30.j0.f45804a
                    return r12
                L67:
                    throw r12
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 f(AbstractC2597s0 abstractC2597s0, i5.g gVar, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, u4.e eVar) {
            abstractC2597s0.nodeOffset = u4.e.INSTANCE.c();
            if (abstractC2597s0.t3().invoke(m0.f(pointerInputChange.getType())).booleanValue()) {
                if (!abstractC2597s0.getIsListeningForEvents()) {
                    abstractC2597s0.Y3();
                }
                i5.h.c(gVar, pointerInputChange);
                long jP = u4.e.p(pointerInputChange2.getPosition(), eVar.getPackedValue());
                h70.g gVar2 = abstractC2597s0.channel;
                if (gVar2 != null) {
                    k.b(gVar2.a(new AbstractC2559j0.c(jP, null)));
                }
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 g(i5.g gVar, h0 h0Var, AbstractC2597s0 abstractC2597s0, PointerInputChange pointerInputChange) {
            i5.h.c(gVar, pointerInputChange);
            float f11 = h0Var.getViewConfiguration().f();
            long jC = gVar.c(a0.a(f11, f11));
            gVar.e();
            h70.g gVar2 = abstractC2597s0.channel;
            if (gVar2 != null) {
                k.b(gVar2.a(new AbstractC2559j0.d(C2535e1.l(jC), false, null)));
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 h(AbstractC2597s0 abstractC2597s0) {
            h70.g gVar = abstractC2597s0.channel;
            if (gVar != null) {
                k.b(gVar.a(AbstractC2559j0.a.f59690a));
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(AbstractC2597s0 abstractC2597s0) {
            return !abstractC2597s0.getStartDragImmediately();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 j(AbstractC2597s0 abstractC2597s0, kotlin.jvm.internal.m0 m0Var, i5.g gVar, PointerInputChange pointerInputChange, u4.e eVar) {
            long j11 = C2375b0.j(n5.k.o(abstractC2597s0));
            if (!u4.e.j(j11, m0Var.f45122a)) {
                abstractC2597s0.nodeOffset = u4.e.q(abstractC2597s0.nodeOffset, u4.e.p(j11, m0Var.f45122a));
            }
            m0Var.f45122a = j11;
            i5.h.d(gVar, pointerInputChange, abstractC2597s0.nodeOffset);
            h70.g gVar2 = abstractC2597s0.channel;
            if (gVar2 != null) {
                k.b(gVar2.a(new AbstractC2559j0.b(eVar.getPackedValue(), false, null)));
            }
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(final h0 h0Var, Continuation<? super j0> continuation) {
            final i5.g gVar = new i5.g();
            final kotlin.jvm.internal.m0 m0Var = new kotlin.jvm.internal.m0();
            m0Var.f45122a = C2375b0.j(n5.k.o(AbstractC2597s0.this));
            final AbstractC2597s0 abstractC2597s0 = AbstractC2597s0.this;
            q qVar = new q() { // from class: p2.t0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AbstractC2597s0.b.f(abstractC2597s0, gVar, (PointerInputChange) obj, (PointerInputChange) obj2, (e) obj3);
                }
            };
            final AbstractC2597s0 abstractC2597s02 = AbstractC2597s0.this;
            l lVar = new l() { // from class: p2.u0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return AbstractC2597s0.b.g(gVar, h0Var, abstractC2597s02, (PointerInputChange) obj);
                }
            };
            final AbstractC2597s0 abstractC2597s03 = AbstractC2597s0.this;
            z30.a aVar = new z30.a() { // from class: p2.v0
                @Override // z30.a
                public final Object invoke() {
                    return AbstractC2597s0.b.h(abstractC2597s03);
                }
            };
            final AbstractC2597s0 abstractC2597s04 = AbstractC2597s0.this;
            z30.a aVar2 = new z30.a() { // from class: p2.w0
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(AbstractC2597s0.b.i(abstractC2597s04));
                }
            };
            final AbstractC2597s0 abstractC2597s05 = AbstractC2597s0.this;
            Object objF = p0.f(new a(h0Var, AbstractC2597s0.this, qVar, lVar, aVar, aVar2, new p() { // from class: p2.x0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC2597s0.b.j(abstractC2597s05, m0Var, gVar, (PointerInputChange) obj, (e) obj2);
                }
            }, null), continuation);
            return objF == q30.b.f() ? objF : j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.s0$c */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {667}, m = "processDragCancel", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59984a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59986c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59984a = obj;
            this.f59986c |= Integer.MIN_VALUE;
            return AbstractC2597s0.this.J3(this);
        }
    }

    /* JADX INFO: renamed from: p2.s0$d */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {649, 652}, m = "processDragStart", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59989c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59991e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59989c = obj;
            this.f59991e |= Integer.MIN_VALUE;
            return AbstractC2597s0.this.K3(null, this);
        }
    }

    /* JADX INFO: renamed from: p2.s0$e */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {659}, m = "processDragStop", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59993b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59995d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59993b = obj;
            this.f59995d |= Integer.MIN_VALUE;
            return AbstractC2597s0.this.L3(null, this);
        }
    }

    /* JADX INFO: renamed from: p2.s0$f */
    /* JADX INFO: compiled from: Draggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", l = {499, 501, 503, 510, 512, 515}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f59999d;

        /* JADX INFO: renamed from: p2.s0$f$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: Draggable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", l = {506}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Lp2/j0$b;", "Ll30/j0;", "processDelta", "<anonymous>", "(Lz30/l;)V"}, k = 3, mv = {2, 0, 0})
        static final class Function1 extends kotlin.coroutines.jvm.internal.m implements p<l<? super AbstractC2559j0.b, ? extends j0>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60001a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f60002b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f60003c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n0<AbstractC2559j0> f60004d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ AbstractC2597s0 f60005e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            Function1(n0<AbstractC2559j0> n0Var, AbstractC2597s0 abstractC2597s0, Continuation<? super Function1> continuation) {
                super(2, continuation);
                this.f60004d = n0Var;
                this.f60005e = abstractC2597s0;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l<? super AbstractC2559j0.b, j0> lVar, Continuation<? super j0> continuation) {
                return ((Function1) create(lVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                Function1 function1 = new Function1(this.f60004d, this.f60005e, continuation);
                function1.f60003c = obj;
                return function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r5.f60002b
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r5.f60001a
                    kotlin.jvm.internal.n0 r1 = (kotlin.jvm.internal.n0) r1
                    java.lang.Object r3 = r5.f60003c
                    z30.l r3 = (z30.l) r3
                    l30.v.b(r6)
                    goto L58
                L17:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1f:
                    l30.v.b(r6)
                    java.lang.Object r6 = r5.f60003c
                    z30.l r6 = (z30.l) r6
                    r3 = r6
                L27:
                    kotlin.jvm.internal.n0<p2.j0> r6 = r5.f60004d
                    T r6 = r6.f45123a
                    boolean r1 = r6 instanceof kotlin.AbstractC2559j0.d
                    if (r1 != 0) goto L5e
                    boolean r1 = r6 instanceof kotlin.AbstractC2559j0.a
                    if (r1 != 0) goto L5e
                    boolean r1 = r6 instanceof kotlin.AbstractC2559j0.b
                    r4 = 0
                    if (r1 == 0) goto L3b
                    p2.j0$b r6 = (kotlin.AbstractC2559j0.b) r6
                    goto L3c
                L3b:
                    r6 = r4
                L3c:
                    if (r6 == 0) goto L41
                    r3.invoke(r6)
                L41:
                    kotlin.jvm.internal.n0<p2.j0> r1 = r5.f60004d
                    p2.s0 r6 = r5.f60005e
                    h70.g r6 = kotlin.AbstractC2597s0.h3(r6)
                    if (r6 == 0) goto L5b
                    r5.f60003c = r3
                    r5.f60001a = r1
                    r5.f60002b = r2
                    java.lang.Object r6 = r6.h(r5)
                    if (r6 != r0) goto L58
                    return r0
                L58:
                    r4 = r6
                    p2.j0 r4 = (kotlin.AbstractC2559j0) r4
                L5b:
                    r1.f45123a = r4
                    goto L27
                L5e:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.f.Function1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = AbstractC2597s0.this.new f(continuation);
            fVar.f59999d = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
        
            if (r7.J3(r6) != r0) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:44:0x00da, B:40:0x00c1], limit reached: 56 */
        /* JADX WARN: Path cross not found for [B:46:0x00de, B:19:0x005e], limit reached: 56 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[PHI: r1 r3
          0x0034: PHI (r1v14 kotlin.jvm.internal.n0) = (r1v6 kotlin.jvm.internal.n0), (r1v19 kotlin.jvm.internal.n0) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r3v8 f70.o0) = (r3v5 f70.o0), (r3v11 f70.o0) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[PHI: r4
          0x005e: PHI (r4v7 f70.o0) = (r4v0 f70.o0), (r4v3 f70.o0), (r4v3 f70.o0), (r4v3 f70.o0), (r4v5 f70.o0), (r4v8 f70.o0) binds: [B:18:0x0056, B:45:0x00dc, B:47:0x00eb, B:41:0x00d5, B:30:0x008e, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00da A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00dc -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00eb -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fb -> B:11:0x0027). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AbstractC2597s0(l<? super m0, Boolean> lVar, boolean z11, r2.m mVar, EnumC2622y1 enumC2622y1) {
        this.orientationLock = enumC2622y1;
        this.canDrag = lVar;
        this.enabled = z11;
        this.interactionSource = mVar;
        e.Companion companion = u4.e.INSTANCE;
        this.previousPositionOnScreen = companion.b();
        this.nodeOffset = companion.c();
    }

    private final void A3(PointerInputChange initialDown, long pointerId, C2542f3 touchSlopDetector) {
        AbstractC2554i0.b bVarR3 = r3();
        bVarR3.c(initialDown);
        bVarR3.d(pointerId);
        C2542f3.f(touchSlopDetector, 0L, 1, null);
        bVarR3.e(touchSlopDetector);
        this.currentDragState = bVarR3;
    }

    private final void B3(PointerInputChange initialDown, long pointerId, long initialTouchSlopPositionChange, boolean verifyConsumptionInFinalPass) {
        AbstractC2554i0.c cVarS3 = s3();
        cVarS3.d(initialDown);
        cVarS3.e(pointerId);
        C2542f3 c2542f3 = this.touchSlopDetector;
        if (c2542f3 == null) {
            this.touchSlopDetector = new C2542f3(this.orientationLock, 0L, 2, null);
        } else {
            if (c2542f3 != null) {
                c2542f3.g(this.orientationLock);
            }
            C2542f3 c2542f32 = this.touchSlopDetector;
            if (c2542f32 != null) {
                c2542f32.e(initialTouchSlopPositionChange);
            }
        }
        cVarS3.f(verifyConsumptionInFinalPass);
        this.currentDragState = cVarS3;
    }

    static /* synthetic */ void C3(AbstractC2597s0 abstractC2597s0, PointerInputChange pointerInputChange, long j11, long j12, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveToAwaitTouchSlopState-aWI9W7U");
        }
        if ((i11 & 4) != 0) {
            j12 = u4.e.INSTANCE.c();
        }
        long j13 = j12;
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        abstractC2597s0.B3(pointerInputChange, j11, j13, z11);
    }

    private final void D3(long pointerId) {
        AbstractC2554i0.d dVarU3 = u3();
        dVarU3.b(pointerId);
        this.currentDragState = dVarU3;
    }

    private final void H3(n pointerEvent, h5.p pass, AbstractC2554i0.b state) {
        boolean z11;
        if (pass != h5.p.Final) {
            return;
        }
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                z11 = true;
                break;
            } else {
                if (listC.get(i12).p()) {
                    z11 = false;
                    break;
                }
                i12++;
            }
        }
        List<PointerInputChange> listC2 = pointerEvent.c();
        int size2 = listC2.size();
        while (true) {
            if (i11 >= size2) {
                break;
            }
            if (!listC2.get(i11).getPressed()) {
                i11++;
            } else if (!pointerEvent.c().isEmpty()) {
                if (z11) {
                    long position = ((PointerInputChange) u.s0(pointerEvent.c())).getPosition();
                    PointerInputChange initialDown = state.getInitialDown();
                    s.f(initialDown);
                    long jP = u4.e.p(position, initialDown.getPosition());
                    PointerInputChange initialDown2 = state.getInitialDown();
                    if (initialDown2 == null) {
                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                    }
                    C3(this, initialDown2, state.getPointerId(), jP, false, 8, null);
                    return;
                }
                return;
            }
        }
        z3();
    }

    private final void I3(n pointerEvent, h5.p pass, AbstractC2554i0.c state) {
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        PointerInputChange pointerInputChange3;
        if (pass == h5.p.Initial) {
            return;
        }
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        int i11 = 0;
        while (true) {
            pointerInputChange = null;
            if (i11 >= size) {
                pointerInputChange2 = null;
                break;
            }
            pointerInputChange2 = listC.get(i11);
            if (y.b(pointerInputChange2.getId(), state.getPointerId())) {
                break;
            } else {
                i11++;
            }
        }
        PointerInputChange pointerInputChange4 = pointerInputChange2;
        if (pointerInputChange4 == null) {
            List<PointerInputChange> listC2 = pointerEvent.c();
            int size2 = listC2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size2) {
                    pointerInputChange3 = null;
                    break;
                }
                pointerInputChange3 = listC2.get(i12);
                if (pointerInputChange3.getPressed()) {
                    break;
                } else {
                    i12++;
                }
            }
            pointerInputChange4 = pointerInputChange3;
            if (pointerInputChange4 == null) {
                z3();
                return;
            }
            state.e(pointerInputChange4.getId());
        }
        if (pass == h5.p.Main) {
            if (pointerInputChange4.p()) {
                PointerInputChange initialDown = state.getInitialDown();
                if (initialDown == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                }
                long pointerId = state.getPointerId();
                C2542f3 c2542f3 = this.touchSlopDetector;
                if (c2542f3 == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
                A3(initialDown, pointerId, c2542f3);
            } else if (o.d(pointerInputChange4)) {
                List<PointerInputChange> listC3 = pointerEvent.c();
                int size3 = listC3.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        break;
                    }
                    PointerInputChange pointerInputChange5 = listC3.get(i13);
                    if (pointerInputChange5.getPressed()) {
                        pointerInputChange = pointerInputChange5;
                        break;
                    }
                    i13++;
                }
                PointerInputChange pointerInputChange6 = pointerInputChange;
                if (pointerInputChange6 == null) {
                    z3();
                } else {
                    state.e(pointerInputChange6.getId());
                }
            } else {
                long jA = Q3().a(pointerInputChange4.getPosition(), pointerInputChange4.getPreviousPosition(), C2589q0.v((h3) n5.i.a(this, c1.u()), pointerInputChange4.getType()));
                if ((9223372034707292159L & jA) != 9205357640488583168L) {
                    pointerInputChange4.a();
                    PointerInputChange initialDown2 = state.getInitialDown();
                    s.f(initialDown2);
                    V3(initialDown2, pointerInputChange4, jA);
                    U3(pointerInputChange4, jA);
                    D3(pointerInputChange4.getId());
                } else {
                    state.f(true);
                }
            }
        }
        if (pass == h5.p.Final && state.getVerifyConsumptionInFinalPass()) {
            if (!pointerInputChange4.p()) {
                state.f(false);
                return;
            }
            PointerInputChange initialDown3 = state.getInitialDown();
            if (initialDown3 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
            }
            long pointerId2 = state.getPointerId();
            C2542f3 c2542f32 = this.touchSlopDetector;
            if (c2542f32 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
            }
            A3(initialDown3, pointerId2, c2542f32);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J3(kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kotlin.AbstractC2597s0.c
            if (r0 == 0) goto L13
            r0 = r7
            p2.s0$c r0 = (kotlin.AbstractC2597s0.c) r0
            int r1 = r0.f59986c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59986c = r1
            goto L18
        L13:
            p2.s0$c r0 = new p2.s0$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f59984a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59986c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            l30.v.b(r7)
            goto L4b
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            l30.v.b(r7)
            r2.b r7 = r6.dragInteraction
            if (r7 == 0) goto L4d
            r2.m r2 = r6.interactionSource
            if (r2 == 0) goto L4b
            r2.a r5 = new r2.a
            r5.<init>(r7)
            r0.f59986c = r4
            java.lang.Object r7 = r2.a(r5, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            r6.dragInteraction = r3
        L4d:
            p2.j0$d r7 = new p2.j0$d
            l6.z$a r0 = l6.z.INSTANCE
            long r0 = r0.a()
            r2 = 0
            r7.<init>(r0, r2, r3)
            r6.G3(r7)
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.J3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K3(kotlin.AbstractC2559j0.c r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlin.AbstractC2597s0.d
            if (r0 == 0) goto L13
            r0 = r8
            p2.s0$d r0 = (kotlin.AbstractC2597s0.d) r0
            int r1 = r0.f59991e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59991e = r1
            goto L18
        L13:
            p2.s0$d r0 = new p2.s0$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f59989c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59991e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f59988b
            r2.b r7 = (r2.b) r7
            java.lang.Object r0 = r0.f59987a
            p2.j0$c r0 = (kotlin.AbstractC2559j0.c) r0
            l30.v.b(r8)
            goto L77
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            java.lang.Object r7 = r0.f59987a
            p2.j0$c r7 = (kotlin.AbstractC2559j0.c) r7
            l30.v.b(r8)
            goto L5f
        L44:
            l30.v.b(r8)
            r2.b r8 = r6.dragInteraction
            if (r8 == 0) goto L5f
            r2.m r2 = r6.interactionSource
            if (r2 == 0) goto L5f
            r2.a r5 = new r2.a
            r5.<init>(r8)
            r0.f59987a = r7
            r0.f59991e = r4
            java.lang.Object r8 = r2.a(r5, r0)
            if (r8 != r1) goto L5f
            goto L74
        L5f:
            r2.b r8 = new r2.b
            r8.<init>()
            r2.m r2 = r6.interactionSource
            if (r2 == 0) goto L79
            r0.f59987a = r7
            r0.f59988b = r8
            r0.f59991e = r3
            java.lang.Object r0 = r2.a(r8, r0)
            if (r0 != r1) goto L75
        L74:
            return r1
        L75:
            r0 = r7
            r7 = r8
        L77:
            r8 = r7
            r7 = r0
        L79:
            r6.dragInteraction = r8
            long r7 = r7.getStartPoint()
            r6.F3(r7)
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.K3(p2.j0$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L3(kotlin.AbstractC2559j0.d r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.AbstractC2597s0.e
            if (r0 == 0) goto L13
            r0 = r7
            p2.s0$e r0 = (kotlin.AbstractC2597s0.e) r0
            int r1 = r0.f59995d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59995d = r1
            goto L18
        L13:
            p2.s0$e r0 = new p2.s0$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f59993b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59995d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.f59992a
            p2.j0$d r6 = (kotlin.AbstractC2559j0.d) r6
            l30.v.b(r7)
            goto L50
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            l30.v.b(r7)
            r2.b r7 = r5.dragInteraction
            if (r7 == 0) goto L53
            r2.m r2 = r5.interactionSource
            if (r2 == 0) goto L50
            r2.c r4 = new r2.c
            r4.<init>(r7)
            r0.f59992a = r6
            r0.f59995d = r3
            java.lang.Object r7 = r2.a(r4, r0)
            if (r7 != r1) goto L50
            return r1
        L50:
            r7 = 0
            r5.dragInteraction = r7
        L53:
            r5.G3(r6)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2597s0.L3(p2.j0$d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void M3(n pointerEvent, h5.p pass, AbstractC2554i0.d state) {
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (pass != h5.p.Main) {
            return;
        }
        long pointerId = state.getPointerId();
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            pointerInputChange = null;
            if (i12 >= size) {
                pointerInputChange2 = null;
                break;
            }
            pointerInputChange2 = listC.get(i12);
            if (y.b(pointerInputChange2.getId(), pointerId)) {
                break;
            } else {
                i12++;
            }
        }
        PointerInputChange pointerInputChange3 = pointerInputChange2;
        if (pointerInputChange3 == null) {
            return;
        }
        if (!o.d(pointerInputChange3)) {
            if (pointerInputChange3.p()) {
                T3();
                return;
            } else {
                if (u4.e.k(o.h(pointerInputChange3)) == 0.0f) {
                    return;
                }
                U3(pointerInputChange3, o.g(pointerInputChange3));
                pointerInputChange3.a();
                return;
            }
        }
        List<PointerInputChange> listC2 = pointerEvent.c();
        int size2 = listC2.size();
        while (true) {
            if (i11 >= size2) {
                break;
            }
            PointerInputChange pointerInputChange4 = listC2.get(i11);
            if (pointerInputChange4.getPressed()) {
                pointerInputChange = pointerInputChange4;
                break;
            }
            i11++;
        }
        PointerInputChange pointerInputChange5 = pointerInputChange;
        if (pointerInputChange5 != null) {
            state.b(pointerInputChange5.getId());
            return;
        }
        if (pointerInputChange3.p() || !o.d(pointerInputChange3)) {
            T3();
        } else {
            W3(pointerInputChange3);
        }
        z3();
    }

    private final void N3(n pointerEvent, h5.p pass, AbstractC2554i0.a state) {
        if (!pointerEvent.c().isEmpty() && C2517a3.n(pointerEvent, false, false, 2, null)) {
            PointerInputChange pointerInputChange = (PointerInputChange) u.s0(pointerEvent.c());
            AbstractC2554i0.a.EnumC0923a awaitTouchSlop = a.f59973a[state.getAwaitTouchSlop().ordinal()] == 1 ? !getStartDragImmediately() ? AbstractC2554i0.a.EnumC0923a.Yes : AbstractC2554i0.a.EnumC0923a.No : state.getAwaitTouchSlop();
            state.c(awaitTouchSlop);
            if (pass == h5.p.Initial && awaitTouchSlop == AbstractC2554i0.a.EnumC0923a.No) {
                pointerInputChange.a();
                state.d(true);
            }
            if (pass == h5.p.Main) {
                if (awaitTouchSlop == AbstractC2554i0.a.EnumC0923a.Yes) {
                    C3(this, pointerInputChange, pointerInputChange.getId(), 0L, false, 12, null);
                } else if (state.getConsumedOnInitial()) {
                    e.Companion companion = u4.e.INSTANCE;
                    V3(pointerInputChange, pointerInputChange, companion.c());
                    U3(pointerInputChange, companion.c());
                    D3(pointerInputChange.getId());
                }
            }
        }
    }

    private final void O3(n pointerEvent, h5.p pass) {
        AbstractC2554i0 abstractC2554i0 = this.currentDragState;
        if (abstractC2554i0 == null) {
            throw new IllegalArgumentException("currentDragState should not be null");
        }
        if (abstractC2554i0 instanceof AbstractC2554i0.a) {
            N3(pointerEvent, pass, (AbstractC2554i0.a) abstractC2554i0);
            return;
        }
        if (abstractC2554i0 instanceof AbstractC2554i0.c) {
            I3(pointerEvent, pass, (AbstractC2554i0.c) abstractC2554i0);
        } else if (abstractC2554i0 instanceof AbstractC2554i0.b) {
            H3(pointerEvent, pass, (AbstractC2554i0.b) abstractC2554i0);
        } else {
            if (!(abstractC2554i0 instanceof AbstractC2554i0.d)) {
                throw new NoWhenBranchMatchedException();
            }
            M3(pointerEvent, pass, (AbstractC2554i0.d) abstractC2554i0);
        }
    }

    private final h70.g<AbstractC2559j0> P3() {
        h70.g<AbstractC2559j0> gVar = this.channel;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("Events channel not initialized.");
    }

    private final C2542f3 Q3() {
        C2542f3 c2542f3 = this.touchSlopDetector;
        if (c2542f3 != null) {
            return c2542f3;
        }
        throw new IllegalArgumentException("Touch slop detector not initialized.");
    }

    private final i5.g R3() {
        i5.g gVar = this.velocityTracker;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    private final void S3() {
        z3();
        if (this.isListeningForEvents) {
            T3();
        }
        this.velocityTracker = null;
    }

    private final void T3() {
        P3().a(AbstractC2559j0.a.f59690a);
    }

    private final void U3(PointerInputChange change, long dragAmount) {
        long j11 = C2375b0.j(n5.k.o(getNode()));
        if (!u4.e.j(this.previousPositionOnScreen, u4.e.INSTANCE.b()) && !u4.e.j(j11, this.previousPositionOnScreen)) {
            this.nodeOffset = u4.e.q(this.nodeOffset, u4.e.p(j11, this.previousPositionOnScreen));
        }
        this.previousPositionOnScreen = j11;
        i5.h.d(R3(), change, this.nodeOffset);
        P3().a(new AbstractC2559j0.b(dragAmount, false, null));
    }

    private final void V3(PointerInputChange down, PointerInputChange slopTriggerChange, long overSlopOffset) {
        if (this.velocityTracker == null) {
            this.velocityTracker = new i5.g();
        }
        i5.h.c(R3(), down);
        long jP = u4.e.p(slopTriggerChange.getPosition(), overSlopOffset);
        this.nodeOffset = u4.e.INSTANCE.c();
        if (this.canDrag.invoke(m0.f(down.getType())).booleanValue()) {
            if (!this.isListeningForEvents) {
                if (this.channel == null) {
                    this.channel = j.b(Integer.MAX_VALUE, null, null, 6, null);
                }
                Y3();
            }
            this.previousPositionOnScreen = C2375b0.j(n5.k.o(this));
            P3().a(new AbstractC2559j0.c(jP, null));
        }
    }

    private final void W3(PointerInputChange change) {
        i5.h.c(R3(), change);
        float f11 = ((h3) n5.i.a(this, c1.u())).f();
        long jC = R3().c(a0.a(f11, f11));
        R3().e();
        P3().a(new AbstractC2559j0.d(C2535e1.l(jC), false, null));
        this.isListeningForPointerInputEvents = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y3() {
        this.isListeningForEvents = true;
        if (this.channel == null) {
            this.channel = j.b(Integer.MAX_VALUE, null, null, 6, null);
        }
        f70.k.d(y2(), null, null, new f(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a4(AbstractC2597s0 abstractC2597s0, l lVar, boolean z11, r2.m mVar, EnumC2622y1 enumC2622y1, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i11 & 1) != 0) {
            lVar = abstractC2597s0.canDrag;
        }
        if ((i11 & 2) != 0) {
            z11 = abstractC2597s0.enabled;
        }
        if ((i11 & 4) != 0) {
            mVar = abstractC2597s0.interactionSource;
        }
        if ((i11 & 8) != 0) {
            enumC2622y1 = abstractC2597s0.orientationLock;
        }
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        boolean z13 = z12;
        r2.m mVar2 = mVar;
        l lVar2 = lVar;
        abstractC2597s0.Z3(lVar2, z11, mVar2, enumC2622y1, z13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g3(AbstractC2597s0 abstractC2597s0, m0 m0Var) {
        return abstractC2597s0.canDrag.invoke(m0Var).booleanValue();
    }

    private final AbstractC2554i0.a q3() {
        AbstractC2554i0.a aVar = this._awaitDownState;
        if (aVar != null) {
            return aVar;
        }
        AbstractC2554i0.a aVar2 = new AbstractC2554i0.a(null, false, 3, null);
        this._awaitDownState = aVar2;
        return aVar2;
    }

    private final AbstractC2554i0.b r3() {
        AbstractC2554i0.b bVar = this._awaitGesturePickupState;
        if (bVar != null) {
            return bVar;
        }
        AbstractC2554i0.b bVar2 = new AbstractC2554i0.b(null, 0L, null, 7, null);
        this._awaitGesturePickupState = bVar2;
        return bVar2;
    }

    private final AbstractC2554i0.c s3() {
        AbstractC2554i0.c cVar = this._awaitTouchSlopState;
        if (cVar != null) {
            return cVar;
        }
        AbstractC2554i0.c cVar2 = new AbstractC2554i0.c(null, 0L, false, 7, null);
        this._awaitTouchSlopState = cVar2;
        return cVar2;
    }

    private final AbstractC2554i0.d u3() {
        AbstractC2554i0.d dVar = this._draggingState;
        if (dVar != null) {
            return dVar;
        }
        AbstractC2554i0.d dVar2 = new AbstractC2554i0.d(0L, 1, null);
        this._draggingState = dVar2;
        return dVar2;
    }

    private final v0 x3() {
        return t0.a(new b());
    }

    private final void z3() {
        AbstractC2554i0.a aVarQ3 = q3();
        aVarQ3.c(AbstractC2554i0.a.EnumC0923a.NotInitialized);
        aVarQ3.d(false);
        this.currentDragState = aVarQ3;
    }

    @Override // n5.w1
    public void E1() {
        v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.E1();
        }
        if (q0.isNonSuspendingPointerInputInDraggableEnabled && this.isListeningForPointerInputEvents) {
            S3();
        }
        this.isListeningForPointerInputEvents = false;
    }

    public final void E3(AbstractC2559j0 event) {
        if ((event instanceof AbstractC2559j0.c) && !this.isListeningForEvents) {
            this.isListeningForEvents = true;
            Y3();
        }
        P3().a(event);
    }

    public abstract void F3(long startedPosition);

    public abstract void G3(AbstractC2559j0.d event);

    @Override // o4.m.c
    public void J2() {
        this.isListeningForEvents = false;
        o3();
        this.nodeOffset = u4.e.INSTANCE.c();
    }

    @Override // e5.g
    public void P1() {
        C2565k1 c2565k1 = this.indirectPointerInputDragCycleDetector;
        if (c2565k1 != null) {
            c2565k1.q();
        }
    }

    /* JADX INFO: renamed from: X3 */
    public abstract boolean getStartDragImmediately();

    @Override // e5.g
    public void Z(e5.c event, h5.p pass) {
        if (this.enabled) {
            if (this.indirectPointerInputDragCycleDetector == null) {
                this.indirectPointerInputDragCycleDetector = new C2565k1(this);
            }
            C2565k1 c2565k1 = this.indirectPointerInputDragCycleDetector;
            if (c2565k1 != null) {
                c2565k1.m(event, pass);
            }
        }
    }

    public final void Z3(l<? super m0, Boolean> canDrag, boolean enabled, r2.m interactionSource, EnumC2622y1 orientationLock, boolean shouldResetPointerInputHandling) {
        this.canDrag = canDrag;
        boolean z11 = true;
        if (this.enabled != enabled) {
            this.enabled = enabled;
            if (!enabled) {
                o3();
                v0 v0Var = this.pointerInputNode;
                if (v0Var != null) {
                    c3(v0Var);
                }
                this.pointerInputNode = null;
                this.indirectPointerInputDragCycleDetector = null;
            }
            shouldResetPointerInputHandling = true;
        }
        if (!s.e(this.interactionSource, interactionSource)) {
            o3();
            this.interactionSource = interactionSource;
        }
        if (this.orientationLock != orientationLock) {
            this.orientationLock = orientationLock;
        } else {
            z11 = shouldResetPointerInputHandling;
        }
        if (z11) {
            if (q0.isNonSuspendingPointerInputInDraggableEnabled && this.isListeningForPointerInputEvents) {
                S3();
            }
            C2565k1 c2565k1 = this.indirectPointerInputDragCycleDetector;
            if (c2565k1 != null) {
                c2565k1.q();
            }
            v0 v0Var2 = this.pointerInputNode;
            if (v0Var2 != null) {
                v0Var2.a1();
            }
        }
    }

    @Override // n5.w1
    public void h0(n pointerEvent, h5.p pass, long bounds) {
        this.isListeningForPointerInputEvents = true;
        if (q0.isNonSuspendingPointerInputInDraggableEnabled) {
            if (this.enabled) {
                if (this.currentDragState == null) {
                    this.currentDragState = q3();
                }
                O3(pointerEvent, pass);
                return;
            }
            return;
        }
        if (this.enabled && this.pointerInputNode == null) {
            this.pointerInputNode = (v0) Z2(x3());
        }
        v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.h0(pointerEvent, pass, bounds);
        }
    }

    public final void o3() {
        r2.b bVar = this.dragInteraction;
        if (bVar != null) {
            r2.m mVar = this.interactionSource;
            if (mVar != null) {
                mVar.b(new r2.a(bVar));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object p3(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation);

    public final l<m0, Boolean> t3() {
        return this.canDrag;
    }

    /* JADX INFO: renamed from: v3, reason: from getter */
    protected final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public final EnumC2622y1 getOrientationLock() {
        return this.orientationLock;
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public final boolean getIsListeningForEvents() {
        return this.isListeningForEvents;
    }
}
