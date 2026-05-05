package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import l6.e;
import o70.a;
import o70.g;

/* JADX INFO: renamed from: p2.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000bJ\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0015*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u000e*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u000e*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0014\u0010\u001d\u001a\u00020\u000e*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0014\u0010\u001e\u001a\u00020\u0012*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010 \u001a\u00020\u0012*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b \u0010\u001fJ\u0014\u0010#\u001a\u00020\"*\u00020!H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020!*\u00020\"H\u0097\u0001¢\u0006\u0004\b%\u0010$R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\u0003\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b0\u0010/¨\u00062"}, d2 = {"Lp2/a2;", "Lp2/z1;", "Ll6/e;", "density", "<init>", "(Ll6/e;)V", "Ll30/j0;", "d", "()V", "e", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "U0", "Ll6/i;", "", "O1", "(F)F", "Ll6/w;", "X0", "(J)F", "", "O0", "(F)I", "X1", "(J)I", "I1", "(I)F", "J1", "g0", "p0", "(F)J", "a0", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "b", "Z", "isReleased", "c", "isCanceled", "Lo70/a;", "Lo70/a;", "mutex", "getDensity", "()F", "N1", "fontScale", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2516a2 implements InterfaceC2626z1, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ e f59394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isCanceled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = g.a(false);

    /* JADX INFO: renamed from: p2.a2$a */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @f(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", l = {527}, m = "reset", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59398a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59400c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59398a = obj;
            this.f59400c |= Integer.MIN_VALUE;
            return C2516a2.this.h(this);
        }
    }

    /* JADX INFO: renamed from: p2.a2$b */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @f(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", l = {540}, m = "tryAwaitRelease", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59401a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59403c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59401a = obj;
            this.f59403c |= Integer.MIN_VALUE;
            return C2516a2.this.U0(this);
        }
    }

    public C2516a2(e eVar) {
        this.f59394a = eVar;
    }

    @Override // l6.e
    public float I1(int i11) {
        return this.f59394a.I1(i11);
    }

    @Override // l6.e
    public float J1(float f11) {
        return this.f59394a.J1(f11);
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.f59394a.getFontScale();
    }

    @Override // l6.e
    public int O0(float f11) {
        return this.f59394a.O0(f11);
    }

    @Override // l6.e
    public float O1(float f11) {
        return this.f59394a.O1(f11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC2626z1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object U0(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof kotlin.C2516a2.b
            if (r0 == 0) goto L13
            r0 = r6
            p2.a2$b r0 = (kotlin.C2516a2.b) r0
            int r1 = r0.f59403c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59403c = r1
            goto L18
        L13:
            p2.a2$b r0 = new p2.a2$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f59401a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59403c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            l30.v.b(r6)
            goto L48
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            l30.v.b(r6)
            boolean r6 = r5.isReleased
            if (r6 != 0) goto L4d
            boolean r6 = r5.isCanceled
            if (r6 != 0) goto L4d
            o70.a r6 = r5.mutex
            r0.f59403c = r4
            java.lang.Object r6 = o70.a.C0881a.a(r6, r3, r0, r4, r3)
            if (r6 != r1) goto L48
            return r1
        L48:
            o70.a r6 = r5.mutex
            o70.a.C0881a.c(r6, r3, r4, r3)
        L4d:
            boolean r6 = r5.isReleased
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2516a2.U0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // l6.e
    public float X0(long j11) {
        return this.f59394a.X0(j11);
    }

    @Override // l6.e
    public int X1(long j11) {
        return this.f59394a.X1(j11);
    }

    @Override // l6.m
    public long a0(float f11) {
        return this.f59394a.a0(f11);
    }

    @Override // l6.e
    public long b0(long j11) {
        return this.f59394a.b0(j11);
    }

    public final void d() {
        this.isCanceled = true;
        if (this.mutex.f()) {
            a.C0881a.c(this.mutex, null, 1, null);
        }
    }

    public final void e() {
        this.isReleased = true;
        if (this.mutex.f()) {
            a.C0881a.c(this.mutex, null, 1, null);
        }
    }

    @Override // l6.m
    public float g0(long j11) {
        return this.f59394a.g0(j11);
    }

    @Override // l6.e
    public float getDensity() {
        return this.f59394a.getDensity();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlin.C2516a2.a
            if (r0 == 0) goto L13
            r0 = r5
            p2.a2$a r0 = (kotlin.C2516a2.a) r0
            int r1 = r0.f59400c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59400c = r1
            goto L18
        L13:
            p2.a2$a r0 = new p2.a2$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f59398a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59400c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r5)
            goto L40
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            l30.v.b(r5)
            o70.a r5 = r4.mutex
            r0.f59400c = r3
            r2 = 0
            java.lang.Object r5 = o70.a.C0881a.a(r5, r2, r0, r3, r2)
            if (r5 != r1) goto L40
            return r1
        L40:
            r5 = 0
            r4.isReleased = r5
            r4.isCanceled = r5
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2516a2.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // l6.e
    public long i2(long j11) {
        return this.f59394a.i2(j11);
    }

    @Override // l6.e
    public long p0(float f11) {
        return this.f59394a.p0(f11);
    }
}
