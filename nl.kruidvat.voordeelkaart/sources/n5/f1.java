package n5;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import h5.m0;
import kotlin.AbstractC2370a;
import kotlin.C2375b0;
import kotlin.C2431p0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;
import u4.MutableRect;
import v4.d3;
import v4.e4;
import v4.k3;
import v4.l3;
import v4.o3;
import v4.x3;
import v4.z3;

/* JADX INFO: compiled from: NodeCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b!\u0018\u0000 Å\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004Æ\u0002¶\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J=\u0010/\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u00100JM\u00103\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u00104JE\u00105\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u00106JE\u00107\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u00106J%\u00108\u001a\u00020\t*\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010?\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bA\u0010@J'\u0010D\u001a\u00020(2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ'\u0010I\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\u00020\u00182\u0006\u0010K\u001a\u00020F2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bN\u0010OJ\u001b\u0010P\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\t¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0018H\u0010¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0018H&¢\u0006\u0004\bV\u0010UJ\u001f\u0010Z\u001a\u00020\u00182\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020WH\u0014¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\\\u0010UJ\r\u0010]\u001a\u00020\u0018¢\u0006\u0004\b]\u0010UJ\r\u0010^\u001a\u00020\u0018¢\u0006\u0004\b^\u0010UJ5\u0010_\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016H\u0014¢\u0006\u0004\b_\u0010`J'\u0010b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u001aH\u0014¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\u0018¢\u0006\u0004\bd\u0010UJ=\u0010e\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00162\b\u0010a\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\be\u0010\u001dJ\u001f\u0010f\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bf\u0010\"J!\u0010g\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bg\u0010\"J\r\u0010h\u001a\u00020\u0018¢\u0006\u0004\bh\u0010UJ-\u0010j\u001a\u00020\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00162\b\b\u0002\u0010i\u001a\u00020\t¢\u0006\u0004\bj\u0010kJ5\u0010l\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\t¢\u0006\u0004\bl\u0010mJ7\u0010n\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\bn\u0010mJ\r\u0010p\u001a\u00020o¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020(2\u0006\u0010r\u001a\u00020(H\u0016¢\u0006\u0004\bs\u0010OJ\u0017\u0010u\u001a\u00020(2\u0006\u0010t\u001a\u00020(H\u0016¢\u0006\u0004\bu\u0010OJ\u0017\u0010w\u001a\u00020(2\u0006\u0010v\u001a\u00020(H\u0016¢\u0006\u0004\bw\u0010OJ\u0017\u0010x\u001a\u00020(2\u0006\u0010t\u001a\u00020(H\u0016¢\u0006\u0004\bx\u0010OJ\u001f\u0010{\u001a\u00020(2\u0006\u0010y\u001a\u00020\u00032\u0006\u0010z\u001a\u00020(H\u0016¢\u0006\u0004\b{\u0010|J'\u0010}\u001a\u00020(2\u0006\u0010y\u001a\u00020\u00032\u0006\u0010z\u001a\u00020(2\u0006\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\b}\u0010~J \u0010\u007f\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u00032\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\u00182\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\"\u0010\u0083\u0001\u001a\u00020o2\u0006\u0010y\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0085\u0001\u001a\u00020(2\u0006\u0010t\u001a\u00020(H\u0016¢\u0006\u0005\b\u0085\u0001\u0010OJ$\u0010\u0086\u0001\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020(2\b\b\u0002\u0010C\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J$\u0010\u0088\u0001\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020(2\b\b\u0002\u0010C\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J$\u0010\u008b\u0001\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0004¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u000f\u0010\u008d\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008d\u0001\u0010UJ\u000f\u0010\u008e\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u008e\u0001\u0010UJ-\u0010\u0090\u0001\u001a\u00020\u00182\u0006\u0010K\u001a\u00020F2\u0006\u0010H\u001a\u00020\t2\t\b\u0002\u0010\u008f\u0001\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0004¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0004¢\u0006\u0006\b\u0094\u0001\u0010\u0093\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u0095\u0001\u0010UJ\u0011\u0010\u0096\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u0096\u0001\u0010UJ\u001b\u0010\u0098\u0001\u001a\u00020\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\t¢\u0006\u0005\b\u009a\u0001\u0010SJ\u001c\u0010\u009d\u0001\u001a\u00030\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009b\u0001H\u0004¢\u0006\u0005\b\u009d\u0001\u0010OJ$\u0010\u009e\u0001\u001a\u00020\u00142\u0006\u0010)\u001a\u00020(2\b\u0010\u009c\u0001\u001a\u00030\u009b\u0001H\u0004¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R&\u0010§\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010{\u001a\u0005\b¥\u0001\u0010S\"\u0005\b¦\u0001\u0010%R&\u0010«\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010{\u001a\u0005\b©\u0001\u0010S\"\u0005\bª\u0001\u0010%R+\u0010²\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R+\u0010¶\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010\u00ad\u0001\u001a\u0006\b´\u0001\u0010¯\u0001\"\u0006\bµ\u0001\u0010±\u0001R\u0018\u0010¸\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010{R\u0018\u0010º\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010{RE\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00162\u0015\u0010»\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00168\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Ã\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010È\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010Å\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R#\u0010Ñ\u0001\u001a\f\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R1\u0010\u0013\u001a\u00020\u00122\u0007\u0010»\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010»\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Å\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R\u001b\u0010ß\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001b\u0010â\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010á\u0001R)\u0010é\u0001\u001a\u00030ã\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b{\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R&\u0010í\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bê\u0001\u0010{\u001a\u0005\bë\u0001\u0010S\"\u0005\bì\u0001\u0010%R&\u0010ñ\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bî\u0001\u0010{\u001a\u0005\bï\u0001\u0010S\"\u0005\bð\u0001\u0010%R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001b\u0010÷\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R0\u0010û\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u0018\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001e\u0010ÿ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R(\u0010\u0082\u0002\u001a\u00020\t2\u0007\u0010»\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0080\u0002\u0010{\u001a\u0005\b\u0081\u0002\u0010SR/\u0010a\u001a\u0005\u0018\u00010\u0083\u00022\n\u0010»\u0001\u001a\u0005\u0018\u00010\u0083\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010ó\u0001R\u0018\u0010\u008c\u0002\u001a\u00030\u0089\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R,\u0010\u008f\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00180ø\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0017\u0010\u0092\u0002\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0018\u0010\u0095\u0002\u001a\u00030Ä\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R\u0017\u0010\u0097\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010Ú\u0001R\u0017\u0010\u0099\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010Ú\u0001R\u0019\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bõ\u0001\u0010\u009a\u0002R\u0017\u0010\u009d\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010\u009c\u0002R\u0015\u0010 \u0002\u001a\u00030\u009e\u00028F¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010Õ\u0001R\u0018\u0010¤\u0002\u001a\u00030¡\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¢\u0002\u0010£\u0002R\u0019\u0010¦\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¥\u0002\u0010\u009a\u0002R\u0016\u0010¨\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010SR\u0016\u0010ª\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0002\u0010SR,\u0010®\u0002\u001a\u00030É\u00012\b\u0010»\u0001\u001a\u00030É\u00018P@PX\u0090\u000e¢\u0006\u0010\u001a\u0006\bò\u0001\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R0\u0010´\u0002\u001a\u0005\u0018\u00010¯\u00022\n\u0010»\u0001\u001a\u0005\u0018\u00010¯\u00028&@dX¦\u000e¢\u0006\u0010\u001a\u0006\b°\u0002\u0010±\u0002\"\u0006\b²\u0002\u0010³\u0002R\u001a\u0010¸\u0002\u001a\u0005\u0018\u00010µ\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¶\u0002\u0010·\u0002R\u0016\u0010º\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b¹\u0002\u0010\u009c\u0002R\u0016\u0010»\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b¹\u0001\u0010\u009c\u0002R\u0017\u0010¾\u0002\u001a\u00020F8DX\u0084\u0004¢\u0006\b\u001a\u0006\b¼\u0002\u0010½\u0002R\u0018\u0010Á\u0002\u001a\u00030¿\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÀ\u0002\u0010Õ\u0001R\u0016\u0010Ã\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0002\u0010SR\u0015\u0010\u009c\u0001\u001a\u00030\u009b\u00018F¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Õ\u0001¨\u0006Ç\u0002"}, d2 = {"Ln5/f1;", "Ln5/s0;", "Ll5/u0;", "Ll5/a0;", "Ln5/r1;", "Ln5/j0;", "layoutNode", "<init>", "(Ln5/j0;)V", "", "includeTail", "Lo4/m$c;", "e3", "(Z)Lo4/m$c;", "Ln5/h1;", "type", "c3", "(I)Z", "Ll6/o;", "position", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "Ll30/j0;", "layerBlock", "Ly4/c;", "explicitLayer", "y3", "(JFLz30/l;Ly4/c;)V", "Lv4/l1;", "canvas", "graphicsLayer", "F2", "(Lv4/l1;Ly4/c;)V", "invokeOnLayoutChange", "W3", "(Z)V", "Ln5/f1$f;", "hitTestSource", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "isInLayer", "f3", "(Lo4/m$c;Ln5/f1$f;JLn5/w;IZ)V", "distanceFromEdge", "isHitInMinimumTouchTargetBetter", "w3", "(Lo4/m$c;Ln5/f1$f;JLn5/w;IZFZ)V", "g3", "(Lo4/m$c;Ln5/f1$f;JLn5/w;IZF)V", "N3", "k3", "(Lo4/m$c;JI)Z", "O3", "(Ll5/a0;)Ln5/f1;", "ancestor", "Lv4/k3;", "matrix", "T3", "(Ln5/f1;[F)V", "S3", "offset", "includeMotionFrameOfReference", "A2", "(Ln5/f1;JZ)J", "Lu4/c;", "rect", "clipBounds", "z2", "(Ln5/f1;Lu4/c;Z)V", "bounds", "K2", "(Lu4/c;Z)V", "n3", "(J)J", "d3", "(I)Lo4/m$c;", "m3", "()Z", "R1", "()V", "G2", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "r3", "(II)V", "o3", "s3", "v3", "c1", "(JFLz30/l;)V", "layer", "a1", "(JFLy4/c;)V", "C3", "z3", "D2", "x3", "t3", "forceUpdateLayerParameters", "U3", "(Lz30/l;Z)V", "h3", "(Ln5/f1$f;JLn5/w;IZ)V", "i3", "Lu4/g;", "R3", "()Lu4/g;", "relativeToScreen", "h", "relativeToLocal", "o", "relativeToWindow", "G", "Y", "sourceCoordinates", "relativeToSource", "Z", "(Ll5/a0;J)J", "v", "(Ll5/a0;JZ)J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ll5/a0;[F)V", "h0", "([F)V", "T", "(Ll5/a0;Z)Lu4/g;", "u0", "P3", "(JZ)J", "I2", "Lv4/o3;", "paint", "E2", "(Lv4/l1;Lv4/o3;)V", "q3", "u3", "clipToMinimumTouchTargetSize", "A3", "(Lu4/c;ZZ)V", "Y3", "(J)Z", "l3", "j3", "p3", "other", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21755p, "(Ln5/f1;)Ln5/f1;", "M3", "Lu4/k;", "minimumTouchTargetSize", "B2", "C2", "(JJ)F", "q", "Ln5/j0;", "h2", "()Ln5/j0;", "r", "getForcePlaceWithLookaheadOffset$ui", "E3", "forcePlaceWithLookaheadOffset", "x", "N2", "D3", "forceMeasureWithLookaheadConstraints", "y", "Ln5/f1;", "Z2", "()Ln5/f1;", "K3", "(Ln5/f1;)V", "wrapped", "A", "a3", "L3", "wrappedBy", "B", "released", "C", "isClipping", "value", m20.a.f49006c, "Lz30/l;", "getLayerBlock", "()Lz30/l;", "Ll6/e;", "E", "Ll6/e;", "layerDensity", "Ll6/u;", "F", "Ll6/u;", "layerLayoutDirection", "lastLayerAlpha", "Ll5/w0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Ll5/w0;", "_measureResult", "Lf2/p0;", "Ll5/a;", "M", "Lf2/p0;", "oldAlignmentLines", "N", "J", "B1", "()J", "I3", "(J)V", "Q", "b3", "()F", "setZIndex", "(F)V", "X", "Lu4/c;", "_rectCache", "Ln5/c0;", "Ln5/c0;", "layerPositionalProperties", "Lv4/e4;", "Lv4/e4;", "R2", "()Lv4/e4;", "G3", "(Lv4/e4;)V", "lastShape", "d1", "O2", "F3", "lastClip", "s1", "Y2", "J3", "wasLayerBlockInvoked", "x1", "Ly4/c;", "drawBlockParentLayer", "y1", "Lv4/l1;", "drawBlockCanvas", "Lkotlin/Function2;", "W1", "Lz30/p;", "_drawBlock", "Lkotlin/Function0;", "X1", "Lz30/a;", "invalidateParentLayer", "Y1", "P2", "lastLayerDrawingWasSkipped", "Ln5/p1;", "Z1", "Ln5/p1;", "S2", "()Ln5/p1;", "a2", "Ln5/s1;", "W2", "()Ln5/s1;", "snapshotObserver", "M2", "()Lz30/p;", "drawBlock", "X2", "()Lo4/m$c;", "tail", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getDensity", "density", "N1", "fontScale", "()Ln5/s0;", "parent", "()Ll5/a0;", "coordinates", "Ll6/s;", "b", "size", "Ln5/b;", "L2", "()Ln5/b;", "alignmentLinesOwner", "v1", "child", "w1", "hasMeasureResult", "d", "isAttached", "()Ll5/w0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21756q, "(Ll5/w0;)V", "measureResult", "Ln5/t0;", "T2", "()Ln5/t0;", "setLookaheadDelegate", "(Ln5/t0;)V", "lookaheadDelegate", "", "e", "()Ljava/lang/Object;", "parentData", "s0", "parentLayoutCoordinates", "parentCoordinates", "V2", "()Lu4/c;", "rectCache", "Ll6/c;", "Q2", "lastMeasurementConstraints", "m1", "isValidOwnerScope", "U2", "b2", "f", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f1 extends s0 implements InterfaceC2451u0, InterfaceC2371a0, r1 {

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private static final z30.l<f1, l30.j0> f51168c2 = d.f51185b;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private static final z30.l<f1, l30.j0> f51169d2 = c.f51184b;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final z3 f51170e2 = new z3();

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final c0 f51171f2 = new c0();

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final float[] f51172g2 = k3.c(null, 1, null);

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private static final f f51173h2 = new a();

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final f f51174i2 = new b();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private f1 wrappedBy;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean released;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isClipping;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private z30.l<? super d3, l30.j0> layerBlock;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private InterfaceC2458w0 _measureResult;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private f2.p0<AbstractC2370a> oldAlignmentLines;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private z30.p<? super v4.l1, ? super y4.c, l30.j0> _drawBlock;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private MutableRect _rectCache;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private c0 layerPositionalProperties;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private boolean lastLayerDrawingWasSkipped;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private p1 layer;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private y4.c explicitLayer;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private boolean lastClip;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final j0 layoutNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean forcePlaceWithLookaheadOffset;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private boolean wasLayerBlockInvoked;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean forceMeasureWithLookaheadConstraints;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private y4.c drawBlockParentLayer;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private f1 wrapped;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private v4.l1 drawBlockCanvas;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private l6.e layerDensity = getLayoutNode().getDensity();

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private l6.u layerLayoutDirection = getLayoutNode().getLayoutDirection();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float lastLayerAlpha = 0.8f;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private long position = l6.o.INSTANCE.b();

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private e4 lastShape = x3.a();

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private final z30.a<l30.j0> invalidateParentLayer = new i();

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"n5/f1$a", "Ln5/f1$f;", "Ln5/h1;", "Ln5/w1;", "a", "()I", "Lo4/m$c;", "node", "", "d", "(Lo4/m$c;)Z", "Ln5/j0;", "parentLayoutNode", "b", "(Ln5/j0;)Z", "layoutNode", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "isInLayer", "Ll30/j0;", "c", "(Ln5/j0;JLn5/w;IZ)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements f {
        a() {
        }

        @Override // n5.f1.f
        public int a() {
            return h1.a(16);
        }

        @Override // n5.f1.f
        public boolean b(j0 parentLayoutNode) {
            return true;
        }

        @Override // n5.f1.f
        public void c(j0 layoutNode, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
            layoutNode.L0(pointerPosition, hitTestResult, pointerType, isInLayer);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v7 */
        @Override // n5.f1.f
        public boolean d(m.c node) {
            int iA = h1.a(16);
            b4.c cVar = null;
            while (node != 0) {
                if (node instanceof w1) {
                    if (((w1) node).s0()) {
                        return true;
                    }
                } else if ((node.getKindSet() & iA) != 0 && (node instanceof m)) {
                    m.c cVarA3 = ((m) node).getDelegate();
                    int i11 = 0;
                    node = node;
                    while (cVarA3 != null) {
                        if ((cVarA3.getKindSet() & iA) != 0) {
                            i11++;
                            if (i11 == 1) {
                                node = cVarA3;
                            } else {
                                if (cVar == null) {
                                    cVar = new b4.c(new m.c[16], 0);
                                }
                                if (node != 0) {
                                    cVar.b(node);
                                    node = 0;
                                }
                                cVar.b(cVarA3);
                            }
                        }
                        cVarA3 = cVarA3.getChild();
                        node = node;
                    }
                    if (i11 == 1) {
                    }
                }
                node = n5.k.j(cVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"n5/f1$b", "Ln5/f1$f;", "Ln5/h1;", "Ln5/a2;", "a", "()I", "Lo4/m$c;", "node", "", "d", "(Lo4/m$c;)Z", "Ln5/j0;", "parentLayoutNode", "b", "(Ln5/j0;)Z", "layoutNode", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "isInLayer", "Ll30/j0;", "c", "(Ln5/j0;JLn5/w;IZ)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements f {
        b() {
        }

        @Override // n5.f1.f
        public int a() {
            return h1.a(8);
        }

        @Override // n5.f1.f
        public boolean b(j0 parentLayoutNode) {
            u5.q qVarI = parentLayoutNode.i();
            boolean z11 = false;
            if (qVarI != null && qVarI.getIsClearingSemantics()) {
                z11 = true;
            }
            return !z11;
        }

        @Override // n5.f1.f
        public void c(j0 layoutNode, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
            layoutNode.N0(pointerPosition, hitTestResult, pointerType, isInLayer);
        }

        @Override // n5.f1.f
        public boolean d(m.c node) {
            return false;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/f1;", "coordinator", "Ll30/j0;", "a", "(Ln5/f1;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<f1, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f51184b = new c();

        c() {
            super(1);
        }

        public final void a(f1 f1Var) {
            p1 layer = f1Var.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(f1 f1Var) {
            a(f1Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/f1;", "coordinator", "Ll30/j0;", "a", "(Ln5/f1;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<f1, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f51185b = new d();

        d() {
            super(1);
        }

        public final void a(f1 f1Var) throws Throwable {
            j0 layoutNode = f1Var.getLayoutNode();
            try {
                if (f1Var.m1()) {
                    f1.X3(f1Var, false, 1, null);
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } catch (Throwable th2) {
                layoutNode.O1(th2);
                throw new KotlinNothingValueException();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(f1 f1Var) throws Throwable {
            a(f1Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n5.f1$e, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ln5/f1$e;", "", "<init>", "()V", "Ln5/f1$f;", "PointerInputSource", "Ln5/f1$f;", "a", "()Ln5/f1$f;", "SemanticsSource", "b", "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Lkotlin/Function1;", "Ln5/f1;", "Ll30/j0;", "onCommitAffectingLayerParams", "Lz30/l;", "onCommitAffectingLayer", "Lv4/z3;", "graphicsLayerScope", "Lv4/z3;", "Ln5/c0;", "tmpLayerPositionalProperties", "Ln5/c0;", "Lv4/k3;", "tmpMatrix", "[F", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return f1.f51173h2;
        }

        public final f b() {
            return f1.f51174i2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Ln5/f1$f;", "", "Ln5/h1;", "a", "()I", "Lo4/m$c;", "node", "", "d", "(Lo4/m$c;)Z", "Ln5/j0;", "parentLayoutNode", "b", "(Ln5/j0;)Z", "layoutNode", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "isInLayer", "Ll30/j0;", "c", "(Ln5/j0;JLn5/w;IZ)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface f {
        int a();

        boolean b(j0 parentLayoutNode);

        void c(j0 layoutNode, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer);

        boolean d(m.c node);
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lv4/l1;", "canvas", "Ly4/c;", "parentLayer", "Ll30/j0;", "a", "(Lv4/l1;Ly4/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.p<v4.l1, y4.c, l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f51187c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(z30.a<l30.j0> aVar) {
            super(2);
            this.f51187c = aVar;
        }

        public final void a(v4.l1 l1Var, y4.c cVar) {
            if (!f1.this.getLayoutNode().F()) {
                f1.this.lastLayerDrawingWasSkipped = true;
                return;
            }
            f1.this.drawBlockCanvas = l1Var;
            f1.this.drawBlockParentLayer = cVar;
            s1 s1VarW2 = f1.this.W2();
            s1VarW2.observer.k(f1.this, f1.f51169d2, this.f51187c);
            f1.this.lastLayerDrawingWasSkipped = false;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(v4.l1 l1Var, y4.c cVar) {
            a(l1Var, cVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        h() {
            super(0);
        }

        public final void a() {
            f1 f1Var = f1.this;
            v4.l1 l1Var = f1Var.drawBlockCanvas;
            kotlin.jvm.internal.s.f(l1Var);
            f1Var.F2(l1Var, f1.this.drawBlockParentLayer);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        i() {
            super(0);
        }

        public final void a() {
            f1 wrappedBy = f1.this.getWrappedBy();
            if (wrappedBy != null) {
                wrappedBy.j3();
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m.c f51191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f51192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f51193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f51194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f51195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f51196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f51197i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f51198j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11, float f11, boolean z12) {
            super(0);
            this.f51191c = cVar;
            this.f51192d = fVar;
            this.f51193e = j11;
            this.f51194f = wVar;
            this.f51195g = i11;
            this.f51196h = z11;
            this.f51197i = f11;
            this.f51198j = z12;
        }

        public final void a() {
            f1.this.w3(g1.d(this.f51191c, this.f51192d.a(), h1.a(2)), this.f51192d, this.f51193e, this.f51194f, this.f51195g, this.f51196h, this.f51197i, this.f51198j);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m.c f51200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f51201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f51202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f51203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f51204g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f51205h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f51206i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11, float f11) {
            super(0);
            this.f51200c = cVar;
            this.f51201d = fVar;
            this.f51202e = j11;
            this.f51203f = wVar;
            this.f51204g = i11;
            this.f51205h = z11;
            this.f51206i = f11;
        }

        public final void a() {
            f1.this.w3(g1.d(this.f51200c, this.f51201d.a(), h1.a(2)), this.f51201d, this.f51202e, this.f51203f, this.f51204g, this.f51205h, this.f51206i, false);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<d3, l30.j0> f51207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f1 f51208c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(z30.l<? super d3, l30.j0> lVar, f1 f1Var) {
            super(0);
            this.f51207b = lVar;
            this.f51208c = f1Var;
        }

        public final void a() {
            this.f51207b.invoke(f1.f51170e2);
            boolean z11 = this.f51208c.getLastShape() != f1.f51170e2.getShape();
            boolean z12 = this.f51208c.getLastClip() != f1.f51170e2.getClip();
            if (z11 || z12) {
                this.f51208c.G3(f1.f51170e2.getShape());
                this.f51208c.F3(f1.f51170e2.getClip());
                if (this.f51208c.getWasLayerBlockInvoked() && (z12 || (this.f51208c.getLastClip() && z11))) {
                    this.f51208c.getLayoutNode().V0();
                }
            }
            this.f51208c.J3(true);
            f1.f51170e2.V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public f1(j0 j0Var) {
        this.layoutNode = j0Var;
    }

    private final long A2(f1 ancestor, long offset, boolean includeMotionFrameOfReference) {
        if (ancestor == this) {
            return offset;
        }
        f1 f1Var = this.wrappedBy;
        return (f1Var == null || kotlin.jvm.internal.s.e(ancestor, f1Var)) ? I2(offset, includeMotionFrameOfReference) : I2(f1Var.A2(ancestor, offset, includeMotionFrameOfReference), includeMotionFrameOfReference);
    }

    public static /* synthetic */ void B3(f1 f1Var, MutableRect mutableRect, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        f1Var.A3(mutableRect, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F2(v4.l1 canvas, y4.c graphicsLayer) {
        m.c cVarD3 = d3(h1.a(4));
        if (cVarD3 == null) {
            x3(canvas, graphicsLayer);
        } else {
            getLayoutNode().o0().h(canvas, l6.t.e(b()), this, cVarD3, graphicsLayer);
        }
    }

    public static /* synthetic */ long J2(f1 f1Var, long j11, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return f1Var.I2(j11, z11);
    }

    private final void K2(MutableRect bounds, boolean clipBounds) {
        float fI = l6.o.i(getPosition());
        bounds.i(bounds.getLeft() - fI);
        bounds.j(bounds.getRight() - fI);
        float fJ = l6.o.j(getPosition());
        bounds.k(bounds.getTop() - fJ);
        bounds.h(bounds.getBottom() - fJ);
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.g(bounds, true);
            if (this.isClipping && clipBounds) {
                bounds.e(0.0f, 0.0f, (int) (b() >> 32), (int) (b() & 4294967295L));
                bounds.f();
            }
        }
    }

    private final z30.p<v4.l1, y4.c, l30.j0> M2() {
        z30.p pVar = this._drawBlock;
        if (pVar != null) {
            return pVar;
        }
        g gVar = new g(new h());
        this._drawBlock = gVar;
        return gVar;
    }

    private final void N3(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11, float f11) {
        if (cVar == null) {
            i3(fVar, j11, wVar, i11, z11);
        } else if (fVar.d(cVar)) {
            wVar.x(cVar, f11, z11, new k(cVar, fVar, j11, wVar, i11, z11, f11));
        } else {
            w3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j11, wVar, i11, z11, f11, false);
        }
    }

    private final f1 O3(InterfaceC2371a0 interfaceC2371a0) {
        f1 f1VarA;
        C2431p0 c2431p0 = interfaceC2371a0 instanceof C2431p0 ? (C2431p0) interfaceC2371a0 : null;
        if (c2431p0 != null && (f1VarA = c2431p0.a()) != null) {
            return f1VarA;
        }
        kotlin.jvm.internal.s.g(interfaceC2371a0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (f1) interfaceC2371a0;
    }

    public static /* synthetic */ long Q3(f1 f1Var, long j11, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return f1Var.P3(j11, z11);
    }

    private final void S3(f1 ancestor, float[] matrix) {
        if (kotlin.jvm.internal.s.e(ancestor, this)) {
            return;
        }
        f1 f1Var = this.wrappedBy;
        kotlin.jvm.internal.s.f(f1Var);
        f1Var.S3(ancestor, matrix);
        if (!l6.o.h(getPosition(), l6.o.INSTANCE.b())) {
            float[] fArr = f51172g2;
            k3.i(fArr);
            k3.r(fArr, -l6.o.i(getPosition()), -l6.o.j(getPosition()), 0.0f, 4, null);
            k3.o(matrix, fArr);
        }
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.j(matrix);
        }
    }

    private final void T3(f1 ancestor, float[] matrix) {
        f1 f1Var = this;
        while (!kotlin.jvm.internal.s.e(f1Var, ancestor)) {
            p1 p1Var = f1Var.layer;
            if (p1Var != null) {
                p1Var.b(matrix);
            }
            if (!l6.o.h(f1Var.getPosition(), l6.o.INSTANCE.b())) {
                float[] fArr = f51172g2;
                k3.i(fArr);
                k3.r(fArr, l6.o.i(r1), l6.o.j(r1), 0.0f, 4, null);
                k3.o(matrix, fArr);
            }
            f1Var = f1Var.wrappedBy;
            kotlin.jvm.internal.s.f(f1Var);
        }
    }

    public static /* synthetic */ void V3(f1 f1Var, z30.l lVar, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        f1Var.U3(lVar, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s1 W2() {
        return n0.b(getLayoutNode()).getSnapshotObserver();
    }

    private final void W3(boolean invokeOnLayoutChange) {
        q1 owner;
        if (this.explicitLayer != null) {
            return;
        }
        p1 p1Var = this.layer;
        if (p1Var == null) {
            if (this.layerBlock == null) {
                return;
            }
            k5.a.c("null layer with a non-null layerBlock");
            return;
        }
        z30.l<? super d3, l30.j0> lVar = this.layerBlock;
        if (lVar == null) {
            k5.a.d("updateLayerParameters requires a non-null layerBlock");
            throw new KotlinNothingValueException();
        }
        z3 z3Var = f51170e2;
        z3Var.Q();
        z3Var.S(getLayoutNode().getDensity());
        z3Var.T(getLayoutNode().getLayoutDirection());
        z3Var.U(l6.t.e(b()));
        W2().observer.k(this, f51168c2, new l(lVar, this));
        c0 c0Var = this.layerPositionalProperties;
        if (c0Var == null) {
            c0Var = new c0();
            this.layerPositionalProperties = c0Var;
        }
        c0 c0Var2 = f51171f2;
        c0Var2.a(c0Var);
        c0Var.b(z3Var);
        p1Var.h(z3Var);
        boolean z11 = this.isClipping;
        this.isClipping = z3Var.getClip();
        this.lastLayerAlpha = z3Var.getAlpha();
        boolean zC = c0Var2.c(c0Var);
        if (invokeOnLayoutChange && ((!zC || z11 != this.isClipping) && (owner = getLayoutNode().getOwner()) != null)) {
            owner.K(getLayoutNode());
        }
        if (zC) {
            return;
        }
        j0 layoutNode = getLayoutNode();
        o0 layoutDelegate = layoutNode.getLayoutDelegate();
        if (layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            if (layoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate.getCoordinatesAccessedDuringPlacement()) {
                j0.I1(layoutNode, false, 1, null);
            }
            layoutDelegate.getMeasurePassDelegate().k2();
        }
        layoutNode.s1();
        q1 q1VarB = n0.b(layoutNode);
        v5.c rectManager = q1VarB.getRectManager();
        if (this == layoutNode.y0()) {
            v5.c.m(rectManager, layoutNode, false, 2, null);
        } else {
            rectManager.k(layoutNode);
        }
        if (layoutNode.getGloballyPositionedObservers() > 0) {
            q1VarB.I(layoutNode);
        }
    }

    static /* synthetic */ void X3(f1 f1Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        f1Var.W3(z11);
    }

    private final boolean c3(int type) {
        m.c cVarE3 = e3(i1.i(type));
        return cVarE3 != null && n5.k.h(cVarE3, type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m.c e3(boolean includeTail) {
        m.c cVarX2;
        if (getLayoutNode().y0() == this) {
            return getLayoutNode().getNodes().getHead();
        }
        if (!includeTail) {
            f1 f1Var = this.wrappedBy;
            if (f1Var != null) {
                return f1Var.X2();
            }
            return null;
        }
        f1 f1Var2 = this.wrappedBy;
        if (f1Var2 == null || (cVarX2 = f1Var2.X2()) == null) {
            return null;
        }
        return cVarX2.getChild();
    }

    private final void f3(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11) {
        if (cVar == null) {
            i3(fVar, j11, wVar, i11, z11);
            return;
        }
        int i12 = wVar.hitDepth;
        wVar.w(wVar.hitDepth + 1, wVar.size());
        wVar.hitDepth++;
        wVar.values.n(cVar);
        wVar.distanceFromEdgeAndFlags.d(x.a(-1.0f, z11, false));
        f3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j11, wVar, i11, z11);
        wVar.hitDepth = i12;
    }

    private final void g3(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11, float f11) {
        if (cVar == null) {
            i3(fVar, j11, wVar, i11, z11);
            return;
        }
        int i12 = wVar.hitDepth;
        wVar.w(wVar.hitDepth + 1, wVar.size());
        wVar.hitDepth++;
        wVar.values.n(cVar);
        wVar.distanceFromEdgeAndFlags.d(x.a(f11, z11, false));
        w3(g1.d(cVar, fVar.a(), h1.a(2)), fVar, j11, wVar, i11, z11, f11, true);
        wVar.hitDepth = i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v14 */
    private final boolean k3(m.c cVar, long j11, int i11) {
        if (cVar == 0) {
            return false;
        }
        m0.Companion companion = h5.m0.INSTANCE;
        if (!h5.m0.i(i11, companion.c()) && !h5.m0.i(i11, companion.a())) {
            return false;
        }
        int iA = h1.a(16);
        b4.c cVar2 = null;
        while (cVar != 0) {
            if (cVar instanceof w1) {
                long jG1 = ((w1) cVar).g1();
                int i12 = (int) (j11 >> 32);
                if (Float.intBitsToFloat(i12) >= (-f2.b(jG1, getLayoutDirection())) && Float.intBitsToFloat(i12) < M0() + f2.c(jG1, getLayoutDirection())) {
                    int i13 = (int) (j11 & 4294967295L);
                    if (Float.intBitsToFloat(i13) >= (-f2.h(jG1)) && Float.intBitsToFloat(i13) < F0() + f2.e(jG1)) {
                        return true;
                    }
                }
                return false;
            }
            if ((cVar.getKindSet() & iA) != 0 && (cVar instanceof m)) {
                m.c cVarA3 = ((m) cVar).getDelegate();
                int i14 = 0;
                cVar = cVar;
                while (cVarA3 != null) {
                    if ((cVarA3.getKindSet() & iA) != 0) {
                        i14++;
                        if (i14 == 1) {
                            cVar = cVarA3;
                        } else {
                            if (cVar2 == null) {
                                cVar2 = new b4.c(new m.c[16], 0);
                            }
                            if (cVar != 0) {
                                cVar2.b(cVar);
                                cVar = 0;
                            }
                            cVar2.b(cVarA3);
                        }
                    }
                    cVarA3 = cVarA3.getChild();
                    cVar = cVar;
                }
                if (i14 == 1) {
                }
            }
            cVar = n5.k.j(cVar2);
        }
        return false;
    }

    private final long n3(long pointerPosition) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerPosition >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - M0());
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (pointerPosition & 4294967295L));
        return u4.e.e((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 < 0.0f ? -fIntBitsToFloat2 : fIntBitsToFloat2 - F0()))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w3(m.c cVar, f fVar, long j11, w wVar, int i11, boolean z11, float f11, boolean z12) {
        if (cVar == null) {
            i3(fVar, j11, wVar, i11, z11);
            return;
        }
        if (k3(cVar, j11, i11)) {
            wVar.p(cVar, z11, new j(cVar, fVar, j11, wVar, i11, z11, f11, z12));
        } else if (z12) {
            g3(cVar, fVar, j11, wVar, i11, z11, f11);
        } else {
            N3(cVar, fVar, j11, wVar, i11, z11, f11);
        }
    }

    private final void y3(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock, y4.c explicitLayer) {
        if (explicitLayer != null) {
            if (!(layerBlock == null)) {
                k5.a.a("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != explicitLayer) {
                this.explicitLayer = null;
                V3(this, null, false, 2, null);
                this.explicitLayer = explicitLayer;
            }
            if (this.layer == null) {
                p1 p1VarO = n0.b(getLayoutNode()).O(M2(), this.invalidateParentLayer, explicitLayer);
                p1VarO.e(getMeasuredSize());
                p1VarO.k(position);
                this.layer = p1VarO;
                getLayoutNode().T1(true);
                this.invalidateParentLayer.invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                V3(this, null, false, 2, null);
            }
            V3(this, layerBlock, false, 2, null);
        }
        if (!l6.o.h(getPosition(), position)) {
            n0.b(getLayoutNode()).x(o4.l.INSTANCE.a());
            I3(position);
            getLayoutNode().getLayoutDelegate().getMeasurePassDelegate().k2();
            p1 p1Var = this.layer;
            if (p1Var != null) {
                p1Var.k(position);
            } else {
                f1 f1Var = this.wrappedBy;
                if (f1Var != null) {
                    f1Var.j3();
                }
            }
            getLayoutNode().s1();
            D1(this);
            q1 owner = getLayoutNode().getOwner();
            if (owner != null) {
                owner.K(getLayoutNode());
            }
        }
        this.zIndex = zIndex;
        if (this == getLayoutNode().y0()) {
            v5.c.m(n0.b(getLayoutNode()).getRectManager(), getLayoutNode(), false, 2, null);
        }
        if (getIsPlacingForAlignment()) {
            return;
        }
        p1(x1());
    }

    private final void z2(f1 ancestor, MutableRect rect, boolean clipBounds) {
        if (ancestor == this) {
            return;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            f1Var.z2(ancestor, rect, clipBounds);
        }
        K2(rect, clipBounds);
    }

    public final void A3(MutableRect bounds, boolean clipBounds, boolean clipToMinimumTouchTargetSize) {
        p1 p1Var = this.layer;
        if (p1Var != null) {
            if (this.isClipping) {
                if (clipToMinimumTouchTargetSize) {
                    long jU2 = U2();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jU2 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jU2 & 4294967295L)) / 2.0f;
                    bounds.e(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (b() >> 32)) + fIntBitsToFloat, ((int) (4294967295L & b())) + fIntBitsToFloat2);
                } else if (clipBounds) {
                    bounds.e(0.0f, 0.0f, (int) (b() >> 32), (int) (4294967295L & b()));
                }
                if (bounds.f()) {
                    return;
                }
            }
            p1Var.g(bounds, false);
        }
        float fI = l6.o.i(getPosition());
        bounds.i(bounds.getLeft() + fI);
        bounds.j(bounds.getRight() + fI);
        float fJ = l6.o.j(getPosition());
        bounds.k(bounds.getTop() + fJ);
        bounds.h(bounds.getBottom() + fJ);
    }

    @Override // n5.s0
    /* JADX INFO: renamed from: B1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    protected final long B2(long minimumTouchTargetSize) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (minimumTouchTargetSize >> 32)) - M0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (minimumTouchTargetSize & 4294967295L)) - F0();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return u4.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    @Override // kotlin.InterfaceC2371a0
    public final InterfaceC2371a0 C() {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        o3();
        return this.wrappedBy;
    }

    protected final float C2(long pointerPosition, long minimumTouchTargetSize) {
        if (M0() >= Float.intBitsToFloat((int) (minimumTouchTargetSize >> 32)) && F0() >= Float.intBitsToFloat((int) (minimumTouchTargetSize & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jB2 = B2(minimumTouchTargetSize);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB2 & 4294967295L));
        long jN3 = n3(pointerPosition);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jN3 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jN3 & 4294967295L)) <= fIntBitsToFloat2) {
            return u4.e.l(jN3);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void C3() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            V3(this, null, false, 2, null);
            j0.I1(getLayoutNode(), false, 1, null);
        }
    }

    public final void D2(v4.l1 canvas, y4.c graphicsLayer) {
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.f(canvas, graphicsLayer);
            return;
        }
        float fI = l6.o.i(getPosition());
        float fJ = l6.o.j(getPosition());
        canvas.d(fI, fJ);
        F2(canvas, graphicsLayer);
        canvas.d(-fI, -fJ);
    }

    public final void D3(boolean z11) {
        this.forceMeasureWithLookaheadConstraints = z11;
    }

    protected final void E2(v4.l1 canvas, o3 paint) {
        canvas.y(0.5f, 0.5f, ((int) (getMeasuredSize() >> 32)) - 0.5f, ((int) (getMeasuredSize() & 4294967295L)) - 0.5f, paint);
    }

    public final void E3(boolean z11) {
        this.forcePlaceWithLookaheadOffset = z11;
    }

    public final void F3(boolean z11) {
        this.lastClip = z11;
    }

    @Override // kotlin.InterfaceC2371a0
    public long G(long relativeToWindow) {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        InterfaceC2371a0 interfaceC2371a0F = C2375b0.f(this);
        return Z(interfaceC2371a0F, u4.e.p(n0.b(getLayoutNode()).u(relativeToWindow), C2375b0.h(interfaceC2371a0F)));
    }

    public abstract void G2();

    public final void G3(e4 e4Var) {
        this.lastShape = e4Var;
    }

    @Override // kotlin.InterfaceC2371a0
    public void H(InterfaceC2371a0 sourceCoordinates, float[] matrix) {
        f1 f1VarO3 = O3(sourceCoordinates);
        f1VarO3.o3();
        f1 f1VarH2 = H2(f1VarO3);
        k3.i(matrix);
        f1VarO3.T3(f1VarH2, matrix);
        S3(f1VarH2, matrix);
    }

    public final f1 H2(f1 other) {
        j0 layoutNode = other.getLayoutNode();
        j0 layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            m.c cVarX2 = other.X2();
            m.c cVarX22 = X2();
            int iA = h1.a(2);
            if (!cVarX22.getNode().getIsAttached()) {
                k5.a.c("visitLocalAncestors called on an unattached node");
            }
            for (m.c parent = cVarX22.getNode().getParent(); parent != null; parent = parent.getParent()) {
                if ((parent.getKindSet() & iA) != 0 && parent == cVarX2) {
                    return other;
                }
            }
            return this;
        }
        while (layoutNode.getDepth() > layoutNode2.getDepth()) {
            layoutNode = layoutNode.C0();
            kotlin.jvm.internal.s.f(layoutNode);
        }
        while (layoutNode2.getDepth() > layoutNode.getDepth()) {
            layoutNode2 = layoutNode2.C0();
            kotlin.jvm.internal.s.f(layoutNode2);
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.C0();
            layoutNode2 = layoutNode2.C0();
            if (layoutNode == null || layoutNode2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode2 != getLayoutNode()) {
            if (layoutNode != other.getLayoutNode()) {
                return layoutNode.a0();
            }
            return other;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void H3(kotlin.InterfaceC2458w0 r4) {
        /*
            r3 = this;
            l5.w0 r0 = r3._measureResult
            if (r4 == r0) goto L8c
            r3._measureResult = r4
            if (r0 == 0) goto L1c
            int r1 = r4.getWidth()
            int r2 = r0.getWidth()
            if (r1 != r2) goto L1c
            int r1 = r4.getHeight()
            int r0 = r0.getHeight()
            if (r1 == r0) goto L27
        L1c:
            int r0 = r4.getWidth()
            int r1 = r4.getHeight()
            r3.r3(r0, r1)
        L27:
            f2.p0<l5.a> r0 = r3.oldAlignmentLines
            if (r0 == 0) goto L34
            kotlin.jvm.internal.s.f(r0)
            boolean r0 = r0.h()
            if (r0 != 0) goto L3e
        L34:
            java.util.Map r0 = r4.l()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8c
        L3e:
            f2.p0<l5.a> r0 = r3.oldAlignmentLines
            java.util.Map r1 = r4.l()
            boolean r0 = n5.g1.a(r0, r1)
            if (r0 != 0) goto L8c
            n5.b r0 = r3.L2()
            n5.a r0 = r0.getAlignmentLines()
            r0.m()
            f2.p0<l5.a> r0 = r3.oldAlignmentLines
            if (r0 != 0) goto L5f
            f2.p0 r0 = f2.z0.b()
            r3.oldAlignmentLines = r0
        L5f:
            r0.j()
            java.util.Map r4 = r4.l()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L6e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.u(r2, r1)
            goto L6e
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.f1.H3(l5.w0):void");
    }

    public long I2(long position, boolean includeMotionFrameOfReference) {
        if (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) {
            position = l6.p.b(position, getPosition());
        }
        p1 p1Var = this.layer;
        return p1Var != null ? p1Var.d(position, true) : position;
    }

    protected void I3(long j11) {
        this.position = j11;
    }

    public final void J3(boolean z11) {
        this.wasLayerBlockInvoked = z11;
    }

    public final void K3(f1 f1Var) {
        this.wrapped = f1Var;
    }

    public n5.b L2() {
        return getLayoutNode().getLayoutDelegate().b();
    }

    public final void L3(f1 f1Var) {
        this.wrappedBy = f1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final boolean M3() {
        m.c cVarE3 = e3(i1.i(h1.a(16)));
        if (cVarE3 != null && cVarE3.getIsAttached()) {
            int iA = h1.a(16);
            if (!cVarE3.getNode().getIsAttached()) {
                k5.a.c("visitLocalDescendants called on an unattached node");
            }
            m.c node = cVarE3.getNode();
            if ((node.getAggregateChildKindSet() & iA) != 0) {
                while (node != null) {
                    if ((node.getKindSet() & iA) != 0) {
                        m.c cVarJ = node;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof w1) {
                                if (((w1) cVarJ).f2()) {
                                    return true;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c cVarA3 = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (cVarA3 != null) {
                                    if ((cVarA3.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = cVarA3;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar.b(cVarA3);
                                        }
                                    }
                                    cVarA3 = cVarA3.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar);
                        }
                    }
                    node = node.getChild();
                }
            }
        }
        return false;
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final boolean getForceMeasureWithLookaheadConstraints() {
        return this.forceMeasureWithLookaheadConstraints;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final boolean getLastClip() {
        return this.lastClip;
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final boolean getLastLayerDrawingWasSkipped() {
        return this.lastLayerDrawingWasSkipped;
    }

    public long P3(long position, boolean includeMotionFrameOfReference) {
        p1 p1Var = this.layer;
        if (p1Var != null) {
            position = p1Var.d(position, false);
        }
        return (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) ? l6.p.c(position, getPosition()) : position;
    }

    public final long Q2() {
        return getMeasurementConstraints();
    }

    @Override // n5.s0
    public void R1() {
        y4.c cVar = this.explicitLayer;
        if (cVar != null) {
            a1(getPosition(), this.zIndex, cVar);
        } else {
            c1(getPosition(), this.zIndex, this.layerBlock);
        }
    }

    /* JADX INFO: renamed from: R2, reason: from getter */
    public final e4 getLastShape() {
        return this.lastShape;
    }

    public final u4.g R3() {
        if (!d()) {
            return u4.g.INSTANCE.a();
        }
        InterfaceC2371a0 interfaceC2371a0F = C2375b0.f(this);
        MutableRect mutableRectV2 = V2();
        long jB2 = B2(U2());
        int i11 = (int) (jB2 >> 32);
        mutableRectV2.i(-Float.intBitsToFloat(i11));
        int i12 = (int) (jB2 & 4294967295L);
        mutableRectV2.k(-Float.intBitsToFloat(i12));
        mutableRectV2.j(M0() + Float.intBitsToFloat(i11));
        mutableRectV2.h(F0() + Float.intBitsToFloat(i12));
        f1 f1Var = this;
        while (f1Var != interfaceC2371a0F) {
            f1Var.A3(mutableRectV2, false, true);
            if (mutableRectV2.f()) {
                return u4.g.INSTANCE.a();
            }
            f1Var = f1Var.wrappedBy;
            kotlin.jvm.internal.s.f(f1Var);
        }
        return u4.d.a(mutableRectV2);
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public final p1 getLayer() {
        return this.layer;
    }

    @Override // kotlin.InterfaceC2371a0
    public u4.g T(InterfaceC2371a0 sourceCoordinates, boolean clipBounds) {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!sourceCoordinates.d()) {
            k5.a.c("LayoutCoordinates " + sourceCoordinates + " is not attached!");
        }
        f1 f1VarO3 = O3(sourceCoordinates);
        f1VarO3.o3();
        f1 f1VarH2 = H2(f1VarO3);
        MutableRect mutableRectV2 = V2();
        mutableRectV2.i(0.0f);
        mutableRectV2.k(0.0f);
        mutableRectV2.j((int) (sourceCoordinates.b() >> 32));
        mutableRectV2.h((int) (sourceCoordinates.b() & 4294967295L));
        f1 f1Var = f1VarO3;
        while (f1Var != f1VarH2) {
            boolean z11 = clipBounds;
            B3(f1Var, mutableRectV2, z11, false, 4, null);
            if (mutableRectV2.f()) {
                return u4.g.INSTANCE.a();
            }
            f1Var = f1Var.wrappedBy;
            kotlin.jvm.internal.s.f(f1Var);
            clipBounds = z11;
        }
        z2(f1VarH2, mutableRectV2, clipBounds);
        return u4.d.a(mutableRectV2);
    }

    /* JADX INFO: renamed from: T2 */
    public abstract t0 getLookaheadDelegate();

    public final long U2() {
        return this.layerDensity.i2(getLayoutNode().getViewConfiguration().e());
    }

    public final void U3(z30.l<? super d3, l30.j0> layerBlock, boolean forceUpdateLayerParameters) {
        q1 owner;
        if (!(layerBlock == null || this.explicitLayer == null)) {
            k5.a.a("layerBlock can't be provided when explicitLayer is provided");
        }
        j0 layoutNode = getLayoutNode();
        boolean z11 = (!forceUpdateLayerParameters && this.layerBlock == layerBlock && kotlin.jvm.internal.s.e(this.layerDensity, layoutNode.getDensity()) && this.layerLayoutDirection == layoutNode.getLayoutDirection()) ? false : true;
        this.layerDensity = layoutNode.getDensity();
        this.layerLayoutDirection = layoutNode.getLayoutDirection();
        if (layoutNode.d() && layerBlock != null) {
            this.layerBlock = layerBlock;
            if (this.layer != null) {
                if (z11) {
                    X3(this, false, 1, null);
                    return;
                }
                return;
            }
            p1 p1VarY = q1.y(n0.b(layoutNode), M2(), this.invalidateParentLayer, null, 4, null);
            p1VarY.e(getMeasuredSize());
            p1VarY.k(getPosition());
            this.layer = p1VarY;
            X3(this, false, 1, null);
            layoutNode.T1(true);
            this.invalidateParentLayer.invoke();
            return;
        }
        this.layerBlock = null;
        p1 p1Var = this.layer;
        if (p1Var != null) {
            if (!l3.a(p1Var.mo2getUnderlyingMatrixsQKQjiQ())) {
                layoutNode.s1();
            }
            p1Var.destroy();
            layoutNode.T1(true);
            this.invalidateParentLayer.invoke();
            if (d() && layoutNode.F() && (owner = layoutNode.getOwner()) != null) {
                owner.K(layoutNode);
            }
        }
        this.layer = null;
        this.lastLayerDrawingWasSkipped = false;
    }

    protected final MutableRect V2() {
        MutableRect mutableRect = this._rectCache;
        if (mutableRect != null) {
            return mutableRect;
        }
        MutableRect mutableRect2 = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
        this._rectCache = mutableRect2;
        return mutableRect2;
    }

    public abstract m.c X2();

    @Override // kotlin.InterfaceC2371a0
    public long Y(long relativeToLocal) {
        return n0.b(getLayoutNode()).i(u0(relativeToLocal));
    }

    /* JADX INFO: renamed from: Y2, reason: from getter */
    public final boolean getWasLayerBlockInvoked() {
        return this.wasLayerBlockInvoked;
    }

    protected final boolean Y3(long pointerPosition) {
        if ((((9187343241974906880L ^ (pointerPosition & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        p1 p1Var = this.layer;
        return p1Var == null || !this.isClipping || p1Var.i(pointerPosition);
    }

    @Override // kotlin.InterfaceC2371a0
    public long Z(InterfaceC2371a0 sourceCoordinates, long relativeToSource) {
        return v(sourceCoordinates, relativeToSource, true);
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final f1 getWrapped() {
        return this.wrapped;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void a1(long position, float zIndex, y4.c layer) {
        if (!this.forcePlaceWithLookaheadOffset) {
            y3(position, zIndex, null, layer);
            return;
        }
        t0 t0VarT2 = getLookaheadDelegate();
        kotlin.jvm.internal.s.f(t0VarT2);
        y3(t0VarT2.getPosition(), zIndex, null, layer);
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final f1 getWrappedBy() {
        return this.wrappedBy;
    }

    @Override // kotlin.InterfaceC2371a0
    public final long b() {
        return getMeasuredSize();
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1
    public void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) {
        if (!this.forcePlaceWithLookaheadOffset) {
            y3(position, zIndex, layerBlock, null);
            return;
        }
        t0 t0VarT2 = getLookaheadDelegate();
        kotlin.jvm.internal.s.f(t0VarT2);
        y3(t0VarT2.getPosition(), zIndex, layerBlock, null);
    }

    @Override // kotlin.InterfaceC2371a0
    public boolean d() {
        return X2().getIsAttached();
    }

    public final m.c d3(int type) {
        boolean zI = i1.i(type);
        m.c cVarX2 = X2();
        if (!zI && (cVarX2 = cVarX2.getParent()) == null) {
            return null;
        }
        for (m.c cVarE3 = e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & type) != 0; cVarE3 = cVarE3.getChild()) {
            if ((cVarE3.getKindSet() & type) != 0) {
                return cVarE3;
            }
            if (cVarE3 == cVarX2) {
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // kotlin.InterfaceC2464y0, kotlin.InterfaceC2454v
    /* JADX INFO: renamed from: e */
    public Object getParentData() {
        if (!getLayoutNode().getNodes().p(h1.a(64))) {
            return null;
        }
        X2();
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        for (m.c tail = getLayoutNode().getNodes().getTail(); tail != null; tail = tail.getParent()) {
            if ((h1.a(64) & tail.getKindSet()) != 0) {
                int iA = h1.a(64);
                b4.c cVar = null;
                m.c cVarJ = tail;
                while (cVarJ != 0) {
                    if (cVarJ instanceof t1) {
                        n0Var.f45123a = ((t1) cVarJ).u(getLayoutNode().getDensity(), n0Var.f45123a);
                    } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                        m.c cVarA3 = ((m) cVarJ).getDelegate();
                        int i11 = 0;
                        cVarJ = cVarJ;
                        while (cVarA3 != null) {
                            if ((cVarA3.getKindSet() & iA) != 0) {
                                i11++;
                                if (i11 == 1) {
                                    cVarJ = cVarA3;
                                } else {
                                    if (cVar == null) {
                                        cVar = new b4.c(new m.c[16], 0);
                                    }
                                    if (cVarJ != 0) {
                                        cVar.b(cVarJ);
                                        cVarJ = 0;
                                    }
                                    cVar.b(cVarA3);
                                }
                            }
                            cVarA3 = cVarA3.getChild();
                            cVarJ = cVarJ;
                        }
                        if (i11 == 1) {
                        }
                    }
                    cVarJ = n5.k.j(cVar);
                }
            }
        }
        return n0Var.f45123a;
    }

    @Override // l6.e
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // kotlin.InterfaceC2457w
    public l6.u getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    @Override // kotlin.InterfaceC2371a0
    public long h(long relativeToScreen) {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return Z(C2375b0.f(this), n0.b(getLayoutNode()).h(relativeToScreen));
    }

    @Override // kotlin.InterfaceC2371a0
    public void h0(float[] matrix) {
        q1 q1VarB = n0.b(getLayoutNode());
        f1 f1VarO3 = O3(C2375b0.f(this));
        T3(f1VarO3, matrix);
        if (q1VarB instanceof h5.h) {
            ((h5.h) q1VarB).n(matrix);
            return;
        }
        long j11 = C2375b0.j(f1VarO3);
        if ((9223372034707292159L & j11) != 9205357640488583168L) {
            k3.q(matrix, Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), 0.0f);
        }
    }

    @Override // n5.s0, n5.x0
    /* JADX INFO: renamed from: h2, reason: from getter */
    public j0 getLayoutNode() {
        return this.layoutNode;
    }

    public final void h3(f hitTestSource, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
        boolean z11;
        m.c cVarD3 = d3(hitTestSource.a());
        boolean z12 = false;
        if (!Y3(pointerPosition)) {
            if (h5.m0.i(pointerType, h5.m0.INSTANCE.d())) {
                float fC2 = C2(pointerPosition, U2());
                if ((Float.floatToRawIntBits(fC2) & Integer.MAX_VALUE) >= 2139095040 || !hitTestResult.r(fC2, false)) {
                    return;
                }
                g3(cVarD3, hitTestSource, pointerPosition, hitTestResult, pointerType, false, fC2);
                return;
            }
            return;
        }
        if (cVarD3 == null) {
            i3(hitTestSource, pointerPosition, hitTestResult, pointerType, isInLayer);
            return;
        }
        if (l3(pointerPosition)) {
            f3(cVarD3, hitTestSource, pointerPosition, hitTestResult, pointerType, isInLayer);
            return;
        }
        float fC22 = !h5.m0.i(pointerType, h5.m0.INSTANCE.d()) ? Float.POSITIVE_INFINITY : C2(pointerPosition, U2());
        if ((Float.floatToRawIntBits(fC22) & Integer.MAX_VALUE) < 2139095040) {
            z11 = isInLayer;
            if (hitTestResult.r(fC22, z11)) {
                z12 = true;
            }
        } else {
            z11 = isInLayer;
        }
        w3(cVarD3, hitTestSource, pointerPosition, hitTestResult, pointerType, z11, fC22, z12);
    }

    public void i3(f hitTestSource, long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
        f1 f1Var = this.wrapped;
        if (f1Var != null) {
            f1Var.h3(hitTestSource, J2(f1Var, pointerPosition, false, 2, null), hitTestResult, pointerType, isInLayer);
        }
    }

    public void j3() {
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.invalidate();
            return;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            f1Var.j3();
        }
    }

    protected final boolean l3(long pointerPosition) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (pointerPosition & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) M0()) && fIntBitsToFloat2 < ((float) F0());
    }

    @Override // n5.r1
    public boolean m1() {
        return (this.layer == null || this.released || !getLayoutNode().d()) ? false : true;
    }

    public final boolean m3() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        f1 f1Var = this.wrappedBy;
        if (f1Var != null) {
            return f1Var.m3();
        }
        return false;
    }

    @Override // kotlin.InterfaceC2371a0
    public long o(long relativeToLocal) {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return n0.b(getLayoutNode()).o(u0(relativeToLocal));
    }

    public final void o3() {
        getLayoutNode().getLayoutDelegate().H();
    }

    public void p3() {
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.invalidate();
        }
    }

    public final void q3() {
        C3();
        if (getLayoutNode().F()) {
            v3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8 */
    protected void r3(int width, int height) {
        f1 f1Var;
        p1 p1Var = this.layer;
        if (p1Var != null) {
            p1Var.e(l6.s.c((((long) width) << 32) | (((long) height) & 4294967295L)));
        } else if (getLayoutNode().F() && (f1Var = this.wrappedBy) != null) {
            f1Var.j3();
        }
        d1(l6.s.c((((long) height) & 4294967295L) | (((long) width) << 32)));
        if (this.layerBlock != null) {
            W3(false);
        }
        int iA = h1.a(4);
        boolean zI = i1.i(iA);
        m.c cVarX2 = X2();
        if (zI || (cVarX2 = cVarX2.getParent()) != null) {
            for (m.c cVarE3 = e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & iA) != 0; cVarE3 = cVarE3.getChild()) {
                if ((cVarE3.getKindSet() & iA) != 0) {
                    m.c cVarJ = cVarE3;
                    b4.c cVar = null;
                    while (cVarJ != 0) {
                        if (cVarJ instanceof t) {
                            ((t) cVarJ).H1();
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                            m.c cVarA3 = ((m) cVarJ).getDelegate();
                            int i11 = 0;
                            cVarJ = cVarJ;
                            while (cVarA3 != null) {
                                if ((cVarA3.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = cVarA3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != 0) {
                                            cVar.b(cVarJ);
                                            cVarJ = 0;
                                        }
                                        cVar.b(cVarA3);
                                    }
                                }
                                cVarA3 = cVarA3.getChild();
                                cVarJ = cVarJ;
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = n5.k.j(cVar);
                    }
                }
                if (cVarE3 == cVarX2) {
                    break;
                }
            }
        }
        q1 owner = getLayoutNode().getOwner();
        if (owner != null) {
            owner.K(getLayoutNode());
        }
    }

    @Override // kotlin.InterfaceC2371a0
    public final InterfaceC2371a0 s0() {
        if (!d()) {
            StringBuilder sb2 = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (j0 layoutNode = getLayoutNode(); layoutNode != null; layoutNode = layoutNode.C0()) {
                sb2.append('\n');
                kotlin.jvm.internal.s.h(sb2, "append(...)");
                sb2.append("|");
                sb2.append(layoutNode);
                sb2.append(" isAttached=");
                sb2.append(layoutNode.d());
                sb2.append(" modifier=");
                sb2.append(layoutNode.get_modifier());
                sb2.append(" tail=");
                sb2.append(X2());
            }
            k5.a.c(sb2.toString());
        }
        o3();
        return getLayoutNode().y0().wrappedBy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public final void s3() {
        m.c parent;
        if (c3(h1.a(128))) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                int iA = h1.a(128);
                boolean zI = i1.i(iA);
                if (!zI) {
                    parent = X2().getParent();
                    if (parent == null) {
                    }
                    l30.j0 j0Var = l30.j0.f45804a;
                    companion.l(gVarD, gVarE, lVarG);
                }
                parent = X2();
                for (m.c cVarE3 = e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & iA) != 0; cVarE3 = cVarE3.getChild()) {
                    if ((cVarE3.getKindSet() & iA) != 0) {
                        b4.c cVar = null;
                        m.c cVarJ = cVarE3;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof d0) {
                                ((d0) cVarJ).h(getMeasuredSize());
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c cVarA3 = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (cVarA3 != null) {
                                    if ((cVarA3.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = cVarA3;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar.b(cVarA3);
                                        }
                                    }
                                    cVarA3 = cVarA3.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar);
                        }
                    }
                    if (cVarE3 == parent) {
                        break;
                    }
                }
                l30.j0 j0Var2 = l30.j0.f45804a;
                companion.l(gVarD, gVarE, lVarG);
            } catch (Throwable th2) {
                companion.l(gVarD, gVarE, lVarG);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void t3() {
        int iA = h1.a(4194304);
        boolean zI = i1.i(iA);
        m.c cVarX2 = X2();
        if (!zI && (cVarX2 = cVarX2.getParent()) == null) {
            return;
        }
        for (m.c cVarE3 = e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & iA) != 0; cVarE3 = cVarE3.getChild()) {
            if ((cVarE3.getKindSet() & iA) != 0) {
                m.c cVarJ = cVarE3;
                b4.c cVar = null;
                while (cVarJ != 0) {
                    if (cVarJ instanceof d0) {
                        ((d0) cVarJ).o(this);
                    } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                        m.c cVarA3 = ((m) cVarJ).getDelegate();
                        int i11 = 0;
                        cVarJ = cVarJ;
                        while (cVarA3 != null) {
                            if ((cVarA3.getKindSet() & iA) != 0) {
                                i11++;
                                if (i11 == 1) {
                                    cVarJ = cVarA3;
                                } else {
                                    if (cVar == null) {
                                        cVar = new b4.c(new m.c[16], 0);
                                    }
                                    if (cVarJ != 0) {
                                        cVar.b(cVarJ);
                                        cVarJ = 0;
                                    }
                                    cVar.b(cVarA3);
                                }
                            }
                            cVarA3 = cVarA3.getChild();
                            cVarJ = cVarJ;
                        }
                        if (i11 == 1) {
                        }
                    }
                    cVarJ = n5.k.j(cVar);
                }
            }
            if (cVarE3 == cVarX2) {
                return;
            }
        }
    }

    @Override // kotlin.InterfaceC2371a0
    public long u0(long relativeToLocal) {
        if (!d()) {
            k5.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        o3();
        long jQ3 = relativeToLocal;
        for (f1 f1Var = this; f1Var != null; f1Var = f1Var.wrappedBy) {
            if (o4.i.isRectManagerOffsetUsageFromLayoutCoordinatesEnabled) {
                j0 layoutNode = f1Var.getLayoutNode();
                if (f1Var == layoutNode.y0() && !layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot()) {
                    long jD = n0.b(layoutNode).getRectManager().d(layoutNode);
                    if (!l6.o.h(jD, l6.o.INSTANCE.a())) {
                        return l6.p.c(jQ3, jD);
                    }
                }
            }
            jQ3 = Q3(f1Var, jQ3, false, 2, null);
        }
        return jQ3;
    }

    public final void u3() {
        this.released = true;
        this.invalidateParentLayer.invoke();
        C3();
        if (l6.o.h(getPosition(), l6.o.INSTANCE.b())) {
            return;
        }
        getLayoutNode().s1();
    }

    @Override // kotlin.InterfaceC2371a0
    public long v(InterfaceC2371a0 sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (sourceCoordinates instanceof C2431p0) {
            C2431p0 c2431p0 = (C2431p0) sourceCoordinates;
            c2431p0.a().o3();
            return u4.e.e(c2431p0.v(this, u4.e.e(relativeToSource ^ (-9223372034707292160L)), includeMotionFrameOfReference) ^ (-9223372034707292160L));
        }
        f1 f1VarO3 = O3(sourceCoordinates);
        f1VarO3.o3();
        f1 f1VarH2 = H2(f1VarO3);
        while (f1VarO3 != f1VarH2) {
            relativeToSource = f1VarO3.P3(relativeToSource, includeMotionFrameOfReference);
            f1VarO3 = f1VarO3.wrappedBy;
            kotlin.jvm.internal.s.f(f1VarO3);
        }
        return A2(f1VarH2, relativeToSource, includeMotionFrameOfReference);
    }

    @Override // n5.s0
    public s0 v1() {
        return this.wrapped;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void v3() {
        if (c3(h1.a(1048576))) {
            int iA = h1.a(1048576);
            boolean zI = i1.i(iA);
            m.c cVarX2 = X2();
            if (!zI && (cVarX2 = cVarX2.getParent()) == null) {
                return;
            }
            for (m.c cVarE3 = e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & iA) != 0; cVarE3 = cVarE3.getChild()) {
                if ((cVarE3.getKindSet() & iA) != 0) {
                    m.c cVarJ = cVarE3;
                    b4.c cVar = null;
                    while (cVarJ != 0) {
                        if (cVarJ instanceof l2) {
                            ((l2) cVarJ).u2();
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                            m.c cVarA3 = ((m) cVarJ).getDelegate();
                            int i11 = 0;
                            cVarJ = cVarJ;
                            while (cVarA3 != null) {
                                if ((cVarA3.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = cVarA3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != 0) {
                                            cVar.b(cVarJ);
                                            cVarJ = 0;
                                        }
                                        cVar.b(cVarA3);
                                    }
                                }
                                cVarA3 = cVarA3.getChild();
                                cVarJ = cVarJ;
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = n5.k.j(cVar);
                    }
                }
                if (cVarE3 == cVarX2) {
                    return;
                }
            }
        }
    }

    @Override // n5.s0
    public boolean w1() {
        return this._measureResult != null;
    }

    @Override // n5.s0
    public InterfaceC2458w0 x1() {
        InterfaceC2458w0 interfaceC2458w0 = this._measureResult;
        if (interfaceC2458w0 != null) {
            return interfaceC2458w0;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    public void x3(v4.l1 canvas, y4.c graphicsLayer) {
        f1 f1Var = this.wrapped;
        if (f1Var != null) {
            f1Var.D2(canvas, graphicsLayer);
        }
    }

    @Override // n5.s0
    public s0 y1() {
        return this.wrappedBy;
    }

    public final void z3(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock, y4.c layer) {
        y3(l6.o.m(position, getApparentToRealOffset()), zIndex, layerBlock, layer);
    }

    @Override // n5.s0
    public InterfaceC2371a0 D() {
        return this;
    }
}
