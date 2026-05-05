package kotlin;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f70.o0;
import i2.k;
import kotlin.AbstractC3745h1;
import kotlin.C2526c2;
import kotlin.C2615w2;
import kotlin.C3632e;
import kotlin.C3656j1;
import kotlin.C3660k1;
import kotlin.C3682q;
import kotlin.C3689r2;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3941v4;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2462x1;
import kotlin.InterfaceC2465y1;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3676o1;
import kotlin.InterfaceC3685q2;
import kotlin.InterfaceC3710x;
import kotlin.InterfaceC3717y2;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import n2.b2;
import n2.q0;
import r2.m;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: y2.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0004«\u0001¯\u0001\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\"\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u000e*\u00020(2\u0006\u0010)\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0018H\u0000¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000e2\b\b\u0001\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\nJ2\u00103\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\b\u0003\u0010%\u001a\u00020\u00042\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000401H\u0086@¢\u0006\u0004\b3\u00104J<\u0010;\u001a\u00020\u000e2\u0006\u00106\u001a\u0002052\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e08\u0012\u0006\u0012\u0004\u0018\u00010907H\u0096@¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\rJ)\u0010@\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00182\b\b\u0002\u0010?\u001a\u00020\u0018H\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0018H\u0000¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00022\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bF\u0010GR$\u0010L\u001a\u00020\u00182\u0006\u0010H\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010CR(\u0010Q\u001a\u0004\u0018\u00010\u00112\b\u0010H\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR+\u0010Y\u001a\u00020R2\u0006\u0010S\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bJ\u0010V\"\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010[R$\u0010a\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R$\u0010c\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b=\u0010^\u001a\u0004\bb\u0010`R\"\u0010h\u001a\u00020d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bf\u0010V\"\u0004\bg\u0010XR\"\u0010l\u001a\u00020d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010f\u001a\u0004\bj\u0010V\"\u0004\bk\u0010XR\u0016\u0010o\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0014\u0010t\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR$\u0010w\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bu\u0010^\u001a\u0004\bv\u0010`R\u0016\u0010y\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010^R\"\u0010~\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010J\u001a\u0004\b{\u0010C\"\u0004\b|\u0010}R\u0016\u0010\u007f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010^R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010JR\u001f\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010UR)\u0010\u008e\u0001\u001a\u00030\u0088\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u000f\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R'\u0010\u0093\u0001\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u008f\u0001\u0010^\u001a\u0005\b\u0090\u0001\u0010`\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001e\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u0095\u0001\u001a\u0005\bn\u0010\u0096\u0001R0\u0010\u009b\u0001\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u001f\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010`\"\u0006\b\u009a\u0001\u0010\u0092\u0001R0\u0010\u009e\u0001\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u0015\u0010\u0098\u0001\u001a\u0005\b\u009c\u0001\u0010`\"\u0006\b\u009d\u0001\u0010\u0092\u0001R\u001f\u0010¢\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\b¡\u0001\u0010`R\u001e\u0010)\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b£\u0001\u0010 \u0001\u001a\u0005\b¤\u0001\u0010`R \u0010ª\u0001\u001a\u00030¥\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010®\u0001\u001a\u00030«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010²\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R \u0010¶\u0001\u001a\u00030³\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010´\u0001\u001a\u0006\b¦\u0001\u0010µ\u0001R\u001f\u0010º\u0001\u001a\u00030·\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b_\u0010¸\u0001\u001a\u0006\b£\u0001\u0010¹\u0001R\u001f\u0010¾\u0001\u001a\u00030»\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bb\u0010¼\u0001\u001a\u0006\b\u009f\u0001\u0010½\u0001R6\u0010Ä\u0001\u001a\u0005\u0018\u00010¿\u00012\t\u0010S\u001a\u0005\u0018\u00010¿\u00018@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0004\bn\u0010U\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R \u0010Ê\u0001\u001a\u00030Å\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R'\u0010Î\u0001\u001a\u00030Ë\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010f\u001a\u0005\bÌ\u0001\u0010V\"\u0005\bÍ\u0001\u0010XR\u001f\u0010Ó\u0001\u001a\u00030Ï\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b^\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u001e\u0010×\u0001\u001a\u00030Ô\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\bf\u0010U\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u001f\u0010Ù\u0001\u001a\u00030Ô\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bØ\u0001\u0010U\u001a\u0006\bØ\u0001\u0010Ö\u0001R-\u0010Û\u0001\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0004\bj\u0010U\u001a\u0004\b]\u0010C\"\u0005\bÚ\u0001\u0010}R.\u0010Þ\u0001\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0005\bÜ\u0001\u0010U\u001a\u0004\bT\u0010C\"\u0005\bÝ\u0001\u0010}R\u001d\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bß\u0001\u0010UR\u001d\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bá\u0001\u0010UR\u0016\u0010ã\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\bß\u0001\u0010`R\u0013\u0010å\u0001\u001a\u00020\u001b8F¢\u0006\u0007\u001a\u0005\b^\u0010ä\u0001R\u0016\u0010ç\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010`R\u0016\u0010è\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bá\u0001\u0010`R\u0016\u0010ê\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bé\u0001\u0010`R\u0017\u0010í\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\bë\u0001\u0010ì\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010`R\u0013\u0010\u0005\u001a\u00020\u00048G¢\u0006\b\u001a\u0006\b°\u0001\u0010ì\u0001R!\u0010ò\u0001\u001a\u00030î\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\bÜ\u0001\u0010ï\u0001*\u0006\bð\u0001\u0010ñ\u0001R\u0015\u0010ó\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010CR\u0016\u0010ô\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010C¨\u0006õ\u0001"}, d2 = {"Ly2/h1;", "Lp2/u2;", "", "currentPage", "", "currentPageOffsetFraction", "Lx2/y2;", "prefetchScheduler", "<init>", "(IFLx2/y2;)V", "(IF)V", "delta", "e0", "(F)F", "Ll30/j0;", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly2/t0;", "result", "x0", "(Ly2/t0;)V", "w", "(I)I", "scrollDelta", "", "a0", "(F)Z", "Ly2/f0;", "info", "d0", "(FLy2/f0;)V", "v", "(Ly2/f0;)V", "forward", "u", "(ZLy2/f0;)I", "page", "pageOffsetFraction", "j0", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/f2;", "targetPage", "y0", "(Lp2/f2;I)V", "offsetFraction", "forceRemeasure", "v0", "(IFZ)V", "g0", "Li2/k;", "animationSpec", "o", "(IFLi2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "isLookingAhead", "visibleItemsStayedTheSame", "q", "(Ly2/t0;ZZ)V", "b0", "()Z", "Ly2/k0;", "itemProvider", "c0", "(Ly2/k0;I)I", "value", "a", "Z", "getHasLookaheadOccurred$foundation", "hasLookaheadOccurred", "b", "Ly2/t0;", "getApproachLayoutInfo$foundation", "()Ly2/t0;", "approachLayoutInfo", "Lu4/e;", "<set-?>", "c", "Lz3/i2;", "()J", "t0", "(J)V", "upDownDifference", "Ly2/w0;", "Ly2/w0;", "scrollPosition", "e", "I", m20.a.f49006c, "()I", "firstVisiblePage", "E", "firstVisiblePageOffset", "", "g", "J", "setMaxScrollOffset$foundation", "maxScrollOffset", "h", i.f21760u, "setMinScrollOffset$foundation", "minScrollOffset", "i", "F", "accumulator", "j", "previousPassDelta", "k", "Lp2/u2;", "scrollableState", "l", "getLayoutWithMeasurement$foundation", "layoutWithMeasurement", "m", "layoutWithoutMeasurement", "n", "getPrefetchingEnabled$foundation", "setPrefetchingEnabled$foundation", "(Z)V", "prefetchingEnabled", "indexToPrefetch", "Lx2/k1$b;", "p", "Lx2/k1$b;", "currentPrefetchHandle", "wasPrefetchingForward", "Lz3/i2;", "r", "pagerLayoutInfoState", "Ll6/e;", "Ll6/e;", "C", "()Ll6/e;", "o0", "(Ll6/e;)V", "density", "t", i.f21753n, "setLatestPageSizeWithSpacing$foundation", "(I)V", "latestPageSizeWithSpacing", "Lr2/m;", "Lr2/m;", "()Lr2/m;", "internalInteractionSource", "Lz3/g2;", "V", "q0", "programmaticScrollTargetPage", "Y", "s0", "settledPageState", "x", "Lz3/t5;", "getSettledPage", "settledPage", "y", "getTargetPage", "Lx2/k1;", "z", "Lx2/k1;", "U", "()Lx2/k1;", "prefetchState", "y2/h1$d", "A", "Ly2/h1$d;", "pagerCacheWindow", "y2/h1$a", "B", "Ly2/h1$a;", "_scrollIndicatorState", "Ly2/s;", "Ly2/s;", "()Ly2/s;", "cacheWindowLogic", "Lx2/q;", "Lx2/q;", "()Lx2/q;", "beyondBoundsInfo", "Lx2/e;", "Lx2/e;", "()Lx2/e;", "awaitLayoutModifier", "Ll5/x1;", "W", "()Ll5/x1;", "r0", "(Ll5/x1;)V", "remeasurement", "Ll5/y1;", "G", "Ll5/y1;", "X", "()Ll5/y1;", "remeasurementModifier", "Ll6/c;", "getPremeasureConstraints-msEJaDk$foundation", "p0", "premeasureConstraints", "Lx2/j1;", "Lx2/j1;", "R", "()Lx2/j1;", "pinnedPages", "Lx2/r2;", m20.a.f49005b, "()Lz3/i2;", "placementScopeInvalidator", "K", "measurementScopeInvalidator", "n0", "canScrollForward", "M", "m0", "canScrollBackward", "N", "isLastScrollForwardState", "O", "isLastScrollBackwardState", "pageCount", "()Ly2/f0;", "layoutInfo", "Q", "pageSpacing", "pageSize", i.f21752m, "pageSizeWithSpacing", "T", "()F", "positionThresholdFraction", "Lf40/g;", "()Lf40/g;", "getNearestRange$foundation$delegate", "(Ly2/h1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "lastScrolledForward", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3745h1 implements InterfaceC2607u2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final d pagerCacheWindow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final a _scrollIndicatorState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final C3772s cacheWindowLogic;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final C3682q beyondBoundsInfo;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final C3632e awaitLayoutModifier;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final InterfaceC3848i2 remeasurement;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final InterfaceC2465y1 remeasurementModifier;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private long premeasureConstraints;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final C3656j1 pinnedPages;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final InterfaceC3848i2<j0> placementScopeInvalidator;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final InterfaceC3848i2<j0> measurementScopeInvalidator;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final InterfaceC3848i2 canScrollForward;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final InterfaceC3848i2 canScrollBackward;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isLastScrollForwardState;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isLastScrollBackwardState;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C3775t0 approachLayoutInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 upDownDifference;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C3781w0 scrollPosition;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int firstVisiblePage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int firstVisiblePageOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long maxScrollOffset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long minScrollOffset;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2607u2 scrollableState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int layoutWithMeasurement;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int layoutWithoutMeasurement;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int indexToPrefetch;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private C3660k1.b currentPrefetchHandle;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean wasPrefetchingForward;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3848i2<C3775t0> pagerLayoutInfoState;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int latestPageSizeWithSpacing;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final m internalInteractionSource;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 programmaticScrollTargetPage;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 settledPageState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 settledPage;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 targetPage;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final C3660k1 prefetchState;

    /* JADX INFO: renamed from: y2.h1$a */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"y2/h1$a", "", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        a() {
        }
    }

    /* JADX INFO: renamed from: y2.h1$b */
    /* JADX INFO: compiled from: PagerState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {663, 670}, m = "animateScrollToPage", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f88678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f88679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f88680d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f88682f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f88680d = obj;
            this.f88682f |= Integer.MIN_VALUE;
            return AbstractC3745h1.this.o(0, 0.0f, null, this);
        }
    }

    /* JADX INFO: renamed from: y2.h1$c */
    /* JADX INFO: compiled from: PagerState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", l = {672}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f88684b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f88686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f88687e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ k<Float> f88688f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i11, float f11, k<Float> kVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f88686d = i11;
            this.f88687e = f11;
            this.f88688f = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(AbstractC3745h1 abstractC3745h1, InterfaceC2541f2 interfaceC2541f2, int i11) {
            abstractC3745h1.y0(interfaceC2541f2, i11);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = AbstractC3745h1.this.new c(this.f88686d, this.f88687e, this.f88688f, continuation);
            cVar.f88684b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f88683a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3676o1 interfaceC3676o1A = C3785y0.a(AbstractC3745h1.this, (InterfaceC2541f2) this.f88684b);
                int i12 = this.f88686d;
                float f11 = this.f88687e;
                k<Float> kVar = this.f88688f;
                final AbstractC3745h1 abstractC3745h1 = AbstractC3745h1.this;
                p pVar = new p() { // from class: y2.i1
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return AbstractC3745h1.c.m(abstractC3745h1, (InterfaceC2541f2) obj2, ((Integer) obj3).intValue());
                    }
                };
                this.f88683a = 1;
                if (C3757l1.f(interfaceC3676o1A, i12, f11, kVar, pVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((c) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: y2.h1$d */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"y2/h1$d", "Lx2/x;", "Ll6/e;", "", "viewport", "a", "(Ll6/e;I)I", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements InterfaceC3710x {
        d() {
        }

        @Override // kotlin.InterfaceC3710x
        public int a(l6.e eVar, int i11) {
            return AbstractC3745h1.this.getLatestPageSizeWithSpacing();
        }

        @Override // kotlin.InterfaceC3710x
        public int b(l6.e eVar, int i11) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: y2.h1$e */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"y2/h1$e", "Ll5/y1;", "Ll5/x1;", "remeasurement", "Ll30/j0;", "j", "(Ll5/x1;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC2465y1 {
        e() {
        }

        @Override // kotlin.InterfaceC2465y1
        public void j(InterfaceC2462x1 remeasurement) {
            AbstractC3745h1.this.r0(remeasurement);
        }
    }

    /* JADX INFO: renamed from: y2.h1$f */
    /* JADX INFO: compiled from: PagerState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", l = {634}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88691a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return AbstractC3745h1.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f88691a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = AbstractC3745h1.this;
                this.f88691a = 1;
                if (C2526c2.e(abstractC3745h1, null, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: y2.h1$g */
    /* JADX INFO: compiled from: PagerState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", l = {691, 696}, m = "scroll$suspendImpl", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f88693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f88694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f88695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f88696d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f88698f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f88696d = obj;
            this.f88698f |= Integer.MIN_VALUE;
            return AbstractC3745h1.i0(AbstractC3745h1.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: y2.h1$h */
    /* JADX INFO: compiled from: PagerState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", l = {551}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f88699a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f88701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f88702d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f11, int i11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f88701c = f11;
            this.f88702d = i11;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((h) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return AbstractC3745h1.this.new h(this.f88701c, this.f88702d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f88699a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = AbstractC3745h1.this;
                this.f88699a = 1;
                if (abstractC3745h1.s(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            float f11 = this.f88701c;
            double d11 = f11;
            boolean z11 = false;
            if (-0.5d <= d11 && d11 <= 0.5d) {
                z11 = true;
            }
            if (!z11) {
                s2.e.a("pageOffsetFraction " + f11 + " is not within the range -0.5 to 0.5");
            }
            AbstractC3745h1.this.v0(AbstractC3745h1.this.w(this.f88702d), this.f88701c, true);
            return j0.f45804a;
        }
    }

    public AbstractC3745h1() {
        this(0, 0.0f, null, 7, null);
    }

    private final int V() {
        return this.programmaticScrollTargetPage.g();
    }

    private final int Y() {
        return this.settledPageState.g();
    }

    private final boolean a0(float scrollDelta) {
        if (I().getOrientation() == EnumC2622y1.Vertical) {
            if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (Z() & 4294967295L)))) {
                return true;
            }
        } else if (Math.signum(scrollDelta) == Math.signum(-Float.intBitsToFloat((int) (Z() >> 32)))) {
            return true;
        }
        return b0();
    }

    private final void d0(float delta, InterfaceC3738f0 info) {
        C3660k1.b bVar;
        C3660k1.b bVar2;
        C3660k1.b bVar3;
        if (this.prefetchingEnabled && !info.k().isEmpty()) {
            boolean z11 = delta > 0.0f;
            int iU = u(z11, info);
            if (iU < 0 || iU >= N()) {
                return;
            }
            if (iU != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z11 && (bVar3 = this.currentPrefetchHandle) != null) {
                    bVar3.cancel();
                }
                this.wasPrefetchingForward = z11;
                this.indexToPrefetch = iU;
                this.currentPrefetchHandle = C3660k1.h(this.prefetchState, iU, this.premeasureConstraints, null, 4, null);
            }
            if (z11) {
                if ((((InterfaceC3761n) u.E0(info.k())).getOffset() + (info.getPageSize() + info.getPageSpacing())) - info.getViewportEndOffset() >= delta || (bVar2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                bVar2.a();
                return;
            }
            if (info.getViewportStartOffset() - ((InterfaceC3761n) u.s0(info.k())).getOffset() >= (-delta) || (bVar = this.currentPrefetchHandle) == null) {
                return;
            }
            bVar.a();
        }
    }

    private final float e0(float delta) {
        C3775t0 c3775t0;
        long jA = C3783x0.a(this);
        float f11 = this.accumulator + delta;
        long jG = b40.a.g(f11);
        this.accumulator = f11 - jG;
        if (Math.abs(delta) < 1.0E-4f) {
            return delta;
        }
        long j11 = jA + jG;
        long jP = f40.k.p(j11, this.minScrollOffset, this.maxScrollOffset);
        boolean z11 = j11 != jP;
        long j12 = jP - jA;
        float f12 = j12;
        this.previousPassDelta = f12;
        if (Math.abs(j12) != 0) {
            this.isLastScrollForwardState.setValue(Boolean.valueOf(f12 > 0.0f));
            this.isLastScrollBackwardState.setValue(Boolean.valueOf(f12 < 0.0f));
        }
        int i11 = (int) j12;
        int i12 = -i11;
        C3775t0 c3775t0R = this.pagerLayoutInfoState.getValue().r(i12);
        if (c3775t0R != null && (c3775t0 = this.approachLayoutInfo) != null) {
            C3775t0 c3775t0R2 = c3775t0 != null ? c3775t0.r(i12) : null;
            if (c3775t0R2 != null) {
                this.approachLayoutInfo = c3775t0R2;
            } else {
                c3775t0R = null;
            }
        }
        if (c3775t0R != null) {
            q(c3775t0R, this.hasLookaheadOccurred, true);
            C3689r2.d(this.placementScopeInvalidator);
            this.layoutWithoutMeasurement++;
        } else {
            this.scrollPosition.a(i11);
            InterfaceC2462x1 interfaceC2462x1W = W();
            if (interfaceC2462x1W != null) {
                interfaceC2462x1W.h();
            }
            this.layoutWithMeasurement++;
        }
        return (z11 ? Long.valueOf(j12) : Float.valueOf(delta)).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f0(AbstractC3745h1 abstractC3745h1, InterfaceC3685q2 interfaceC3685q2) {
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            interfaceC3685q2.a(abstractC3745h1.firstVisiblePage);
            j0 j0Var = j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
            return j0.f45804a;
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    public static /* synthetic */ void h0(AbstractC3745h1 abstractC3745h1, int i11, float f11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i12 & 2) != 0) {
            f11 = 0.0f;
        }
        abstractC3745h1.g0(i11, f11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.d(r6, r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object i0(kotlin.AbstractC3745h1 r5, n2.b2 r6, z30.p<? super kotlin.InterfaceC2541f2, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
        /*
            boolean r0 = r8 instanceof kotlin.AbstractC3745h1.g
            if (r0 == 0) goto L13
            r0 = r8
            y2.h1$g r0 = (kotlin.AbstractC3745h1.g) r0
            int r1 = r0.f88698f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f88698f = r1
            goto L18
        L13:
            y2.h1$g r0 = new y2.h1$g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f88696d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f88698f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f88693a
            y2.h1 r5 = (kotlin.AbstractC3745h1) r5
            l30.v.b(r8)
            goto L7b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.f88695c
            r7 = r5
            z30.p r7 = (z30.p) r7
            java.lang.Object r5 = r0.f88694b
            r6 = r5
            n2.b2 r6 = (n2.b2) r6
            java.lang.Object r5 = r0.f88693a
            y2.h1 r5 = (kotlin.AbstractC3745h1) r5
            l30.v.b(r8)
            goto L5c
        L4a:
            l30.v.b(r8)
            r0.f88693a = r5
            r0.f88694b = r6
            r0.f88695c = r7
            r0.f88698f = r4
            java.lang.Object r8 = r5.s(r0)
            if (r8 != r1) goto L5c
            goto L7a
        L5c:
            boolean r8 = r5.b()
            if (r8 != 0) goto L69
            int r8 = r5.A()
            r5.s0(r8)
        L69:
            p2.u2 r8 = r5.scrollableState
            r0.f88693a = r5
            r2 = 0
            r0.f88694b = r2
            r0.f88695c = r2
            r0.f88698f = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r6 = -1
            r5.q0(r6)
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC3745h1.i0(y2.h1, n2.b2, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object k0(AbstractC3745h1 abstractC3745h1, int i11, float f11, Continuation continuation, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i12 & 2) != 0) {
            f11 = 0.0f;
        }
        return abstractC3745h1.j0(i11, f11, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l0(AbstractC3745h1 abstractC3745h1, float f11) {
        return abstractC3745h1.e0(f11);
    }

    private final void m0(boolean z11) {
        this.canScrollBackward.setValue(Boolean.valueOf(z11));
    }

    private final void n0(boolean z11) {
        this.canScrollForward.setValue(Boolean.valueOf(z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object p(AbstractC3745h1 abstractC3745h1, int i11, float f11, k kVar, Continuation continuation, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i12 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i12 & 4) != 0) {
            kVar = i2.l.j(0.0f, 0.0f, null, 7, null);
        }
        return abstractC3745h1.o(i11, f11, kVar, continuation);
    }

    private final void q0(int i11) {
        this.programmaticScrollTargetPage.k(i11);
    }

    public static /* synthetic */ void r(AbstractC3745h1 abstractC3745h1, C3775t0 c3775t0, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        abstractC3745h1.q(c3775t0, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(InterfaceC2462x1 interfaceC2462x1) {
        this.remeasurement.setValue(interfaceC2462x1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(Continuation<? super j0> continuation) {
        if (this.pagerLayoutInfoState.getValue() != C3757l1.m()) {
            return j0.f45804a;
        }
        Object objW = this.awaitLayoutModifier.w(continuation);
        return objW == q30.b.f() ? objW : j0.f45804a;
    }

    private final void s0(int i11) {
        this.settledPageState.k(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.N();
    }

    private final int u(boolean forward, InterfaceC3738f0 info) {
        if (!forward) {
            return (((InterfaceC3761n) u.s0(info.k())).getIndex() - info.getBeyondViewportPageCount()) - 1;
        }
        int beyondViewportPageCount = info.getBeyondViewportPageCount() + 1;
        if (beyondViewportPageCount < 0) {
            return Integer.MAX_VALUE;
        }
        return ((InterfaceC3761n) u.E0(info.k())).getIndex() + beyondViewportPageCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u0(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.b() ? abstractC3745h1.Y() : abstractC3745h1.A();
    }

    private final void v(InterfaceC3738f0 info) {
        if (this.indexToPrefetch == -1 || info.k().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != u(this.wasPrefetchingForward, info)) {
            this.indexToPrefetch = -1;
            C3660k1.b bVar = this.currentPrefetchHandle;
            if (bVar != null) {
                bVar.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w(int i11) {
        if (N() > 0) {
            return f40.k.n(i11, 0, N() - 1);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int w0(AbstractC3745h1 abstractC3745h1) {
        return abstractC3745h1.w(!abstractC3745h1.b() ? abstractC3745h1.A() : abstractC3745h1.V() != -1 ? abstractC3745h1.V() : Math.abs(abstractC3745h1.B()) >= Math.abs(abstractC3745h1.T()) ? abstractC3745h1.G() ? abstractC3745h1.firstVisiblePage + 1 : abstractC3745h1.firstVisiblePage : abstractC3745h1.A());
    }

    private final void x0(C3775t0 result) {
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (!this.prefetchingEnabled) {
                companion.l(gVarD, gVarE, lVarG);
                return;
            }
            if (result.getBeyondViewportPageCount() >= N()) {
                companion.l(gVarD, gVarE, lVarG);
                return;
            }
            if (Math.abs(this.previousPassDelta) <= 0.5f) {
                companion.l(gVarD, gVarE, lVarG);
                return;
            }
            if (!a0(this.previousPassDelta)) {
                companion.l(gVarD, gVarE, lVarG);
                return;
            }
            if (q0.isCacheWindowForPagerEnabled) {
                this.cacheWindowLogic.y(this.previousPassDelta, result);
            } else {
                d0(this.previousPassDelta, result);
            }
            j0 j0Var = j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    public final int A() {
        return this.scrollPosition.b();
    }

    public final float B() {
        return this.scrollPosition.c();
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final int getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getFirstVisiblePageOffset() {
        return this.firstVisiblePageOffset;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public boolean G() {
        return this.isLastScrollForwardState.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final int getLatestPageSizeWithSpacing() {
        return this.latestPageSizeWithSpacing;
    }

    public final InterfaceC3738f0 I() {
        return this.pagerLayoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final long getMaxScrollOffset() {
        return this.maxScrollOffset;
    }

    public final InterfaceC3848i2<j0> K() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final long getMinScrollOffset() {
        return this.minScrollOffset;
    }

    public final f40.g M() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    public abstract int N();

    public final int O() {
        return this.pagerLayoutInfoState.getValue().getPageSize();
    }

    public final int P() {
        return O() + Q();
    }

    public final int Q() {
        return this.pagerLayoutInfoState.getValue().getPageSpacing();
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final C3656j1 getPinnedPages() {
        return this.pinnedPages;
    }

    public final InterfaceC3848i2<j0> S() {
        return this.placementScopeInvalidator;
    }

    public final float T() {
        return Math.min(this.density.O1(C3757l1.l()), O() / 2.0f) / O();
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final C3660k1 getPrefetchState() {
        return this.prefetchState;
    }

    public final InterfaceC2462x1 W() {
        return (InterfaceC2462x1) this.remeasurement.getValue();
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final InterfaceC2465y1 getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long Z() {
        return ((u4.e) this.upDownDifference.getValue()).getPackedValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean b() {
        return this.scrollableState.b();
    }

    public final boolean b0() {
        return ((int) Float.intBitsToFloat((int) (Z() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (Z() & 4294967295L))) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC2607u2
    public final boolean c() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    public final int c0(C3753k0 itemProvider, int currentPage) {
        return this.scrollPosition.e(itemProvider, currentPage);
    }

    @Override // kotlin.InterfaceC2607u2
    public Object d(b2 b2Var, p<? super InterfaceC2541f2, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        return i0(this, b2Var, pVar, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC2607u2
    public final boolean e() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public float f(float delta) {
        return this.scrollableState.f(delta);
    }

    public final void g0(int page, float pageOffsetFraction) {
        if (b()) {
            f70.k.d(this.pagerLayoutInfoState.getValue().getCoroutineScope(), null, null, new f(null), 3, null);
        }
        v0(page, pageOffsetFraction, false);
    }

    public final Object j0(int i11, float f11, Continuation<? super j0> continuation) {
        Object objA = InterfaceC2607u2.a(this, null, new h(f11, i11, null), continuation, 1, null);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (kotlin.InterfaceC2607u2.a(r11, null, r3, r4, 1, null) == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(int r12, float r13, i2.k<java.lang.Float> r14, kotlin.coroutines.Continuation<? super l30.j0> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof kotlin.AbstractC3745h1.b
            if (r0 == 0) goto L14
            r0 = r15
            y2.h1$b r0 = (kotlin.AbstractC3745h1.b) r0
            int r1 = r0.f88682f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f88682f = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            y2.h1$b r0 = new y2.h1$b
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r4.f88680d
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f88682f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L44
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            l30.v.b(r15)
            goto Lbc
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            float r13 = r4.f88678b
            int r12 = r4.f88677a
            java.lang.Object r14 = r4.f88679c
            i2.k r14 = (i2.k) r14
            l30.v.b(r15)
        L42:
            r9 = r14
            goto L6e
        L44:
            l30.v.b(r15)
            int r15 = r11.A()
            if (r12 != r15) goto L56
            float r15 = r11.B()
            int r15 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r15 != 0) goto L56
            goto L5c
        L56:
            int r15 = r11.N()
            if (r15 != 0) goto L5f
        L5c:
            l30.j0 r12 = l30.j0.f45804a
            return r12
        L5f:
            r4.f88679c = r14
            r4.f88677a = r12
            r4.f88678b = r13
            r4.f88682f = r3
            java.lang.Object r15 = r11.s(r4)
            if (r15 != r0) goto L42
            goto Lbb
        L6e:
            double r14 = (double) r13
            r5 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r1 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            r5 = 0
            if (r1 > 0) goto L7d
            r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 > 0) goto L7d
            goto L7e
        L7d:
            r3 = r5
        L7e:
            if (r3 != 0) goto L99
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "pageOffsetFraction "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r15 = " is not within the range -0.5 to 0.5"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            s2.e.a(r14)
        L99:
            int r7 = r11.w(r12)
            int r12 = r11.P()
            float r12 = (float) r12
            float r8 = r13 * r12
            y2.h1$c r3 = new y2.h1$c
            r10 = 0
            r6 = r11
            r5 = r3
            r5.<init>(r7, r8, r9, r10)
            r12 = 0
            r4.f88679c = r12
            r4.f88682f = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r11
            java.lang.Object r12 = kotlin.InterfaceC2607u2.a(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            l30.j0 r12 = l30.j0.f45804a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC3745h1.o(int, float, i2.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void o0(l6.e eVar) {
        this.density = eVar;
    }

    public final void p0(long j11) {
        this.premeasureConstraints = j11;
    }

    public final void q(C3775t0 result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        this.prefetchState.j(result.k().size());
        this.latestPageSizeWithSpacing = result.getPageSize() + result.getPageSpacing();
        if (!isLookingAhead && this.hasLookaheadOccurred) {
            this.approachLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadOccurred = true;
        }
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.j(result.getCurrentPageOffsetFraction());
        } else {
            this.scrollPosition.k(result);
            if (!q0.isCacheWindowForPagerEnabled) {
                v(result);
            } else if (this.prefetchingEnabled) {
                this.cacheWindowLogic.z(result);
            }
        }
        this.pagerLayoutInfoState.setValue(result);
        n0(result.getCanScrollForward());
        m0(result.s());
        C3758m firstVisiblePage = result.getFirstVisiblePage();
        if (firstVisiblePage != null) {
            this.firstVisiblePage = firstVisiblePage.getIndex();
        }
        this.firstVisiblePageOffset = result.getFirstVisiblePageScrollOffset();
        x0(result);
        this.maxScrollOffset = C3757l1.j(result, N());
        this.minScrollOffset = f40.k.k(C3757l1.k(result, N()), this.maxScrollOffset);
    }

    public final void t0(long j11) {
        this.upDownDifference.setValue(u4.e.d(j11));
    }

    public final void v0(int page, float offsetFraction, boolean forceRemeasure) {
        if (this.scrollPosition.b() != page || this.scrollPosition.c() != offsetFraction) {
            this.cacheWindowLogic.t();
        }
        this.scrollPosition.f(page, offsetFraction);
        if (!forceRemeasure) {
            C3689r2.d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC2462x1 interfaceC2462x1W = W();
        if (interfaceC2462x1W != null) {
            interfaceC2462x1W.h();
        }
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final C3632e getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final C3682q getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    public final void y0(InterfaceC2541f2 interfaceC2541f2, int i11) {
        q0(w(i11));
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final C3772s getCacheWindowLogic() {
        return this.cacheWindowLogic;
    }

    public AbstractC3745h1(int i11, float f11, InterfaceC3717y2 interfaceC3717y2) {
        double d11 = f11;
        boolean z11 = false;
        if (-0.5d <= d11 && d11 <= 0.5d) {
            z11 = true;
        }
        if (!z11) {
            s2.e.a("currentPageOffsetFraction " + f11 + " is not within the range -0.5 to 0.5");
        }
        this.upDownDifference = C3886n5.e(u4.e.d(u4.e.INSTANCE.c()), null, 2, null);
        C3781w0 c3781w0 = new C3781w0(i11, f11, this);
        this.scrollPosition = c3781w0;
        this.firstVisiblePage = i11;
        this.maxScrollOffset = Long.MAX_VALUE;
        this.scrollableState = C2615w2.b(new l() { // from class: y2.c1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Float.valueOf(AbstractC3745h1.l0(this.f88612a, ((Float) obj).floatValue()));
            }
        });
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = C3837g5.i(C3757l1.m(), C3837g5.k());
        this.density = C3757l1.f88737b;
        this.internalInteractionSource = r2.l.a();
        this.programmaticScrollTargetPage = C3941v4.a(-1);
        this.settledPageState = C3941v4.a(i11);
        this.settledPage = C3837g5.d(C3837g5.r(), new z30.a() { // from class: y2.d1
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(AbstractC3745h1.u0(this.f88616a));
            }
        });
        this.targetPage = C3837g5.d(C3837g5.r(), new z30.a() { // from class: y2.e1
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(AbstractC3745h1.w0(this.f88621a));
            }
        });
        C3660k1 c3660k1 = new C3660k1(interfaceC3717y2, new l() { // from class: y2.f1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return AbstractC3745h1.f0(this.f88623a, (InterfaceC3685q2) obj);
            }
        });
        this.prefetchState = c3660k1;
        d dVar = new d();
        this.pagerCacheWindow = dVar;
        this._scrollIndicatorState = new a();
        this.cacheWindowLogic = new C3772s(dVar, c3660k1, new z30.a() { // from class: y2.g1
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(AbstractC3745h1.t(this.f88625a));
            }
        });
        this.beyondBoundsInfo = new C3682q();
        this.awaitLayoutModifier = new C3632e();
        this.remeasurement = C3886n5.e(null, null, 2, null);
        this.remeasurementModifier = new e();
        this.premeasureConstraints = l6.d.b(0, 0, 0, 0, 15, null);
        this.pinnedPages = new C3656j1();
        c3781w0.getNearestRangeState();
        this.placementScopeInvalidator = C3689r2.c(null, 1, null);
        this.measurementScopeInvalidator = C3689r2.c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C3886n5.e(bool, null, 2, null);
        this.canScrollBackward = C3886n5.e(bool, null, 2, null);
        this.isLastScrollForwardState = C3886n5.e(bool, null, 2, null);
        this.isLastScrollBackwardState = C3886n5.e(bool, null, 2, null);
    }

    public /* synthetic */ AbstractC3745h1(int i11, float f11, InterfaceC3717y2 interfaceC3717y2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? 0.0f : f11, (i12 & 4) != 0 ? null : interfaceC3717y2);
    }

    public AbstractC3745h1(int i11, float f11) {
        this(i11, f11, null);
    }
}
