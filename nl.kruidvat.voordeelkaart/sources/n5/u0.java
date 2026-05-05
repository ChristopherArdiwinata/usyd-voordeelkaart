package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import n5.j0;
import v4.d3;

/* JADX INFO: compiled from: LookaheadPassDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Ú\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u000bJ\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&H\u0016¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u000bJ\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u000bJ\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u000bJ\u0017\u00103\u001a\u00020\u00012\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\"2\u0006\u00102\u001a\u000201¢\u0006\u0004\b7\u00108J5\u00109\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014H\u0014¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010%J\u0018\u0010@\u001a\u00020(2\u0006\u0010?\u001a\u00020'H\u0096\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020(2\u0006\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020(2\u0006\u0010B\u001a\u00020(H\u0016¢\u0006\u0004\bE\u0010DJ\u0017\u0010G\u001a\u00020(2\u0006\u0010F\u001a\u00020(H\u0016¢\u0006\u0004\bG\u0010DJ\u0017\u0010H\u001a\u00020(2\u0006\u0010F\u001a\u00020(H\u0016¢\u0006\u0004\bH\u0010DJ\u0015\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\"¢\u0006\u0004\bJ\u0010%J\r\u0010K\u001a\u00020\t¢\u0006\u0004\bK\u0010\u000bJ\r\u0010L\u001a\u00020\"¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\tH\u0000¢\u0006\u0004\bN\u0010\u000bJ\r\u0010O\u001a\u00020\t¢\u0006\u0004\bO\u0010\u000bJ\r\u0010P\u001a\u00020\t¢\u0006\u0004\bP\u0010\u000bJ\r\u0010Q\u001a\u00020\t¢\u0006\u0004\bQ\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR*\u0010`\u001a\u00020(2\u0006\u0010Z\u001a\u00020(8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010X\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010UR\"\u0010n\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010U\u001a\u0004\bl\u0010M\"\u0004\bm\u0010%R\u0016\u0010p\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010UR\u0018\u0010s\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR$\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0088\u0001\u001a\u00030\u0084\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\bk\u0010\u0087\u0001R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u0090\u0001\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010U\u001a\u0005\b\u008e\u0001\u0010M\"\u0005\b\u008f\u0001\u0010%R'\u0010\u0093\u0001\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010U\u001a\u0005\b\u0092\u0001\u0010MR\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0099\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010UR.\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009a\u00012\t\u0010Z\u001a\u0005\u0018\u00010\u009a\u00018\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\bx\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010 \u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010uR&\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0094\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0096\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R%\u0010¥\u0001\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b>\u0010U\u001a\u0005\b¥\u0001\u0010M\"\u0005\b¦\u0001\u0010%R\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u0096\u0001R\u0018\u0010ª\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010UR'\u0010\u00ad\u0001\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b«\u0001\u0010M\"\u0005\b¬\u0001\u0010%R'\u0010°\u0001\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b®\u0001\u0010M\"\u0005\b¯\u0001\u0010%R'\u0010³\u0001\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b±\u0001\u0010M\"\u0005\b²\u0001\u0010%R\u0017\u0010¶\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001R+\u0010À\u0001\u001a\u00030»\u00012\u0007\u0010Z\u001a\u00030»\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u0016\u0010Â\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010MR\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0016\u0010É\u0001\u001a\u0004\u0018\u0001018F¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0016\u0010Ë\u0001\u001a\u00020\"8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010MR\u0018\u0010Í\u0001\u001a\u00030·\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010¹\u0001R\u0013\u0010Ï\u0001\u001a\u00020\"8F¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010MR\u001e\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ð\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bx\u0010Ô\u0001R\u0016\u0010×\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0001\u0010]R\u0016\u0010Ù\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010]¨\u0006Û\u0001"}, d2 = {"Ln5/u0;", "Ll5/s1;", "Ll5/u0;", "Ln5/b;", "Ln5/a1;", "Ln5/o0;", "layoutNodeLayoutDelegate", "<init>", "(Ln5/o0;)V", "Ll30/j0;", "p1", "()V", "Ln5/j0;", "node", "D2", "(Ln5/j0;)V", "Ll6/o;", "position", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "Ly4/c;", "layer", "p2", "(JFLz30/l;Ly4/c;)V", "k2", "r1", "W1", "j2", "R1", "d2", m20.a.f49005b, "", "inLookahead", "T1", "(Z)V", "", "Ll5/a;", "", "u", "()Ljava/util/Map;", "block", "V", "(Lz30/l;)V", "requestLayout", "v0", "Y1", "Ll6/c;", "constraints", "n0", "(J)Ll5/s1;", "o2", "(J)V", "s2", "(J)Z", "c1", "(JFLz30/l;)V", "a1", "(JFLy4/c;)V", "newMFR", "M", "alignmentLine", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ll5/a;)I", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "forceRequest", "L1", "M1", "E2", "()Z", "n2", "u2", "m2", "f2", "f", "Ln5/o0;", "g", "Z", "relayoutWithoutParentInProgress", "h", "I", "previousPlaceOrder", "value", "i", "l0", "()I", "B2", "(I)V", "placeOrder", "Ln5/j0$g;", "j", "Ln5/j0$g;", "D1", "()Ln5/j0$g;", "A2", "(Ln5/j0$g;)V", "measuredByParent", "k", "duringAlignmentLinesQuery", "l", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "setPlacedOnce$ui", "placedOnce", "m", "measuredOnce", "n", "Ll6/c;", "lookaheadConstraints", "o", "J", "lastPosition", "p", "F", "lastZIndex", "q", "Lz30/l;", "lastLayerBlock", "r", "Ly4/c;", "lastExplicitLayer", "Ln5/u0$a;", "x", "Ln5/u0$a;", "_placedState", "Ln5/a;", "y", "Ln5/a;", "()Ln5/a;", "alignmentLines", "Lb4/c;", "A", "Lb4/c;", "_childDelegates", "B", "getChildDelegatesDirty$ui", "v2", "childDelegatesDirty", "C", "x1", "layingOutChildren", "Lkotlin/Function0;", m20.a.f49006c, "Lz30/a;", "layoutChildrenBlock", "E", "parentDataDirty", "", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "parentData", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "performMeasureConstraints", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "getPerformMeasureBlock$ui", "()Lz30/a;", "performMeasureBlock", "isPlacedUnderMotionFrameOfReference", "C2", "N", "layoutModifierBlock", "Q", "onNodePlacedCalled", "getMeasurePending", "z2", "measurePending", "y1", "w2", "layoutPending", "A1", "x2", "layoutPendingForAlignment", "h2", "()Ln5/j0;", "layoutNode", "Ln5/f1;", "G1", "()Ln5/f1;", "outerCoordinator", "Ln5/j0$e;", "B1", "()Ln5/j0$e;", "y2", "(Ln5/j0$e;)V", "layoutState", "v1", "detachedFromParentLookaheadPlacement", "Ln5/w0;", "C1", "()Ln5/w0;", "measurePassDelegate", "w1", "()Ll6/c;", "lastConstraints", "P1", "isPlaced", "d0", "innerCoordinator", "E1", "needsToBePlacedInApproach", "", "u1", "()Ljava/util/List;", "childDelegates", "()Ln5/b;", "parentAlignmentLinesOwner", "M0", "measuredWidth", "F0", "measuredHeight", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 extends AbstractC2444s1 implements InterfaceC2451u0, n5.b, a1 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean layingOutChildren;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private boolean onNodePlacedCalled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o0 layoutNodeLayoutDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean relayoutWithoutParentInProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean duringAlignmentLinesQuery;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean placedOnce;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean measuredOnce;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private l6.c lookaheadConstraints;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float lastZIndex;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super d3, l30.j0> lastLayerBlock;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private y4.c lastExplicitLayer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int previousPlaceOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int placeOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private j0.g measuredByParent = j0.g.NotUsed;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long lastPosition = l6.o.INSTANCE.b();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private a _placedState = a.IsNotPlaced;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final n5.a alignmentLines = new r0(this);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final b4.c<u0> _childDelegates = new b4.c<>(new u0[16], 0);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean childDelegatesDirty = true;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final z30.a<l30.j0> layoutChildrenBlock = new c();

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean parentDataDirty = true;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Object parentData = C1().getParentData();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private long performMeasureConstraints = l6.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final z30.a<l30.j0> performMeasureBlock = new e();

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final z30.a<l30.j0> layoutModifierBlock = new d();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ln5/u0$a;", "", "<init>", "(Ljava/lang/String;I)V", "IsPlacedInLookahead", "IsPlacedInApproach", "IsNotPlaced", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a IsPlacedInLookahead = new a("IsPlacedInLookahead", 0);
        public static final a IsPlacedInApproach = new a("IsPlacedInApproach", 1);
        public static final a IsNotPlaced = new a("IsNotPlaced", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{IsPlacedInLookahead, IsPlacedInApproach, IsNotPlaced};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f51394b;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j0.e.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f51393a = iArr;
            int[] iArr2 = new int[j0.g.values().length];
            try {
                iArr2[j0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[j0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f51394b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "child", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f51396b = new a();

            a() {
                super(1);
            }

            public final void a(n5.b bVar) {
                bVar.getAlignmentLines().t(false);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(n5.b bVar) {
                a(bVar);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "child", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f51397b = new b();

            b() {
                super(1);
            }

            public final void a(n5.b bVar) {
                bVar.getAlignmentLines().q(bVar.getAlignmentLines().getUsedDuringParentLayout());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(n5.b bVar) {
                a(bVar);
                return l30.j0.f45804a;
            }
        }

        c() {
            super(0);
        }

        public final void a() {
            u0.this.r1();
            u0.this.V(a.f51396b);
            t0 lookaheadDelegate = u0.this.d0().getLookaheadDelegate();
            if (lookaheadDelegate != null) {
                boolean isPlacingForAlignment = lookaheadDelegate.getIsPlacingForAlignment();
                List<j0> listR = u0.this.h2().R();
                int size = listR.size();
                for (int i11 = 0; i11 < size; i11++) {
                    t0 lookaheadDelegate2 = listR.get(i11).y0().getLookaheadDelegate();
                    if (lookaheadDelegate2 != null) {
                        lookaheadDelegate2.W1(isPlacingForAlignment);
                    }
                }
            }
            t0 lookaheadDelegate3 = u0.this.d0().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate3);
            lookaheadDelegate3.x1().m();
            t0 lookaheadDelegate4 = u0.this.d0().getLookaheadDelegate();
            if (lookaheadDelegate4 != null) {
                lookaheadDelegate4.getIsPlacingForAlignment();
                List<j0> listR2 = u0.this.h2().R();
                int size2 = listR2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    t0 lookaheadDelegate5 = listR2.get(i12).y0().getLookaheadDelegate();
                    if (lookaheadDelegate5 != null) {
                        lookaheadDelegate5.W1(false);
                    }
                }
            }
            u0.this.p1();
            u0.this.V(b.f51397b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        d() {
            super(0);
        }

        public final void a() {
            t0 lookaheadDelegate;
            AbstractC2444s1.a placementScope = null;
            if (p0.a(u0.this.h2()) || u0.this.layoutNodeLayoutDelegate.getDetachedFromParentLookaheadPlacement()) {
                f1 wrappedBy = u0.this.G1().getWrappedBy();
                if (wrappedBy != null) {
                    placementScope = wrappedBy.getPlacementScope();
                }
            } else {
                f1 wrappedBy2 = u0.this.G1().getWrappedBy();
                if (wrappedBy2 != null && (lookaheadDelegate = wrappedBy2.getLookaheadDelegate()) != null) {
                    placementScope = lookaheadDelegate.getPlacementScope();
                }
            }
            if (placementScope == null) {
                placementScope = n0.b(u0.this.h2()).getPlacementScope();
            }
            u0 u0Var = u0.this;
            t0 lookaheadDelegate2 = u0Var.G1().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate2);
            AbstractC2444s1.a.G(placementScope, lookaheadDelegate2, u0Var.lastPosition, 0.0f, 2, null);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        e() {
            super(0);
        }

        public final void a() {
            t0 lookaheadDelegate = u0.this.G1().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            lookaheadDelegate.n0(u0.this.performMeasureConstraints);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "it", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f51400b = new f();

        f() {
            super(1);
        }

        public final void a(n5.b bVar) {
            bVar.getAlignmentLines().u(false);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(n5.b bVar) {
            a(bVar);
            return l30.j0.f45804a;
        }
    }

    public u0(o0 o0Var) {
        this.layoutNodeLayoutDelegate = o0Var;
    }

    private final boolean A1() {
        return this.layoutNodeLayoutDelegate.getLookaheadLayoutPendingForAlignment();
    }

    private final j0.e B1() {
        return this.layoutNodeLayoutDelegate.getLayoutState();
    }

    private final void D2(j0 node) {
        j0.g gVar;
        j0 j0VarC0 = node.C0();
        if (j0VarC0 == null) {
            this.measuredByParent = j0.g.NotUsed;
            return;
        }
        if (!(this.measuredByParent == j0.g.NotUsed || node.getCanMultiMeasure())) {
            k5.a.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i11 = b.f51393a[j0VarC0.j0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            gVar = j0.g.InMeasureBlock;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j0VarC0.j0());
            }
            gVar = j0.g.InLayoutBlock;
        }
        this.measuredByParent = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f1 G1() {
        return this.layoutNodeLayoutDelegate.z();
    }

    private final void W1() {
        a aVar = this._placedState;
        if (v1()) {
            this._placedState = a.IsPlacedInApproach;
        } else {
            this._placedState = a.IsPlacedInLookahead;
        }
        if (aVar != a.IsPlacedInLookahead && this.layoutNodeLayoutDelegate.getLookaheadMeasurePending()) {
            j0.G1(h2(), true, false, false, 6, null);
        }
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            u0 u0VarM0 = j0Var.m0();
            if (u0VarM0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (u0VarM0.getPlaceOrder() != Integer.MAX_VALUE) {
                u0VarM0.W1();
                j0Var.L1(j0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 h2() {
        return this.layoutNodeLayoutDelegate.getLayoutNode();
    }

    private final void j2() {
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.l0() && j0Var.t0() == j0.g.InMeasureBlock) {
                u0 lookaheadPassDelegate = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                kotlin.jvm.internal.s.f(lookaheadPassDelegate);
                l6.c cVarK = j0Var.getLayoutDelegate().k();
                kotlin.jvm.internal.s.f(cVarK);
                if (lookaheadPassDelegate.s2(cVarK.getValue())) {
                    j0.G1(h2(), false, false, false, 7, null);
                }
            }
        }
    }

    private final void k2() {
        j0.G1(h2(), false, false, false, 7, null);
        j0 j0VarC0 = h2().C0();
        if (j0VarC0 == null || h2().getIntrinsicsUsageByParent() != j0.g.NotUsed) {
            return;
        }
        j0 j0VarH2 = h2();
        int i11 = b.f51393a[j0VarC0.j0().ordinal()];
        j0VarH2.V1(i11 != 2 ? i11 != 3 ? j0VarC0.getIntrinsicsUsageByParent() : j0.g.InLayoutBlock : j0.g.InMeasureBlock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1() {
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            u0 lookaheadPassDelegate = j0VarArr[i11].getLayoutDelegate().getLookaheadPassDelegate();
            kotlin.jvm.internal.s.f(lookaheadPassDelegate);
            if (lookaheadPassDelegate.previousPlaceOrder != lookaheadPassDelegate.getPlaceOrder() && lookaheadPassDelegate.getPlaceOrder() == Integer.MAX_VALUE) {
                lookaheadPassDelegate.T1(true);
            }
        }
    }

    private final void p2(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock, y4.c layer) throws Throwable {
        j0 j0VarH2 = h2();
        try {
            j0 j0VarC0 = h2().C0();
            j0.e eVarJ0 = j0VarC0 != null ? j0VarC0.j0() : null;
            j0.e eVar = j0.e.LookaheadLayingOut;
            if (eVarJ0 == eVar) {
                this.layoutNodeLayoutDelegate.Q(false);
            }
            if (h2().getIsDeactivated()) {
                k5.a.a("place is called on a deactivated node");
            }
            y2(eVar);
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            if (!l6.o.h(position, this.lastPosition)) {
                if (this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement() || this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement()) {
                    w2(true);
                }
                Y1();
            }
            q1 q1VarB = n0.b(h2());
            this.lastPosition = position;
            if (y1() || !P1()) {
                this.layoutNodeLayoutDelegate.S(false);
                getAlignmentLines().r(false);
                s1 snapshotObserver = q1VarB.getSnapshotObserver();
                snapshotObserver.observer.k(h2(), snapshotObserver.onCommitAffectingLayoutModifierInLookahead, this.layoutModifierBlock);
            } else {
                t0 lookaheadDelegate = G1().getLookaheadDelegate();
                kotlin.jvm.internal.s.f(lookaheadDelegate);
                lookaheadDelegate.w2(position);
                n2();
            }
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            y2(j0.e.Idle);
            l30.j0 j0Var = l30.j0.f45804a;
        } catch (Throwable th2) {
            j0VarH2.O1(th2);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r1() {
        this.layoutNodeLayoutDelegate.X(0);
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            u0 lookaheadPassDelegate = j0VarArr[i11].getLayoutDelegate().getLookaheadPassDelegate();
            kotlin.jvm.internal.s.f(lookaheadPassDelegate);
            lookaheadPassDelegate.previousPlaceOrder = lookaheadPassDelegate.getPlaceOrder();
            lookaheadPassDelegate.B2(Integer.MAX_VALUE);
            if (lookaheadPassDelegate.measuredByParent == j0.g.InLayoutBlock) {
                lookaheadPassDelegate.measuredByParent = j0.g.NotUsed;
            }
        }
    }

    private final boolean v1() {
        return this.layoutNodeLayoutDelegate.getDetachedFromParentLookaheadPlacement();
    }

    private final void w2(boolean z11) {
        this.layoutNodeLayoutDelegate.U(z11);
    }

    private final void x2(boolean z11) {
        this.layoutNodeLayoutDelegate.V(z11);
    }

    private final boolean y1() {
        return this.layoutNodeLayoutDelegate.getLookaheadLayoutPending();
    }

    private final void y2(j0.e eVar) {
        this.layoutNodeLayoutDelegate.R(eVar);
    }

    private final void z2(boolean z11) {
        this.layoutNodeLayoutDelegate.W(z11);
    }

    public final void A2(j0.g gVar) {
        this.measuredByParent = gVar;
    }

    public void B2(int i11) {
        this.placeOrder = i11;
    }

    public final w0 C1() {
        return this.layoutNodeLayoutDelegate.getMeasurePassDelegate();
    }

    public void C2(boolean z11) {
        this.isPlacedUnderMotionFrameOfReference = z11;
    }

    /* JADX INFO: renamed from: D1, reason: from getter */
    public final j0.g getMeasuredByParent() {
        return this.measuredByParent;
    }

    public final boolean E1() {
        return p0.a(h2()) || v1();
    }

    public final boolean E2() {
        if (getParentData() == null) {
            t0 lookaheadDelegate = G1().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            if (lookaheadDelegate.getParentData() == null) {
                return false;
            }
        }
        if (!this.parentDataDirty) {
            return false;
        }
        this.parentDataDirty = false;
        t0 lookaheadDelegate2 = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate2);
        this.parentData = lookaheadDelegate2.getParentData();
        return true;
    }

    @Override // n5.b
    public n5.b F() {
        o0 layoutDelegate;
        j0 j0VarC0 = h2().C0();
        if (j0VarC0 == null || (layoutDelegate = j0VarC0.getLayoutDelegate()) == null) {
            return null;
        }
        return layoutDelegate.o();
    }

    @Override // kotlin.AbstractC2444s1
    public int F0() {
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.F0();
    }

    /* JADX INFO: renamed from: H1, reason: from getter */
    public final boolean getPlacedOnce() {
        return this.placedOnce;
    }

    public final void L1(boolean forceRequest) {
        j0 j0Var;
        j0 j0VarC0 = h2().C0();
        j0.g intrinsicsUsageByParent = h2().getIntrinsicsUsageByParent();
        if (j0VarC0 == null || intrinsicsUsageByParent == j0.g.NotUsed) {
            return;
        }
        do {
            j0Var = j0VarC0;
            if (j0Var.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                break;
            } else {
                j0VarC0 = j0Var.C0();
            }
        } while (j0VarC0 != null);
        int i11 = b.f51394b[intrinsicsUsageByParent.ordinal()];
        if (i11 == 1) {
            if (j0Var.getLookaheadRoot() != null) {
                j0.G1(j0Var, forceRequest, false, false, 6, null);
                return;
            } else {
                j0.K1(j0Var, forceRequest, false, false, 6, null);
                return;
            }
        }
        if (i11 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (j0Var.getLookaheadRoot() != null) {
            j0Var.D1(forceRequest);
        } else {
            j0Var.H1(forceRequest);
        }
    }

    @Override // n5.a1
    public void M(boolean newMFR) {
        t0 lookaheadDelegate;
        t0 lookaheadDelegate2 = G1().getLookaheadDelegate();
        if (!kotlin.jvm.internal.s.e(Boolean.valueOf(newMFR), lookaheadDelegate2 != null ? Boolean.valueOf(lookaheadDelegate2.getIsPlacedUnderMotionFrameOfReference()) : null) && (lookaheadDelegate = G1().getLookaheadDelegate()) != null) {
            lookaheadDelegate.T1(newMFR);
        }
        C2(newMFR);
    }

    @Override // kotlin.AbstractC2444s1
    public int M0() {
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.M0();
    }

    public final void M1() {
        this.parentDataDirty = true;
    }

    @Override // kotlin.InterfaceC2464y0
    public int P(AbstractC2370a alignmentLine) {
        j0 j0VarC0 = h2().C0();
        if ((j0VarC0 != null ? j0VarC0.j0() : null) == j0.e.LookaheadMeasuring) {
            getAlignmentLines().u(true);
        } else {
            j0 j0VarC02 = h2().C0();
            if ((j0VarC02 != null ? j0VarC02.j0() : null) == j0.e.LookaheadLayingOut) {
                getAlignmentLines().t(true);
            }
        }
        this.duringAlignmentLinesQuery = true;
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        int iP = lookaheadDelegate.P(alignmentLine);
        this.duringAlignmentLinesQuery = false;
        return iP;
    }

    public final boolean P1() {
        return this._placedState != a.IsNotPlaced;
    }

    public final void R1() {
        w2(true);
        x2(true);
    }

    @Override // n5.b
    public void S() {
        this.layingOutChildren = true;
        getAlignmentLines().o();
        if (y1()) {
            j2();
        }
        t0 lookaheadDelegate = d0().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        if (A1() || (!this.duringAlignmentLinesQuery && !lookaheadDelegate.getIsPlacingForAlignment() && y1())) {
            w2(false);
            j0.e eVarB1 = B1();
            y2(j0.e.LookaheadLayingOut);
            this.layoutNodeLayoutDelegate.T(false);
            s1 snapshotObserver = n0.b(h2()).getSnapshotObserver();
            j0 j0VarH2 = h2();
            z30.a<l30.j0> aVar = this.layoutChildrenBlock;
            snapshotObserver.observer.k(j0VarH2, snapshotObserver.onCommitAffectingLookahead, aVar);
            y2(eVarB1);
            if (this.layoutNodeLayoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() && lookaheadDelegate.getIsPlacingForAlignment()) {
                requestLayout();
            }
            x2(false);
        }
        if (getAlignmentLines().getUsedDuringParentLayout()) {
            getAlignmentLines().q(true);
        }
        if (getAlignmentLines().getDirty() && getAlignmentLines().k()) {
            getAlignmentLines().n();
        }
        this.layingOutChildren = false;
    }

    public final void T1(boolean inLookahead) {
        if (inLookahead && E1()) {
            return;
        }
        if (inLookahead || E1()) {
            this._placedState = a.IsNotPlaced;
            b4.c<j0> cVarK0 = h2().K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                u0 lookaheadPassDelegate = j0VarArr[i11].getLayoutDelegate().getLookaheadPassDelegate();
                kotlin.jvm.internal.s.f(lookaheadPassDelegate);
                lookaheadPassDelegate.T1(true);
            }
        }
    }

    @Override // n5.b
    public void V(z30.l<? super n5.b, l30.j0> block) {
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            n5.b bVarO = j0VarArr[i11].getLayoutDelegate().o();
            kotlin.jvm.internal.s.f(bVarO);
            block.invoke(bVarO);
        }
    }

    @Override // kotlin.InterfaceC2454v
    public int W(int width) {
        k2();
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.W(width);
    }

    public final void Y1() {
        if (this.layoutNodeLayoutDelegate.getChildrenAccessingLookaheadCoordinatesDuringPlacement() > 0) {
            b4.c<j0> cVarK0 = h2().K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                j0 j0Var = j0VarArr[i11];
                o0 layoutDelegate = j0Var.getLayoutDelegate();
                if ((layoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() || layoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLookaheadLayoutPending()) {
                    j0.E1(j0Var, false, 1, null);
                }
                u0 lookaheadPassDelegate = layoutDelegate.getLookaheadPassDelegate();
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.Y1();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void a1(long position, float zIndex, y4.c layer) throws Throwable {
        p2(position, zIndex, null, layer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) throws Throwable {
        p2(position, zIndex, layerBlock, null);
    }

    @Override // n5.b
    public f1 d0() {
        return h2().a0();
    }

    public final void d2() {
        if (this._placedState != a.IsNotPlaced || p0.a(h2())) {
            return;
        }
        this.layoutNodeLayoutDelegate.Q(true);
    }

    @Override // kotlin.InterfaceC2464y0, kotlin.InterfaceC2454v
    /* JADX INFO: renamed from: e, reason: from getter */
    public Object getParentData() {
        return this.parentData;
    }

    public final void f2() {
        this._placedState = a.IsPlacedInLookahead;
    }

    @Override // kotlin.InterfaceC2454v
    public int j0(int height) {
        k2();
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.j0(height);
    }

    @Override // n5.b
    /* JADX INFO: renamed from: l, reason: from getter */
    public n5.a getAlignmentLines() {
        return this.alignmentLines;
    }

    @Override // n5.b
    /* JADX INFO: renamed from: l0, reason: from getter */
    public int getPlaceOrder() {
        return this.placeOrder;
    }

    @Override // kotlin.InterfaceC2454v
    public int m0(int height) {
        k2();
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.m0(height);
    }

    public final void m2() {
        B2(Integer.MAX_VALUE);
        this.previousPlaceOrder = Integer.MAX_VALUE;
        this._placedState = a.IsNotPlaced;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // kotlin.InterfaceC2451u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.AbstractC2444s1 n0(long r4) throws java.lang.Throwable {
        /*
            r3 = this;
            n5.j0 r0 = r3.h2()
            n5.j0 r0 = r0.C0()
            r1 = 0
            if (r0 == 0) goto L10
            n5.j0$e r0 = r0.j0()
            goto L11
        L10:
            r0 = r1
        L11:
            n5.j0$e r2 = n5.j0.e.LookaheadMeasuring
            if (r0 == r2) goto L27
            n5.j0 r0 = r3.h2()
            n5.j0 r0 = r0.C0()
            if (r0 == 0) goto L23
            n5.j0$e r1 = r0.j0()
        L23:
            n5.j0$e r0 = n5.j0.e.LookaheadLayingOut
            if (r1 != r0) goto L2d
        L27:
            n5.o0 r0 = r3.layoutNodeLayoutDelegate
            r1 = 0
            r0.P(r1)
        L2d:
            n5.j0 r0 = r3.h2()
            r3.D2(r0)
            n5.j0 r0 = r3.h2()
            n5.j0$g r0 = r0.getIntrinsicsUsageByParent()
            n5.j0$g r1 = n5.j0.g.NotUsed
            if (r0 != r1) goto L47
            n5.j0 r0 = r3.h2()
            r0.z()
        L47:
            r3.s2(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.u0.n0(long):l5.s1");
    }

    public final void n2() {
        this.onNodePlacedCalled = true;
        j0 j0VarC0 = h2().C0();
        if ((this._placedState != a.IsPlacedInLookahead && !v1()) || (this._placedState != a.IsPlacedInApproach && v1())) {
            W1();
            if (this.relayoutWithoutParentInProgress && j0VarC0 != null) {
                j0.E1(j0VarC0, false, 1, null);
            }
        }
        if (j0VarC0 == null) {
            B2(0);
        } else if (!this.relayoutWithoutParentInProgress && (j0VarC0.j0() == j0.e.LayingOut || j0VarC0.j0() == j0.e.LookaheadLayingOut)) {
            if (!(getPlaceOrder() == Integer.MAX_VALUE)) {
                k5.a.c("Place was called on a node which was placed already");
            }
            B2(j0VarC0.getLayoutDelegate().getNextChildLookaheadPlaceOrder());
            o0 layoutDelegate = j0VarC0.getLayoutDelegate();
            layoutDelegate.X(layoutDelegate.getNextChildLookaheadPlaceOrder() + 1);
        }
        S();
    }

    public final void o2(long constraints) {
        y2(j0.e.LookaheadMeasuring);
        z2(false);
        this.performMeasureConstraints = constraints;
        s1 snapshotObserver = n0.b(h2()).getSnapshotObserver();
        j0 j0VarH2 = h2();
        z30.a<l30.j0> aVar = this.performMeasureBlock;
        snapshotObserver.observer.k(j0VarH2, snapshotObserver.onCommitAffectingLookaheadMeasure, aVar);
        R1();
        if (p0.a(h2())) {
            C1().Y1();
        } else {
            C1().d2();
        }
        y2(j0.e.Idle);
    }

    @Override // n5.b
    public void requestLayout() {
        j0.E1(h2(), false, 1, null);
    }

    @Override // kotlin.InterfaceC2454v
    public int s(int width) {
        k2();
        t0 lookaheadDelegate = G1().getLookaheadDelegate();
        kotlin.jvm.internal.s.f(lookaheadDelegate);
        return lookaheadDelegate.s(width);
    }

    public final boolean s2(long constraints) throws Throwable {
        long jC;
        j0 j0VarH2 = h2();
        try {
            if (h2().getIsDeactivated()) {
                k5.a.a("measure is called on a deactivated node");
            }
            j0 j0VarC0 = h2().C0();
            h2().Q1(h2().getCanMultiMeasure() || (j0VarC0 != null && j0VarC0.getCanMultiMeasure()));
            if (!h2().l0()) {
                l6.c cVar = this.lookaheadConstraints;
                if (cVar == null ? false : l6.c.f(cVar.getValue(), constraints)) {
                    q1 owner = h2().getOwner();
                    if (owner != null) {
                        owner.H(h2(), true);
                    }
                    h2().N1();
                    return false;
                }
            }
            this.lookaheadConstraints = l6.c.a(constraints);
            e1(constraints);
            getAlignmentLines().s(false);
            V(f.f51400b);
            if (this.measuredOnce) {
                jC = getMeasuredSize();
            } else {
                long j11 = Integer.MIN_VALUE;
                jC = l6.s.c((j11 & 4294967295L) | (j11 << 32));
            }
            this.measuredOnce = true;
            t0 lookaheadDelegate = G1().getLookaheadDelegate();
            if (!(lookaheadDelegate != null)) {
                k5.a.c("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.layoutNodeLayoutDelegate.J(constraints);
            d1(l6.s.c((((long) lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32)));
            return (((int) (jC >> 32)) == lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() && ((int) (jC & 4294967295L)) == lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) ? false : true;
        } catch (Throwable th2) {
            j0VarH2.O1(th2);
            throw new KotlinNothingValueException();
        }
    }

    @Override // n5.b
    public Map<AbstractC2370a, Integer> u() {
        if (!this.duringAlignmentLinesQuery) {
            if (B1() == j0.e.LookaheadMeasuring) {
                getAlignmentLines().s(true);
                if (getAlignmentLines().getDirty()) {
                    this.layoutNodeLayoutDelegate.E();
                }
            } else {
                getAlignmentLines().r(true);
            }
        }
        t0 lookaheadDelegate = d0().getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            lookaheadDelegate.W1(true);
        }
        S();
        t0 lookaheadDelegate2 = d0().getLookaheadDelegate();
        if (lookaheadDelegate2 != null) {
            lookaheadDelegate2.W1(false);
        }
        return getAlignmentLines().h();
    }

    public final List<u0> u1() {
        h2().R();
        if (!this.childDelegatesDirty) {
            return this._childDelegates.g();
        }
        j0 j0VarH2 = h2();
        b4.c<u0> cVar = this._childDelegates;
        b4.c<j0> cVarK0 = j0VarH2.K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (cVar.getSize() <= i11) {
                u0 lookaheadPassDelegate = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                kotlin.jvm.internal.s.f(lookaheadPassDelegate);
                cVar.b(lookaheadPassDelegate);
            } else {
                u0 lookaheadPassDelegate2 = j0Var.getLayoutDelegate().getLookaheadPassDelegate();
                kotlin.jvm.internal.s.f(lookaheadPassDelegate2);
                cVar.x(i11, lookaheadPassDelegate2);
            }
        }
        cVar.t(j0VarH2.R().size(), cVar.getSize());
        this.childDelegatesDirty = false;
        return this._childDelegates.g();
    }

    public final void u2() {
        u0 u0Var;
        j0 j0VarC0;
        try {
            this.relayoutWithoutParentInProgress = true;
            if (!this.placedOnce) {
                k5.a.c("replace() called on item that was not placed");
            }
            this.onNodePlacedCalled = false;
            boolean zP1 = P1();
            u0Var = this;
            try {
                u0Var.p2(this.lastPosition, 0.0f, this.lastLayerBlock, this.lastExplicitLayer);
                if (zP1 && !u0Var.onNodePlacedCalled && (j0VarC0 = h2().C0()) != null) {
                    j0.E1(j0VarC0, false, 1, null);
                }
                u0Var.relayoutWithoutParentInProgress = false;
            } catch (Throwable th2) {
                th = th2;
                u0Var.relayoutWithoutParentInProgress = false;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            u0Var = this;
        }
    }

    @Override // n5.b
    public void v0() {
        j0.G1(h2(), false, false, false, 7, null);
    }

    public final void v2(boolean z11) {
        this.childDelegatesDirty = z11;
    }

    /* JADX INFO: renamed from: w1, reason: from getter */
    public final l6.c getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public final boolean getLayingOutChildren() {
        return this.layingOutChildren;
    }
}
