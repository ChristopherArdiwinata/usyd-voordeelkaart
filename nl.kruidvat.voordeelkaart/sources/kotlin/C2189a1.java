package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import i2.a1;
import i2.g2;
import i2.o3;
import i2.r;
import i2.r2;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC2257z0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2439r0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.u0;
import l30.j0;
import l30.v;
import l4.SnapshotStateList;
import l4.SnapshotStateMap;
import o4.k;
import u4.g;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: h2.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jw\u0010\u001b\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJO\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'JK\u0010*\u001a\u00020\t*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020,2\u0006\u00103\u001a\u00020!H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020,2\u0006\u00103\u001a\u00020!H\u0000¢\u0006\u0004\b6\u00105J\u0014\u00108\u001a\u000207*\u000207H\u0096\u0001¢\u0006\u0004\b8\u00109J,\u0010>\u001a\u00020;*\u0002072\u0006\u0010:\u001a\u0002072\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR*\u0010K\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR+\u0010R\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR0\u0010V\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010D8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bN\u0010F\u0012\u0004\bU\u0010.\u001a\u0004\bS\u0010H\"\u0004\bT\u0010JR \u0010X\u001a\b\u0012\u0004\u0012\u00020,0D8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010F\u001a\u0004\bW\u0010HR(\u0010]\u001a\u0004\u0018\u0001072\b\u0010Y\u001a\u0004\u0018\u0001078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010Z\u001a\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010fR$\u0010k\u001a\u0002072\u0006\u0010Y\u001a\u0002078@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bh\u0010\\\"\u0004\bi\u0010jR$\u0010m\u001a\u0002072\u0006\u0010Y\u001a\u0002078@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bb\u0010\\\"\u0004\bl\u0010j¨\u0006n"}, d2 = {"Lh2/a1;", "Lh2/z0;", "Ll5/r0;", "lookaheadScope", "Lf70/o0;", "coroutineScope", "<init>", "(Ll5/r0;Lf70/o0;)V", "T", "Lo4/m;", "Lh2/z0$d;", "sharedContentState", "Li2/g2;", "parentTransition", "Lkotlin/Function1;", "", "visible", "Lh2/s;", "boundsTransform", "Lh2/z0$b;", "placeholderSize", "renderOnlyWhenVisible", "renderInOverlayDuringTransition", "", "zIndexInOverlay", "Lh2/z0$a;", "clipInOverlayDuringTransition", "z", "(Lo4/m;Lh2/z0$d;Li2/g2;Lz30/l;Lh2/s;Lh2/z0$b;ZZFLh2/z0$a;)Lo4/m;", "Lh2/u0;", "sharedElement", "Lh2/p;", "boundsAnimation", "Lh2/v0;", "r", "(Lh2/u0;Lh2/p;Lh2/z0$b;ZLh2/z0$d;Lh2/z0$a;FZLz3/q;I)Lh2/v0;", "", "key", "A", "(Ljava/lang/Object;)Lh2/u0;", "Lh2/m;", "animatedVisibilityScope", "s", "(Lo4/m;Lh2/z0$d;Lh2/m;Lh2/s;Lh2/z0$b;ZFLh2/z0$a;)Lo4/m;", "Ll30/j0;", "B", "()V", "Lx4/c;", "scope", "f", "(Lx4/c;)V", "sharedElementState", "q", "(Lh2/v0;)V", "p", "Ll5/a0;", "d", "(Ll5/a0;)Ll5/a0;", "sourceCoordinates", "Lu4/e;", "relativeToSource", "includeMotionFrameOfReference", "o", "(Ll5/a0;Ll5/a0;JZ)J", "b", "Lf70/o0;", "g", "()Lf70/o0;", "Lkotlin/Function0;", "c", "Lz30/a;", "getInvalidateOverlay", "()Lz30/a;", "t", "(Lz30/a;)V", "invalidateOverlay", "<set-?>", "Lz3/i2;", "e", "()Z", "y", "(Z)V", "isTransitionActive", "n", "setTestBlockToRun", "getTestBlockToRun$annotations", "testBlockToRun", "k", "observeAnimatingBlock", "value", "Ll5/a0;", "j", "()Ll5/a0;", "nullableRoot", "h", "_nullableLookaheadRoot", "Ll4/u;", "Lh2/k0;", "i", "Ll4/u;", "renderers", "Ll4/w;", "Ll4/w;", "sharedElements", "m", "x", "(Ll5/a0;)V", "root", "w", "lookaheadRoot", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2189a1 implements InterfaceC2257z0, InterfaceC2439r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ InterfaceC2439r0 f33642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> invalidateOverlay;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> testBlockToRun;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2371a0 nullableRoot;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2371a0 _nullableLookaheadRoot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isTransitionActive = C3886n5.e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> observeAnimatingBlock = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<InterfaceC2218k0> renderers = C3837g5.f();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateMap<Object, C2247u0> sharedElements = C3837g5.h();

    /* JADX INFO: renamed from: h2.a1$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            InterfaceC2218k0 interfaceC2218k0 = (InterfaceC2218k0) t11;
            InterfaceC2218k0 interfaceC2218k02 = (InterfaceC2218k0) t12;
            return o30.a.e(Float.valueOf((interfaceC2218k0.a() == 0.0f && (interfaceC2218k0 instanceof C2249v0) && ((C2249v0) interfaceC2218k0).getParentState() == null) ? -1.0f : interfaceC2218k0.a()), Float.valueOf((interfaceC2218k02.a() == 0.0f && (interfaceC2218k02 instanceof C2249v0) && ((C2249v0) interfaceC2218k02).getParentState() == null) ? -1.0f : interfaceC2218k02.a()));
        }
    }

    /* JADX INFO: renamed from: h2.a1$b */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<j0> {
        b() {
            super(0);
        }

        public final void a() {
            SnapshotStateMap snapshotStateMap = C2189a1.this.sharedElements;
            if (snapshotStateMap.isEmpty()) {
                return;
            }
            Iterator it = snapshotStateMap.entrySet().iterator();
            while (it.hasNext() && !((C2247u0) ((Map.Entry) it.next()).getValue()).o()) {
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.a1$c */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @f(c = "androidx.compose.animation.SharedTransitionScopeImpl$onEntryRemoved$1$1", f = "SharedTransitionScope.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f33653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2247u0 f33654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2249v0 f33655c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2247u0 c2247u0, C2249v0 c2249v0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f33654b = c2247u0;
            this.f33655c = c2249v0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f33654b, this.f33655c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f33653a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f33654b.e().isEmpty()) {
                this.f33654b.getScope().sharedElements.remove(this.f33654b.getKey());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.a1$d */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo4/m;", "a", "(Lo4/m;Lz3/q;I)Lo4/m;"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements q<o4.m, InterfaceC3901q, Integer, o4.m> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC2257z0.d f33656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g2<T> f33657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T, Boolean> f33658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2189a1 f33659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2257z0.b f33660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f33661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC2257z0.a f33662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f33663i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f33664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ InterfaceC2241s f33665k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(InterfaceC2257z0.d dVar, g2<T> g2Var, l<? super T, Boolean> lVar, C2189a1 c2189a1, InterfaceC2257z0.b bVar, boolean z11, InterfaceC2257z0.a aVar, float f11, boolean z12, InterfaceC2241s interfaceC2241s) {
            super(3);
            this.f33656b = dVar;
            this.f33657c = g2Var;
            this.f33658d = lVar;
            this.f33659e = c2189a1;
            this.f33660f = bVar;
            this.f33661g = z11;
            this.f33662h = aVar;
            this.f33663i = f11;
            this.f33664j = z12;
            this.f33665k = interfaceC2241s;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final o4.m a(o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            g2 g2VarW;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(-1539505585);
            if (C3804c0.m()) {
                C3804c0.q(-1539505585, i11, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:1225)");
            }
            Object objD = this.f33656b.getKey();
            interfaceC3901q2.I(-1996110529, objD);
            C2189a1 c2189a1 = this.f33659e;
            Object objE = interfaceC3901q2.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = c2189a1.A(objD);
                interfaceC3901q2.w(objE);
            }
            C2247u0 c2247u0 = (C2247u0) objE;
            interfaceC3901q2.I(-1996106748, this.f33657c);
            boolean z11 = false;
            if (this.f33657c != 0) {
                interfaceC3901q2.Y(-1749734647);
                g2<T> g2Var = this.f33657c;
                String string = objD.toString();
                l<T, Boolean> lVar = this.f33658d;
                boolean zX = interfaceC3901q2.X(g2Var);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == companion.a()) {
                    objE2 = g2Var.p();
                    interfaceC3901q2.w(objE2);
                }
                if (g2Var.C()) {
                    objE2 = g2Var.p();
                }
                interfaceC3901q2.Y(1498260051);
                if (C3804c0.m()) {
                    C3804c0.q(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1234)");
                }
                Boolean boolInvoke = lVar.invoke((T) objE2);
                boolInvoke.booleanValue();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901q2.R();
                Object objX = g2Var.x();
                interfaceC3901q2.Y(1498260051);
                if (C3804c0.m()) {
                    C3804c0.q(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1234)");
                }
                Boolean boolInvoke2 = lVar.invoke((T) objX);
                boolInvoke2.booleanValue();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901q2.R();
                g2VarW = r2.p(g2Var, boolInvoke, boolInvoke2, string, interfaceC3901q2, 0);
                interfaceC3901q2 = interfaceC3901q2;
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1749482679);
                l<T, Boolean> lVar2 = this.f33658d;
                s.g(lVar2, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
                Boolean bool = (Boolean) ((l) u0.f(lVar2, 1)).invoke(j0.f45804a);
                boolean zBooleanValue = bool.booleanValue();
                Object objE3 = interfaceC3901q2.E();
                if (objE3 == companion.a()) {
                    if (c2247u0.g().isEmpty()) {
                        z11 = zBooleanValue;
                    } else if (!zBooleanValue) {
                        z11 = true;
                    }
                    objE3 = new a1(Boolean.valueOf(z11));
                    interfaceC3901q2.w(objE3);
                }
                a1 a1Var = (a1) objE3;
                a1Var.h(bool);
                g2VarW = r2.w(a1Var, null, interfaceC3901q2, a1.f36005d, 2);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.I(-1996043323, Boolean.valueOf(this.f33659e.e()));
            g2<Boolean>.a<g, r> aVarR = r2.r(g2VarW, o3.S(g.INSTANCE), null, interfaceC3901q2, 0, 2);
            interfaceC3901q2.V();
            boolean zX2 = interfaceC3901q2.X(g2VarW);
            C2189a1 c2189a12 = this.f33659e;
            InterfaceC2241s interfaceC2241s = this.f33665k;
            Object objE4 = interfaceC3901q2.E();
            if (zX2 || objE4 == companion.a()) {
                C2232p c2232p = new C2232p(c2189a12, g2VarW, aVarR, interfaceC2241s, c2247u0.j());
                interfaceC3901q2.w(c2232p);
                objE4 = c2232p;
            }
            C2232p c2232p2 = (C2232p) objE4;
            c2232p2.n(aVarR, this.f33665k);
            interfaceC3901q2.V();
            C2249v0 c2249v0R = this.f33659e.r(c2247u0, c2232p2, this.f33660f, this.f33661g, this.f33656b, this.f33662h, this.f33663i, this.f33664j, interfaceC3901q, 0);
            interfaceC3901q.V();
            o4.m mVarX = mVar.x(new SharedBoundsNodeElement(c2249v0R));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarX;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ o4.m invoke(o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a1$e */
    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "", "a", "(Lh2/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class e extends u implements l<EnumC2252x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f33666b = new e();

        e() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(EnumC2252x enumC2252x) {
            return Boolean.valueOf(enumC2252x == EnumC2252x.Visible);
        }
    }

    public C2189a1(InterfaceC2439r0 interfaceC2439r0, o0 o0Var) {
        this.f33642a = interfaceC2439r0;
        this.coroutineScope = o0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2247u0 A(Object key) {
        C2247u0 c2247u0 = this.sharedElements.get(key);
        if (c2247u0 != null) {
            return c2247u0;
        }
        C2247u0 c2247u02 = new C2247u0(key, this);
        this.sharedElements.put(key, c2247u02);
        return c2247u02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2249v0 r(C2247u0 c2247u0, C2232p c2232p, InterfaceC2257z0.b bVar, boolean z11, InterfaceC2257z0.d dVar, InterfaceC2257z0.a aVar, float f11, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(864401334, i11, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1311)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C2249v0(c2247u0, c2232p, bVar, z11, aVar, z12, dVar, f11);
            interfaceC3901q.w(objE);
        }
        C2249v0 c2249v0 = (C2249v0) objE;
        dVar.j(c2249v0);
        c2249v0.H(c2247u0);
        c2249v0.G(z11);
        c2249v0.y(c2232p);
        c2249v0.E(bVar);
        c2249v0.C(aVar);
        c2249v0.J(f11);
        c2249v0.F(z12);
        c2249v0.I(dVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2249v0;
    }

    private void y(boolean z11) {
        this.isTransitionActive.setValue(Boolean.valueOf(z11));
    }

    private final <T> o4.m z(o4.m mVar, InterfaceC2257z0.d dVar, g2<T> g2Var, l<? super T, Boolean> lVar, InterfaceC2241s interfaceC2241s, InterfaceC2257z0.b bVar, boolean z11, boolean z12, float f11, InterfaceC2257z0.a aVar) {
        return k.c(mVar, null, new d(dVar, g2Var, lVar, this, bVar, z11, aVar, f11, z12, interfaceC2241s), 1, null);
    }

    public final void B() {
        SnapshotStateMap<Object, C2247u0> snapshotStateMap = this.sharedElements;
        boolean z11 = false;
        if (!snapshotStateMap.isEmpty()) {
            Iterator<Map.Entry<Object, C2247u0>> it = snapshotStateMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getValue().o()) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11 != e()) {
            y(z11);
            if (!z11) {
                Iterator<Map.Entry<Object, C2247u0>> it2 = this.sharedElements.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next().getValue().q();
                }
            }
        }
        Iterator<Map.Entry<Object, C2247u0>> it3 = this.sharedElements.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().t();
        }
    }

    @Override // kotlin.InterfaceC2439r0
    public InterfaceC2371a0 d(InterfaceC2371a0 interfaceC2371a0) {
        return this.f33642a.d(interfaceC2371a0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC2257z0
    public boolean e() {
        return ((Boolean) this.isTransitionActive.getValue()).booleanValue();
    }

    public final void f(x4.c scope) {
        SnapshotStateList<InterfaceC2218k0> snapshotStateList = this.renderers;
        if (snapshotStateList.size() > 1) {
            kotlin.collections.u.C(snapshotStateList, new a());
        }
        SnapshotStateList<InterfaceC2218k0> snapshotStateList2 = this.renderers;
        int size = snapshotStateList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            snapshotStateList2.get(i11).b(scope);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public final InterfaceC2371a0 i() {
        InterfaceC2371a0 interfaceC2371a0 = this._nullableLookaheadRoot;
        if (interfaceC2371a0 != null) {
            return interfaceC2371a0;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final InterfaceC2371a0 getNullableRoot() {
        return this.nullableRoot;
    }

    public final z30.a<j0> k() {
        return this.observeAnimatingBlock;
    }

    public final InterfaceC2371a0 m() {
        InterfaceC2371a0 interfaceC2371a0 = this.nullableRoot;
        if (interfaceC2371a0 != null) {
            return interfaceC2371a0;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    public final z30.a<j0> n() {
        return this.testBlockToRun;
    }

    @Override // kotlin.InterfaceC2439r0
    public long o(InterfaceC2371a0 interfaceC2371a0, InterfaceC2371a0 interfaceC2371a02, long j11, boolean z11) {
        return this.f33642a.o(interfaceC2371a0, interfaceC2371a02, j11, z11);
    }

    public final void p(C2249v0 sharedElementState) {
        sharedElementState.p().d(sharedElementState);
        B();
        Iterator<InterfaceC2218k0> it = this.renderers.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            InterfaceC2218k0 next = it.next();
            C2249v0 c2249v0 = next instanceof C2249v0 ? (C2249v0) next : null;
            if (s.e(c2249v0 != null ? c2249v0.p() : null, sharedElementState.p())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == this.renderers.size() - 1 || i11 == -1) {
            this.renderers.add(sharedElementState);
        } else {
            this.renderers.add(i11 + 1, sharedElementState);
        }
    }

    public final void q(C2249v0 sharedElementState) {
        C2247u0 c2247u0P = sharedElementState.p();
        c2247u0P.r(sharedElementState);
        B();
        this.renderers.remove(sharedElementState);
        if (c2247u0P.e().isEmpty()) {
            f70.k.d(c2247u0P.getScope().coroutineScope, null, null, new c(c2247u0P, sharedElementState, null), 3, null);
        }
    }

    @Override // kotlin.InterfaceC2257z0
    public o4.m s(o4.m mVar, InterfaceC2257z0.d dVar, InterfaceC2223m interfaceC2223m, InterfaceC2241s interfaceC2241s, InterfaceC2257z0.b bVar, boolean z11, float f11, InterfaceC2257z0.a aVar) {
        return z(mVar, dVar, interfaceC2223m.a(), e.f33666b, interfaceC2241s, bVar, true, z11, f11, aVar);
    }

    public final void t(z30.a<j0> aVar) {
        this.invalidateOverlay = aVar;
    }

    public final void w(InterfaceC2371a0 interfaceC2371a0) {
        this._nullableLookaheadRoot = interfaceC2371a0;
    }

    public final void x(InterfaceC2371a0 interfaceC2371a0) {
        this.nullableRoot = interfaceC2371a0;
    }
}
