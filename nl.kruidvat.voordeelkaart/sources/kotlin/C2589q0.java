package kotlin;

import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import h5.PointerInputChange;
import h5.h0;
import h5.n;
import h5.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n0;
import l30.j0;
import l6.i;
import u4.e;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p2.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a8\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a0\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\nH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010\u001ad\u0010\u0016\u001a\u00020\u0006*\u00020\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0090\u0001\u0010\u001c\u001a\u00020\u0006*\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182 \b\u0002\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u001a2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00132\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u001e\u0010\u0010\u001a\u001b\u0010 \u001a\u00020\f*\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b \u0010!\u001a\u001b\u0010&\u001a\u00020%*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b&\u0010'\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*\"\u0014\u0010/\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*¨\u00060"}, d2 = {"Lh5/c;", "Lh5/y;", "pointerId", "Lkotlin/Function2;", "Lh5/z;", "Lu4/e;", "Ll30/j0;", "onTouchSlopReached", "j", "(Lh5/c;JLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "onDrag", "", "t", "(Lh5/c;JLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lh5/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh5/h0;", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "l", "(Lh5/h0;Lz30/l;Lz30/a;Lz30/a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/y1;", "orientationLock", "Lkotlin/Function3;", "shouldAwaitTouchSlop", "k", "(Lh5/h0;Lp2/y1;Lz30/q;Lz30/l;Lz30/a;Lz30/a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lh5/n;", "u", "(Lh5/n;J)Z", "Landroidx/compose/ui/platform/h3;", "Lh5/m0;", "pointerType", "", "v", "(Landroidx/compose/ui/platform/h3;I)F", "Ll6/i;", "a", "F", "mouseSlop", "b", "defaultTouchSlop", "c", "mouseToTouchSlopRatio", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2589q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f59854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f59855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f59856c;

    /* JADX INFO: renamed from: p2.q0$a */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {1103}, m = "awaitDragOrCancellation-rnUCldI", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59860d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59859c = obj;
            this.f59860d |= Integer.MIN_VALUE;
            return C2589q0.h(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.q0$b */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {1023}, m = "awaitLongPressOrCancellation-rnUCldI", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59865e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59864d = obj;
            this.f59865e |= Integer.MIN_VALUE;
            return C2589q0.i(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.q0$c */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", l = {1026, 1048}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends k implements p<h5.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59867c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59868d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f59869e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.j0 f59870f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n0<PointerInputChange> f59871g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ n0<PointerInputChange> f59872h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.j0 j0Var, n0<PointerInputChange> n0Var, n0<PointerInputChange> n0Var2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f59870f = j0Var;
            this.f59871g = n0Var;
            this.f59872h = n0Var2;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
            return ((c) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f59870f, this.f59871g, this.f59872h, continuation);
            cVar.f59869e = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
        
            r2 = r6 ? 1 : 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00d8 A[EDGE_INSN: B:68:0x00d8->B:44:0x00d8 BREAK  A[LOOP:0: B:39:0x00c5->B:43:0x00d5], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x006f A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7, types: [T, h5.z] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b7 -> B:38:0x00ba). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 339
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.q0$d */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {1116, 1158}, m = "awaitTouchSlopOrCancellation-jO51t88", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f59876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f59877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f59878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f59879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f59880h;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59879g = obj;
            this.f59880h |= Integer.MIN_VALUE;
            return C2589q0.j(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.q0$e */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", l = {248, 254, 1116, 1158, 279, 1197, 1240, 1252}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh5/c;", "Ll30/j0;", "<anonymous>", "(Lh5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends k implements p<h5.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f59882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f59883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f59884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f59885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f59886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f59887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f59888i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59889j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f59890k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f59891l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ m0 f59892m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ EnumC2622y1 f59893n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ q<PointerInputChange, PointerInputChange, u4.e, j0> f59894o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p<PointerInputChange, u4.e, j0> f59895p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f59896q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l<PointerInputChange, j0> f59897r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(z30.a<Boolean> aVar, m0 m0Var, EnumC2622y1 enumC2622y1, q<? super PointerInputChange, ? super PointerInputChange, ? super u4.e, j0> qVar, p<? super PointerInputChange, ? super u4.e, j0> pVar, z30.a<j0> aVar2, l<? super PointerInputChange, j0> lVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f59891l = aVar;
            this.f59892m = m0Var;
            this.f59893n = enumC2622y1;
            this.f59894o = qVar;
            this.f59895p = pVar;
            this.f59896q = aVar2;
            this.f59897r = lVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h5.c cVar, Continuation<? super j0> continuation) {
            return ((e) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f59891l, this.f59892m, this.f59893n, this.f59894o, this.f59895p, this.f59896q, this.f59897r, continuation);
            eVar.f59890k = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:169:0x04fd, code lost:
        
            if (r7 == r6) goto L170;
         */
        /* JADX WARN: Code restructure failed: missing block: B:198:0x056f, code lost:
        
            if (r5 == false) goto L199;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x019d, code lost:
        
            if (r0 == false) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0304, code lost:
        
            if (r4 == r6) goto L170;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:194:0x055f, B:183:0x0536], limit reached: 217 */
        /* JADX WARN: Removed duplicated region for block: B:118:0x03c2  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x03d3  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0407  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0432  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x0491  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0496  */
        /* JADX WARN: Removed duplicated region for block: B:164:0x04ad  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x0585  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x058b  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0177  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x03f2 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0219 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x018f  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x01bb  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0230  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x025d  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x02b6  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x02bc  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x02c8  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x02d0  */
        /* JADX WARN: Type inference failed for: r0v35 */
        /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v48 */
        /* JADX WARN: Type inference failed for: r0v66 */
        /* JADX WARN: Type inference failed for: r0v67 */
        /* JADX WARN: Type inference failed for: r15v0 */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v4, types: [h5.p, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v5, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
        /* JADX WARN: Type inference failed for: r15v6 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19, types: [h5.z] */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v20 */
        /* JADX WARN: Type inference failed for: r9v29 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v34 */
        /* JADX WARN: Type inference failed for: r9v35 */
        /* JADX WARN: Type inference failed for: r9v46, types: [h5.z, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v47 */
        /* JADX WARN: Type inference failed for: r9v55 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x0484 -> B:156:0x048b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x04a2 -> B:82:0x02ce). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x04fd -> B:171:0x0500). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01bb -> B:76:0x02ba). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x021f -> B:45:0x0220). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x027e -> B:76:0x02ba). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x02ab -> B:73:0x02b0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x0336 -> B:88:0x02ec). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 1478
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: p2.q0$f */
    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {110}, m = "drag-jO51t88", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59901d;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59900c = obj;
            this.f59901d |= Integer.MIN_VALUE;
            return C2589q0.t(null, 0L, null, this);
        }
    }

    static {
        float fJ = i.j((float) 0.125d);
        f59854a = fJ;
        float fJ2 = i.j(18);
        f59855b = fJ2;
        f59856c = fJ / fJ2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        if (h5.o.k(r11) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(h5.c r17, long r18, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.h(h5.c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.n0] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, h5.z, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(h5.c r9, long r10, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r12) {
        /*
            boolean r0 = r12 instanceof kotlin.C2589q0.b
            if (r0 == 0) goto L13
            r0 = r12
            p2.q0$b r0 = (kotlin.C2589q0.b) r0
            int r1 = r0.f59865e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59865e = r1
            goto L18
        L13:
            p2.q0$b r0 = new p2.q0$b
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f59864d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59865e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r9 = r0.f59863c
            kotlin.jvm.internal.j0 r9 = (kotlin.jvm.internal.j0) r9
            java.lang.Object r10 = r0.f59862b
            kotlin.jvm.internal.n0 r10 = (kotlin.jvm.internal.n0) r10
            java.lang.Object r11 = r0.f59861a
            h5.z r11 = (h5.PointerInputChange) r11
            l30.v.b(r12)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            goto La5
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            l30.v.b(r12)
            h5.n r12 = r9.f1()
            boolean r12 = u(r12, r10)
            if (r12 == 0) goto L4c
            return r4
        L4c:
            h5.n r12 = r9.f1()
            java.util.List r12 = r12.c()
            int r2 = r12.size()
            r5 = 0
        L59:
            if (r5 >= r2) goto L70
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            h5.z r7 = (h5.PointerInputChange) r7
            long r7 = r7.getId()
            boolean r7 = h5.y.b(r7, r10)
            if (r7 == 0) goto L6d
            goto L71
        L6d:
            int r5 = r5 + 1
            goto L59
        L70:
            r6 = r4
        L71:
            r11 = r6
            h5.z r11 = (h5.PointerInputChange) r11
            if (r11 != 0) goto L77
            return r4
        L77:
            kotlin.jvm.internal.n0 r10 = new kotlin.jvm.internal.n0
            r10.<init>()
            kotlin.jvm.internal.n0 r12 = new kotlin.jvm.internal.n0
            r12.<init>()
            r12.f45123a = r11
            androidx.compose.ui.platform.h3 r2 = r9.getViewConfiguration()
            long r5 = r2.c()
            kotlin.jvm.internal.j0 r2 = new kotlin.jvm.internal.j0     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r2.<init>()     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            p2.q0$c r7 = new p2.q0$c     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r7.<init>(r2, r12, r10, r4)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r0.f59861a = r11     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r0.f59862b = r10     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r0.f59863c = r2     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            r0.f59865e = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            java.lang.Object r9 = r9.E0(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            if (r9 != r1) goto La4
            return r1
        La4:
            r9 = r2
        La5:
            boolean r9 = r9.f45117a     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            if (r9 == 0) goto Lb1
            T r9 = r10.f45123a     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            h5.z r9 = (h5.PointerInputChange) r9     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> Lb2
            if (r9 != 0) goto Lb0
            return r11
        Lb0:
            return r9
        Lb1:
            return r4
        Lb2:
            T r9 = r10.f45123a
            h5.z r9 = (h5.PointerInputChange) r9
            if (r9 != 0) goto Lb9
            goto Lba
        Lb9:
            r11 = r9
        Lba:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.i(h5.c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x017a -> B:61:0x0180). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(h5.c r18, long r19, z30.p<? super h5.PointerInputChange, ? super u4.e, l30.j0> r21, kotlin.coroutines.Continuation<? super h5.PointerInputChange> r22) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.j(h5.c, long, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object k(h0 h0Var, EnumC2622y1 enumC2622y1, q<? super PointerInputChange, ? super PointerInputChange, ? super u4.e, j0> qVar, l<? super PointerInputChange, j0> lVar, z30.a<j0> aVar, z30.a<Boolean> aVar2, p<? super PointerInputChange, ? super u4.e, j0> pVar, Continuation<? super j0> continuation) {
        Object objD = C2560j1.d(h0Var, new e(aVar2, new m0(), enumC2622y1, qVar, pVar, aVar, lVar, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    public static final Object l(h0 h0Var, final l<? super u4.e, j0> lVar, final z30.a<j0> aVar, z30.a<j0> aVar2, p<? super PointerInputChange, ? super u4.e, j0> pVar, Continuation<? super j0> continuation) {
        Object objK = k(h0Var, null, new q() { // from class: p2.n0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C2589q0.q(lVar, (PointerInputChange) obj, (PointerInputChange) obj2, (e) obj3);
            }
        }, new l() { // from class: p2.o0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2589q0.r(aVar, (PointerInputChange) obj);
            }
        }, aVar2, new z30.a() { // from class: p2.p0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2589q0.s());
            }
        }, pVar, continuation);
        return objK == q30.b.f() ? objK : j0.f45804a;
    }

    public static /* synthetic */ Object m(h0 h0Var, l lVar, z30.a aVar, z30.a aVar2, p pVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = new l() { // from class: p2.k0
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return C2589q0.n((e) obj2);
                }
            };
        }
        if ((i11 & 2) != 0) {
            aVar = new z30.a() { // from class: p2.l0
                @Override // z30.a
                public final Object invoke() {
                    return C2589q0.o();
                }
            };
        }
        if ((i11 & 4) != 0) {
            aVar2 = new z30.a() { // from class: p2.m0
                @Override // z30.a
                public final Object invoke() {
                    return C2589q0.p();
                }
            };
        }
        z30.a aVar3 = aVar2;
        return l(h0Var, lVar, aVar, aVar3, pVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(u4.e eVar) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(l lVar, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, u4.e eVar) {
        lVar.invoke(u4.e.d(pointerInputChange2.getPosition()));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(z30.a aVar, PointerInputChange pointerInputChange) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object t(h5.c r4, long r5, z30.l<? super h5.PointerInputChange, l30.j0> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof kotlin.C2589q0.f
            if (r0 == 0) goto L13
            r0 = r8
            p2.q0$f r0 = (kotlin.C2589q0.f) r0
            int r1 = r0.f59901d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59901d = r1
            goto L18
        L13:
            p2.q0$f r0 = new p2.q0$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f59900c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59901d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f59899b
            z30.l r4 = (z30.l) r4
            java.lang.Object r5 = r0.f59898a
            h5.c r5 = (h5.c) r5
            l30.v.b(r8)
            r7 = r4
            r4 = r5
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r8)
        L3e:
            r0.f59898a = r4
            r0.f59899b = r7
            r0.f59901d = r3
            java.lang.Object r8 = h(r4, r5, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            h5.z r8 = (h5.PointerInputChange) r8
            if (r8 != 0) goto L55
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r4
        L55:
            boolean r5 = h5.o.d(r8)
            if (r5 == 0) goto L60
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r4
        L60:
            r7.invoke(r8)
            long r5 = r8.getId()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2589q0.t(h5.c, long, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(n nVar, long j11) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> listC = nVar.c();
        int size = listC.size();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = listC.get(i11);
            if (y.b(pointerInputChange.getId(), j11)) {
                break;
            }
            i11++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z11 = true;
        }
        return true ^ z11;
    }

    public static final float v(h3 h3Var, int i11) {
        return h5.m0.i(i11, h5.m0.INSTANCE.b()) ? h3Var.g() * f59856c : h3Var.g();
    }
}
