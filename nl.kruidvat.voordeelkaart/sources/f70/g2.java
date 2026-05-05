package f70;

import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import f70.b2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import p30.h;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0006ª\u0001«\u0001¬\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b6\u00103J\u0019\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b=\u0010>J*\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u0004\u0018\u00010?*\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bL\u00101J\u0019\u0010N\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0014H\u0014¢\u0006\u0004\bQ\u0010RJ\u0011\u0010U\u001a\u00060Sj\u0002`T¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00060Sj\u0002`T*\u00020\u000f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010IH\u0004¢\u0006\u0004\bX\u0010YJ'\u0010^\u001a\u00020]2\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\b^\u0010_J7\u0010b\u001a\u00020]2\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00042\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020]2\u0006\u0010a\u001a\u00020\u00042\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bg\u00101J\u0017\u0010h\u001a\u00020\u00142\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\bh\u0010-J\u001f\u0010i\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020IH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bm\u0010nJ\u0015\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u0003¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010#J\u0017\u0010s\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bs\u0010#J\u0019\u0010t\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\u00060Sj\u0002`TH\u0016¢\u0006\u0004\bv\u0010VJ\u0019\u0010w\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bw\u0010uJ\u001b\u0010x\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u00103J\u0015\u0010z\u001a\u00020y2\u0006\u0010@\u001a\u00020\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u000fH\u0010¢\u0006\u0004\b}\u0010nJ\u0019\u0010~\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b~\u0010nJ\u0017\u0010\u007f\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u007f\u0010#J\u001c\u0010\u0080\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0011\u0010\u0083\u0001\u001a\u00020IH\u0016¢\u0006\u0005\b\u0083\u0001\u0010lJ\u0011\u0010\u0084\u0001\u001a\u00020IH\u0007¢\u0006\u0005\b\u0084\u0001\u0010lJ\u0011\u0010\u0085\u0001\u001a\u00020IH\u0010¢\u0006\u0005\b\u0085\u0001\u0010lJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0088\u0001\u00101R\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u00105R\u0019\u0010\u008e\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0094\u0001\u001a\u0004\u0018\u00010y2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010y8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0087\u0001R\u0016\u0010\u0099\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010/R\u0013\u0010\u009b\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010/R\u0013\u0010\u009c\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010/R\u0016\u0010\u009e\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010/R\u001b\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u009f\u00018F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0016\u0010¤\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010/R\u0016\u0010¦\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u0015\u0010¨\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0§\u00018\u0002X\u0082\u0004R\u0015\u0010©\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010y0§\u00018\u0002X\u0082\u0004¨\u0006\u00ad\u0001"}, d2 = {"Lf70/g2;", "Lf70/b2;", "Lf70/w;", "Lf70/p2;", "", "active", "<init>", "(Z)V", "Lf70/g2$c;", "state", "", "proposedUpdate", "Q", "(Lf70/g2$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "U", "(Lf70/g2$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Ll30/j0;", "p", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lf70/w1;", "update", "R0", "(Lf70/w1;Ljava/lang/Object;)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lf70/w1;Ljava/lang/Object;)V", "Lf70/l2;", "list", "cause", "z0", "(Lf70/l2;Ljava/lang/Throwable;)V", m20.a.f49006c, "(Ljava/lang/Throwable;)Z", "B0", "", "L0", "(Ljava/lang/Object;)I", "Lf70/j1;", "H0", "(Lf70/j1;)V", "Lf70/f2;", "I0", "(Lf70/f2;)V", "q0", "()Z", "s0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(Ljava/lang/Object;)Ljava/lang/Object;", "O", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "t0", "X", "(Lf70/w1;)Lf70/l2;", "S0", "(Lf70/w1;Ljava/lang/Throwable;)Z", "U0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "V0", "(Lf70/w1;Ljava/lang/Object;)Ljava/lang/Object;", "Lf70/v;", "child", "Y0", "(Lf70/g2$c;Lf70/v;Ljava/lang/Object;)Z", "lastChild", "N", "(Lf70/g2$c;Lf70/v;Ljava/lang/Object;)V", "Lk70/o;", "y0", "(Lk70/o;)Lf70/v;", "", "M0", "(Ljava/lang/Object;)Ljava/lang/String;", "t", "parent", "k0", "(Lf70/b2;)V", "start", "G0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", m20.a.f49005b, "()Ljava/util/concurrent/CancellationException;", "message", "N0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lf70/g1;", "W0", "(Lz30/l;)Lf70/g1;", "onCancelling", "invokeImmediately", "h0", "(ZZLz30/l;)Lf70/g1;", "node", "l0", "(ZLf70/f2;)Lf70/g1;", "X0", "J0", "k", "(Ljava/util/concurrent/CancellationException;)V", "J", "()Ljava/lang/String;", "y", "(Ljava/lang/Throwable;)V", "parentJob", "P0", "(Lf70/p2;)V", "K", "w", "x", "(Ljava/lang/Object;)Z", "A0", "u0", "w0", "Lf70/u;", "T0", "(Lf70/w;)Lf70/u;", "exception", "j0", "E0", "g0", "F0", "(Ljava/lang/Object;)V", "q", "toString", "Q0", "x0", "R", "()Ljava/lang/Object;", "r", "T", "exceptionOrNull", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "value", "Z", "()Lf70/u;", "K0", "(Lf70/u;)V", "parentHandle", "Y", "()Lf70/b2;", "c0", "e", "isActive", "s", "isCompleted", "isCancelled", "W", "onCancelComplete", "Lw60/h;", "f", "()Lw60/h;", "children", "m0", "isScopedCoroutine", "V", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "c", "b", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public class g2 implements b2, w, p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27494a = AtomicReferenceFieldUpdater.newUpdater(g2.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27495b = AtomicReferenceFieldUpdater.newUpdater(g2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lf70/g2$a;", "T", "Lf70/p;", "Lkotlin/coroutines/Continuation;", "delegate", "Lf70/g2;", "job", "<init>", "(Lkotlin/coroutines/Continuation;Lf70/g2;)V", "Lf70/b2;", "parent", "", "r", "(Lf70/b2;)Ljava/lang/Throwable;", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Ljava/lang/String;", "i", "Lf70/g2;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a<T> extends p<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final g2 job;

        public a(Continuation<? super T> continuation, g2 g2Var) {
            super(continuation, 1);
            this.job = g2Var;
        }

        @Override // f70.p
        protected String L() {
            return "AwaitContinuation";
        }

        @Override // f70.p
        public Throwable r(b2 parent) {
            Throwable thF;
            Object objC0 = this.job.c0();
            return (!(objC0 instanceof c) || (thF = ((c) objC0).f()) == null) ? objC0 instanceof c0 ? ((c0) objC0).cause : parent.S() : thF;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lf70/g2$b;", "Lf70/f2;", "Lf70/g2;", "parent", "Lf70/g2$c;", "state", "Lf70/v;", "child", "", "proposedUpdate", "<init>", "(Lf70/g2;Lf70/g2$c;Lf70/v;Ljava/lang/Object;)V", "", "cause", "Ll30/j0;", "x", "(Ljava/lang/Throwable;)V", "e", "Lf70/g2;", "f", "Lf70/g2$c;", "g", "Lf70/v;", "h", "Ljava/lang/Object;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends f2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final g2 parent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final v child;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final Object proposedUpdate;

        public b(g2 g2Var, c cVar, v vVar, Object obj) {
            this.parent = g2Var;
            this.state = cVar;
            this.child = vVar;
            this.proposedUpdate = obj;
        }

        @Override // f70.f2
        public boolean w() {
            return false;
        }

        @Override // f70.f2
        public void x(Throwable cause) {
            this.parent.N(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b0\fj\b\u0012\u0004\u0012\u00020\b`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010#\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0017R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0011\u0010.\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u0010%R\u0014\u00100\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%R\u000b\u00102\u001a\u0002018\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001038\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lf70/g2$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lf70/w1;", "Lf70/l2;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lf70/l2;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "proposedException", "", "m", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Lf70/l2;", "b", "()Lf70/l2;", "value", "d", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "exceptionsHolder", "k", "()Z", "n", "(Z)V", "f", "()Ljava/lang/Throwable;", "p", "l", "isSealed", "j", "isCancelling", "e", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c implements w1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f27501b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f27502c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f27503d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l2 list;

        public c(l2 l2Var, boolean z11, Throwable th2) {
            this.list = l2Var;
            this._isCompleting$volatile = z11 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return f27503d.get(this);
        }

        private final void o(Object obj) {
            f27503d.set(this, obj);
        }

        public final void a(Throwable exception) {
            Throwable thF = f();
            if (thF == null) {
                p(exception);
                return;
            }
            if (exception == thF) {
                return;
            }
            Object objD = d();
            if (objD == null) {
                o(exception);
                return;
            }
            if (objD instanceof Throwable) {
                if (exception == objD) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objD);
                arrayListC.add(exception);
                o(arrayListC);
                return;
            }
            if (objD instanceof ArrayList) {
                ((ArrayList) objD).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objD).toString());
        }

        @Override // f70.w1
        /* JADX INFO: renamed from: b, reason: from getter */
        public l2 getList() {
            return this.list;
        }

        @Override // f70.w1
        /* JADX INFO: renamed from: e */
        public boolean getIsActive() {
            return f() == null;
        }

        public final Throwable f() {
            return (Throwable) f27502c.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f27501b.get(this) == 1;
        }

        public final boolean l() {
            return d() == h2.f27516e;
        }

        public final List<Throwable> m(Throwable proposedException) {
            ArrayList<Throwable> arrayListC;
            Object objD = d();
            if (objD == null) {
                arrayListC = c();
            } else if (objD instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objD);
                arrayListC = arrayListC2;
            } else {
                if (!(objD instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objD).toString());
                }
                arrayListC = (ArrayList) objD;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (proposedException != null && !kotlin.jvm.internal.s.e(proposedException, thF)) {
                arrayListC.add(proposedException);
            }
            o(h2.f27516e);
            return arrayListC;
        }

        public final void n(boolean z11) {
            f27501b.set(this, z11 ? 1 : 0);
        }

        public final void p(Throwable th2) {
            f27502c.set(this, th2);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + d() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {ErrorCodes.MALFORMED_URL_EXCEPTION, ErrorCodes.SOCKET_TIMEOUT_EXCEPTION}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw60/j;", "Lf70/b2;", "Ll30/j0;", "<anonymous>", "(Lw60/j;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends kotlin.coroutines.jvm.internal.k implements z30.p<w60.j<? super b2>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f27506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f27508e;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w60.j<? super b2> jVar, Continuation<? super l30.j0> continuation) {
            return ((d) create(jVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            d dVar = g2.this.new d(continuation);
            dVar.f27508e = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r6.b(r1, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        
            if (r4.b(r6, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f27507d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f27506c
                k70.o r1 = (k70.o) r1
                java.lang.Object r3 = r5.f27505b
                k70.n r3 = (k70.n) r3
                java.lang.Object r4 = r5.f27508e
                w60.j r4 = (w60.j) r4
                l30.v.b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                l30.v.b(r6)
                goto L86
            L2a:
                l30.v.b(r6)
                java.lang.Object r6 = r5.f27508e
                w60.j r6 = (w60.j) r6
                f70.g2 r1 = f70.g2.this
                java.lang.Object r1 = r1.c0()
                boolean r4 = r1 instanceof f70.v
                if (r4 == 0) goto L48
                f70.v r1 = (f70.v) r1
                f70.w r1 = r1.childJob
                r5.f27507d = r3
                java.lang.Object r6 = r6.b(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof f70.w1
                if (r3 == 0) goto L86
                f70.w1 r1 = (f70.w1) r1
                f70.l2 r1 = r1.getList()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.l()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                kotlin.jvm.internal.s.g(r3, r4)
                k70.o r3 = (k70.o) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = kotlin.jvm.internal.s.e(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof f70.v
                if (r6 == 0) goto L81
                r6 = r1
                f70.v r6 = (f70.v) r6
                f70.w r6 = r6.childJob
                r5.f27508e = r4
                r5.f27505b = r3
                r5.f27506c = r1
                r5.f27507d = r2
                java.lang.Object r6 = r4.b(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                k70.o r1 = r1.m()
                goto L63
            L86:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f70.g2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g2(boolean z11) {
        this._state$volatile = z11 ? h2.f27518g : h2.f27517f;
    }

    private final Object B(Object cause) {
        Object objU0;
        do {
            Object objC0 = c0();
            if (!(objC0 instanceof w1) || ((objC0 instanceof c) && ((c) objC0).k())) {
                return h2.f27512a;
            }
            objU0 = U0(objC0, new c0(O(cause), false, 2, null));
        } while (objU0 == h2.f27514c);
        return objU0;
    }

    private final void B0(l2 l2Var, Throwable th2) throws Throwable {
        l2Var.h(1);
        Object objL = l2Var.l();
        kotlin.jvm.internal.s.g(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (k70.o oVarM = (k70.o) objL; !kotlin.jvm.internal.s.e(oVarM, l2Var); oVarM = oVarM.m()) {
            if (oVarM instanceof f2) {
                try {
                    ((f2) oVarM).x(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        l30.g.a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + oVarM + " for " + this, th3);
                        l30.j0 j0Var = l30.j0.f45804a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            j0(completionHandlerException);
        }
    }

    private final boolean D(Throwable cause) {
        if (m0()) {
            return true;
        }
        boolean z11 = cause instanceof CancellationException;
        u uVarZ = Z();
        return (uVarZ == null || uVarZ == n2.f27544a) ? z11 : uVarZ.a(cause) || z11;
    }

    private final void H0(j1 state) {
        l2 l2Var = new l2();
        Object v1Var = l2Var;
        if (!state.getIsActive()) {
            v1Var = new v1(l2Var);
        }
        androidx.concurrent.futures.b.a(f27494a, this, state, v1Var);
    }

    private final void I0(f2 state) {
        state.g(new l2());
        androidx.concurrent.futures.b.a(f27494a, this, state, state.m());
    }

    private final void L(w1 state, Object update) throws Throwable {
        u uVarZ = Z();
        if (uVarZ != null) {
            uVarZ.d();
            K0(n2.f27544a);
        }
        c0 c0Var = update instanceof c0 ? (c0) update : null;
        Throwable th2 = c0Var != null ? c0Var.cause : null;
        if (!(state instanceof f2)) {
            l2 list = state.getList();
            if (list != null) {
                B0(list, th2);
                return;
            }
            return;
        }
        try {
            ((f2) state).x(th2);
        } catch (Throwable th3) {
            j0(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th3));
        }
    }

    private final int L0(Object state) {
        if (state instanceof j1) {
            if (((j1) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f27494a, this, state, h2.f27518g)) {
                return -1;
            }
            G0();
            return 1;
        }
        if (!(state instanceof v1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f27494a, this, state, ((v1) state).getList())) {
            return -1;
        }
        G0();
        return 1;
    }

    private final String M0(Object state) {
        if (!(state instanceof c)) {
            return state instanceof w1 ? ((w1) state).getIsActive() ? "Active" : "New" : state instanceof c0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        return cVar.j() ? "Cancelling" : cVar.k() ? "Completing" : "Active";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(c state, v lastChild, Object proposedUpdate) {
        v vVarY0 = y0(lastChild);
        if (vVarY0 == null || !Y0(state, vVarY0, proposedUpdate)) {
            state.getList().h(2);
            v vVarY02 = y0(lastChild);
            if (vVarY02 == null || !Y0(state, vVarY02, proposedUpdate)) {
                q(Q(state, proposedUpdate));
            }
        }
    }

    private final Throwable O(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th2 = (Throwable) cause;
            return th2 == null ? new JobCancellationException(J(), null, this) : th2;
        }
        kotlin.jvm.internal.s.g(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((p2) cause).A0();
    }

    public static /* synthetic */ CancellationException O0(g2 g2Var, Throwable th2, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return g2Var.N0(th2, str);
    }

    private final Object Q(c state, Object proposedUpdate) throws Throwable {
        boolean zJ;
        Throwable thU;
        c0 c0Var = proposedUpdate instanceof c0 ? (c0) proposedUpdate : null;
        Throwable th2 = c0Var != null ? c0Var.cause : null;
        synchronized (state) {
            zJ = state.j();
            List<Throwable> listM = state.m(th2);
            thU = U(state, listM);
            if (thU != null) {
                p(thU, listM);
            }
        }
        if (thU != null && thU != th2) {
            proposedUpdate = new c0(thU, false, 2, null);
        }
        if (thU != null && (D(thU) || g0(thU))) {
            kotlin.jvm.internal.s.g(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((c0) proposedUpdate).c();
        }
        if (!zJ) {
            E0(thU);
        }
        F0(proposedUpdate);
        androidx.concurrent.futures.b.a(f27494a, this, state, h2.g(proposedUpdate));
        L(state, proposedUpdate);
        return proposedUpdate;
    }

    private final boolean R0(w1 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f27494a, this, state, h2.g(update))) {
            return false;
        }
        E0(null);
        F0(update);
        L(state, update);
        return true;
    }

    private final boolean S0(w1 state, Throwable rootCause) throws Throwable {
        l2 l2VarX = X(state);
        if (l2VarX == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f27494a, this, state, new c(l2VarX, false, rootCause))) {
            return false;
        }
        z0(l2VarX, rootCause);
        return true;
    }

    private final Throwable T(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.cause;
        }
        return null;
    }

    private final Throwable U(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.j()) {
                return new JobCancellationException(J(), null, this);
            }
            return null;
        }
        Iterator<T> it = exceptions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = exceptions.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = exceptions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th4 = (Throwable) next2;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    private final Object U0(Object state, Object proposedUpdate) {
        return !(state instanceof w1) ? h2.f27512a : ((!(state instanceof j1) && !(state instanceof f2)) || (state instanceof v) || (proposedUpdate instanceof c0)) ? V0((w1) state, proposedUpdate) : R0((w1) state, proposedUpdate) ? proposedUpdate : h2.f27514c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object V0(w1 state, Object proposedUpdate) throws Throwable {
        l2 l2VarX = X(state);
        if (l2VarX == null) {
            return h2.f27514c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(l2VarX, false, null);
        }
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        synchronized (cVar) {
            if (cVar.k()) {
                return h2.f27512a;
            }
            cVar.n(true);
            if (cVar != state && !androidx.concurrent.futures.b.a(f27494a, this, state, cVar)) {
                return h2.f27514c;
            }
            boolean zJ = cVar.j();
            c0 c0Var = proposedUpdate instanceof c0 ? (c0) proposedUpdate : null;
            if (c0Var != null) {
                cVar.a(c0Var.cause);
            }
            ?? F = zJ ? 0 : cVar.f();
            n0Var.f45123a = F;
            l30.j0 j0Var = l30.j0.f45804a;
            if (F != 0) {
                z0(l2VarX, F);
            }
            v vVarY0 = y0(l2VarX);
            if (vVarY0 != null && Y0(cVar, vVarY0, proposedUpdate)) {
                return h2.f27513b;
            }
            l2VarX.h(2);
            v vVarY02 = y0(l2VarX);
            return (vVarY02 == null || !Y0(cVar, vVarY02, proposedUpdate)) ? Q(cVar, proposedUpdate) : h2.f27513b;
        }
    }

    private final l2 X(w1 state) {
        l2 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof j1) {
            return new l2();
        }
        if (state instanceof f2) {
            I0((f2) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    private final boolean Y0(c state, v child, Object proposedUpdate) {
        while (d2.l(child.childJob, false, new b(this, state, child, proposedUpdate)) == n2.f27544a) {
            child = y0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    private final void p(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th2 : exceptions) {
            if (th2 != rootCause && th2 != rootCause && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                l30.g.a(rootCause, th2);
            }
        }
    }

    private final boolean q0() {
        Object objC0;
        do {
            objC0 = c0();
            if (!(objC0 instanceof w1)) {
                return false;
            }
        } while (L0(objC0) < 0);
        return true;
    }

    private final Object s0(Continuation<? super l30.j0> continuation) {
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        r.a(pVar, e2.m(this, false, new r2(pVar), 1, null));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : l30.j0.f45804a;
    }

    private final Object t(Continuation<Object> continuation) {
        a aVar = new a(q30.b.c(continuation), this);
        aVar.B();
        r.a(aVar, e2.m(this, false, new q2(aVar), 1, null));
        Object objU = aVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    private final Object t0(Object cause) throws Throwable {
        Throwable thO = null;
        while (true) {
            Object objC0 = c0();
            if (objC0 instanceof c) {
                synchronized (objC0) {
                    if (((c) objC0).l()) {
                        return h2.f27515d;
                    }
                    boolean zJ = ((c) objC0).j();
                    if (cause != null || !zJ) {
                        if (thO == null) {
                            thO = O(cause);
                        }
                        ((c) objC0).a(thO);
                    }
                    Throwable thF = zJ ? null : ((c) objC0).f();
                    if (thF != null) {
                        z0(((c) objC0).getList(), thF);
                    }
                    return h2.f27512a;
                }
            }
            if (!(objC0 instanceof w1)) {
                return h2.f27515d;
            }
            if (thO == null) {
                thO = O(cause);
            }
            w1 w1Var = (w1) objC0;
            if (!w1Var.getIsActive()) {
                Object objU0 = U0(objC0, new c0(thO, false, 2, null));
                if (objU0 == h2.f27512a) {
                    throw new IllegalStateException(("Cannot happen in " + objC0).toString());
                }
                if (objU0 != h2.f27514c) {
                    return objU0;
                }
            } else if (S0(w1Var, thO)) {
                return h2.f27512a;
            }
        }
    }

    private final v y0(k70.o oVar) {
        while (oVar.r()) {
            oVar = oVar.n();
        }
        while (true) {
            oVar = oVar.m();
            if (!oVar.r()) {
                if (oVar instanceof v) {
                    return (v) oVar;
                }
                if (oVar instanceof l2) {
                    return null;
                }
            }
        }
    }

    private final void z0(l2 list, Throwable cause) throws Throwable {
        E0(cause);
        list.h(4);
        Object objL = list.l();
        kotlin.jvm.internal.s.g(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (k70.o oVarM = (k70.o) objL; !kotlin.jvm.internal.s.e(oVarM, list); oVarM = oVarM.m()) {
            if ((oVarM instanceof f2) && ((f2) oVarM).w()) {
                try {
                    ((f2) oVarM).x(cause);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        l30.g.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + oVarM + " for " + this, th2);
                        l30.j0 j0Var = l30.j0.f45804a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            j0(completionHandlerException);
        }
        D(cause);
    }

    @Override // f70.p2
    public CancellationException A0() {
        Throwable thF;
        Object objC0 = c0();
        if (objC0 instanceof c) {
            thF = ((c) objC0).f();
        } else if (objC0 instanceof c0) {
            thF = ((c0) objC0).cause;
        } else {
            if (objC0 instanceof w1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objC0).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + M0(objC0), thF, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String J() {
        return "Job was cancelled";
    }

    public final void J0(f2 node) {
        Object objC0;
        do {
            objC0 = c0();
            if (!(objC0 instanceof f2)) {
                if (!(objC0 instanceof w1) || ((w1) objC0).getList() == null) {
                    return;
                }
                node.s();
                return;
            }
            if (objC0 != node) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f27494a, this, objC0, h2.f27518g));
    }

    public boolean K(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return x(cause) && getHandlesException();
    }

    public final void K0(u uVar) {
        f27495b.set(this, uVar);
    }

    protected final CancellationException N0(Throwable th2, String str) {
        CancellationException jobCancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = J();
            }
            jobCancellationException = new JobCancellationException(str, th2, this);
        }
        return jobCancellationException;
    }

    @Override // f70.w
    public final void P0(p2 parentJob) throws Throwable {
        x(parentJob);
    }

    public final String Q0() {
        return x0() + '{' + M0(c0()) + '}';
    }

    public final Object R() throws Throwable {
        Object objC0 = c0();
        if (objC0 instanceof w1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objC0 instanceof c0) {
            throw ((c0) objC0).cause;
        }
        return h2.h(objC0);
    }

    @Override // f70.b2
    public final CancellationException S() {
        Object objC0 = c0();
        if (!(objC0 instanceof c)) {
            if (objC0 instanceof w1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objC0 instanceof c0) {
                return O0(this, ((c0) objC0).cause, null, 1, null);
            }
            return new JobCancellationException(s0.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objC0).f();
        if (thF != null) {
            CancellationException cancellationExceptionN0 = N0(thF, s0.a(this) + " is cancelling");
            if (cancellationExceptionN0 != null) {
                return cancellationExceptionN0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // f70.b2
    public final u T0(w child) {
        v vVar = new v(child);
        vVar.y(this);
        while (true) {
            Object objC0 = c0();
            if (objC0 instanceof j1) {
                j1 j1Var = (j1) objC0;
                if (!j1Var.getIsActive()) {
                    H0(j1Var);
                } else if (androidx.concurrent.futures.b.a(f27494a, this, objC0, vVar)) {
                    return vVar;
                }
            } else {
                if (!(objC0 instanceof w1)) {
                    Object objC02 = c0();
                    c0 c0Var = objC02 instanceof c0 ? (c0) objC02 : null;
                    vVar.x(c0Var != null ? c0Var.cause : null);
                    return n2.f27544a;
                }
                l2 list = ((w1) objC0).getList();
                if (list != null) {
                    if (!list.c(vVar, 7)) {
                        boolean zC = list.c(vVar, 3);
                        Object objC03 = c0();
                        if (objC03 instanceof c) {
                            thF = ((c) objC03).f();
                        } else {
                            c0 c0Var2 = objC03 instanceof c0 ? (c0) objC03 : null;
                            if (c0Var2 != null) {
                                thF = c0Var2.cause;
                            }
                        }
                        vVar.x(thF);
                        if (!zC) {
                            return n2.f27544a;
                        }
                    }
                    return vVar;
                }
                kotlin.jvm.internal.s.g(objC0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                I0((f2) objC0);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public boolean getHandlesException() {
        return true;
    }

    public boolean W() {
        return false;
    }

    @Override // f70.b2
    public final g1 W0(z30.l<? super Throwable, l30.j0> handler) {
        return l0(true, new a2(handler));
    }

    @Override // f70.b2
    public final Object X0(Continuation<? super l30.j0> continuation) {
        if (q0()) {
            Object objS0 = s0(continuation);
            return objS0 == q30.b.f() ? objS0 : l30.j0.f45804a;
        }
        d2.j(continuation.getContext());
        return l30.j0.f45804a;
    }

    public b2 Y() {
        u uVarZ = Z();
        if (uVarZ != null) {
            return uVarZ.getParent();
        }
        return null;
    }

    public final u Z() {
        return (u) f27495b.get(this);
    }

    public final Object c0() {
        return f27494a.get(this);
    }

    @Override // f70.b2
    public boolean e() {
        Object objC0 = c0();
        return (objC0 instanceof w1) && ((w1) objC0).getIsActive();
    }

    @Override // f70.b2
    public final w60.h<b2> f() {
        return w60.k.b(new d(null));
    }

    @Override // p30.h
    public <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) b2.a.b(this, r11, pVar);
    }

    protected boolean g0(Throwable exception) {
        return false;
    }

    @Override // p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> cVar) {
        return (E) b2.a.c(this, cVar);
    }

    @Override // p30.h.b
    public final h.c<?> getKey() {
        return b2.INSTANCE;
    }

    @Override // f70.b2
    public final g1 h0(boolean onCancelling, boolean invokeImmediately, z30.l<? super Throwable, l30.j0> handler) {
        return l0(invokeImmediately, onCancelling ? new z1(handler) : new a2(handler));
    }

    @Override // f70.b2
    public final boolean isCancelled() {
        Object objC0 = c0();
        if (objC0 instanceof c0) {
            return true;
        }
        return (objC0 instanceof c) && ((c) objC0).j();
    }

    @Override // f70.b2
    public void k(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(J(), null, this);
        }
        y(cause);
    }

    protected final void k0(b2 parent) {
        if (parent == null) {
            K0(n2.f27544a);
            return;
        }
        parent.start();
        u uVarT0 = parent.T0(this);
        K0(uVarT0);
        if (s()) {
            uVarT0.d();
            K0(n2.f27544a);
        }
    }

    public final g1 l0(boolean invokeImmediately, f2 node) {
        boolean z11;
        boolean zC;
        node.y(this);
        while (true) {
            Object objC0 = c0();
            z11 = true;
            if (!(objC0 instanceof j1)) {
                if (!(objC0 instanceof w1)) {
                    z11 = false;
                    break;
                }
                w1 w1Var = (w1) objC0;
                l2 list = w1Var.getList();
                if (list == null) {
                    kotlin.jvm.internal.s.g(objC0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    I0((f2) objC0);
                } else {
                    if (node.w()) {
                        c cVar = w1Var instanceof c ? (c) w1Var : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (invokeImmediately) {
                                node.x(thF);
                            }
                            return n2.f27544a;
                        }
                        zC = list.c(node, 5);
                    } else {
                        zC = list.c(node, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                j1 j1Var = (j1) objC0;
                if (!j1Var.getIsActive()) {
                    H0(j1Var);
                } else if (androidx.concurrent.futures.b.a(f27494a, this, objC0, node)) {
                    break;
                }
            }
        }
        if (z11) {
            return node;
        }
        if (invokeImmediately) {
            Object objC02 = c0();
            c0 c0Var = objC02 instanceof c0 ? (c0) objC02 : null;
            node.x(c0Var != null ? c0Var.cause : null);
        }
        return n2.f27544a;
    }

    protected boolean m0() {
        return false;
    }

    @Override // p30.h
    public p30.h minusKey(h.c<?> cVar) {
        return b2.a.d(this, cVar);
    }

    @Override // p30.h
    public p30.h plus(p30.h hVar) {
        return b2.a.e(this, hVar);
    }

    protected final Object r(Continuation<Object> continuation) throws Throwable {
        Object objC0;
        do {
            objC0 = c0();
            if (!(objC0 instanceof w1)) {
                if (objC0 instanceof c0) {
                    throw ((c0) objC0).cause;
                }
                return h2.h(objC0);
            }
        } while (L0(objC0) < 0);
        return t(continuation);
    }

    @Override // f70.b2
    public final boolean s() {
        return !(c0() instanceof w1);
    }

    @Override // f70.b2
    public final boolean start() {
        int iL0;
        do {
            iL0 = L0(c0());
            if (iL0 == 0) {
                return false;
            }
        } while (iL0 != 1);
        return true;
    }

    public String toString() {
        return Q0() + '@' + s0.b(this);
    }

    public final boolean u0(Object proposedUpdate) {
        Object objU0;
        do {
            objU0 = U0(c0(), proposedUpdate);
            if (objU0 == h2.f27512a) {
                return false;
            }
            if (objU0 == h2.f27513b) {
                return true;
            }
        } while (objU0 == h2.f27514c);
        q(objU0);
        return true;
    }

    public final boolean w(Throwable cause) {
        return x(cause);
    }

    public final Object w0(Object proposedUpdate) {
        Object objU0;
        do {
            objU0 = U0(c0(), proposedUpdate);
            if (objU0 == h2.f27512a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, T(proposedUpdate));
            }
        } while (objU0 == h2.f27514c);
        return objU0;
    }

    public final boolean x(Object cause) throws Throwable {
        Object objT0 = h2.f27512a;
        if (W() && (objT0 = B(cause)) == h2.f27513b) {
            return true;
        }
        if (objT0 == h2.f27512a) {
            objT0 = t0(cause);
        }
        if (objT0 == h2.f27512a || objT0 == h2.f27513b) {
            return true;
        }
        if (objT0 == h2.f27515d) {
            return false;
        }
        q(objT0);
        return true;
    }

    public String x0() {
        return s0.a(this);
    }

    public void y(Throwable cause) throws Throwable {
        x(cause);
    }

    protected void G0() {
    }

    protected void E0(Throwable cause) {
    }

    protected void F0(Object state) {
    }

    public void j0(Throwable exception) throws Throwable {
        throw exception;
    }

    protected void q(Object state) {
    }
}
