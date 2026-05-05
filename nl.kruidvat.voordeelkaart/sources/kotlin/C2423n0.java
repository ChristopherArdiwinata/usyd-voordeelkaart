package kotlin;

import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.platform.y2;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f2.g1;
import f2.i0;
import f2.k0;
import f2.t;
import f2.t0;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3818e0;
import kotlin.C2409j2;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.InterfaceC2417l2;
import kotlin.InterfaceC3792a3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3857j4;
import kotlin.InterfaceC3880n;
import kotlin.InterfaceC3885n4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3953x2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.s;
import l6.u;
import n5.d1;
import n5.h2;
import n5.i2;
import n5.j0;
import n5.j2;
import n5.n0;
import n5.o1;
import n5.u0;
import n5.w0;
import o4.m;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: l5.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0003ZbDB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u0004\u0018\u00010\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u000e*\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010$J/\u0010*\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u00020\u000e*\u00020\u00122\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u000e*\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020\u000e*\u00020\u00122\u0006\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010.J-\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010$J\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010$J\u000f\u0010D\u001a\u00020\u000eH\u0016¢\u0006\u0004\bD\u0010$J+\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bE\u0010AJ\u0015\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u0018¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u0010$J'\u0010P\u001a\u00020O2\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0J¢\u0006\u0004\bP\u0010QJ%\u0010R\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bR\u0010SJ%\u0010U\u001a\u00020T2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u000e¢\u0006\u0004\bW\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010XR$\u0010`\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010IR\u0016\u0010k\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010IR \u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\"\u0010p\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010nR\u0018\u0010t\u001a\u00060qR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u00060uR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010z\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010nR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\"\u0010\u007f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u0002030l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010nR \u0010\u0083\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0085\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010IR\u0018\u0010\u0087\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010IR\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008f\u0001"}, d2 = {"Ll5/n0;", "Lz3/n;", "Ln5/j0;", "root", "Ll5/l2;", "slotReusePolicy", "<init>", "(Ln5/j0;Ll5/l2;)V", "node", "", "slotId", "", "pausable", "Lkotlin/Function0;", "Ll30/j0;", "content", "U", "(Ln5/j0;Ljava/lang/Object;ZLz30/p;)V", "Ll5/n0$b;", "nodeState", "V", "(Ln5/j0;Ll5/n0$b;Z)V", "", "foldedChildren", "", "index", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/util/List;I)Ljava/lang/Object;", "Ln5/o1;", "executor", "A", "(Ll5/n0$b;Ln5/o1;)V", "deactivate", "J", "(Z)V", "B", "()V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ln5/j0;)V", "W", "(Ljava/lang/Object;)Ln5/j0;", "E", "N", "(Ljava/lang/Object;Lz30/p;Z)V", "forceDeactivate", "Q", "(Ll5/n0$b;Z)V", "w", "(Ll5/n0$b;)V", m20.a.f49006c, "(Ljava/lang/Object;)V", "Ll5/j2$b;", "z", "(Ljava/lang/Object;)Ll5/j2$b;", "y", "(I)Ln5/j0;", "from", "to", "count", "K", "(III)V", "shouldComplete", "t", "Ll5/u0;", "v", "(Ljava/lang/Object;Lz30/p;)Ljava/util/List;", "l", "g", "a", "T", "startIndex", "C", "(I)V", "I", "Lkotlin/Function2;", "Ll5/k2;", "Ll6/c;", "Ll5/w0;", "block", "Ll5/v0;", "x", "(Lz30/p;)Ll5/v0;", "M", "(Ljava/lang/Object;Lz30/p;)Ll5/j2$b;", "Ll5/j2$a;", "O", "(Ljava/lang/Object;Lz30/p;)Ll5/j2$a;", "F", "Ln5/j0;", "Lz3/e0;", "b", "Lz3/e0;", "getCompositionContext", "()Lz3/e0;", "R", "(Lz3/e0;)V", "compositionContext", "value", "c", "Ll5/l2;", "getSlotReusePolicy", "()Ll5/l2;", m20.a.f49005b, "(Ll5/l2;)V", "d", "currentIndex", "e", "currentApproachIndex", "Lf2/t0;", "f", "Lf2/t0;", "nodeToNodeState", "slotIdToNode", "Ll5/n0$c;", "h", "Ll5/n0$c;", "scope", "Ll5/n0$a;", "i", "Ll5/n0$a;", "approachMeasureScope", "j", "precomposeMap", "Ll5/l2$a;", "k", "Ll5/l2$a;", "reusableSlotIdsSet", "approachPrecomposeSlotHandleMap", "Lb4/c;", "m", "Lb4/c;", "slotIdsOfCompositionsNeededInApproach", "n", "reusableCount", "o", "precomposedCount", "", "p", "Ljava/lang/String;", "NoIntrinsicsMessage", "G", "()Ln5/o1;", "outOfFrameExecutor", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2423n0 implements InterfaceC3880n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC3818e0 compositionContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2417l2 slotReusePolicy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int currentApproachIndex;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int reusableCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int precomposedCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t0<j0, b> nodeToNodeState = g1.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, j0> slotIdToNode = g1.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final c scope = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final a approachMeasureScope = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, j0> precomposeMap = g1.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2417l2.a reusableSlotIdsSet = new InterfaceC2417l2.a(null, 1, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, C2409j2.b> approachPrecomposeSlotHandleMap = g1.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b4.c<Object> slotIdsOfCompositionsNeededInApproach = new b4.c<>(new Object[16], 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: renamed from: l5.n0$a */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJH\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0018\u00010\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b \u0010!J\u0014\u0010#\u001a\u00020\u001f*\u00020\"H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u000e*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010'\u001a\u00020\u000e*\u00020\"H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u001e*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020\u001e*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b+\u0010!J\u0014\u0010,\u001a\u00020\u001e*\u00020\"H\u0097\u0001¢\u0006\u0004\b,\u0010$J\u0014\u0010-\u001a\u00020\"*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b-\u0010.J\u0014\u0010/\u001a\u00020\"*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b/\u0010.J\u0014\u00102\u001a\u000201*\u000200H\u0097\u0001¢\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u000200*\u000201H\u0097\u0001¢\u0006\u0004\b4\u00103R\u0014\u00108\u001a\u0002058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b@\u0010>¨\u0006B"}, d2 = {"Ll5/n0$a;", "Ll5/k2;", "Ll5/x0;", "<init>", "(Ll5/n0;)V", "", "slotId", "Lkotlin/Function0;", "Ll30/j0;", "content", "", "Ll5/u0;", "t0", "(Ljava/lang/Object;Lz30/p;)Ljava/util/List;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/s1$a;", "placementBlock", "Ll5/w0;", "R0", "(IILjava/util/Map;Lz30/l;)Ll5/w0;", "Ll5/c2;", "rulers", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "Ll6/i;", "", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "", "C0", "()Z", "isLookingAhead", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements InterfaceC2413k2, InterfaceC2461x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ c f46027a;

        public a() {
            this.f46027a = C2423n0.this.scope;
        }

        @Override // kotlin.InterfaceC2457w
        public boolean C0() {
            return this.f46027a.C0();
        }

        @Override // l6.e
        public float I1(int i11) {
            return this.f46027a.I1(i11);
        }

        @Override // l6.e
        public float J1(float f11) {
            return this.f46027a.J1(f11);
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1 */
        public float getFontScale() {
            return this.f46027a.getFontScale();
        }

        @Override // l6.e
        public int O0(float f11) {
            return this.f46027a.O0(f11);
        }

        @Override // l6.e
        public float O1(float f11) {
            return this.f46027a.O1(f11);
        }

        @Override // kotlin.InterfaceC2461x0
        public InterfaceC2458w0 R0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
            return this.f46027a.R0(width, height, alignmentLines, placementBlock);
        }

        @Override // l6.e
        public float X0(long j11) {
            return this.f46027a.X0(j11);
        }

        @Override // l6.e
        public int X1(long j11) {
            return this.f46027a.X1(j11);
        }

        @Override // l6.m
        public long a0(float f11) {
            return this.f46027a.a0(f11);
        }

        @Override // l6.e
        public long b0(long j11) {
            return this.f46027a.b0(j11);
        }

        @Override // l6.m
        public float g0(long j11) {
            return this.f46027a.g0(j11);
        }

        @Override // l6.e
        public float getDensity() {
            return this.f46027a.getDensity();
        }

        @Override // kotlin.InterfaceC2457w
        public u getLayoutDirection() {
            return this.f46027a.getLayoutDirection();
        }

        @Override // l6.e
        public long i2(long j11) {
            return this.f46027a.i2(j11);
        }

        @Override // l6.e
        public long p0(float f11) {
            return this.f46027a.p0(f11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.InterfaceC2413k2
        public List<InterfaceC2451u0> t0(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
            j0 j0Var = (j0) C2423n0.this.slotIdToNode.e(slotId);
            return (j0Var == null || C2423n0.this.root.V().indexOf(j0Var) >= C2423n0.this.currentIndex) ? C2423n0.this.v(slotId, content) : j0Var.Q();
        }

        @Override // kotlin.InterfaceC2461x0
        public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, l30.j0> rulers, l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
            return this.f46027a.y0(width, height, alignmentLines, rulers, placementBlock);
        }
    }

    /* JADX INFO: renamed from: l5.n0$c */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ]\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\u0014\u00102\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Ll5/n0$c;", "Ll5/k2;", "<init>", "(Ll5/n0;)V", "", "slotId", "Lkotlin/Function0;", "Ll30/j0;", "content", "", "Ll5/u0;", "t0", "(Ljava/lang/Object;Lz30/p;)Ljava/util/List;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "rulers", "Ll5/s1$a;", "placementBlock", "Ll5/w0;", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "Ll6/u;", "a", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "h", "(Ll6/u;)V", "layoutDirection", "", "b", "F", "getDensity", "()F", "d", "(F)V", "density", "c", "N1", "e", "fontScale", "", "C0", "()Z", "isLookingAhead", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c implements InterfaceC2413k2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private u layoutDirection = u.Rtl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float density;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float fontScale;

        /* JADX INFO: renamed from: l5.n0$c$a */
        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"l5/n0$c$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC2458w0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f46042a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f46043b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map<AbstractC2370a, Integer> f46044c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l<InterfaceC2381c2, l30.j0> f46045d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f46046e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ C2423n0 f46047f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ l<AbstractC2444s1.a, l30.j0> f46048g;

            /* JADX WARN: Multi-variable type inference failed */
            a(int i11, int i12, Map<AbstractC2370a, Integer> map, l<? super InterfaceC2381c2, l30.j0> lVar, c cVar, C2423n0 c2423n0, l<? super AbstractC2444s1.a, l30.j0> lVar2) {
                this.f46042a = i11;
                this.f46043b = i12;
                this.f46044c = map;
                this.f46045d = lVar;
                this.f46046e = cVar;
                this.f46047f = c2423n0;
                this.f46048g = lVar2;
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: b, reason: from getter */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                return this.f46043b;
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: c, reason: from getter */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
                return this.f46042a;
            }

            @Override // kotlin.InterfaceC2458w0
            public Map<AbstractC2370a, Integer> l() {
                return this.f46044c;
            }

            @Override // kotlin.InterfaceC2458w0
            public void m() {
                n5.t0 lookaheadDelegate;
                if (!this.f46046e.C0() || (lookaheadDelegate = this.f46047f.root.a0().getLookaheadDelegate()) == null) {
                    this.f46048g.invoke(this.f46047f.root.a0().getPlacementScope());
                } else {
                    this.f46048g.invoke(lookaheadDelegate.getPlacementScope());
                }
            }

            @Override // kotlin.InterfaceC2458w0
            public l<InterfaceC2381c2, l30.j0> n() {
                return this.f46045d;
            }
        }

        public c() {
        }

        @Override // kotlin.InterfaceC2457w
        public boolean C0() {
            return C2423n0.this.root.j0() == j0.e.LookaheadLayingOut || C2423n0.this.root.j0() == j0.e.LookaheadMeasuring;
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        public void d(float f11) {
            this.density = f11;
        }

        public void e(float f11) {
            this.fontScale = f11;
        }

        @Override // l6.e
        public float getDensity() {
            return this.density;
        }

        @Override // kotlin.InterfaceC2457w
        public u getLayoutDirection() {
            return this.layoutDirection;
        }

        public void h(u uVar) {
            this.layoutDirection = uVar;
        }

        @Override // kotlin.InterfaceC2413k2
        public List<InterfaceC2451u0> t0(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
            return C2423n0.this.T(slotId, content);
        }

        @Override // kotlin.InterfaceC2461x0
        public InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, l30.j0> rulers, l<? super AbstractC2444s1.a, l30.j0> placementBlock) {
            if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
                k5.a.c("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(width, height, alignmentLines, rulers, this, C2423n0.this, placementBlock);
        }
    }

    /* JADX INFO: renamed from: l5.n0$d */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"l5/n0$d", "Ln5/j0$f;", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends j0.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2413k2, l6.c, InterfaceC2458w0> f46050c;

        /* JADX INFO: renamed from: l5.n0$d$a */
        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"l5/n0$d$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC2458w0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ InterfaceC2458w0 f46051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2423n0 f46052b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f46053c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC2458w0 f46054d;

            public a(InterfaceC2458w0 interfaceC2458w0, C2423n0 c2423n0, int i11, InterfaceC2458w0 interfaceC2458w02) {
                this.f46052b = c2423n0;
                this.f46053c = i11;
                this.f46054d = interfaceC2458w02;
                this.f46051a = interfaceC2458w0;
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: b */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                return this.f46051a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: c */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
                return this.f46051a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }

            @Override // kotlin.InterfaceC2458w0
            public Map<AbstractC2370a, Integer> l() {
                return this.f46051a.l();
            }

            @Override // kotlin.InterfaceC2458w0
            public void m() {
                this.f46052b.currentApproachIndex = this.f46053c;
                this.f46054d.m();
                this.f46052b.E();
                C2423n0 c2423n0 = this.f46052b;
                c2423n0.C(c2423n0.currentIndex);
            }

            @Override // kotlin.InterfaceC2458w0
            public l<InterfaceC2381c2, l30.j0> n() {
                return this.f46051a.n();
            }
        }

        /* JADX INFO: renamed from: l5.n0$d$b */
        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"l5/n0$d$b", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements InterfaceC2458w0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ InterfaceC2458w0 f46055a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2423n0 f46056b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f46057c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC2458w0 f46058d;

            public b(InterfaceC2458w0 interfaceC2458w0, C2423n0 c2423n0, int i11, InterfaceC2458w0 interfaceC2458w02) {
                this.f46056b = c2423n0;
                this.f46057c = i11;
                this.f46058d = interfaceC2458w02;
                this.f46055a = interfaceC2458w0;
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: b */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                return this.f46055a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }

            @Override // kotlin.InterfaceC2458w0
            /* JADX INFO: renamed from: c */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
                return this.f46055a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }

            @Override // kotlin.InterfaceC2458w0
            public Map<AbstractC2370a, Integer> l() {
                return this.f46055a.l();
            }

            @Override // kotlin.InterfaceC2458w0
            public void m() {
                this.f46056b.currentIndex = this.f46057c;
                this.f46058d.m();
                if (this.f46056b.root.getLookaheadRoot() == null) {
                    C2423n0 c2423n0 = this.f46056b;
                    c2423n0.C(c2423n0.currentIndex);
                }
            }

            @Override // kotlin.InterfaceC2458w0
            public l<InterfaceC2381c2, l30.j0> n() {
                return this.f46055a.n();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(p<? super InterfaceC2413k2, ? super l6.c, ? extends InterfaceC2458w0> pVar, String str) {
            super(str);
            this.f46050c = pVar;
        }

        @Override // kotlin.InterfaceC2455v0
        public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            C2423n0.this.scope.h(interfaceC2461x0.getLayoutDirection());
            C2423n0.this.scope.d(interfaceC2461x0.getDensity());
            C2423n0.this.scope.e(interfaceC2461x0.getFontScale());
            if (interfaceC2461x0.C0() || C2423n0.this.root.getLookaheadRoot() == null) {
                C2423n0.this.currentIndex = 0;
                InterfaceC2458w0 interfaceC2458w0Invoke = this.f46050c.invoke(C2423n0.this.scope, l6.c.a(j11));
                return new b(interfaceC2458w0Invoke, C2423n0.this, C2423n0.this.currentIndex, interfaceC2458w0Invoke);
            }
            C2423n0.this.currentApproachIndex = 0;
            InterfaceC2458w0 interfaceC2458w0Invoke2 = this.f46050c.invoke(C2423n0.this.approachMeasureScope, l6.c.a(j11));
            return new a(interfaceC2458w0Invoke2, C2423n0.this, C2423n0.this.currentApproachIndex, interfaceC2458w0Invoke2);
        }
    }

    /* JADX INFO: renamed from: l5.n0$f */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"l5/n0$f", "Ll5/j2$b;", "Ll30/j0;", "d", "()V", "", "index", "Ll6/c;", "constraints", "f", "(IJ)V", "", "key", "Lkotlin/Function1;", "Ln5/i2;", "Ln5/h2;", "block", "g", "(Ljava/lang/Object;Lz30/l;)V", "Ll6/s;", "e", "(I)J", "Lf2/k0;", "a", "Lf2/k0;", "getHasPremeasured", "()Lf2/k0;", "hasPremeasured", "c", "()I", "placeablesCount", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements C2409j2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k0 hasPremeasured = t.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f46061c;

        f(Object obj) {
            this.f46061c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.C2409j2.b
        public int c() {
            List<j0> listR;
            j0 j0Var = (j0) C2423n0.this.precomposeMap.e(this.f46061c);
            if (j0Var == null || (listR = j0Var.R()) == null) {
                return 0;
            }
            return listR.size();
        }

        @Override // kotlin.C2409j2.b
        public void d() {
            C2423n0.this.D(this.f46061c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.C2409j2.b
        public long e(int index) {
            j0 j0Var = (j0) C2423n0.this.precomposeMap.e(this.f46061c);
            if (j0Var != null && j0Var.d()) {
                int size = j0Var.R().size();
                if (index < 0 || index >= size) {
                    k5.a.e("Index (" + index + ") is out of bound of [0, " + size + ')');
                }
                if (this.hasPremeasured.a(index)) {
                    return s.c((((long) j0Var.R().get(index).H0()) << 32) | (((long) j0Var.R().get(index).Z()) & 4294967295L));
                }
            }
            return s.INSTANCE.a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.C2409j2.b
        public void f(int index, long constraints) {
            j0 j0Var = (j0) C2423n0.this.precomposeMap.e(this.f46061c);
            if (j0Var == null || !j0Var.d()) {
                return;
            }
            int size = j0Var.R().size();
            if (index < 0 || index >= size) {
                k5.a.e("Index (" + index + ") is out of bound of [0, " + size + ')');
            }
            if (j0Var.F()) {
                k5.a.a("Pre-measure called on node that is not placed");
            }
            j0 j0Var2 = C2423n0.this.root;
            j0Var2.ignoreRemeasureRequests = true;
            n0.b(j0Var).C(j0Var.R().get(index), constraints);
            l30.j0 j0Var3 = l30.j0.f45804a;
            j0Var2.ignoreRemeasureRequests = false;
            this.hasPremeasured.g(index);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.C2409j2.b
        public void g(Object key, l<? super i2, ? extends h2> block) {
            d1 nodes;
            m.c head;
            j0 j0Var = (j0) C2423n0.this.precomposeMap.e(this.f46061c);
            if (j0Var == null || (nodes = j0Var.getNodes()) == null || (head = nodes.getHead()) == null) {
                return;
            }
            j2.e(head, key, block);
        }
    }

    /* JADX INFO: renamed from: l5.n0$g */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f46062b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b bVar) {
            super(0);
            this.f46062b = bVar;
        }

        public final void a() {
            InterfaceC3857j4 composition;
            if (this.f46062b.a() || (composition = this.f46062b.getComposition()) == null) {
                return;
            }
            composition.deactivate();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: l5.n0$i */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"l5/n0$i", "", "Ll30/j0;", "cancel", "()V", "Lz3/n4;", "shouldPause", "", "b", "(Lz3/n4;)Z", "Ll5/j2$b;", "apply", "()Ll5/j2$b;", "Ll5/n0$b;", "c", "()Ll5/n0$b;", "nodeState", "a", "()Z", "isComplete", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements C2409j2.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f46067b;

        i(Object obj) {
            this.f46067b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final b c() {
            j0 j0Var = (j0) C2423n0.this.precomposeMap.e(this.f46067b);
            if (j0Var != null) {
                return (b) C2423n0.this.nodeToNodeState.e(j0Var);
            }
            return null;
        }

        @Override // kotlin.C2409j2.a
        /* JADX INFO: renamed from: a */
        public boolean getIsComplete() {
            InterfaceC3792a3 pausedComposition;
            b bVarC = c();
            if (bVarC == null || (pausedComposition = bVarC.getPausedComposition()) == null) {
                return true;
            }
            return pausedComposition.a();
        }

        @Override // kotlin.C2409j2.a
        public C2409j2.b apply() {
            b bVarC = c();
            if (bVarC != null) {
                C2423n0.this.t(bVarC, false);
            }
            return C2423n0.this.z(this.f46067b);
        }

        @Override // kotlin.C2409j2.a
        public boolean b(InterfaceC3885n4 shouldPause) {
            b bVarC = c();
            InterfaceC3792a3 pausedComposition = bVarC != null ? bVarC.getPausedComposition() : null;
            if (pausedComposition == null || pausedComposition.a()) {
                return true;
            }
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            C2423n0 c2423n0 = C2423n0.this;
            Object obj = this.f46067b;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                j0 j0Var = c2423n0.root;
                j0Var.ignoreRemeasureRequests = true;
                try {
                    boolean zB = pausedComposition.b(shouldPause);
                    j0Var.ignoreRemeasureRequests = false;
                    return zB;
                } catch (Throwable th2) {
                    if (bVarC.getOperations() != null) {
                        throw new C2405i2(bVarC.getOperations(), obj, th2);
                    }
                    throw th2;
                }
            } finally {
                companion.l(gVarD, gVarE, lVarG);
            }
        }

        @Override // kotlin.C2409j2.a
        public void cancel() {
            b bVarC = c();
            if ((bVarC != null ? bVarC.getPausedComposition() : null) != null) {
                C2423n0.this.D(this.f46067b);
            }
        }
    }

    /* JADX INFO: renamed from: l5.n0$j */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f46068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, l30.j0> f46069c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(b bVar, p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            super(2);
            this.f46068b = bVar;
            this.f46069c = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1524156494, i11, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:706)");
            }
            boolean zA = this.f46068b.a();
            p<InterfaceC3901q, Integer, l30.j0> pVar = this.f46069c;
            interfaceC3901q.K(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, Boolean.valueOf(zA));
            boolean zB = interfaceC3901q.b(zA);
            if (zA) {
                pVar.invoke(interfaceC3901q, 0);
            } else {
                interfaceC3901q.i(zB);
            }
            interfaceC3901q.C();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    public C2423n0(j0 j0Var, InterfaceC2417l2 interfaceC2417l2) {
        this.root = j0Var;
        this.slotReusePolicy = interfaceC2417l2;
    }

    private final void A(b bVar, o1 o1Var) {
        o1Var.J(new g(bVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void B() {
        /*
            r15 = this;
            n5.j0 r0 = r15.root
            r1 = 1
            n5.j0.v(r0, r1)
            f2.t0<n5.j0, l5.n0$b> r1 = r15.nodeToNodeState
            java.lang.Object[] r2 = r1.values
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L53
            r5 = r4
        L13:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L4e
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L2d:
            if (r10 >= r8) goto L4c
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L48
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            l5.n0$b r11 = (kotlin.C2423n0.b) r11
            z3.j4 r11 = r11.getComposition()
            if (r11 == 0) goto L48
            r11.d()
        L48:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2d
        L4c:
            if (r8 != r9) goto L53
        L4e:
            if (r5 == r3) goto L53
            int r5 = r5 + 1
            goto L13
        L53:
            n5.j0 r1 = r15.root
            r1.z1()
            l30.j0 r1 = l30.j0.f45804a
            n5.j0.v(r0, r4)
            f2.t0<n5.j0, l5.n0$b> r0 = r15.nodeToNodeState
            r0.k()
            f2.t0<java.lang.Object, n5.j0> r0 = r15.slotIdToNode
            r0.k()
            r15.precomposedCount = r4
            r15.reusableCount = r4
            f2.t0<java.lang.Object, n5.j0> r0 = r15.precomposeMap
            r0.k()
            r15.I()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2423n0.B():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(Object slotId) {
        I();
        j0 j0VarU = this.precomposeMap.u(slotId);
        if (j0VarU != null) {
            if (!(this.precomposedCount > 0)) {
                k5.a.c("No pre-composed items to dispose");
            }
            int iIndexOf = this.root.V().indexOf(j0VarU);
            if (!(iIndexOf >= this.root.V().size() - this.precomposedCount)) {
                k5.a.c("Item is not in pre-composed item range");
            }
            this.reusableCount++;
            this.precomposedCount--;
            b bVarE = this.nodeToNodeState.e(j0VarU);
            if (bVarE != null) {
                w(bVarE);
            }
            int size = (this.root.V().size() - this.precomposedCount) - this.reusableCount;
            K(iIndexOf, size, 1);
            C(size);
        }
        if (this.slotIdsOfCompositionsNeededInApproach.i(slotId)) {
            j0.K1(this.root, true, false, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        t0<Object, C2409j2.b> t0Var = this.approachPrecomposeSlotHandleMap;
        long[] jArr = t0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        Object obj = t0Var.keys[i14];
                        C2409j2.b bVar = (C2409j2.b) t0Var.values[i14];
                        int iM = this.slotIdsOfCompositionsNeededInApproach.m(obj);
                        if (iM < 0 || iM >= this.currentApproachIndex) {
                            if (iM >= 0) {
                                this.slotIdsOfCompositionsNeededInApproach.x(iM, C2401h2.f45961b);
                            }
                            if (this.precomposeMap.b(obj)) {
                                bVar.d();
                            }
                            t0Var.v(i14);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final o1 G() {
        return n0.b(this.root).getOutOfFrameExecutor();
    }

    private final Object H(List<j0> foldedChildren, int index) {
        b bVarE = this.nodeToNodeState.e(foldedChildren.get(index));
        kotlin.jvm.internal.s.f(bVarE);
        return bVarE.getSlotId();
    }

    private final void J(boolean deactivate) {
        this.precomposedCount = 0;
        this.precomposeMap.k();
        List<j0> listV = this.root.V();
        int size = listV.size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            for (int i11 = 0; i11 < size; i11++) {
                try {
                    j0 j0Var = listV.get(i11);
                    b bVarE = this.nodeToNodeState.e(j0Var);
                    if (bVarE != null && bVarE.a()) {
                        P(j0Var);
                        Q(bVarE, deactivate);
                        bVarE.r(C2401h2.f45960a);
                    }
                } catch (Throwable th2) {
                    companion.l(gVarD, gVarE, lVarG);
                    throw th2;
                }
            }
            l30.j0 j0Var2 = l30.j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
            this.slotIdToNode.k();
        }
        I();
    }

    private final void K(int from, int to2, int count) {
        j0 j0Var = this.root;
        j0Var.ignoreRemeasureRequests = true;
        this.root.q1(from, to2, count);
        l30.j0 j0Var2 = l30.j0.f45804a;
        j0Var.ignoreRemeasureRequests = false;
    }

    static /* synthetic */ void L(C2423n0 c2423n0, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i13 = 1;
        }
        c2423n0.K(i11, i12, i13);
    }

    private final void N(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content, boolean pausable) {
        if (this.root.d()) {
            I();
            if (this.slotIdToNode.c(slotId)) {
                return;
            }
            this.approachPrecomposeSlotHandleMap.u(slotId);
            t0<Object, j0> t0Var = this.precomposeMap;
            j0 j0VarE = t0Var.e(slotId);
            if (j0VarE == null) {
                j0VarE = W(slotId);
                if (j0VarE != null) {
                    K(this.root.V().indexOf(j0VarE), this.root.V().size(), 1);
                    this.precomposedCount++;
                } else {
                    j0VarE = y(this.root.V().size());
                    this.precomposedCount++;
                }
                t0Var.x(slotId, j0VarE);
            }
            U(j0VarE, slotId, pausable, content);
        }
    }

    private final void P(j0 j0Var) {
        w0 w0VarP0 = j0Var.p0();
        j0.g gVar = j0.g.NotUsed;
        w0VarP0.z2(gVar);
        u0 u0VarM0 = j0Var.m0();
        if (u0VarM0 != null) {
            u0VarM0.A2(gVar);
        }
    }

    private final void Q(b bVar, boolean z11) {
        InterfaceC3857j4 composition;
        if (z11 || !bVar.getComposedWithReusableContentHost()) {
            bVar.k(C3886n5.e(Boolean.FALSE, null, 2, null));
        } else {
            bVar.j(false);
        }
        if (bVar.getPausedComposition() != null) {
            w(bVar);
            return;
        }
        if (z11) {
            InterfaceC3857j4 composition2 = bVar.getComposition();
            if (composition2 != null) {
                composition2.deactivate();
                return;
            }
            return;
        }
        o1 o1VarG = G();
        if (o1VarG != null) {
            A(bVar, o1VarG);
        } else {
            if (bVar.getComposedWithReusableContentHost() || (composition = bVar.getComposition()) == null) {
                return;
            }
            composition.deactivate();
        }
    }

    private final void U(j0 node, Object slotId, boolean pausable, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        t0<j0, b> t0Var = this.nodeToNodeState;
        b bVarE = t0Var.e(node);
        if (bVarE == null) {
            b bVar = new b(slotId, C2410k.f45993a.a(), null, 4, null);
            t0Var.x(node, bVar);
            bVarE = bVar;
        }
        b bVar2 = bVarE;
        boolean z11 = bVar2.d() != content;
        if (bVar2.getPausedComposition() != null) {
            if (z11) {
                w(bVar2);
            } else if (pausable) {
                return;
            } else {
                t(bVar2, true);
            }
        }
        InterfaceC3857j4 composition = bVar2.getComposition();
        boolean zW = composition != null ? composition.w() : true;
        if (z11 || zW || bVar2.getForceRecompose()) {
            bVar2.n(content);
            V(node, bVar2, pausable);
            bVar2.o(false);
        }
    }

    private final void V(j0 node, b nodeState, boolean pausable) {
        if (!(nodeState.getPausedComposition() == null)) {
            k5.a.a("new subcompose call while paused composition is still active");
        }
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            j0 j0Var = this.root;
            j0Var.ignoreRemeasureRequests = true;
            InterfaceC3857j4 composition = nodeState.getComposition();
            AbstractC3818e0 abstractC3818e0 = this.compositionContext;
            if (abstractC3818e0 == null) {
                k5.a.d("parent composition reference not set");
                throw new KotlinNothingValueException();
            }
            if (composition == null || composition.h()) {
                composition = pausable ? y2.a(node, abstractC3818e0) : y2.b(node, abstractC3818e0);
            }
            nodeState.m(composition);
            p<? super InterfaceC3901q, ? super Integer, l30.j0> pVarD = nodeState.d();
            if (G() != null) {
                nodeState.l(false);
            } else {
                nodeState.l(true);
                pVarD = h4.m.c(1524156494, true, new j(nodeState, pVarD));
            }
            if (pausable) {
                kotlin.jvm.internal.s.g(composition, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (nodeState.getForceReuse()) {
                    nodeState.q(((InterfaceC3953x2) composition).k(pVarD));
                } else {
                    nodeState.q(((InterfaceC3953x2) composition).q(pVarD));
                }
            } else if (nodeState.getForceReuse()) {
                composition.i(pVarD);
            } else {
                composition.z(pVarD);
            }
            nodeState.p(false);
            l30.j0 j0Var2 = l30.j0.f45804a;
            j0Var.ignoreRemeasureRequests = false;
            companion.l(gVarD, gVarE, lVarG);
        } catch (Throwable th2) {
            companion.l(gVarD, gVarE, lVarG);
            throw th2;
        }
    }

    private final j0 W(Object slotId) {
        int i11;
        if (this.reusableCount == 0) {
            return null;
        }
        List<j0> listV = this.root.V();
        int size = listV.size() - this.precomposedCount;
        int i12 = size - this.reusableCount;
        int i13 = size - 1;
        int i14 = i13;
        while (true) {
            if (i14 < i12) {
                i11 = -1;
                break;
            }
            if (kotlin.jvm.internal.s.e(H(listV, i14), slotId)) {
                i11 = i14;
                break;
            }
            i14--;
        }
        if (i11 == -1) {
            while (i13 >= i12) {
                b bVarE = this.nodeToNodeState.e(listV.get(i13));
                kotlin.jvm.internal.s.f(bVarE);
                b bVar = bVarE;
                if (bVar.getSlotId() == C2401h2.f45960a || this.slotReusePolicy.b(slotId, bVar.getSlotId())) {
                    bVar.r(slotId);
                    i14 = i13;
                    i11 = i14;
                    break;
                }
                i13--;
            }
            i14 = i13;
        }
        if (i11 == -1) {
            return null;
        }
        if (i14 != i12) {
            K(i14, i12, 1);
        }
        this.reusableCount--;
        j0 j0Var = listV.get(i12);
        b bVarE2 = this.nodeToNodeState.e(j0Var);
        kotlin.jvm.internal.s.f(bVarE2);
        b bVar2 = bVarE2;
        bVar2.k(C3886n5.e(Boolean.TRUE, null, 2, null));
        bVar2.p(true);
        bVar2.o(true);
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(b bVar, boolean z11) {
        InterfaceC3792a3 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                j0 j0Var = this.root;
                j0Var.ignoreRemeasureRequests = true;
                if (z11) {
                    while (!pausedComposition.a()) {
                        try {
                            pausedComposition.b(new InterfaceC3885n4() { // from class: l5.m0
                                @Override // kotlin.InterfaceC3885n4
                                public final boolean a() {
                                    return C2423n0.u();
                                }
                            });
                        } catch (Throwable th2) {
                            i0 operations = bVar.getOperations();
                            if (operations == null) {
                                throw th2;
                            }
                            throw new C2405i2(operations, bVar.getSlotId(), th2);
                        }
                    }
                }
                pausedComposition.apply();
                bVar.q(null);
                l30.j0 j0Var2 = l30.j0.f45804a;
                j0Var.ignoreRemeasureRequests = false;
            } finally {
                companion.l(gVarD, gVarE, lVarG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<InterfaceC2451u0> v(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        if (!(this.slotIdsOfCompositionsNeededInApproach.getSize() >= this.currentApproachIndex)) {
            k5.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        j0 j0VarE = this.slotIdToNode.e(slotId);
        int size = this.slotIdsOfCompositionsNeededInApproach.getSize();
        int i11 = this.currentApproachIndex;
        if (size == i11) {
            this.slotIdsOfCompositionsNeededInApproach.b(slotId);
        } else {
            this.slotIdsOfCompositionsNeededInApproach.x(i11, slotId);
        }
        this.currentApproachIndex++;
        boolean zB = this.precomposeMap.b(slotId);
        if (zB || j0VarE != null) {
            if (!zB && j0VarE != null) {
                K(this.root.V().indexOf(j0VarE), this.root.V().size(), 1);
                this.precomposedCount++;
                this.slotIdToNode.u(slotId);
                this.precomposeMap.x(slotId, j0VarE);
                this.approachPrecomposeSlotHandleMap.x(slotId, z(slotId));
                if (this.root.d()) {
                    I();
                }
            }
            j0 j0VarE2 = this.precomposeMap.e(slotId);
            b bVarE = j0VarE2 != null ? this.nodeToNodeState.e(j0VarE2) : null;
            if (bVarE != null && bVarE.getForceRecompose()) {
                U(j0VarE2, slotId, false, content);
            }
            if ((bVarE != null ? bVarE.getPausedComposition() : null) != null) {
                t(bVarE, true);
            }
        } else {
            this.approachPrecomposeSlotHandleMap.x(slotId, M(slotId, content));
        }
        j0 j0VarE3 = this.precomposeMap.e(slotId);
        if (j0VarE3 != null) {
            List<w0> listW1 = j0VarE3.p0().w1();
            int size2 = listW1.size();
            for (int i12 = 0; i12 < size2; i12++) {
                listW1.get(i12).W1();
            }
            if (listW1 != null) {
                return listW1;
            }
        }
        return kotlin.collections.u.n();
    }

    private final void w(b bVar) {
        InterfaceC3792a3 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            pausedComposition.cancel();
            bVar.q(null);
            InterfaceC3857j4 composition = bVar.getComposition();
            if (composition != null) {
                composition.d();
            }
            bVar.m(null);
        }
    }

    private final j0 y(int index) {
        j0 j0Var = new j0(true, 0, 2, null);
        j0 j0Var2 = this.root;
        j0Var2.ignoreRemeasureRequests = true;
        this.root.P0(index, j0Var);
        l30.j0 j0Var3 = l30.j0.f45804a;
        j0Var2.ignoreRemeasureRequests = false;
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2409j2.b z(Object slotId) {
        return !this.root.d() ? new e() : new f(slotId);
    }

    public final void C(int startIndex) {
        boolean z11 = false;
        this.reusableCount = 0;
        List<j0> listV = this.root.V();
        int size = (listV.size() - this.precomposedCount) - 1;
        if (startIndex <= size) {
            this.reusableSlotIdsSet.clear();
            if (startIndex <= size) {
                int i11 = startIndex;
                while (true) {
                    this.reusableSlotIdsSet.add(H(listV, i11));
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.slotReusePolicy.a(this.reusableSlotIdsSet);
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            boolean z12 = false;
            while (size >= startIndex) {
                try {
                    j0 j0Var = listV.get(size);
                    b bVarE = this.nodeToNodeState.e(j0Var);
                    kotlin.jvm.internal.s.f(bVarE);
                    b bVar = bVarE;
                    Object slotId = bVar.getSlotId();
                    if (this.reusableSlotIdsSet.contains(slotId)) {
                        this.reusableCount++;
                        if (bVar.a()) {
                            P(j0Var);
                            Q(bVar, false);
                            if (bVar.getComposedWithReusableContentHost()) {
                                z12 = true;
                            }
                        }
                    } else {
                        j0 j0Var2 = this.root;
                        j0Var2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.u(j0Var);
                        InterfaceC3857j4 composition = bVar.getComposition();
                        if (composition != null) {
                            composition.d();
                        }
                        this.root.A1(size, 1);
                        l30.j0 j0Var3 = l30.j0.f45804a;
                        j0Var2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.u(slotId);
                    size--;
                } catch (Throwable th2) {
                    companion.l(gVarD, gVarE, lVarG);
                    throw th2;
                }
            }
            l30.j0 j0Var4 = l30.j0.f45804a;
            companion.l(gVarD, gVarE, lVarG);
            z11 = z12;
        }
        if (z11) {
            androidx.compose.runtime.snapshots.g.INSTANCE.m();
        }
        I();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F() {
        /*
            r14 = this;
            n5.j0 r0 = r14.root
            java.util.List r0 = r0.V()
            int r0 = r0.size()
            int r1 = r14.reusableCount
            if (r1 == r0) goto L83
            f2.t0<n5.j0, l5.n0$b> r0 = r14.nodeToNodeState
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L56
            r3 = 0
            r4 = r3
        L1b:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L51
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L35:
            if (r9 >= r7) goto L4f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4b
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            l5.n0$b r10 = (kotlin.C2423n0.b) r10
            r11 = 1
            r10.o(r11)
        L4b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L4f:
            if (r7 != r8) goto L56
        L51:
            if (r4 == r2) goto L56
            int r4 = r4 + 1
            goto L1b
        L56:
            n5.j0 r0 = r14.root
            n5.j0 r0 = r0.getLookaheadRoot()
            if (r0 == 0) goto L71
            n5.j0 r0 = r14.root
            boolean r0 = r0.l0()
            if (r0 != 0) goto L83
            n5.j0 r1 = r14.root
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            n5.j0.G1(r1, r2, r3, r4, r5, r6)
            return
        L71:
            n5.j0 r0 = r14.root
            boolean r0 = r0.q0()
            if (r0 != 0) goto L83
            n5.j0 r1 = r14.root
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            n5.j0.K1(r1, r2, r3, r4, r5, r6)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2423n0.F():void");
    }

    public final void I() {
        int size = this.root.V().size();
        if (!(this.nodeToNodeState.get_size() == size)) {
            k5.a.a("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.get_size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.reusableCount) - this.precomposedCount >= 0)) {
            k5.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount);
        }
        if (this.precomposeMap.get_size() == this.precomposedCount) {
            return;
        }
        k5.a.a("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.get_size());
    }

    public final C2409j2.b M(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        N(slotId, content, false);
        return z(slotId);
    }

    public final C2409j2.a O(Object slotId, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        if (!this.root.d()) {
            return new h(slotId);
        }
        N(slotId, content, true);
        return new i(slotId);
    }

    public final void R(AbstractC3818e0 abstractC3818e0) {
        this.compositionContext = abstractC3818e0;
    }

    public final void S(InterfaceC2417l2 interfaceC2417l2) {
        if (this.slotReusePolicy != interfaceC2417l2) {
            this.slotReusePolicy = interfaceC2417l2;
            J(false);
            j0.K1(this.root, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<kotlin.InterfaceC2451u0> T(java.lang.Object r13, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r14) {
        /*
            r12 = this;
            r12.I()
            n5.j0 r0 = r12.root
            n5.j0$e r0 = r0.j0()
            n5.j0$e r1 = n5.j0.e.Measuring
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L1e
            n5.j0$e r4 = n5.j0.e.LayingOut
            if (r0 == r4) goto L1e
            n5.j0$e r4 = n5.j0.e.LookaheadMeasuring
            if (r0 == r4) goto L1e
            n5.j0$e r4 = n5.j0.e.LookaheadLayingOut
            if (r0 != r4) goto L1c
            goto L1e
        L1c:
            r4 = r3
            goto L1f
        L1e:
            r4 = r2
        L1f:
            if (r4 != 0) goto L26
            java.lang.String r4 = "subcompose can only be used inside the measure or layout blocks"
            k5.a.c(r4)
        L26:
            f2.t0<java.lang.Object, n5.j0> r4 = r12.slotIdToNode
            java.lang.Object r5 = r4.e(r13)
            if (r5 != 0) goto L64
            f2.t0<java.lang.Object, n5.j0> r5 = r12.precomposeMap
            java.lang.Object r5 = r5.u(r13)
            n5.j0 r5 = (n5.j0) r5
            if (r5 == 0) goto L55
            f2.t0<n5.j0, l5.n0$b> r6 = r12.nodeToNodeState
            java.lang.Object r6 = r6.e(r5)
            l5.n0$b r6 = (kotlin.C2423n0.b) r6
            int r6 = r12.precomposedCount
            if (r6 <= 0) goto L46
            r6 = r2
            goto L47
        L46:
            r6 = r3
        L47:
            if (r6 != 0) goto L4e
            java.lang.String r6 = "Check failed."
            k5.a.c(r6)
        L4e:
            int r6 = r12.precomposedCount
            int r6 = r6 + (-1)
            r12.precomposedCount = r6
            goto L61
        L55:
            n5.j0 r5 = r12.W(r13)
            if (r5 != 0) goto L61
            int r5 = r12.currentIndex
            n5.j0 r5 = r12.y(r5)
        L61:
            r4.x(r13, r5)
        L64:
            n5.j0 r5 = (n5.j0) r5
            n5.j0 r4 = r12.root
            java.util.List r4 = r4.V()
            int r6 = r12.currentIndex
            java.lang.Object r4 = kotlin.collections.u.v0(r4, r6)
            if (r4 == r5) goto Lac
            n5.j0 r4 = r12.root
            java.util.List r4 = r4.V()
            int r7 = r4.indexOf(r5)
            int r4 = r12.currentIndex
            if (r7 < r4) goto L84
            r4 = r2
            goto L85
        L84:
            r4 = r3
        L85:
            if (r4 != 0) goto La0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "Key \""
            r4.append(r6)
            r4.append(r13)
            java.lang.String r6 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            k5.a.a(r4)
        La0:
            int r8 = r12.currentIndex
            if (r8 == r7) goto Lac
            r10 = 4
            r11 = 0
            r9 = 0
            r6 = r12
            L(r6, r7, r8, r9, r10, r11)
            goto Lad
        Lac:
            r6 = r12
        Lad:
            int r4 = r6.currentIndex
            int r4 = r4 + r2
            r6.currentIndex = r4
            r12.U(r5, r13, r3, r14)
            if (r0 == r1) goto Lc1
            n5.j0$e r13 = n5.j0.e.LayingOut
            if (r0 != r13) goto Lbc
            goto Lc1
        Lbc:
            java.util.List r13 = r5.P()
            return r13
        Lc1:
            java.util.List r13 = r5.Q()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2423n0.T(java.lang.Object, z30.p):java.util.List");
    }

    @Override // kotlin.InterfaceC3880n
    public void a() {
        B();
    }

    @Override // kotlin.InterfaceC3880n
    public void g() {
        J(true);
    }

    @Override // kotlin.InterfaceC3880n
    public void l() {
        J(false);
    }

    public final InterfaceC2455v0 x(p<? super InterfaceC2413k2, ? super l6.c, ? extends InterfaceC2458w0> block) {
        return new d(block, this.NoIntrinsicsMessage);
    }

    /* JADX INFO: renamed from: l5.n0$b */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00105\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001c\u001a\u0004\b\u0010\u0010\u001e\"\u0004\b4\u0010 R\u0019\u00109\u001a\u0004\u0018\u0001068\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b-\u00108R$\u0010<\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u001e\"\u0004\b;\u0010 ¨\u0006="}, d2 = {"Ll5/n0$b;", "", "slotId", "Lkotlin/Function0;", "Ll30/j0;", "content", "Lz3/j4;", "composition", "<init>", "(Ljava/lang/Object;Lz30/p;Lz3/j4;)V", "a", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "r", "(Ljava/lang/Object;)V", "b", "Lz30/p;", "d", "()Lz30/p;", "n", "(Lz30/p;)V", "c", "Lz3/j4;", "()Lz3/j4;", "m", "(Lz3/j4;)V", "", "Z", "e", "()Z", "o", "(Z)V", "forceRecompose", "f", "p", "forceReuse", "Lz3/a3;", "Lz3/a3;", "h", "()Lz3/a3;", "q", "(Lz3/a3;)V", "pausedComposition", "Lz3/i2;", "g", "Lz3/i2;", "getActiveState", "()Lz3/i2;", "k", "(Lz3/i2;)V", "activeState", "l", "composedWithReusableContentHost", "Lf2/i0;", "Lf2/i0;", "()Lf2/i0;", "operations", "value", "j", "active", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Object slotId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private p<? super InterfaceC3901q, ? super Integer, l30.j0> content;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private InterfaceC3857j4 composition;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean forceRecompose;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean forceReuse;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private InterfaceC3792a3 pausedComposition;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private InterfaceC3848i2<Boolean> activeState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean composedWithReusableContentHost;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final i0 operations;

        public b(Object obj, p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3857j4 interfaceC3857j4) {
            this.slotId = obj;
            this.content = pVar;
            this.composition = interfaceC3857j4;
            this.activeState = C3886n5.e(Boolean.TRUE, null, 2, null);
            this.operations = null;
        }

        public final boolean a() {
            return this.activeState.getValue().booleanValue();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getComposedWithReusableContentHost() {
            return this.composedWithReusableContentHost;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InterfaceC3857j4 getComposition() {
            return this.composition;
        }

        public final p<InterfaceC3901q, Integer, l30.j0> d() {
            return this.content;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getForceRecompose() {
            return this.forceRecompose;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getForceReuse() {
            return this.forceReuse;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final i0 getOperations() {
            return this.operations;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final InterfaceC3792a3 getPausedComposition() {
            return this.pausedComposition;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Object getSlotId() {
            return this.slotId;
        }

        public final void j(boolean z11) {
            this.activeState.setValue(Boolean.valueOf(z11));
        }

        public final void k(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.activeState = interfaceC3848i2;
        }

        public final void l(boolean z11) {
            this.composedWithReusableContentHost = z11;
        }

        public final void m(InterfaceC3857j4 interfaceC3857j4) {
            this.composition = interfaceC3857j4;
        }

        public final void n(p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.content = pVar;
        }

        public final void o(boolean z11) {
            this.forceRecompose = z11;
        }

        public final void p(boolean z11) {
            this.forceReuse = z11;
        }

        public final void q(InterfaceC3792a3 interfaceC3792a3) {
            this.pausedComposition = interfaceC3792a3;
        }

        public final void r(Object obj) {
            this.slotId = obj;
        }

        public /* synthetic */ b(Object obj, p pVar, InterfaceC3857j4 interfaceC3857j4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, pVar, (i11 & 4) != 0 ? null : interfaceC3857j4);
        }
    }

    /* JADX INFO: renamed from: l5.n0$e */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"l5/n0$e", "Ll5/j2$b;", "Ll30/j0;", "d", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements C2409j2.b {
        e() {
        }

        @Override // kotlin.C2409j2.b
        public void d() {
        }
    }

    /* JADX INFO: renamed from: l5.n0$h */
    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"l5/n0$h", "", "Lz3/n4;", "shouldPause", "", "b", "(Lz3/n4;)Z", "Ll5/j2$b;", "apply", "()Ll5/j2$b;", "Ll30/j0;", "cancel", "()V", "a", "Z", "()Z", "isComplete", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements C2409j2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean isComplete = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f46065c;

        h(Object obj) {
            this.f46065c = obj;
        }

        @Override // kotlin.C2409j2.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsComplete() {
            return this.isComplete;
        }

        @Override // kotlin.C2409j2.a
        public C2409j2.b apply() {
            return C2423n0.this.z(this.f46065c);
        }

        @Override // kotlin.C2409j2.a
        public boolean b(InterfaceC3885n4 shouldPause) {
            return true;
        }

        @Override // kotlin.C2409j2.a
        public void cancel() {
        }
    }
}
