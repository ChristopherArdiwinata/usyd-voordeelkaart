package kotlin;

import com.adyen.threeds2.R;
import i2.o;
import i2.o3;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.i;
import r2.e;
import r2.h;
import r2.j;
import r2.o;

/* JADX INFO: renamed from: p3.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lp3/g2;", "", "Ll6/i;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lr2/j;", "d", "(Lr2/j;)F", "Ll30/j0;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "to", "b", "(Lr2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz3/t5;", "c", "()Lz3/t5;", "a", "F", "Li2/b;", "Li2/o;", "Li2/b;", "animatable", "Lr2/j;", "lastTargetInteraction", "g", "targetInteraction", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2673g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float hoveredElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float focusedElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i2.b<i, o> animatable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j lastTargetInteraction;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private j targetInteraction;

    /* JADX INFO: renamed from: p3.g2$a */
    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @f(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", l = {384}, m = "animateElevation", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60324b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60326d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60324b = obj;
            this.f60326d |= Integer.MIN_VALUE;
            return C2673g2.this.b(null, this);
        }
    }

    /* JADX INFO: renamed from: p3.g2$b */
    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @f(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", l = {370}, m = "snapElevation", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60327a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60329c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60327a = obj;
            this.f60329c |= Integer.MIN_VALUE;
            return C2673g2.this.e(this);
        }
    }

    public /* synthetic */ C2673g2(float f11, float f12, float f13, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12, f13, f14);
    }

    private final float d(j jVar) {
        return jVar instanceof o.b ? this.pressedElevation : jVar instanceof h ? this.hoveredElevation : jVar instanceof e ? this.focusedElevation : this.defaultElevation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlin.C2673g2.b
            if (r0 == 0) goto L13
            r0 = r5
            p3.g2$b r0 = (kotlin.C2673g2.b) r0
            int r1 = r0.f60329c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60329c = r1
            goto L18
        L13:
            p3.g2$b r0 = new p3.g2$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f60327a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f60329c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            l30.v.b(r5)     // Catch: java.lang.Throwable -> L29
            goto L5d
        L29:
            r5 = move-exception
            goto L62
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            l30.v.b(r5)
            r2.j r5 = r4.targetInteraction
            float r5 = r4.d(r5)
            i2.b<l6.i, i2.o> r2 = r4.animatable
            java.lang.Object r2 = r2.n()
            l6.i r2 = (l6.i) r2
            float r2 = r2.getValue()
            boolean r2 = l6.i.l(r2, r5)
            if (r2 != 0) goto L67
            i2.b<l6.i, i2.o> r2 = r4.animatable     // Catch: java.lang.Throwable -> L29
            l6.i r5 = l6.i.d(r5)     // Catch: java.lang.Throwable -> L29
            r0.f60329c = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r2.x(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L5d
            return r1
        L5d:
            r2.j r5 = r4.targetInteraction
            r4.lastTargetInteraction = r5
            goto L67
        L62:
            r2.j r0 = r4.targetInteraction
            r4.lastTargetInteraction = r0
            throw r5
        L67:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2673g2.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, r2.j] */
    /* JADX WARN: Type inference failed for: r6v1, types: [r2.j] */
    /* JADX WARN: Type inference failed for: r6v2, types: [r2.j] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, l30.j0] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(r2.j r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.C2673g2.a
            if (r0 == 0) goto L13
            r0 = r7
            p3.g2$a r0 = (kotlin.C2673g2.a) r0
            int r1 = r0.f60326d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60326d = r1
            goto L18
        L13:
            p3.g2$a r0 = new p3.g2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f60324b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f60326d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f60323a
            r2.j r6 = (r2.j) r6
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L61
        L2d:
            r7 = move-exception
            goto L66
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            l30.v.b(r7)
            float r7 = r5.d(r6)
            r5.targetInteraction = r6
            i2.b<l6.i, i2.o> r2 = r5.animatable     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r2 = r2.n()     // Catch: java.lang.Throwable -> L2d
            l6.i r2 = (l6.i) r2     // Catch: java.lang.Throwable -> L2d
            float r2 = r2.getValue()     // Catch: java.lang.Throwable -> L2d
            boolean r2 = l6.i.l(r2, r7)     // Catch: java.lang.Throwable -> L2d
            if (r2 != 0) goto L61
            i2.b<l6.i, i2.o> r2 = r5.animatable     // Catch: java.lang.Throwable -> L2d
            r2.j r4 = r5.lastTargetInteraction     // Catch: java.lang.Throwable -> L2d
            r0.f60323a = r6     // Catch: java.lang.Throwable -> L2d
            r0.f60326d = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r7 = kotlin.C2773v1.d(r2, r7, r4, r6, r0)     // Catch: java.lang.Throwable -> L2d
            if (r7 != r1) goto L61
            return r1
        L61:
            r5.lastTargetInteraction = r6
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L66:
            r5.lastTargetInteraction = r6
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2673g2.b(r2.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final InterfaceC3928t5<i> c() {
        return this.animatable.i();
    }

    public final Object f(float f11, float f12, float f13, float f14, Continuation<? super j0> continuation) {
        this.defaultElevation = f11;
        this.pressedElevation = f12;
        this.hoveredElevation = f13;
        this.focusedElevation = f14;
        Object objE = e(continuation);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }

    private C2673g2(float f11, float f12, float f13, float f14) {
        this.defaultElevation = f11;
        this.pressedElevation = f12;
        this.hoveredElevation = f13;
        this.focusedElevation = f14;
        this.animatable = new i2.b<>(i.d(this.defaultElevation), o3.N(i.INSTANCE), null, null, 12, null);
    }
}
