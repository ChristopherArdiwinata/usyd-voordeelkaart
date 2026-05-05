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
import l6.o;
import n5.j0;
import v4.d3;

/* JADX INFO: compiled from: MeasurePassDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010#\u001a\u00020\tH\u0000¢\u0006\u0004\b#\u0010\u000bJ\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u0018\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0096\u0002¢\u0006\u0004\b.\u0010/J5\u00100\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u0017H\u0014¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020(H\u0016¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u0010\u000bJ\u0017\u00109\u001a\u00020-2\u0006\u00108\u001a\u00020-H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020-2\u0006\u00108\u001a\u00020-H\u0016¢\u0006\u0004\b;\u0010:J\u0017\u0010=\u001a\u00020-2\u0006\u0010<\u001a\u00020-H\u0016¢\u0006\u0004\b=\u0010:J\u0017\u0010>\u001a\u00020-2\u0006\u0010<\u001a\u00020-H\u0016¢\u0006\u0004\b>\u0010:J\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010\u000bJ\r\u0010@\u001a\u00020(¢\u0006\u0004\b@\u0010AJ\u001b\u0010C\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020-0BH\u0016¢\u0006\u0004\bC\u0010DJ#\u0010F\u001a\u00020\t2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0017H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010\u000bJ\u000f\u0010I\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010\u000bJ\r\u0010J\u001a\u00020\t¢\u0006\u0004\bJ\u0010\u000bJ\u0015\u0010L\u001a\u00020\t2\u0006\u0010K\u001a\u00020(¢\u0006\u0004\bL\u00106J\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010\u000bJ\r\u0010N\u001a\u00020\t¢\u0006\u0004\bN\u0010\u000bJ\u000f\u0010O\u001a\u00020\tH\u0000¢\u0006\u0004\bO\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010Z\u001a\u00020-2\u0006\u0010U\u001a\u00020-8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR$\u0010]\u001a\u00020-2\u0006\u0010U\u001a\u00020-8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b[\u0010W\u001a\u0004\b\\\u0010YR\u0016\u0010_\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010SR$\u0010b\u001a\u00020(2\u0006\u0010U\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b`\u0010S\u001a\u0004\ba\u0010AR\"\u0010j\u001a\u00020c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010n\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010S\u001a\u0004\bl\u0010A\"\u0004\bm\u00106R$\u0010s\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR$\u0010v\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010|\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010SR-\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010U\u001a\u0004\u0018\u00010\u007f8\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010\u0088\u0001\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010S\u001a\u0005\b\u0086\u0001\u0010A\"\u0005\b\u0087\u0001\u00106R.\u0010\u008c\u0001\u001a\u00020(2\u0006\u0010U\u001a\u00020(8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010S\u001a\u0005\b\u008a\u0001\u0010A\"\u0005\b\u008b\u0001\u00106R'\u0010\u008f\u0001\u001a\u00020(2\u0006\u0010U\u001a\u00020(8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010S\u001a\u0005\b\u008e\u0001\u0010AR'\u0010\u0092\u0001\u001a\u00020(2\u0006\u0010U\u001a\u00020(8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010S\u001a\u0005\b\u0091\u0001\u0010AR\u0018\u0010\u0094\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010SR\u001f\u0010\u0099\u0001\u001a\u00030\u0095\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\bd\u0010\u0098\u0001R\u001d\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u009a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b{\u0010\u009b\u0001R&\u0010 \u0001\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010S\u001a\u0005\b\u009e\u0001\u0010A\"\u0005\b\u009f\u0001\u00106R'\u0010£\u0001\u001a\u00020(2\u0006\u0010U\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b¡\u0001\u0010S\u001a\u0005\b¢\u0001\u0010AR\u0017\u0010¤\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010pR&\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010§\u0001R'\u0010\u0016\u001a\u00020\u00152\u0006\u0010U\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b\u00ad\u0001\u0010{\u001a\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010±\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010SR%\u0010²\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010uR\u001a\u0010´\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010xR\u0018\u0010¶\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010pR\u0018\u0010¸\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010{R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010§\u0001R\u0017\u0010º\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010SR&\u0010¼\u0001\u001a\u00020(8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010S\u001a\u0005\b¼\u0001\u0010A\"\u0005\b½\u0001\u00106R\u001a\u0010Á\u0001\u001a\u0005\u0018\u00010¾\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0016\u0010Ã\u0001\u001a\u0004\u0018\u00010$8F¢\u0006\b\u001a\u0006\b·\u0001\u0010Â\u0001R\u0014\u0010Æ\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R+\u0010Ì\u0001\u001a\u00030Ç\u00012\u0007\u0010U\u001a\u00030Ç\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R\u0015\u0010Ð\u0001\u001a\u00030Í\u00018F¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ò\u0001\u001a\u00030Í\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ï\u0001R\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ó\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u0016\u0010Ø\u0001\u001a\u00020-8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b×\u0001\u0010YR\u0016\u0010Ú\u0001\u001a\u00020-8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010YR\u0018\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b{\u0010Û\u0001¨\u0006Ý\u0001"}, d2 = {"Ln5/w0;", "Ll5/u0;", "Ll5/s1;", "Ln5/b;", "Ln5/a1;", "Ln5/o0;", "layoutNodeLayoutDelegate", "<init>", "(Ln5/o0;)V", "Ll30/j0;", "u1", "()V", "j2", "f2", "v1", "Ln5/j0;", "node", "C2", "(Ln5/j0;)V", "Ll6/o;", "position", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "Ly4/c;", "layer", "u2", "(JFLz30/l;Ly4/c;)V", "s2", "n2", "m2", "W1", m20.a.f49005b, "p2", "Ll6/c;", "constraints", "n0", "(J)Ll5/s1;", "", "v2", "(J)Z", "Ll5/a;", "alignmentLine", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ll5/a;)I", "c1", "(JFLz30/l;)V", "a1", "(JFLy4/c;)V", "newMFR", "M", "(Z)V", "w2", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "P1", "D2", "()Z", "", "u", "()Ljava/util/Map;", "block", "V", "(Lz30/l;)V", "requestLayout", "v0", "k2", "forceRequest", "M1", "o2", "Y1", "d2", "f", "Ln5/o0;", "g", "Z", "relayoutWithoutParentInProgress", "value", "h", "I", "getPreviousPlaceOrder$ui", "()I", "previousPlaceOrder", "i", "l0", "placeOrder", "j", "measuredOnce", "k", "getPlacedOnce", "placedOnce", "Ln5/j0$g;", "l", "Ln5/j0$g;", "E1", "()Ln5/j0$g;", "z2", "(Ln5/j0$g;)V", "measuredByParent", "m", "getDuringAlignmentLinesQuery$ui", "setDuringAlignmentLinesQuery$ui", "duringAlignmentLinesQuery", "n", "J", "getLastPosition-nOcc-ac$ui", "()J", "lastPosition", "o", "Lz30/l;", "lastLayerBlock", "p", "Ly4/c;", "lastExplicitLayer", "q", "F", "lastZIndex", "r", "parentDataDirty", "", "x", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "parentData", "y", "R1", "A2", "isPlaced", "A", "T1", "setPlacedByParent$ui", "isPlacedByParent", "B", "D1", "measurePending", "C", "A1", "layoutPending", m20.a.f49006c, "layoutPendingForAlignment", "Ln5/a;", "E", "Ln5/a;", "()Ln5/a;", "alignmentLines", "Lb4/c;", "Lb4/c;", "_childDelegates", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "getChildDelegatesDirty$ui", "x2", "childDelegatesDirty", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "y1", "layingOutChildren", "performMeasureConstraints", "Lkotlin/Function0;", "N", "Lz30/a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "()Lz30/a;", "performMeasureBlock", "Q", "layoutChildrenBlock", "X", "L1", "()F", "Y", "onNodePlacedCalled", "placeOuterCoordinatorLayerBlock", "d1", "placeOuterCoordinatorLayer", "s1", "placeOuterCoordinatorPosition", "x1", "placeOuterCoordinatorZIndex", "placeOuterCoordinatorBlock", "needsCoordinatesUpdate", "X1", "isPlacedUnderMotionFrameOfReference", "B2", "Ln5/u0;", "C1", "()Ln5/u0;", "lookaheadPassDelegate", "()Ll6/c;", "lastConstraints", "h2", "()Ln5/j0;", "layoutNode", "Ln5/j0$e;", "B1", "()Ln5/j0$e;", "y2", "(Ln5/j0$e;)V", "layoutState", "Ln5/f1;", "G1", "()Ln5/f1;", "outerCoordinator", "d0", "innerCoordinator", "", "w1", "()Ljava/util/List;", "childDelegates", "M0", "measuredWidth", "F0", "measuredHeight", "()Ln5/b;", "parentAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 extends AbstractC2444s1 implements InterfaceC2451u0, n5.b, a1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isPlacedByParent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean measurePending;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean layoutPending;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean layoutPendingForAlignment;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final n5.a alignmentLines;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final b4.c<w0> _childDelegates;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean childDelegatesDirty;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean layingOutChildren;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private long performMeasureConstraints;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final z30.a<l30.j0> performMeasureBlock;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final z30.a<l30.j0> layoutChildrenBlock;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private boolean needsCoordinatesUpdate;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private boolean onNodePlacedCalled;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private z30.l<? super d3, l30.j0> placeOuterCoordinatorLayerBlock;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private y4.c placeOuterCoordinatorLayer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o0 layoutNodeLayoutDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean relayoutWithoutParentInProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean measuredOnce;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean placedOnce;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean duringAlignmentLinesQuery;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long lastPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super d3, l30.j0> lastLayerBlock;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private y4.c lastExplicitLayer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float lastZIndex;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean parentDataDirty;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private long placeOuterCoordinatorPosition;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Object parentData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private float placeOuterCoordinatorZIndex;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isPlaced;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> placeOuterCoordinatorBlock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int previousPlaceOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int placeOrder = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private j0.g measuredByParent = j0.g.NotUsed;

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f51447b;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51446a = iArr;
            int[] iArr2 = new int[j0.g.values().length];
            try {
                iArr2[j0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[j0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f51447b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: compiled from: MeasurePassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "it", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f51449b = new a();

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

        /* JADX INFO: renamed from: n5.w0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeasurePassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "it", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0777b extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0777b f51450b = new C0777b();

            C0777b() {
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

        b() {
            super(0);
        }

        public final void a() {
            w0.this.v1();
            w0.this.V(a.f51449b);
            if (w0.this.d0().getIsPlacingForAlignment()) {
                List<j0> listR = w0.this.h2().R();
                int size = listR.size();
                for (int i11 = 0; i11 < size; i11++) {
                    listR.get(i11).y0().W1(true);
                }
            }
            w0.this.d0().x1().m();
            if (w0.this.d0().getIsPlacingForAlignment()) {
                List<j0> listR2 = w0.this.h2().R();
                int size2 = listR2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    listR2.get(i12).y0().W1(false);
                }
            }
            w0.this.u1();
            w0.this.V(C0777b.f51450b);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        c() {
            super(0);
        }

        public final void a() {
            w0.this.G1().n0(w0.this.performMeasureConstraints);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        d() {
            super(0);
        }

        public final void a() {
            AbstractC2444s1.a placementScope;
            f1 wrappedBy = w0.this.G1().getWrappedBy();
            if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                placementScope = n0.b(w0.this.h2()).getPlacementScope();
            }
            AbstractC2444s1.a aVar = placementScope;
            w0 w0Var = w0.this;
            z30.l<? super d3, l30.j0> lVar = w0Var.placeOuterCoordinatorLayerBlock;
            y4.c cVar = w0Var.placeOuterCoordinatorLayer;
            if (cVar != null) {
                aVar.j0(w0Var.G1(), w0Var.placeOuterCoordinatorPosition, cVar, w0Var.placeOuterCoordinatorZIndex);
            } else if (lVar == null) {
                aVar.F(w0Var.G1(), w0Var.placeOuterCoordinatorPosition, w0Var.placeOuterCoordinatorZIndex);
            } else {
                aVar.h0(w0Var.G1(), w0Var.placeOuterCoordinatorPosition, w0Var.placeOuterCoordinatorZIndex, lVar);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/b;", "it", "Ll30/j0;", "a", "(Ln5/b;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<n5.b, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f51453b = new e();

        e() {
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

    public w0(o0 o0Var) {
        this.layoutNodeLayoutDelegate = o0Var;
        o.Companion companion = l6.o.INSTANCE;
        this.lastPosition = companion.b();
        this.parentDataDirty = true;
        this.alignmentLines = new k0(this);
        this._childDelegates = new b4.c<>(new w0[16], 0);
        this.childDelegatesDirty = true;
        this.performMeasureConstraints = l6.d.b(0, 0, 0, 0, 15, null);
        this.performMeasureBlock = new c();
        this.layoutChildrenBlock = new b();
        this.placeOuterCoordinatorPosition = companion.b();
        this.placeOuterCoordinatorBlock = new d();
    }

    private final u0 C1() {
        return this.layoutNodeLayoutDelegate.getLookaheadPassDelegate();
    }

    private final void C2(j0 node) {
        j0.g gVar;
        j0 j0VarC0 = node.C0();
        if (j0VarC0 == null) {
            this.measuredByParent = j0.g.NotUsed;
            return;
        }
        if (!(this.measuredByParent == j0.g.NotUsed || node.getCanMultiMeasure())) {
            k5.a.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i11 = a.f51446a[j0VarC0.j0().ordinal()];
        if (i11 == 1) {
            gVar = j0.g.InMeasureBlock;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j0VarC0.j0());
            }
            gVar = j0.g.InLayoutBlock;
        }
        this.measuredByParent = gVar;
    }

    private final void f2() {
        boolean z11 = this.isPlaced;
        this.isPlaced = true;
        j0 j0VarH2 = h2();
        if (!z11) {
            j0VarH2.a0().t3();
            n0.b(j0VarH2).getRectManager().l(h2(), true);
            if (j0VarH2.q0()) {
                j0.K1(j0VarH2, true, false, false, 6, null);
            } else if (j0VarH2.l0()) {
                j0.G1(j0VarH2, true, false, false, 6, null);
            }
        }
        f1 wrapped = j0VarH2.a0().getWrapped();
        for (f1 f1VarY0 = j0VarH2.y0(); !kotlin.jvm.internal.s.e(f1VarY0, wrapped) && f1VarY0 != null; f1VarY0 = f1VarY0.getWrapped()) {
            if (f1VarY0.getLastLayerDrawingWasSkipped()) {
                f1VarY0.j3();
            }
        }
        b4.c<j0> cVarK0 = j0VarH2.K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.D0() != Integer.MAX_VALUE) {
                j0Var.p0().f2();
                j0VarH2.L1(j0Var);
            }
        }
    }

    private final void j2() {
        if (this.isPlaced) {
            this.isPlaced = false;
            n0.b(h2()).getRectManager().p(h2());
            j0 j0VarH2 = h2();
            f1 wrapped = j0VarH2.a0().getWrapped();
            for (f1 f1VarY0 = j0VarH2.y0(); !kotlin.jvm.internal.s.e(f1VarY0, wrapped) && f1VarY0 != null; f1VarY0 = f1VarY0.getWrapped()) {
                f1VarY0.v3();
                f1VarY0.C3();
            }
            b4.c<j0> cVarK0 = h2().K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                j0VarArr[i11].p0().j2();
            }
        }
    }

    private final void m2() {
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.q0() && j0Var.s0() == j0.g.InMeasureBlock && j0.y1(j0Var, null, 1, null)) {
                j0.K1(h2(), false, false, false, 7, null);
            }
        }
    }

    private final void n2() {
        j0.K1(h2(), false, false, false, 7, null);
        j0 j0VarC0 = h2().C0();
        if (j0VarC0 == null || h2().getIntrinsicsUsageByParent() != j0.g.NotUsed) {
            return;
        }
        j0 j0VarH2 = h2();
        int i11 = a.f51446a[j0VarC0.j0().ordinal()];
        j0VarH2.V1(i11 != 1 ? i11 != 2 ? j0VarC0.getIntrinsicsUsageByParent() : j0.g.InLayoutBlock : j0.g.InMeasureBlock);
    }

    private final void s2(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock, y4.c layer) {
        if (h2().getIsDeactivated()) {
            k5.a.a("place is called on a deactivated node");
        }
        y2(j0.e.LayingOut);
        this.lastPosition = position;
        this.lastZIndex = zIndex;
        this.lastLayerBlock = layerBlock;
        this.lastExplicitLayer = layer;
        this.onNodePlacedCalled = false;
        q1 q1VarB = n0.b(h2());
        if (this.layoutPending || !this.isPlaced) {
            getAlignmentLines().r(false);
            this.layoutNodeLayoutDelegate.N(false);
            this.placeOuterCoordinatorLayerBlock = layerBlock;
            this.placeOuterCoordinatorPosition = position;
            this.placeOuterCoordinatorZIndex = zIndex;
            this.placeOuterCoordinatorLayer = layer;
            s1 snapshotObserver = q1VarB.getSnapshotObserver();
            j0 j0VarH2 = h2();
            z30.a<l30.j0> aVar = this.placeOuterCoordinatorBlock;
            snapshotObserver.observer.k(j0VarH2, snapshotObserver.onCommitAffectingLayoutModifier, aVar);
        } else {
            G1().z3(position, zIndex, layerBlock, layer);
            p2();
        }
        y2(j0.e.Idle);
        if (G1().getIsPlacingForAlignment() && (this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringPlacement())) {
            requestLayout();
        }
        this.placedOnce = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u1() {
        j0 j0VarH2 = h2();
        b4.c<j0> cVarK0 = j0VarH2.K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.p0().previousPlaceOrder != j0Var.D0()) {
                j0VarH2.u1();
                j0VarH2.Q0();
                if (j0Var.D0() == Integer.MAX_VALUE) {
                    if (j0Var.getLayoutDelegate().getDetachedFromParentLookaheadPlacement() || p0.a(j0Var)) {
                        u0 u0VarM0 = j0Var.m0();
                        kotlin.jvm.internal.s.f(u0VarM0);
                        u0VarM0.T1(false);
                    }
                    j0Var.p0().j2();
                }
            }
        }
    }

    private final void u2(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock, y4.c layer) throws Throwable {
        AbstractC2444s1.a placementScope;
        j0 j0VarH2 = h2();
        boolean z11 = true;
        try {
            this.isPlacedByParent = true;
            if (!l6.o.h(position, this.lastPosition) || this.needsCoordinatesUpdate) {
                if (this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || this.layoutNodeLayoutDelegate.getCoordinatesAccessedDuringPlacement() || this.needsCoordinatesUpdate) {
                    this.layoutPending = true;
                    this.needsCoordinatesUpdate = false;
                }
                k2();
            }
            u0 u0VarC1 = C1();
            if (u0VarC1 != null) {
                u0VarC1.d2();
            }
            u0 u0VarC12 = C1();
            if (u0VarC12 != null && u0VarC12.E1()) {
                f1 wrappedBy = G1().getWrappedBy();
                if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                    placementScope = n0.b(h2()).getPlacementScope();
                }
                AbstractC2444s1.a aVar = placementScope;
                u0 u0VarC13 = C1();
                kotlin.jvm.internal.s.f(u0VarC13);
                j0 j0VarC0 = h2().C0();
                if (j0VarC0 != null) {
                    j0VarC0.getLayoutDelegate().X(0);
                }
                u0VarC13.B2(Integer.MAX_VALUE);
                AbstractC2444s1.a.C(aVar, u0VarC13, l6.o.i(position), l6.o.j(position), 0.0f, 4, null);
            }
            u0 u0VarC14 = C1();
            if (u0VarC14 == null || u0VarC14.getPlacedOnce()) {
                z11 = false;
            }
            if (z11) {
                k5.a.c("Error: Placement happened before lookahead.");
            }
            s2(position, zIndex, layerBlock, layer);
            l30.j0 j0Var = l30.j0.f45804a;
        } catch (Throwable th2) {
            j0VarH2.O1(th2);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v1() {
        this.layoutNodeLayoutDelegate.Y(0);
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            w0 w0VarP0 = j0VarArr[i11].p0();
            w0VarP0.previousPlaceOrder = w0VarP0.getPlaceOrder();
            w0VarP0.placeOrder = Integer.MAX_VALUE;
            w0VarP0.isPlacedByParent = false;
            if (w0VarP0.measuredByParent == j0.g.InLayoutBlock) {
                w0VarP0.measuredByParent = j0.g.NotUsed;
            }
        }
    }

    /* JADX INFO: renamed from: A1, reason: from getter */
    public final boolean getLayoutPending() {
        return this.layoutPending;
    }

    public final void A2(boolean z11) {
        this.isPlaced = z11;
    }

    public final j0.e B1() {
        return this.layoutNodeLayoutDelegate.getLayoutState();
    }

    public void B2(boolean z11) {
        this.isPlacedUnderMotionFrameOfReference = z11;
    }

    /* JADX INFO: renamed from: D1, reason: from getter */
    public final boolean getMeasurePending() {
        return this.measurePending;
    }

    public final boolean D2() {
        if ((getParentData() == null && G1().getParentData() == null) || !this.parentDataDirty) {
            return false;
        }
        this.parentDataDirty = false;
        this.parentData = G1().getParentData();
        return true;
    }

    /* JADX INFO: renamed from: E1, reason: from getter */
    public final j0.g getMeasuredByParent() {
        return this.measuredByParent;
    }

    @Override // n5.b
    public n5.b F() {
        o0 layoutDelegate;
        j0 j0VarC0 = h2().C0();
        if (j0VarC0 == null || (layoutDelegate = j0VarC0.getLayoutDelegate()) == null) {
            return null;
        }
        return layoutDelegate.b();
    }

    @Override // kotlin.AbstractC2444s1
    public int F0() {
        return G1().F0();
    }

    public final f1 G1() {
        return this.layoutNodeLayoutDelegate.z();
    }

    public final z30.a<l30.j0> H1() {
        return this.performMeasureBlock;
    }

    /* JADX INFO: renamed from: L1, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @Override // n5.a1
    public void M(boolean newMFR) {
        if (newMFR != G1().getIsPlacedUnderMotionFrameOfReference()) {
            G1().T1(newMFR);
            this.needsCoordinatesUpdate = true;
        }
        B2(newMFR);
    }

    @Override // kotlin.AbstractC2444s1
    public int M0() {
        return G1().M0();
    }

    public final void M1(boolean forceRequest) {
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
        int i11 = a.f51447b[intrinsicsUsageByParent.ordinal()];
        if (i11 == 1) {
            j0.K1(j0Var, forceRequest, false, false, 6, null);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            j0Var.H1(forceRequest);
        }
    }

    @Override // kotlin.InterfaceC2464y0
    public int P(AbstractC2370a alignmentLine) {
        j0 j0VarC0 = h2().C0();
        if ((j0VarC0 != null ? j0VarC0.j0() : null) == j0.e.Measuring) {
            getAlignmentLines().u(true);
        } else {
            j0 j0VarC02 = h2().C0();
            if ((j0VarC02 != null ? j0VarC02.j0() : null) == j0.e.LayingOut) {
                getAlignmentLines().t(true);
            }
        }
        this.duringAlignmentLinesQuery = true;
        int iP = G1().P(alignmentLine);
        this.duringAlignmentLinesQuery = false;
        return iP;
    }

    public final void P1() {
        this.parentDataDirty = true;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public final boolean getIsPlaced() {
        return this.isPlaced;
    }

    @Override // n5.b
    public void S() {
        this.layingOutChildren = true;
        getAlignmentLines().o();
        if (this.layoutPending) {
            m2();
        }
        if (this.layoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !d0().getIsPlacingForAlignment() && this.layoutPending)) {
            this.layoutPending = false;
            j0.e eVarB1 = B1();
            y2(j0.e.LayingOut);
            this.layoutNodeLayoutDelegate.O(false);
            j0 j0VarH2 = h2();
            s1 snapshotObserver = n0.b(j0VarH2).getSnapshotObserver();
            z30.a<l30.j0> aVar = this.layoutChildrenBlock;
            snapshotObserver.observer.k(j0VarH2, snapshotObserver.onCommitAffectingLayout, aVar);
            y2(eVarB1);
            this.layoutPendingForAlignment = false;
        }
        if (getAlignmentLines().getUsedDuringParentLayout()) {
            getAlignmentLines().q(true);
        }
        if (getAlignmentLines().getDirty() && getAlignmentLines().k()) {
            getAlignmentLines().n();
        }
        this.layingOutChildren = false;
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public final boolean getIsPlacedByParent() {
        return this.isPlacedByParent;
    }

    @Override // n5.b
    public void V(z30.l<? super n5.b, l30.j0> block) {
        b4.c<j0> cVarK0 = h2().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            block.invoke(j0VarArr[i11].getLayoutDelegate().b());
        }
    }

    @Override // kotlin.InterfaceC2454v
    public int W(int width) {
        if (!p0.a(h2())) {
            n2();
            return G1().W(width);
        }
        u0 u0VarC1 = C1();
        kotlin.jvm.internal.s.f(u0VarC1);
        return u0VarC1.W(width);
    }

    public final void W1() {
        this.layoutNodeLayoutDelegate.P(true);
    }

    public final void Y1() {
        this.layoutPending = true;
        this.layoutPendingForAlignment = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void a1(long position, float zIndex, y4.c layer) throws Throwable {
        u2(position, zIndex, null, layer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) throws Throwable {
        u2(position, zIndex, layerBlock, null);
    }

    @Override // n5.b
    public f1 d0() {
        return h2().a0();
    }

    public final void d2() {
        this.measurePending = true;
    }

    @Override // kotlin.InterfaceC2464y0, kotlin.InterfaceC2454v
    /* JADX INFO: renamed from: e, reason: from getter */
    public Object getParentData() {
        return this.parentData;
    }

    public final j0 h2() {
        return this.layoutNodeLayoutDelegate.getLayoutNode();
    }

    @Override // kotlin.InterfaceC2454v
    public int j0(int height) {
        if (!p0.a(h2())) {
            n2();
            return G1().j0(height);
        }
        u0 u0VarC1 = C1();
        kotlin.jvm.internal.s.f(u0VarC1);
        return u0VarC1.j0(height);
    }

    public final void k2() {
        if (this.layoutNodeLayoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            b4.c<j0> cVarK0 = h2().K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                j0 j0Var = j0VarArr[i11];
                o0 layoutDelegate = j0Var.getLayoutDelegate();
                if ((layoutDelegate.getCoordinatesAccessedDuringPlacement() || layoutDelegate.getCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.m()) {
                    j0.I1(j0Var, false, 1, null);
                }
                layoutDelegate.getMeasurePassDelegate().k2();
            }
        }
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
        if (!p0.a(h2())) {
            n2();
            return G1().m0(height);
        }
        u0 u0VarC1 = C1();
        kotlin.jvm.internal.s.f(u0VarC1);
        return u0VarC1.m0(height);
    }

    @Override // kotlin.InterfaceC2451u0
    public AbstractC2444s1 n0(long constraints) throws Throwable {
        j0.g intrinsicsUsageByParent = h2().getIntrinsicsUsageByParent();
        j0.g gVar = j0.g.NotUsed;
        if (intrinsicsUsageByParent == gVar) {
            h2().z();
        }
        if (p0.a(h2())) {
            u0 u0VarC1 = C1();
            kotlin.jvm.internal.s.f(u0VarC1);
            u0VarC1.A2(gVar);
            u0VarC1.n0(constraints);
        }
        C2(h2());
        v2(constraints);
        return this;
    }

    public final void o2() {
        this.placeOrder = Integer.MAX_VALUE;
        this.previousPlaceOrder = Integer.MAX_VALUE;
        this.isPlaced = false;
    }

    public final void p2() {
        this.onNodePlacedCalled = true;
        j0 j0VarC0 = h2().C0();
        float zIndex = d0().getZIndex();
        j0 j0VarH2 = h2();
        f1 f1VarY0 = j0VarH2.y0();
        f1 f1VarA0 = j0VarH2.a0();
        while (f1VarY0 != f1VarA0) {
            kotlin.jvm.internal.s.g(f1VarY0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f0 f0Var = (f0) f1VarY0;
            zIndex += f0Var.getZIndex();
            f1VarY0 = f0Var.getWrapped();
        }
        if (zIndex != this.zIndex) {
            this.zIndex = zIndex;
            if (j0VarC0 != null) {
                j0VarC0.u1();
            }
            if (j0VarC0 != null) {
                j0VarC0.Q0();
            }
        }
        if (!d0().getIsPlacingForAlignment()) {
            boolean z11 = this.isPlaced;
            if (!z11 || getAlignmentLines().j()) {
                f2();
            }
            if (z11) {
                h2().a0().t3();
            } else {
                if (j0VarC0 != null) {
                    j0VarC0.Q0();
                }
                if (this.relayoutWithoutParentInProgress && j0VarC0 != null) {
                    j0.I1(j0VarC0, false, 1, null);
                }
            }
        }
        if (j0VarC0 == null) {
            this.placeOrder = 0;
        } else if (!this.relayoutWithoutParentInProgress && j0VarC0.j0() == j0.e.LayingOut) {
            if (!(getPlaceOrder() == Integer.MAX_VALUE)) {
                k5.a.c("Place was called on a node which was placed already");
            }
            this.placeOrder = j0VarC0.getLayoutDelegate().getNextChildPlaceOrder();
            o0 layoutDelegate = j0VarC0.getLayoutDelegate();
            layoutDelegate.Y(layoutDelegate.getNextChildPlaceOrder() + 1);
        }
        S();
    }

    @Override // n5.b
    public void requestLayout() {
        j0.I1(h2(), false, 1, null);
    }

    @Override // kotlin.InterfaceC2454v
    public int s(int width) {
        if (!p0.a(h2())) {
            n2();
            return G1().s(width);
        }
        u0 u0VarC1 = C1();
        kotlin.jvm.internal.s.f(u0VarC1);
        return u0VarC1.s(width);
    }

    @Override // n5.b
    public Map<AbstractC2370a, Integer> u() {
        if (!this.duringAlignmentLinesQuery) {
            if (B1() == j0.e.Measuring) {
                getAlignmentLines().s(true);
                if (getAlignmentLines().getDirty()) {
                    Y1();
                }
            } else {
                getAlignmentLines().r(true);
            }
        }
        f1 f1VarD0 = d0();
        boolean isPlacingForAlignment = f1VarD0.getIsPlacingForAlignment();
        f1VarD0.W1(true);
        S();
        f1VarD0.W1(isPlacingForAlignment);
        return getAlignmentLines().h();
    }

    @Override // n5.b
    public void v0() {
        j0.K1(h2(), false, false, false, 7, null);
    }

    public final boolean v2(long constraints) throws Throwable {
        j0 j0VarH2 = h2();
        try {
            if (h2().getIsDeactivated()) {
                k5.a.a("measure is called on a deactivated node");
            }
            q1 q1VarB = n0.b(h2());
            j0 j0VarC0 = h2().C0();
            boolean z11 = true;
            h2().Q1(h2().getCanMultiMeasure() || (j0VarC0 != null && j0VarC0.getCanMultiMeasure()));
            if (!h2().q0() && l6.c.f(getMeasurementConstraints(), constraints)) {
                q1.w(q1VarB, h2(), false, 2, null);
                h2().N1();
                return false;
            }
            getAlignmentLines().s(false);
            V(e.f51453b);
            this.measuredOnce = true;
            long jB = G1().b();
            e1(constraints);
            j0.e eVarB1 = B1();
            j0.e eVar = j0.e.Idle;
            if (!(eVarB1 == eVar)) {
                k5.a.c("layout state is not idle before measure starts");
            }
            this.performMeasureConstraints = constraints;
            j0.e eVar2 = j0.e.Measuring;
            y2(eVar2);
            this.measurePending = false;
            s1 snapshotObserver = n0.b(h2()).getSnapshotObserver();
            snapshotObserver.observer.k(h2(), snapshotObserver.onCommitAffectingMeasure, H1());
            if (B1() == eVar2) {
                Y1();
                y2(eVar);
            }
            if (l6.s.e(G1().b(), jB) && G1().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() == getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() && G1().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() == getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) {
                z11 = false;
            }
            d1(l6.s.c((((long) G1().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) G1().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32)));
            return z11;
        } catch (Throwable th2) {
            j0VarH2.O1(th2);
            throw new KotlinNothingValueException();
        }
    }

    public final List<w0> w1() {
        h2().i2();
        if (!this.childDelegatesDirty) {
            return this._childDelegates.g();
        }
        j0 j0VarH2 = h2();
        b4.c<w0> cVar = this._childDelegates;
        b4.c<j0> cVarK0 = j0VarH2.K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (cVar.getSize() <= i11) {
                cVar.b(j0Var.getLayoutDelegate().getMeasurePassDelegate());
            } else {
                cVar.x(i11, j0Var.getLayoutDelegate().getMeasurePassDelegate());
            }
        }
        cVar.t(j0VarH2.R().size(), cVar.getSize());
        this.childDelegatesDirty = false;
        return this._childDelegates.g();
    }

    public final void w2() {
        w0 w0Var;
        j0 j0VarC0;
        try {
            this.relayoutWithoutParentInProgress = true;
            if (!this.placedOnce) {
                k5.a.c("replace called on unplaced item");
            }
            boolean z11 = this.isPlaced;
            w0Var = this;
            try {
                w0Var.s2(this.lastPosition, this.lastZIndex, this.lastLayerBlock, this.lastExplicitLayer);
                if (z11 && !w0Var.onNodePlacedCalled && (j0VarC0 = h2().C0()) != null) {
                    j0.I1(j0VarC0, false, 1, null);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    h2().O1(th);
                    throw new KotlinNothingValueException();
                } finally {
                    w0Var.relayoutWithoutParentInProgress = false;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            w0Var = this;
        }
    }

    public final l6.c x1() {
        if (this.measuredOnce) {
            return l6.c.a(getMeasurementConstraints());
        }
        return null;
    }

    public final void x2(boolean z11) {
        this.childDelegatesDirty = z11;
    }

    /* JADX INFO: renamed from: y1, reason: from getter */
    public final boolean getLayingOutChildren() {
        return this.layingOutChildren;
    }

    public final void y2(j0.e eVar) {
        this.layoutNodeLayoutDelegate.R(eVar);
    }

    public final void z2(j0.g gVar) {
        this.measuredByParent = gVar;
    }
}
