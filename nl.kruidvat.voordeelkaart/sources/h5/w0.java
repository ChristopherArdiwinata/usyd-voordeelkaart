package h5;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputResetException;
import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.b2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.u;
import o4.m;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\\B=\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J?\u0010\u001a\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001a\u0010\rJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J:\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\"\u0010$\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u00050!H\u0096@¢\u0006\u0004\b%\u0010&R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R4\u0010.\u001a \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120#\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030:R\u00020\u0000098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u00060\u0005j\u0002`>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010(R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030:R\u00020\u0000098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010<R\u0018\u0010D\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00107R\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ER$\u0010\u000b\u001a\u00020\n2\u0006\u0010G\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0014\u0010U\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010W¨\u0006]"}, d2 = {"Lh5/w0;", "Lo4/m$c;", "Lh5/v0;", "Lh5/h0;", "Ll6/e;", "", "key1", "key2", "", "keys", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "pointerInputEventHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll30/j0;", "e3", "(Lh5/n;Lh5/p;)V", "J2", "()V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "k2", "a1", "g3", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "R", "Lkotlin/Function2;", "Lh5/c;", "Lkotlin/coroutines/Continuation;", "block", "f0", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "Ljava/lang/Object;", "q", "r", "[Ljava/lang/Object;", "x", "Lz30/p;", "_deprecatedPointerInputHandler", "y", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "_pointerInputEventHandler", "Lf70/b2;", "A", "Lf70/b2;", "pointerInputJob", "B", "Lh5/n;", "currentEvent", "Lb4/c;", "Lh5/w0$a;", "C", "Lb4/c;", "pointerHandlers", "Landroidx/compose/ui/platform/SynchronizedObject;", m20.a.f49006c, "pointerHandlersLock", "E", "dispatchingPointerHandlers", "F", "lastPointerEvent", "J", "boundsSize", "value", "f3", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "setPointerInputEventHandler", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "", "getDensity", "()F", "density", "N1", "fontScale", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "b", "()J", "size", "Lu4/k;", "J0", "extendedTouchPadding", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 extends m.c implements v0, h0, l6.e {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private b2 pointerInputJob;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private n currentEvent = t0.f34441a;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final b4.c<a<?>> pointerHandlers;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Object pointerHandlersLock;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final b4.c<a<?>> dispatchingPointerHandlers;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private n lastPointerEvent;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private long boundsSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Object key1;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Object key2;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Object[] keys;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super h0, ? super Continuation<? super l30.j0>, ? extends Object> _deprecatedPointerInputHandler;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private PointerInputEventHandler _pointerInputEventHandler;

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JD\u0010\u001f\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0096@¢\u0006\u0004\b\u001f\u0010 JB\u0010!\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0096@¢\u0006\u0004\b!\u0010 J\u0014\u0010$\u001a\u00020#*\u00020\"H\u0097\u0001¢\u0006\u0004\b$\u0010%J\u0014\u0010'\u001a\u00020#*\u00020&H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010*\u001a\u00020)*\u00020\"H\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0014\u0010,\u001a\u00020)*\u00020&H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020\"*\u00020)H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020\"*\u00020#H\u0097\u0001¢\u0006\u0004\b0\u0010%J\u0014\u00101\u001a\u00020\"*\u00020&H\u0097\u0001¢\u0006\u0004\b1\u0010(J\u0014\u00102\u001a\u00020&*\u00020#H\u0097\u0001¢\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u00020&*\u00020\"H\u0097\u0001¢\u0006\u0004\b4\u00103J\u0014\u00107\u001a\u000206*\u000205H\u0097\u0001¢\u0006\u0004\b7\u00108J\u0014\u00109\u001a\u000205*\u000206H\u0097\u0001¢\u0006\u0004\b9\u00108R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010MR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010T\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010MR\u0014\u0010W\u001a\u00020#8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020#8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bX\u0010V¨\u0006Z"}, d2 = {"Lh5/w0$a;", "R", "Lh5/c;", "Ll6/e;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Lh5/w0;Lkotlin/coroutines/Continuation;)V", "Lh5/n;", "event", "Lh5/p;", "pass", "Ll30/j0;", "u", "(Lh5/n;Lh5/p;)V", "", "cause", "o", "(Ljava/lang/Throwable;)V", "Ll30/u;", "result", "resumeWith", "(Ljava/lang/Object;)V", "r0", "(Lh5/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "", "block", "g2", "(JLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E0", "Ll6/i;", "", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "b", "Lkotlin/coroutines/Continuation;", "Lf70/n;", "c", "Lf70/n;", "pointerAwaiter", "d", "Lh5/p;", "awaitPass", "Lp30/h;", "e", "Lp30/h;", "getContext", "()Lp30/h;", "context", "f1", "()Lh5/n;", "currentEvent", "Ll6/s;", "()J", "size", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "J0", "extendedTouchPadding", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a<R> implements h5.c, l6.e, Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ w0 f34455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Continuation<R> completion;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private f70.n<? super n> pointerAwaiter;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private p awaitPass = p.Main;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final p30.h context = p30.i.f60821a;

        /* JADX INFO: renamed from: h5.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {890}, m = "withTimeout", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0482a<T> extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f34461a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f34462b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a<R> f34463c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f34464d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0482a(a<R> aVar, Continuation<? super C0482a> continuation) {
                super(continuation);
                this.f34463c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f34462b = obj;
                this.f34464d |= Integer.MIN_VALUE;
                return this.f34463c.E0(0L, null, this);
            }
        }

        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", l = {882, 883}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f34465a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f34466b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a<R> f34467c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j11, a<R> aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f34466b = j11;
                this.f34467c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f34466b, this.f34467c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (f70.y0.b(8, r8) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r8.f34465a
                    r2 = 8
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    l30.v.b(r9)
                    goto L38
                L14:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L1c:
                    l30.v.b(r9)
                    goto L2f
                L20:
                    l30.v.b(r9)
                    long r6 = r8.f34466b
                    long r6 = r6 - r2
                    r8.f34465a = r5
                    java.lang.Object r9 = f70.y0.b(r6, r8)
                    if (r9 != r0) goto L2f
                    goto L37
                L2f:
                    r8.f34465a = r4
                    java.lang.Object r9 = f70.y0.b(r2, r8)
                    if (r9 != r0) goto L38
                L37:
                    return r0
                L38:
                    h5.w0$a<R> r9 = r8.f34467c
                    f70.n r9 = h5.w0.a.d(r9)
                    if (r9 == 0) goto L54
                    l30.u$a r0 = l30.u.INSTANCE
                    androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                    long r1 = r8.f34466b
                    r0.<init>(r1)
                    java.lang.Object r0 = l30.v.a(r0)
                    java.lang.Object r0 = l30.u.b(r0)
                    r9.resumeWith(r0)
                L54:
                    l30.j0 r9 = l30.j0.f45804a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: h5.w0.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", l = {860}, m = "withTimeoutOrNull", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c<T> extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f34468a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a<R> f34469b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f34470c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a<R> aVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f34469b = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f34468a = obj;
                this.f34470c |= Integer.MIN_VALUE;
                return this.f34469b.g2(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super R> continuation) {
            this.f34455a = w0.this;
            this.completion = continuation;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r11v3, types: [f70.b2] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // h5.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <T> java.lang.Object E0(long r11, z30.p<? super h5.c, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super T> r14) {
            /*
                r10 = this;
                boolean r0 = r14 instanceof h5.w0.a.C0482a
                if (r0 == 0) goto L13
                r0 = r14
                h5.w0$a$a r0 = (h5.w0.a.C0482a) r0
                int r1 = r0.f34464d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f34464d = r1
                goto L18
            L13:
                h5.w0$a$a r0 = new h5.w0$a$a
                r0.<init>(r10, r14)
            L18:
                java.lang.Object r14 = r0.f34462b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f34464d
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r11 = r0.f34461a
                f70.b2 r11 = (f70.b2) r11
                l30.v.b(r14)     // Catch: java.lang.Throwable -> L2d
                goto L76
            L2d:
                r0 = move-exception
                r12 = r0
                goto L7c
            L30:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L38:
                l30.v.b(r14)
                r4 = 0
                int r14 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r14 > 0) goto L57
                f70.n<? super h5.n> r14 = r10.pointerAwaiter
                if (r14 == 0) goto L57
                l30.u$a r2 = l30.u.INSTANCE
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r2.<init>(r11)
                java.lang.Object r2 = l30.v.a(r2)
                java.lang.Object r2 = l30.u.b(r2)
                r14.resumeWith(r2)
            L57:
                h5.w0 r14 = h5.w0.this
                f70.o0 r4 = r14.y2()
                h5.w0$a$b r7 = new h5.w0$a$b
                r14 = 0
                r7.<init>(r11, r10, r14)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                f70.b2 r11 = f70.i.d(r4, r5, r6, r7, r8, r9)
                r0.f34461a = r11     // Catch: java.lang.Throwable -> L2d
                r0.f34464d = r3     // Catch: java.lang.Throwable -> L2d
                java.lang.Object r14 = r13.invoke(r10, r0)     // Catch: java.lang.Throwable -> L2d
                if (r14 != r1) goto L76
                return r1
            L76:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r12 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.f4403a
                r11.k(r12)
                return r14
            L7c:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r13 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.f4403a
                r11.k(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: h5.w0.a.E0(long, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l6.e
        public float I1(int i11) {
            return this.f34455a.I1(i11);
        }

        @Override // h5.c
        public long J0() {
            return w0.this.J0();
        }

        @Override // l6.e
        public float J1(float f11) {
            return this.f34455a.J1(f11);
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1 */
        public float getFontScale() {
            return this.f34455a.getFontScale();
        }

        @Override // l6.e
        public int O0(float f11) {
            return this.f34455a.O0(f11);
        }

        @Override // l6.e
        public float O1(float f11) {
            return this.f34455a.O1(f11);
        }

        @Override // l6.e
        public float X0(long j11) {
            return this.f34455a.X0(j11);
        }

        @Override // l6.e
        public int X1(long j11) {
            return this.f34455a.X1(j11);
        }

        @Override // l6.m
        public long a0(float f11) {
            return this.f34455a.a0(f11);
        }

        @Override // h5.c
        public long b() {
            return w0.this.boundsSize;
        }

        @Override // l6.e
        public long b0(long j11) {
            return this.f34455a.b0(j11);
        }

        @Override // h5.c
        public n f1() {
            return w0.this.currentEvent;
        }

        @Override // l6.m
        public float g0(long j11) {
            return this.f34455a.g0(j11);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // h5.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <T> java.lang.Object g2(long r5, z30.p<? super h5.c, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super T> r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof h5.w0.a.c
                if (r0 == 0) goto L13
                r0 = r8
                h5.w0$a$c r0 = (h5.w0.a.c) r0
                int r1 = r0.f34470c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f34470c = r1
                goto L18
            L13:
                h5.w0$a$c r0 = new h5.w0$a$c
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.f34468a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f34470c
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                l30.v.b(r8)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                return r8
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                l30.v.b(r8)
                r0.f34470c = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                java.lang.Object r5 = r4.E0(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                if (r5 != r1) goto L3d
                return r1
            L3d:
                return r5
            L3e:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: h5.w0.a.g2(long, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlin.coroutines.Continuation
        public p30.h getContext() {
            return this.context;
        }

        @Override // l6.e
        public float getDensity() {
            return this.f34455a.getDensity();
        }

        @Override // h5.c
        public h3 getViewConfiguration() {
            return w0.this.getViewConfiguration();
        }

        @Override // l6.e
        public long i2(long j11) {
            return this.f34455a.i2(j11);
        }

        public final void o(Throwable cause) {
            f70.n<? super n> nVar = this.pointerAwaiter;
            if (nVar != null) {
                nVar.G(cause);
            }
            this.pointerAwaiter = null;
        }

        @Override // l6.e
        public long p0(float f11) {
            return this.f34455a.p0(f11);
        }

        @Override // h5.c
        public Object r0(p pVar, Continuation<? super n> continuation) {
            f70.p pVar2 = new f70.p(q30.b.c(continuation), 1);
            pVar2.B();
            this.awaitPass = pVar;
            this.pointerAwaiter = pVar2;
            Object objU = pVar2.u();
            if (objU == q30.b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objU;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) {
            Object obj = w0.this.pointerHandlersLock;
            w0 w0Var = w0.this;
            synchronized (obj) {
                w0Var.pointerHandlers.p(this);
                l30.j0 j0Var = l30.j0.f45804a;
            }
            this.completion.resumeWith(result);
        }

        public final void u(n event, p pass) {
            f70.n<? super n> nVar;
            if (pass != this.awaitPass || (nVar = this.pointerAwaiter) == null) {
                return;
            }
            this.pointerAwaiter = null;
            nVar.resumeWith(l30.u.b(event));
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34471a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34471a = iArr;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<Throwable, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a<R> f34472b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<R> aVar) {
            super(1);
            this.f34472b = aVar;
        }

        public final void a(Throwable th2) {
            this.f34472b.o(th2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
            a(th2);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", l = {718, 720}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34473a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w0.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f34473a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                l30.v.b(r5)
                goto L4b
            L1b:
                l30.v.b(r5)
                h5.w0 r5 = h5.w0.this
                z30.p r5 = h5.w0.d3(r5)
                if (r5 == 0) goto L3a
                h5.w0 r5 = h5.w0.this
                z30.p r5 = h5.w0.d3(r5)
                kotlin.jvm.internal.s.f(r5)
                h5.w0 r1 = h5.w0.this
                r4.f34473a = r3
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L4b
                goto L4a
            L3a:
                h5.w0 r5 = h5.w0.this
                androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = r5.get_pointerInputEventHandler()
                h5.w0 r1 = h5.w0.this
                r4.f34473a = r2
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L4b
            L4a:
                return r0
            L4b:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: h5.w0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public w0(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.key1 = obj;
        this.key2 = obj2;
        this.keys = objArr;
        this._pointerInputEventHandler = pointerInputEventHandler;
        b4.c<a<?>> cVar = new b4.c<>(new a[16], 0);
        this.pointerHandlers = cVar;
        this.pointerHandlersLock = cVar;
        this.dispatchingPointerHandlers = new b4.c<>(new a[16], 0);
        this.boundsSize = l6.s.INSTANCE.a();
    }

    private final void e3(n pointerEvent, p pass) {
        synchronized (this.pointerHandlersLock) {
            b4.c<a<?>> cVar = this.dispatchingPointerHandlers;
            cVar.c(cVar.getSize(), this.pointerHandlers);
        }
        try {
            int i11 = b.f34471a[pass.ordinal()];
            if (i11 == 1 || i11 == 2) {
                b4.c<a<?>> cVar2 = this.dispatchingPointerHandlers;
                a<?>[] aVarArr = cVar2.content;
                int size = cVar2.getSize();
                for (int i12 = 0; i12 < size; i12++) {
                    aVarArr[i12].u(pointerEvent, pass);
                }
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                b4.c<a<?>> cVar3 = this.dispatchingPointerHandlers;
                int size2 = cVar3.getSize() - 1;
                a<?>[] aVarArr2 = cVar3.content;
                if (size2 < aVarArr2.length) {
                    while (size2 >= 0) {
                        aVarArr2[size2].u(pointerEvent, pass);
                        size2--;
                    }
                }
            }
            this.dispatchingPointerHandlers.h();
        } catch (Throwable th2) {
            this.dispatchingPointerHandlers.h();
            throw th2;
        }
    }

    @Override // n5.w1
    public void E1() {
        n nVar = this.lastPointerEvent;
        if (nVar == null) {
            return;
        }
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listC.get(i11).getPressed()) {
                List<PointerInputChange> listC2 = nVar.c();
                ArrayList arrayList = new ArrayList(listC2.size());
                int size2 = listC2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    PointerInputChange pointerInputChange = listC2.get(i12);
                    arrayList.add(new PointerInputChange(pointerInputChange.getId(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), false, pointerInputChange.getPressure(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), pointerInputChange.getPressed(), pointerInputChange.getPressed(), pointerInputChange.getType(), 0L, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, (DefaultConstructorMarker) null));
                }
                n nVar2 = new n(arrayList);
                this.currentEvent = nVar2;
                e3(nVar2, p.Initial);
                e3(nVar2, p.Main);
                e3(nVar2, p.Final);
                this.lastPointerEvent = null;
                return;
            }
        }
    }

    @Override // n5.j, n5.w1
    public void H() {
        a1();
    }

    public long J0() {
        long jI2 = i2(getViewConfiguration().e());
        long boundsSize = getBoundsSize();
        return u4.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jI2 >> 32)) - ((int) (boundsSize >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jI2 & 4294967295L)) - ((int) (boundsSize & 4294967295L))) / 2.0f)) & 4294967295L));
    }

    @Override // o4.m.c
    public void J2() {
        a1();
        super.J2();
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return n5.k.q(this).getDensity().getFontScale();
    }

    @Override // h5.v0
    public void a1() {
        b2 b2Var = this.pointerInputJob;
        if (b2Var != null) {
            b2Var.k(new PointerInputResetException());
            this.pointerInputJob = null;
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public long getBoundsSize() {
        return this.boundsSize;
    }

    @Override // h5.h0
    public <R> Object f0(z30.p<? super h5.c, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        f70.p pVar2 = new f70.p(q30.b.c(continuation), 1);
        pVar2.B();
        a aVar = new a(pVar2);
        synchronized (this.pointerHandlersLock) {
            this.pointerHandlers.b(aVar);
            Continuation<l30.j0> continuationA = p30.f.a(pVar, aVar, aVar);
            u.Companion companion = l30.u.INSTANCE;
            continuationA.resumeWith(l30.u.b(l30.j0.f45804a));
        }
        pVar2.v(new c(aVar));
        Object objU = pVar2.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: renamed from: f3, reason: from getter */
    public PointerInputEventHandler get_pointerInputEventHandler() {
        return this._pointerInputEventHandler;
    }

    public final void g3(Object key1, Object key2, Object[] keys, PointerInputEventHandler pointerInputEventHandler) {
        boolean z11 = !kotlin.jvm.internal.s.e(this.key1, key1);
        this.key1 = key1;
        if (!kotlin.jvm.internal.s.e(this.key2, key2)) {
            z11 = true;
        }
        this.key2 = key2;
        Object[] objArr = this.keys;
        if (objArr != null && keys == null) {
            z11 = true;
        }
        if (objArr == null && keys != null) {
            z11 = true;
        }
        if (objArr != null && keys != null && !Arrays.equals(keys, objArr)) {
            z11 = true;
        }
        this.keys = keys;
        if (get_pointerInputEventHandler().getClass() == pointerInputEventHandler.getClass() ? z11 : true) {
            a1();
        }
        this._pointerInputEventHandler = pointerInputEventHandler;
    }

    @Override // l6.e
    public float getDensity() {
        return n5.k.q(this).getDensity().getDensity();
    }

    @Override // h5.h0
    public h3 getViewConfiguration() {
        return n5.k.q(this).getViewConfiguration();
    }

    @Override // n5.w1
    public void h0(n pointerEvent, p pass, long bounds) {
        this.boundsSize = bounds;
        if (pass == p.Initial) {
            this.currentEvent = pointerEvent;
        }
        if (this.pointerInputJob == null) {
            this.pointerInputJob = f70.k.d(y2(), null, f70.q0.UNDISPATCHED, new d(null), 1, null);
        }
        e3(pointerEvent, pass);
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z11 = true;
                break;
            } else if (!o.d(listC.get(i11))) {
                break;
            } else {
                i11++;
            }
        }
        if (z11) {
            pointerEvent = null;
        }
        this.lastPointerEvent = pointerEvent;
    }

    @Override // n5.w1
    public void k2() {
        a1();
    }
}
