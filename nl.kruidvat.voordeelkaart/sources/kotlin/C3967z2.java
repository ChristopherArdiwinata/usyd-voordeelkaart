package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3959y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: z3.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PausableMonotonicFrameClock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J*\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lz3/z2;", "Lz3/y1;", "frameClock", "<init>", "(Lz3/y1;)V", "Ll30/j0;", "a", "()V", "b", "R", "Lkotlin/Function1;", "", "onFrame", "c1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz3/y1;", "Lz3/t1;", "Lz3/t1;", "latch", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3967z2 implements InterfaceC3959y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3959y1 frameClock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C3924t1 latch = new C3924t1();

    /* JADX INFO: renamed from: z3.z2$a */
    /* JADX INFO: compiled from: PausableMonotonicFrameClock.kt */
    @f(c = "androidx.compose.runtime.PausableMonotonicFrameClock", f = "PausableMonotonicFrameClock.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius, R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "withFrameNanos", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<R> extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f91848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f91849b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f91851d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f91849b = obj;
            this.f91851d |= Integer.MIN_VALUE;
            return C3967z2.this.c1(null, this);
        }
    }

    public C3967z2(InterfaceC3959y1 interfaceC3959y1) {
        this.frameClock = interfaceC3959y1;
    }

    public final void a() {
        this.latch.d();
    }

    public final void b() {
        this.latch.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC3959y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object c1(z30.l<? super java.lang.Long, ? extends R> r6, kotlin.coroutines.Continuation<? super R> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.C3967z2.a
            if (r0 == 0) goto L13
            r0 = r7
            z3.z2$a r0 = (kotlin.C3967z2.a) r0
            int r1 = r0.f91851d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f91851d = r1
            goto L18
        L13:
            z3.z2$a r0 = new z3.z2$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f91849b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f91851d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f91848a
            z30.l r6 = (z30.l) r6
            l30.v.b(r7)
            goto L4c
        L3c:
            l30.v.b(r7)
            z3.t1 r7 = r5.latch
            r0.f91848a = r6
            r0.f91851d = r4
            java.lang.Object r7 = r7.c(r0)
            if (r7 != r1) goto L4c
            goto L59
        L4c:
            z3.y1 r7 = r5.frameClock
            r2 = 0
            r0.f91848a = r2
            r0.f91851d = r3
            java.lang.Object r6 = r7.c1(r6, r0)
            if (r6 != r1) goto L5a
        L59:
            return r1
        L5a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3967z2.c1(z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) InterfaceC3959y1.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) InterfaceC3959y1.a.b(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ h minusKey(h.c<?> cVar) {
        return InterfaceC3959y1.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ h plus(h hVar) {
        return InterfaceC3959y1.a.d(this, hVar);
    }
}
