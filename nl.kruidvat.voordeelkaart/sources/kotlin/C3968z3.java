package kotlin;

import androidx.compose.runtime.ComposeRuntimeError;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.runtime.snapshots.h;
import com.adyen.threeds2.R;
import f2.a1;
import f2.b1;
import f2.g1;
import f2.h1;
import f2.i1;
import f2.q0;
import f2.t0;
import f2.u0;
import f70.a0;
import f70.b2;
import f70.d2;
import f70.i;
import f70.n;
import f70.o0;
import f70.p1;
import h4.u;
import i70.b0;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import l30.z;
import m20.a;
import n4.o;
import n4.t;
import p30.h;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: z3.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 á\u00012\u00020\u0001:\u0004}fRLB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u000bJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010!J\u0010\u0010&\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b&\u0010'J:\u0010.\u001a\u00020\u00072(\u0010-\u001a$\b\u0001\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070+\u0012\u0006\u0012\u0004\u0018\u00010,0(H\u0082@¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b0\u0010!J)\u00103\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020,\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J3\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u001a2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020,\u0018\u000101H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u000bJ#\u0010;\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00070:2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b;\u0010<J3\u0010=\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00070:2\u0006\u0010\u001f\u001a\u00020\u00152\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020,\u0018\u000101H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bC\u0010'J\r\u0010D\u001a\u00020\u0007¢\u0006\u0004\bD\u0010\u000bJ\u0010\u0010E\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bE\u0010'J\u001d\u0010I\u001a\u00020H2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00070FH\u0016¢\u0006\u0004\bI\u0010JJ%\u0010L\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00152\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070FH\u0010¢\u0006\u0004\bL\u0010MJ3\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0P2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010O\u001a\u00020N2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070FH\u0010¢\u0006\u0004\bR\u0010SJ3\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0P2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010O\u001a\u00020N2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020Q0PH\u0010¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020QH\u0010¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010\u000bJ\r\u0010[\u001a\u00020\u0007¢\u0006\u0004\b[\u0010\u000bJ\u001d\u0010_\u001a\u00020\u00072\f\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\H\u0010¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0010¢\u0006\u0004\ba\u0010!J\u0017\u0010b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0010¢\u0006\u0004\bb\u0010!J\u0017\u0010d\u001a\u00020\u00072\u0006\u0010c\u001a\u000205H\u0010¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020\u00072\u0006\u0010c\u001a\u000205H\u0010¢\u0006\u0004\bf\u0010eJ+\u0010k\u001a\u00020\u00072\u0006\u0010c\u001a\u0002052\u0006\u0010h\u001a\u00020g2\n\u0010j\u001a\u0006\u0012\u0002\b\u00030iH\u0010¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0015H\u0010¢\u0006\u0004\bm\u0010!J\u0019\u0010n\u001a\u0004\u0018\u00010g2\u0006\u0010c\u001a\u000205H\u0010¢\u0006\u0004\bn\u0010oR$\u0010u\u001a\u00020p2\u0006\u0010q\u001a\u00020p8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010r\u001a\u0004\bs\u0010tR\u0014\u0010x\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010wR\u0014\u0010{\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010zR\u0018\u0010\u007f\u001a\u00060,j\u0002`|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u0080\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u008a\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001R\u001f\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020,018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0087\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u0002050\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0087\u0001R-\u0010\u009a\u0001\u001a\u0018\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010,0\u0097\u0001\u0012\u0004\u0012\u0002050\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009d\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010\u009c\u0001R#\u0010\u009f\u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020g0\u009e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010\u0099\u0001R#\u0010 \u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002050\u0096\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bk\u0010\u0099\u0001R!\u0010¡\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u0087\u0001R \u0010£\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010¢\u0001R \u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010¤\u0001R\u001a\u0010©\u0001\u001a\u00030¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010«\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010ª\u0001R\u001b\u0010®\u0001\u001a\u0005\u0018\u00010¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010\u00ad\u0001R\u0018\u0010¯\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010ª\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R&\u0010¸\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020Q\u0018\u0001010µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0017\u0010»\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010º\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b\u0092\u0001\u0010¾\u0001R*\u0010Ä\u0001\u001a\f\u0012\u0005\u0012\u00030À\u0001\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\bÁ\u0001\u0010Â\u0001\u0012\u0005\bÃ\u0001\u0010\u000bR\u001c\u0010È\u0001\u001a\u00070Å\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0016\u0010Ê\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\u000eR\u0016\u0010Ì\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u000eR\u0016\u0010Î\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010\u000eR\u0016\u0010Ð\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010\u000eR\u0016\u0010Ò\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010\u000eR\u0016\u0010Ô\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÓ\u0001\u0010\u000eR\u001c\u0010Ø\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010Õ\u00018F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ú\u0001\u001a\u00070pj\u0003`Ù\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010tR\u0015\u0010Û\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010Ü\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u000eR\u0016\u0010Ý\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u000eR\u0016\u0010Þ\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u000eR\u0019\u0010\u001f\u001a\u0005\u0018\u00010ß\u00018PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010à\u0001¨\u0006â\u0001"}, d2 = {"Lz3/z3;", "Lz3/e0;", "Lp30/h;", "effectCoroutineContext", "<init>", "(Lp30/h;)V", "Lf70/n;", "Ll30/j0;", "p0", "()Lf70/n;", "F0", "()V", "", "R0", "()Z", "Lf70/b2;", "callingJob", "U0", "(Lf70/b2;)V", "", "e", "Lz3/w0;", "failedInitialComposition", "recoverable", "M0", "(Ljava/lang/Throwable;Lz3/w0;Z)V", "", "C0", "()Ljava/util/List;", "D0", "n0", "composition", "V0", "(Lz3/w0;)V", "i0", "T0", "Y0", "S0", "k0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Lf70/o0;", "Lz3/y1;", "Lkotlin/coroutines/Continuation;", "", "block", "Q0", "(Lz30/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H0", "Lf2/u0;", "modifiedValues", "K0", "(Lz3/w0;Lf2/u0;)Lz3/w0;", "Lz3/e2;", "references", "J0", "(Ljava/util/List;Lf2/u0;)Ljava/util/List;", "q0", "Lkotlin/Function1;", "O0", "(Lz3/w0;)Lz30/l;", "Z0", "(Lz3/w0;Lf2/u0;)Lz30/l;", "Landroidx/compose/runtime/snapshots/b;", "snapshot", "j0", "(Landroidx/compose/runtime/snapshots/b;)V", "X0", "m0", "B0", "Lkotlin/Function0;", "action", "Lz3/h;", "w", "(Lz30/a;)Lz3/h;", "content", "a", "(Lz3/w0;Lz30/p;)V", "Lz3/n4;", "shouldPause", "Lf2/h1;", "Lz3/p3;", "b", "(Lz3/w0;Lz3/n4;Lz30/p;)Lf2/h1;", "invalidScopes", "r", "(Lz3/w0;Lz3/n4;Lf2/h1;)Lf2/h1;", "scope", "u", "(Lz3/p3;)V", "G0", "W0", "", "Ln4/g;", "table", "s", "(Ljava/util/Set;)V", "z", "o", "reference", "n", "(Lz3/e2;)V", "c", "Lz3/d2;", "data", "Lz3/d;", "applier", "p", "(Lz3/e2;Lz3/d2;Lz3/d;)V", "v", "q", "(Lz3/e2;)Lz3/d2;", "", "value", "J", "t0", "()J", "changeCount", "Lz3/f;", "Lz3/f;", "broadcastFrameClock", "Lz3/p2;", "Lz3/p2;", "nextFrameEndCallbackQueue", "Landroidx/compose/runtime/platform/SynchronizedObject;", "d", "Ljava/lang/Object;", "stateLock", "Lf70/b2;", "runnerJob", "f", "Ljava/lang/Throwable;", "closeCause", "", "g", "Ljava/util/List;", "_knownCompositions", "h", "_knownCompositionsCache", "i", "Lf2/u0;", "snapshotInvalidations", "Lb4/c;", "j", "Lb4/c;", "compositionInvalidations", "k", "compositionsAwaitingApply", "l", "movableContentAwaitingInsert", "Lb4/b;", "Lz3/b2;", "m", "Lf2/t0;", "movableContentRemoved", "Lz3/k2;", "Lz3/k2;", "movableContentNestedStatesAvailable", "Lf2/t0;", "movableContentStatesAvailable", "movableContentNestedExtractionsPending", "failedCompositions", "Ljava/util/Set;", "compositionsRemoved", "Lf70/n;", "workContinuation", "", "t", "I", "concurrentCompositionsOutstanding", "Z", "isClosed", "Lz3/z3$b;", "Lz3/z3$b;", "errorState", "frameClockPaused", "Li70/b0;", "Lz3/z3$d;", "x", "Li70/b0;", "_state", "Lh4/u;", "y", "Lh4/u;", "pausedScopes", "Lf70/a0;", "Lf70/a0;", "effectJob", "A", "Lp30/h;", "()Lp30/h;", "Lf2/q0;", "Ln4/o;", "B", "Lf2/q0;", "getRegistrationObservers$annotations", "registrationObservers", "Lz3/z3$c;", "C", "Lz3/z3$c;", "recomposerInfo", "w0", "hasBroadcastFrameClockAwaitersLocked", "y0", "hasNextFrameEndAwaitersLocked", "v0", "hasBroadcastFrameClockAwaiters", "A0", "shouldKeepRecomposing", "z0", "hasSchedulingWork", "x0", "hasFrameWorkLocked", "Li70/p0;", "u0", "()Li70/p0;", "currentState", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "collectingCallByInformation", "collectingParameterInformation", "collectingSourceInformation", "stackTraceEnabled", "Lz3/d0;", "()Lz3/d0;", a.f49006c, "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3968z3 extends AbstractC3818e0 {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int E = 8;
    private static final b0<c4.g<c>> F = r0.a(c4.a.c());
    private static final AtomicReference<Boolean> G = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final h effectCoroutineContext;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private q0<o> registrationObservers;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final c recomposerInfo;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long changeCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C3824f broadcastFrameClock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C3897p2 nextFrameEndCallbackQueue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Object stateLock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b2 runnerJob;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Throwable closeCause;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<InterfaceC3944w0> _knownCompositions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private List<? extends InterfaceC3944w0> _knownCompositionsCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private u0<Object> snapshotInvalidations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b4.c<InterfaceC3944w0> compositionInvalidations;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<InterfaceC3944w0> compositionsAwaitingApply;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final List<C3820e2> movableContentAwaitingInsert;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> movableContentRemoved;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final C3862k2 movableContentNestedStatesAvailable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final t0<C3820e2, C3813d2> movableContentStatesAvailable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> movableContentNestedExtractionsPending;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private List<InterfaceC3944w0> failedCompositions;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Set<InterfaceC3944w0> compositionsRemoved;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private n<? super j0> workContinuation;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int concurrentCompositionsOutstanding;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private b errorState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean frameClockPaused;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b0<d> _state;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final u<u0<C3898p3>> pausedScopes;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final a0 effectJob;

    /* JADX INFO: renamed from: z3.z3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR$\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004R\u00020\u00050\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz3/z3$a;", "", "<init>", "()V", "Lz3/z3$c;", "Lz3/z3;", "info", "Ll30/j0;", "c", "(Lz3/z3$c;)V", "d", "Li70/b0;", "Lc4/g;", "_runningRecomposers", "Li70/b0;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Landroidx/compose/runtime/internal/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(c info) {
            c4.g gVar;
            c4.g gVarAdd;
            do {
                gVar = (c4.g) C3968z3.F.getValue();
                gVarAdd = gVar.add(info);
                if (gVar == gVarAdd) {
                    return;
                }
            } while (!C3968z3.F.d(gVar, gVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(c info) {
            c4.g gVar;
            c4.g gVarRemove;
            do {
                gVar = (c4.g) C3968z3.F.getValue();
                gVarRemove = gVar.remove(info);
                if (gVar == gVarRemove) {
                    return;
                }
            } while (!C3968z3.F.d(gVar, gVarRemove));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: z3.z3$b */
    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz3/z3$b;", "", "", "recoverable", "", "cause", "<init>", "(ZLjava/lang/Throwable;)V", "a", "Z", "getRecoverable", "()Z", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean recoverable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Throwable cause;

        public b(boolean z11, Throwable th2) {
            this.recoverable = z11;
            this.cause = th2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public Throwable getCause() {
            return this.cause;
        }
    }

    /* JADX INFO: renamed from: z3.z3$c */
    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz3/z3$c;", "", "<init>", "(Lz3/z3;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c {
        public c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z3.z3$d */
    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lz3/z3$d;", "", "<init>", "(Ljava/lang/String;I)V", "ShutDown", "ShuttingDown", "Inactive", "InactivePendingWork", "Idle", "PendingWork", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d ShutDown = new d("ShutDown", 0);
        public static final d ShuttingDown = new d("ShuttingDown", 1);
        public static final d Inactive = new d("Inactive", 2);
        public static final d InactivePendingWork = new d("InactivePendingWork", 3);
        public static final d Idle = new d("Idle", 4);
        public static final d PendingWork = new d("PendingWork", 5);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{ShutDown, ShuttingDown, Inactive, InactivePendingWork, Idle, PendingWork};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: z3.z3$e */
    /* JADX INFO: compiled from: Recomposer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.runtime.Recomposer$join$2", f = "Recomposer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz3/z3$d;", "it", "", "<anonymous>", "(Lz3/z3$d;)Z"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<d, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f91881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f91882b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d dVar, Continuation<? super Boolean> continuation) {
            return ((e) create(dVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.f91882b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f91881a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(((d) this.f91882b) == d.ShutDown);
        }
    }

    /* JADX INFO: renamed from: z3.z3$f */
    /* JADX INFO: compiled from: Recomposer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f91883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f91884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f91885c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<o0, InterfaceC3959y1, Continuation<? super j0>, Object> f91887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3959y1 f91888f;

        /* JADX INFO: renamed from: z3.z3$f$a */
        /* JADX INFO: compiled from: Recomposer.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f91889a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f91890b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ q<o0, InterfaceC3959y1, Continuation<? super j0>, Object> f91891c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3959y1 f91892d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super o0, ? super InterfaceC3959y1, ? super Continuation<? super j0>, ? extends Object> qVar, InterfaceC3959y1 interfaceC3959y1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f91891c = qVar;
                this.f91892d = interfaceC3959y1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f91891c, this.f91892d, continuation);
                aVar.f91890b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f91889a;
                if (i11 == 0) {
                    v.b(obj);
                    o0 o0Var = (o0) this.f91890b;
                    q<o0, InterfaceC3959y1, Continuation<? super j0>, Object> qVar = this.f91891c;
                    InterfaceC3959y1 interfaceC3959y1 = this.f91892d;
                    this.f91889a = 1;
                    if (qVar.invoke(o0Var, interfaceC3959y1, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(q<? super o0, ? super InterfaceC3959y1, ? super Continuation<? super j0>, ? extends Object> qVar, InterfaceC3959y1 interfaceC3959y1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f91887e = qVar;
            this.f91888f = interfaceC3959y1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final l30.j0 l(kotlin.C3968z3 r17, java.util.Set r18, androidx.compose.runtime.snapshots.g r19) {
            /*
                r0 = r18
                java.lang.Object r1 = kotlin.C3968z3.U(r17)
                monitor-enter(r1)
                i70.b0 r2 = kotlin.C3968z3.W(r17)     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L6f
                z3.z3$d r2 = (kotlin.C3968z3.d) r2     // Catch: java.lang.Throwable -> L6f
                z3.z3$d r3 = kotlin.C3968z3.d.Idle     // Catch: java.lang.Throwable -> L6f
                int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L6f
                if (r2 < 0) goto Laa
                f2.u0 r2 = kotlin.C3968z3.T(r17)     // Catch: java.lang.Throwable -> L6f
                boolean r3 = r0 instanceof b4.e     // Catch: java.lang.Throwable -> L6f
                r4 = 1
                if (r3 == 0) goto L7f
                b4.e r0 = (b4.e) r0     // Catch: java.lang.Throwable -> L6f
                f2.h1 r0 = r0.b()     // Catch: java.lang.Throwable -> L6f
                java.lang.Object[] r3 = r0.elements     // Catch: java.lang.Throwable -> L6f
                long[] r0 = r0.metadata     // Catch: java.lang.Throwable -> L6f
                int r5 = r0.length     // Catch: java.lang.Throwable -> L6f
                int r5 = r5 + (-2)
                if (r5 < 0) goto La5
                r6 = 0
                r7 = r6
            L33:
                r8 = r0[r7]     // Catch: java.lang.Throwable -> L6f
                long r10 = ~r8     // Catch: java.lang.Throwable -> L6f
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L7a
                int r10 = r7 - r5
                int r10 = ~r10     // Catch: java.lang.Throwable -> L6f
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L4d:
                if (r12 >= r10) goto L78
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L74
                int r13 = r7 << 3
                int r13 = r13 + r12
                r13 = r3[r13]     // Catch: java.lang.Throwable -> L6f
                boolean r14 = r13 instanceof l4.j0     // Catch: java.lang.Throwable -> L6f
                if (r14 == 0) goto L71
                r14 = r13
                l4.j0 r14 = (l4.j0) r14     // Catch: java.lang.Throwable -> L6f
                int r15 = androidx.compose.runtime.snapshots.e.a(r4)     // Catch: java.lang.Throwable -> L6f
                boolean r14 = r14.z(r15)     // Catch: java.lang.Throwable -> L6f
                if (r14 != 0) goto L71
                goto L74
            L6f:
                r0 = move-exception
                goto Lbc
            L71:
                r2.h(r13)     // Catch: java.lang.Throwable -> L6f
            L74:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L4d
            L78:
                if (r10 != r11) goto La5
            L7a:
                if (r7 == r5) goto La5
                int r7 = r7 + 1
                goto L33
            L7f:
                java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L6f
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6f
            L85:
                boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L6f
                if (r3 == 0) goto La5
                java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L6f
                boolean r5 = r3 instanceof l4.j0     // Catch: java.lang.Throwable -> L6f
                if (r5 == 0) goto La1
                r5 = r3
                l4.j0 r5 = (l4.j0) r5     // Catch: java.lang.Throwable -> L6f
                int r6 = androidx.compose.runtime.snapshots.e.a(r4)     // Catch: java.lang.Throwable -> L6f
                boolean r5 = r5.z(r6)     // Catch: java.lang.Throwable -> L6f
                if (r5 != 0) goto La1
                goto L85
            La1:
                r2.h(r3)     // Catch: java.lang.Throwable -> L6f
                goto L85
            La5:
                f70.n r0 = kotlin.C3968z3.I(r17)     // Catch: java.lang.Throwable -> L6f
                goto Lab
            Laa:
                r0 = 0
            Lab:
                monitor-exit(r1)
                if (r0 == 0) goto Lb9
                l30.u$a r1 = l30.u.INSTANCE
                l30.j0 r1 = l30.j0.f45804a
                java.lang.Object r1 = l30.u.b(r1)
                r0.resumeWith(r1)
            Lb9:
                l30.j0 r0 = l30.j0.f45804a
                return r0
            Lbc:
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.f.l(z3.z3, java.util.Set, androidx.compose.runtime.snapshots.g):l30.j0");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = C3968z3.this.new f(this.f91887e, this.f91888f, continuation);
            fVar.f91885c = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: z3.z3$g */
    /* JADX INFO: compiled from: Recomposer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", l = {598, 609}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lz3/y1;", "parentFrameClock", "Ll30/j0;", "<anonymous>", "(Lf70/o0;Lz3/y1;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends m implements q<o0, InterfaceC3959y1, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f91893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f91894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f91895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f91896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f91897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f91898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f91899g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f91900h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f91901i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f91902j;

        g(Continuation<? super g> continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static final void m(kotlin.C3968z3 r22, java.util.List<kotlin.InterfaceC3944w0> r23, java.util.List<kotlin.C3820e2> r24, java.util.List<kotlin.InterfaceC3944w0> r25, f2.u0<kotlin.InterfaceC3944w0> r26, f2.u0<kotlin.InterfaceC3944w0> r27, f2.u0<java.lang.Object> r28, f2.u0<kotlin.InterfaceC3944w0> r29) {
            /*
                Method dump skipped, instruction units count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.g.m(z3.z3, java.util.List, java.util.List, java.util.List, f2.u0, f2.u0, f2.u0, f2.u0):void");
        }

        private static final void n(List<C3820e2> list, C3968z3 c3968z3) {
            list.clear();
            synchronized (c3968z3.stateLock) {
                try {
                    List list2 = c3968z3.movableContentAwaitingInsert;
                    int size = list2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        list.add((C3820e2) list2.get(i11));
                    }
                    c3968z3.movableContentAwaitingInsert.clear();
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:111:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
        /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20, types: [int] */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v22, types: [int] */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r4v15, types: [int] */
        /* JADX WARN: Type inference failed for: r4v22, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v24 */
        /* JADX WARN: Type inference failed for: r5v8, types: [T[], java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final l30.j0 o(kotlin.C3968z3 r23, f2.u0 r24, f2.u0 r25, java.util.List r26, java.util.List r27, f2.u0 r28, java.util.List r29, f2.u0 r30, java.util.Set r31, long r32) {
            /*
                Method dump skipped, instruction units count: 897
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.g.o(z3.z3, f2.u0, f2.u0, java.util.List, java.util.List, f2.u0, java.util.List, f2.u0, java.util.Set, long):l30.j0");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0121  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0118 -> B:12:0x00ac). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.q
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o0 o0Var, InterfaceC3959y1 interfaceC3959y1, Continuation<? super j0> continuation) {
            g gVar = C3968z3.this.new g(continuation);
            gVar.f91902j = interfaceC3959y1;
            return gVar.invokeSuspend(j0.f45804a);
        }
    }

    public C3968z3(h hVar) {
        C3824f c3824f = new C3824f(new z30.a() { // from class: z3.u3
            @Override // z30.a
            public final Object invoke() {
                return C3968z3.l0(this.f91775a);
            }
        });
        this.broadcastFrameClock = c3824f;
        this.nextFrameEndCallbackQueue = new C3897p2(new z30.a() { // from class: z3.v3
            @Override // z30.a
            public final Object invoke() {
                return C3968z3.E0(this.f91780a);
            }
        });
        this.stateLock = new Object();
        this._knownCompositions = new ArrayList();
        this.snapshotInvalidations = new u0<>(0, 1, null);
        this.compositionInvalidations = new b4.c<>(new InterfaceC3944w0[16], 0);
        this.compositionsAwaitingApply = new ArrayList();
        this.movableContentAwaitingInsert = new ArrayList();
        this.movableContentRemoved = b4.b.e(null, 1, null);
        this.movableContentNestedStatesAvailable = new C3862k2();
        this.movableContentStatesAvailable = g1.c();
        this.movableContentNestedExtractionsPending = b4.b.e(null, 1, null);
        this._state = r0.a(d.Inactive);
        this.pausedScopes = new u<>();
        a0 a0VarA = d2.a((b2) hVar.get(b2.INSTANCE));
        a0VarA.W0(new l() { // from class: z3.w3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3968z3.r0(this.f91784a, (Throwable) obj);
            }
        });
        this.effectJob = a0VarA;
        this.effectCoroutineContext = hVar.plus(c3824f).plus(a0VarA);
        this.recomposerInfo = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A0() {
        boolean z11;
        synchronized (this.stateLock) {
            z11 = this.isClosed;
        }
        if (!z11) {
            return true;
        }
        Iterator<b2> it = this.effectJob.f().iterator();
        while (it.hasNext()) {
            if (it.next().e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<InterfaceC3944w0> C0() {
        List<InterfaceC3944w0> listD0;
        synchronized (this.stateLock) {
            listD0 = D0();
        }
        return listD0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<InterfaceC3944w0> D0() {
        List list = this._knownCompositionsCache;
        if (list != null) {
            return list;
        }
        List<InterfaceC3944w0> list2 = this._knownCompositions;
        List<InterfaceC3944w0> listN = list2.isEmpty() ? kotlin.collections.u.n() : new ArrayList(list2);
        this._knownCompositionsCache = listN;
        return listN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E0(C3968z3 c3968z3) {
        c3968z3.F0();
        return j0.f45804a;
    }

    private final void F0() {
        n<j0> nVarP0;
        synchronized (this.stateLock) {
            nVarP0 = p0();
            if (this._state.getValue().compareTo(d.ShuttingDown) <= 0) {
                throw p1.a("Recomposer shutdown; frame clock awaiter will never resume", this.closeCause);
            }
        }
        if (nVarP0 != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVarP0.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    private final void H0(InterfaceC3944w0 composition) {
        synchronized (this.stateLock) {
            List<C3820e2> list = this.movableContentAwaitingInsert;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (s.e(list.get(i11).getComposition(), composition)) {
                    j0 j0Var = j0.f45804a;
                    ArrayList arrayList = new ArrayList();
                    I0(arrayList, this, composition);
                    while (!arrayList.isEmpty()) {
                        J0(arrayList, null);
                        I0(arrayList, this, composition);
                    }
                    return;
                }
            }
        }
    }

    private static final void I0(List<C3820e2> list, C3968z3 c3968z3, InterfaceC3944w0 interfaceC3944w0) {
        list.clear();
        synchronized (c3968z3.stateLock) {
            try {
                Iterator<C3820e2> it = c3968z3.movableContentAwaitingInsert.iterator();
                while (it.hasNext()) {
                    C3820e2 next = it.next();
                    if (s.e(next.getComposition(), interfaceC3944w0)) {
                        list.add(next);
                        it.remove();
                    }
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x013e, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0143, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014f, code lost:
    
        if (r10.get(r4).d() == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0151, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0154, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0162, code lost:
    
        if (r9 >= r4) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0164, code lost:
    
        r11 = r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x016e, code lost:
    
        if (r11.d() != null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0170, code lost:
    
        r11 = r11.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0179, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017a, code lost:
    
        if (r11 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x017c, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x017f, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0182, code lost:
    
        r4 = r16.stateLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0184, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0185, code lost:
    
        kotlin.collections.u.D(r16.movableContentAwaitingInsert, r3);
        r3 = l30.j0.f45804a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018c, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018d, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019b, code lost:
    
        if (r9 >= r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019d, code lost:
    
        r11 = r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a8, code lost:
    
        if (r11.d() == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01aa, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ad, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b0, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<kotlin.InterfaceC3944w0> J0(java.util.List<kotlin.C3820e2> r17, f2.u0<java.lang.Object> r18) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.J0(java.util.List, f2.u0):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC3944w0 K0(final InterfaceC3944w0 composition, final u0<Object> modifiedValues) {
        Set<InterfaceC3944w0> set;
        if (composition.t() || composition.h() || ((set = this.compositionsRemoved) != null && set.contains(composition))) {
            return null;
        }
        androidx.compose.runtime.snapshots.b bVarN = androidx.compose.runtime.snapshots.g.INSTANCE.n(O0(composition), Z0(composition, modifiedValues));
        try {
            androidx.compose.runtime.snapshots.g gVarL = bVarN.l();
            if (modifiedValues != null) {
                try {
                    if (modifiedValues.e()) {
                        composition.c(new z30.a() { // from class: z3.y3
                            @Override // z30.a
                            public final Object invoke() {
                                return C3968z3.L0(modifiedValues, composition);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    bVarN.s(gVarL);
                    throw th2;
                }
            }
            boolean zL = composition.l();
            bVarN.s(gVarL);
            if (zL) {
                return composition;
            }
            return null;
        } finally {
            j0(bVarN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 L0(f2.u0 r13, kotlin.InterfaceC3944w0 r14) {
        /*
            java.lang.Object[] r0 = r13.elements
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L43
            r2 = 0
            r3 = r2
        Lb:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L3e
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L3c
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L38
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r14.u(r9)
        L38:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L3c:
            if (r6 != r7) goto L43
        L3e:
            if (r3 == r1) goto L43
            int r3 = r3 + 1
            goto Lb
        L43:
            l30.j0 r13 = l30.j0.f45804a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.L0(f2.u0, z3.w0):l30.j0");
    }

    private final void M0(Throwable e11, InterfaceC3944w0 failedInitialComposition, boolean recoverable) throws Throwable {
        int i11 = 0;
        if (!G.get().booleanValue() || (e11 instanceof ComposeRuntimeError)) {
            synchronized (this.stateLock) {
                h4.b0.a("Error was captured in composition.", e11);
                b bVar = this.errorState;
                if (bVar != null) {
                    throw bVar.getCause();
                }
                this.errorState = new b(false, e11);
                j0 j0Var = j0.f45804a;
            }
            throw e11;
        }
        synchronized (this.stateLock) {
            try {
                h4.b0.a("Error was captured in composition while live edit was enabled.", e11);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.h();
                this.snapshotInvalidations = new u0<>(i11, 1, null);
                this.movableContentAwaitingInsert.clear();
                b4.b.c(this.movableContentRemoved);
                this.movableContentStatesAvailable.k();
                this.errorState = new b(recoverable, e11);
                if (failedInitialComposition != null) {
                    S0(failedInitialComposition);
                }
                p0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static /* synthetic */ void N0(C3968z3 c3968z3, Throwable th2, InterfaceC3944w0 interfaceC3944w0, boolean z11, int i11, Object obj) throws Throwable {
        if ((i11 & 2) != 0) {
            interfaceC3944w0 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        c3968z3.M0(th2, interfaceC3944w0, z11);
    }

    private final l<Object, j0> O0(final InterfaceC3944w0 composition) {
        return new l() { // from class: z3.s3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3968z3.P0(composition, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P0(InterfaceC3944w0 interfaceC3944w0, Object obj) {
        interfaceC3944w0.a(obj);
        return j0.f45804a;
    }

    private final Object Q0(q<? super o0, ? super InterfaceC3959y1, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super j0> continuation) {
        Object objG = i.g(this.broadcastFrameClock, new f(qVar, C3791a2.a(continuation.getContext()), null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean R0() {
        boolean zX0;
        kotlin.collections.u.n();
        synchronized (this.stateLock) {
            if (this.snapshotInvalidations.d()) {
                return x0();
            }
            List<InterfaceC3944w0> listD0 = D0();
            Set<? extends Object> setA = b4.f.a(this.snapshotInvalidations);
            int i11 = 0;
            this.snapshotInvalidations = new u0<>(i11, 1, null);
            try {
                int size = listD0.size();
                while (i11 < size) {
                    listD0.get(i11).r(setA);
                    if (this._state.getValue().compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                    i11++;
                }
                synchronized (this.stateLock) {
                    if (p0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zX0 = x0();
                }
                return zX0;
            } catch (Throwable th2) {
                synchronized (this.stateLock) {
                    this.snapshotInvalidations.j(setA);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(InterfaceC3944w0 composition) {
        List arrayList = this.failedCompositions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.failedCompositions = arrayList;
        }
        if (!arrayList.contains(composition)) {
            arrayList.add(composition);
        }
        V0(composition);
    }

    private final void T0(InterfaceC3944w0 composition) {
        q0<o> q0Var = this.registrationObservers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i11 = q0Var._size;
            for (int i12 = 0; i12 < i11; i12++) {
                o oVar = (o) objArr[i12];
                if (composition instanceof t) {
                    oVar.b((t) composition);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(b2 callingJob) {
        synchronized (this.stateLock) {
            Throwable th2 = this.closeCause;
            if (th2 != null) {
                throw th2;
            }
            if (this._state.getValue().compareTo(d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.runnerJob != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.runnerJob = callingJob;
            p0();
        }
    }

    private final void V0(InterfaceC3944w0 composition) {
        if (this._knownCompositions.remove(composition)) {
            this._knownCompositionsCache = null;
            Y0(composition);
        }
    }

    private final void Y0(InterfaceC3944w0 composition) {
        q0<o> q0Var = this.registrationObservers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i11 = q0Var._size;
            for (int i12 = 0; i12 < i11; i12++) {
                o oVar = (o) objArr[i12];
                if (composition instanceof t) {
                    oVar.a((t) composition);
                }
            }
        }
    }

    private final l<Object, j0> Z0(final InterfaceC3944w0 composition, final u0<Object> modifiedValues) {
        return new l() { // from class: z3.t3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3968z3.a1(composition, modifiedValues, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a1(InterfaceC3944w0 interfaceC3944w0, u0 u0Var, Object obj) {
        interfaceC3944w0.u(obj);
        if (u0Var != null) {
            u0Var.h(obj);
        }
        return j0.f45804a;
    }

    private final void i0(InterfaceC3944w0 composition) {
        this._knownCompositions.add(composition);
        this._knownCompositionsCache = null;
    }

    private final void j0(androidx.compose.runtime.snapshots.b snapshot) {
        try {
            if (snapshot.C() instanceof h.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            snapshot.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object k0(Continuation<? super j0> continuation) {
        f70.p pVar;
        if (z0()) {
            return j0.f45804a;
        }
        f70.p pVar2 = new f70.p(q30.b.c(continuation), 1);
        pVar2.B();
        synchronized (this.stateLock) {
            if (z0()) {
                pVar = pVar2;
            } else {
                this.workContinuation = pVar2;
                pVar = null;
            }
        }
        if (pVar != null) {
            u.Companion companion = l30.u.INSTANCE;
            pVar.resumeWith(l30.u.b(j0.f45804a));
        }
        Object objU = pVar2.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l0(C3968z3 c3968z3) {
        c3968z3.F0();
        return j0.f45804a;
    }

    private final void n0() {
        List<InterfaceC3944w0> listD0 = D0();
        int size = listD0.size();
        for (int i11 = 0; i11 < size; i11++) {
            Y0(listD0.get(i11));
        }
        this._knownCompositions.clear();
        this._knownCompositionsCache = kotlin.collections.u.n();
    }

    private static final void o0(C3968z3 c3968z3, C3820e2 c3820e2, C3820e2 c3820e22) {
        List<C3820e2> listF = c3820e22.f();
        if (listF != null) {
            int size = listF.size();
            for (int i11 = 0; i11 < size; i11++) {
                C3820e2 c3820e23 = listF.get(i11);
                c3968z3.movableContentNestedStatesAvailable.b(c3820e23.c(), new C3869l2(c3820e23, c3820e2));
                o0(c3968z3, c3820e2, c3820e23);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n<j0> p0() {
        d dVar;
        int i11 = 0;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (this._state.getValue().compareTo(d.ShuttingDown) <= 0) {
            n0();
            this.snapshotInvalidations = new u0<>(i11, i12, defaultConstructorMarker);
            this.compositionInvalidations.h();
            this.compositionsAwaitingApply.clear();
            this.movableContentAwaitingInsert.clear();
            this.failedCompositions = null;
            n<? super j0> nVar = this.workContinuation;
            if (nVar != null) {
                n.a.a(nVar, null, 1, null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            dVar = d.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new u0<>(i11, i12, defaultConstructorMarker);
            this.compositionInvalidations.h();
            dVar = (w0() || y0()) ? d.InactivePendingWork : d.Inactive;
        } else {
            dVar = (this.compositionInvalidations.getSize() == 0 && !this.snapshotInvalidations.e() && this.compositionsAwaitingApply.isEmpty() && this.movableContentAwaitingInsert.isEmpty() && this.concurrentCompositionsOutstanding <= 0 && !w0() && !y0() && !b4.b.k(this.movableContentRemoved)) ? d.Idle : d.PendingWork;
        }
        this._state.setValue(dVar);
        if (dVar != d.PendingWork) {
            return null;
        }
        n nVar2 = this.workContinuation;
        this.workContinuation = null;
        return nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0() {
        int i11;
        a1 a1VarF;
        synchronized (this.stateLock) {
            try {
                if (b4.b.k(this.movableContentRemoved)) {
                    a1 a1VarQ = b4.b.q(this.movableContentRemoved);
                    b4.b.c(this.movableContentRemoved);
                    this.movableContentNestedStatesAvailable.c();
                    b4.b.c(this.movableContentNestedExtractionsPending);
                    q0 q0Var = new q0(a1VarQ.get_size());
                    Object[] objArr = a1VarQ.content;
                    int i12 = a1VarQ._size;
                    for (int i13 = 0; i13 < i12; i13++) {
                        C3820e2 c3820e2 = (C3820e2) objArr[i13];
                        q0Var.n(z.a(c3820e2, this.movableContentStatesAvailable.e(c3820e2)));
                    }
                    this.movableContentStatesAvailable.k();
                    a1VarF = q0Var;
                } else {
                    a1VarF = b1.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object[] objArr2 = a1VarF.content;
        int i14 = a1VarF._size;
        for (i11 = 0; i11 < i14; i11++) {
            l30.s sVar = (l30.s) objArr2[i11];
            C3820e2 c3820e22 = (C3820e2) sVar.a();
            C3813d2 c3813d2 = (C3813d2) sVar.b();
            if (c3813d2 != null) {
                c3820e22.getComposition().n(c3813d2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r0(final C3968z3 c3968z3, final Throwable th2) {
        n<? super j0> nVar;
        n<? super j0> nVar2;
        CancellationException cancellationExceptionA = p1.a("Recomposer effect job completed", th2);
        synchronized (c3968z3.stateLock) {
            try {
                b2 b2Var = c3968z3.runnerJob;
                nVar = null;
                if (b2Var != null) {
                    c3968z3._state.setValue(d.ShuttingDown);
                    if (c3968z3.isClosed) {
                        nVar2 = c3968z3.workContinuation;
                        if (nVar2 != null) {
                        }
                        c3968z3.workContinuation = null;
                        b2Var.W0(new l() { // from class: z3.x3
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3968z3.s0(this.f91825a, th2, (Throwable) obj);
                            }
                        });
                        nVar = nVar2;
                    } else {
                        b2Var.k(cancellationExceptionA);
                    }
                    nVar2 = null;
                    c3968z3.workContinuation = null;
                    b2Var.W0(new l() { // from class: z3.x3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3968z3.s0(this.f91825a, th2, (Throwable) obj);
                        }
                    });
                    nVar = nVar2;
                } else {
                    c3968z3.closeCause = cancellationExceptionA;
                    c3968z3._state.setValue(d.ShutDown);
                    j0 j0Var = j0.f45804a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (nVar != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(j0.f45804a));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s0(C3968z3 c3968z3, Throwable th2, Throwable th3) {
        synchronized (c3968z3.stateLock) {
            if (th2 == null) {
                th2 = null;
            } else if (th3 != null) {
                try {
                    if (th3 instanceof CancellationException) {
                        th3 = null;
                    }
                    if (th3 != null) {
                        l30.g.a(th2, th3);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            c3968z3.closeCause = th2;
            c3968z3._state.setValue(d.ShutDown);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v0() {
        boolean zW0;
        synchronized (this.stateLock) {
            zW0 = w0();
        }
        return zW0;
    }

    private final boolean w0() {
        return !this.frameClockPaused && this.broadcastFrameClock.d();
    }

    private final boolean x0() {
        return this.compositionInvalidations.getSize() != 0 || w0() || y0() || b4.b.k(this.movableContentRemoved);
    }

    private final boolean y0() {
        return !this.frameClockPaused && this.nextFrameEndCallbackQueue.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean z0() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            f2.u0<java.lang.Object> r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L23
            boolean r1 = r1.e()     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L25
            b4.c<z3.w0> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L23
            int r1 = r1.getSize()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L14
            goto L25
        L14:
            boolean r1 = r2.w0()     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L25
            boolean r1 = r2.y0()     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L21
            goto L25
        L21:
            r1 = 0
            goto L26
        L23:
            r1 = move-exception
            goto L28
        L25:
            r1 = 1
        L26:
            monitor-exit(r0)
            return r1
        L28:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.z0():boolean");
    }

    public final Object B0(Continuation<? super j0> continuation) {
        Object objC = i70.i.C(u0(), new e(null), continuation);
        return objC == q30.b.f() ? objC : j0.f45804a;
    }

    public final void G0() {
        synchronized (this.stateLock) {
            this.frameClockPaused = true;
            j0 j0Var = j0.f45804a;
        }
    }

    public final void W0() {
        n<j0> nVarP0;
        synchronized (this.stateLock) {
            if (this.frameClockPaused) {
                this.frameClockPaused = false;
                nVarP0 = p0();
            } else {
                nVarP0 = null;
            }
        }
        if (nVarP0 != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVarP0.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    public final Object X0(Continuation<? super j0> continuation) {
        Object objQ0 = Q0(new g(null), continuation);
        return objQ0 == q30.b.f() ? objQ0 : j0.f45804a;
    }

    @Override // kotlin.AbstractC3818e0
    public void a(InterfaceC3944w0 composition, p<? super InterfaceC3901q, ? super Integer, j0> content) throws Throwable {
        Throwable th2;
        boolean z11;
        C3968z3 c3968z3;
        Throwable th3;
        boolean zT = composition.t();
        synchronized (this.stateLock) {
            try {
                d value = this._state.getValue();
                d dVar = d.ShuttingDown;
                if (value.compareTo(dVar) > 0) {
                    try {
                        boolean zContains = D0().contains(composition);
                        z11 = !zContains;
                        if (!zContains) {
                            T0(composition);
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        throw th2;
                    }
                } else {
                    z11 = true;
                }
                try {
                    g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
                    androidx.compose.runtime.snapshots.b bVarN = companion.n(O0(composition), Z0(composition, null));
                    try {
                        androidx.compose.runtime.snapshots.g gVarL = bVarN.l();
                        try {
                            composition.v(content);
                            j0 j0Var = j0.f45804a;
                            bVarN.s(gVarL);
                            j0(bVarN);
                            synchronized (this.stateLock) {
                                try {
                                    if (this._state.getValue().compareTo(dVar) > 0) {
                                        try {
                                            if (!D0().contains(composition)) {
                                                i0(composition);
                                            }
                                        } catch (Throwable th5) {
                                            th3 = th5;
                                            throw th3;
                                        }
                                    } else {
                                        Y0(composition);
                                    }
                                    if (!zT) {
                                        companion.f();
                                    }
                                    try {
                                        H0(composition);
                                        try {
                                            composition.s();
                                            composition.b();
                                            if (zT) {
                                                return;
                                            }
                                            companion.f();
                                        } catch (Throwable th6) {
                                            N0(this, th6, null, false, 6, null);
                                        }
                                    } catch (Throwable th7) {
                                        M0(th7, composition, true);
                                    }
                                } catch (Throwable th8) {
                                    th3 = th8;
                                }
                            }
                        } catch (Throwable th9) {
                            c3968z3 = this;
                            try {
                                bVarN.s(gVarL);
                                throw th9;
                            } catch (Throwable th10) {
                                th = th10;
                                Throwable th11 = th;
                                try {
                                    j0(bVarN);
                                    throw th11;
                                } catch (Throwable th12) {
                                    th = th12;
                                    Throwable th13 = th;
                                    if (z11) {
                                        synchronized (c3968z3.stateLock) {
                                            Y0(composition);
                                            j0 j0Var2 = j0.f45804a;
                                        }
                                    }
                                    M0(th13, composition, true);
                                }
                            }
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        c3968z3 = this;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    c3968z3 = this;
                }
            } catch (Throwable th16) {
                th2 = th16;
            }
        }
    }

    @Override // kotlin.AbstractC3818e0
    public h1<C3898p3> b(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, p<? super InterfaceC3901q, ? super Integer, j0> content) {
        try {
            InterfaceC3885n4 interfaceC3885n4P = composition.p(shouldPause);
            try {
                a(composition, content);
                h1<C3898p3> h1VarA = (u0) this.pausedScopes.a();
                if (h1VarA == null) {
                    h1VarA = i1.a();
                }
                return h1VarA;
            } finally {
                composition.p(interfaceC3885n4P);
            }
        } finally {
            this.pausedScopes.b(null);
        }
    }

    @Override // kotlin.AbstractC3818e0
    public void c(C3820e2 reference) {
        n<j0> nVarP0;
        synchronized (this.stateLock) {
            try {
                b4.b.a(this.movableContentRemoved, reference.c(), reference);
                if (reference.f() != null) {
                    o0(this, reference, reference);
                }
                nVarP0 = p0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (nVarP0 != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVarP0.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    @Override // kotlin.AbstractC3818e0
    public boolean e() {
        return G.get().booleanValue();
    }

    @Override // kotlin.AbstractC3818e0
    /* JADX INFO: renamed from: f */
    public boolean getCollectingParameterInformation() {
        return false;
    }

    @Override // kotlin.AbstractC3818e0
    /* JADX INFO: renamed from: g */
    public boolean getCollectingSourceInformation() {
        return n4.f.d(C3804c0.f(), n4.f.INSTANCE.b());
    }

    @Override // kotlin.AbstractC3818e0
    /* JADX INFO: renamed from: h */
    public long getCompositeKeyHashCode() {
        return 1000;
    }

    @Override // kotlin.AbstractC3818e0
    public InterfaceC3811d0 i() {
        return null;
    }

    @Override // kotlin.AbstractC3818e0
    /* JADX INFO: renamed from: k, reason: from getter */
    public p30.h getEffectCoroutineContext() {
        return this.effectCoroutineContext;
    }

    @Override // kotlin.AbstractC3818e0
    public boolean m() {
        return !n4.f.d(C3804c0.f(), n4.f.INSTANCE.a());
    }

    public final void m0() {
        synchronized (this.stateLock) {
            try {
                if (this._state.getValue().compareTo(d.Idle) >= 0) {
                    this._state.setValue(d.ShuttingDown);
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b2.a.a(this.effectJob, null, 1, null);
    }

    @Override // kotlin.AbstractC3818e0
    public void n(C3820e2 reference) {
        n<j0> nVarP0;
        synchronized (this.stateLock) {
            this.movableContentAwaitingInsert.add(reference);
            nVarP0 = p0();
        }
        if (nVarP0 != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVarP0.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    @Override // kotlin.AbstractC3818e0
    public void o(InterfaceC3944w0 composition) {
        n<j0> nVarP0;
        synchronized (this.stateLock) {
            if (this.compositionInvalidations.i(composition)) {
                nVarP0 = null;
            } else {
                this.compositionInvalidations.b(composition);
                nVarP0 = p0();
            }
        }
        if (nVarP0 != null) {
            u.Companion companion = l30.u.INSTANCE;
            nVarP0.resumeWith(l30.u.b(j0.f45804a));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    @Override // kotlin.AbstractC3818e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p(kotlin.C3820e2 r18, kotlin.C3813d2 r19, kotlin.InterfaceC3810d<?> r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            java.lang.Object r3 = r1.stateLock
            monitor-enter(r3)
            f2.t0<z3.e2, z3.d2> r4 = r1.movableContentStatesAvailable     // Catch: java.lang.Throwable -> L63
            r4.x(r0, r2)     // Catch: java.lang.Throwable -> L63
            f2.t0<java.lang.Object, java.lang.Object> r4 = r1.movableContentNestedExtractionsPending     // Catch: java.lang.Throwable -> L63
            f2.a1 r0 = b4.b.h(r4, r0)     // Catch: java.lang.Throwable -> L63
            boolean r4 = r0.h()     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L70
            r4 = r20
            f2.f1 r0 = r2.e(r4, r0)     // Catch: java.lang.Throwable -> L63
            java.lang.Object[] r2 = r0.keys     // Catch: java.lang.Throwable -> L63
            java.lang.Object[] r4 = r0.values     // Catch: java.lang.Throwable -> L63
            long[] r0 = r0.metadata     // Catch: java.lang.Throwable -> L63
            int r5 = r0.length     // Catch: java.lang.Throwable -> L63
            int r5 = r5 + (-2)
            if (r5 < 0) goto L70
            r6 = 0
            r7 = r6
        L2d:
            r8 = r0[r7]     // Catch: java.lang.Throwable -> L63
            long r10 = ~r8     // Catch: java.lang.Throwable -> L63
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6b
            int r10 = r7 - r5
            int r10 = ~r10     // Catch: java.lang.Throwable -> L63
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L47:
            if (r12 >= r10) goto L69
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L65
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r2[r13]     // Catch: java.lang.Throwable -> L63
            r13 = r4[r13]     // Catch: java.lang.Throwable -> L63
            z3.d2 r13 = (kotlin.C3813d2) r13     // Catch: java.lang.Throwable -> L63
            z3.e2 r14 = (kotlin.C3820e2) r14     // Catch: java.lang.Throwable -> L63
            f2.t0<z3.e2, z3.d2> r15 = r1.movableContentStatesAvailable     // Catch: java.lang.Throwable -> L63
            r15.x(r14, r13)     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r0 = move-exception
            goto L74
        L65:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L47
        L69:
            if (r10 != r11) goto L70
        L6b:
            if (r7 == r5) goto L70
            int r7 = r7 + 1
            goto L2d
        L70:
            l30.j0 r0 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L63
            monitor-exit(r3)
            return
        L74:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3968z3.p(z3.e2, z3.d2, z3.d):void");
    }

    @Override // kotlin.AbstractC3818e0
    public C3813d2 q(C3820e2 reference) {
        C3813d2 c3813d2U;
        synchronized (this.stateLock) {
            c3813d2U = this.movableContentStatesAvailable.u(reference);
        }
        return c3813d2U;
    }

    @Override // kotlin.AbstractC3818e0
    public h1<C3898p3> r(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, h1<C3898p3> invalidScopes) {
        try {
            R0();
            composition.r(b4.f.a(invalidScopes));
            InterfaceC3885n4 interfaceC3885n4P = composition.p(shouldPause);
            try {
                InterfaceC3944w0 interfaceC3944w0K0 = K0(composition, null);
                if (interfaceC3944w0K0 != null) {
                    H0(composition);
                    interfaceC3944w0K0.s();
                    interfaceC3944w0K0.b();
                }
                h1<C3898p3> h1VarA = (u0) this.pausedScopes.a();
                if (h1VarA == null) {
                    h1VarA = i1.a();
                }
                return h1VarA;
            } finally {
                composition.p(interfaceC3885n4P);
            }
        } finally {
            this.pausedScopes.b(null);
        }
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final long getChangeCount() {
        return this.changeCount;
    }

    @Override // kotlin.AbstractC3818e0
    public void u(C3898p3 scope) {
        u0<C3898p3> u0VarA = this.pausedScopes.a();
        if (u0VarA == null) {
            u0VarA = i1.b();
            this.pausedScopes.b(u0VarA);
        }
        u0VarA.h(scope);
    }

    public final p0<d> u0() {
        return this._state;
    }

    @Override // kotlin.AbstractC3818e0
    public void v(InterfaceC3944w0 composition) {
        synchronized (this.stateLock) {
            try {
                Set linkedHashSet = this.compositionsRemoved;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.compositionsRemoved = linkedHashSet;
                }
                linkedHashSet.add(composition);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // kotlin.AbstractC3818e0
    public InterfaceC3838h w(z30.a<j0> action) {
        return this.nextFrameEndCallbackQueue.g(action);
    }

    @Override // kotlin.AbstractC3818e0
    public void z(InterfaceC3944w0 composition) {
        synchronized (this.stateLock) {
            V0(composition);
            this.compositionInvalidations.p(composition);
            this.compositionsAwaitingApply.remove(composition);
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // kotlin.AbstractC3818e0
    public void s(Set<n4.g> table) {
    }
}
