package lm;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: animateLottieCompositionAsState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u0011\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lhm/f;", "composition", "", "isPlaying", "restartOnPlay", "reverseOnRepeat", "Llm/k;", "clipSpec", "", "speed", "", "iterations", "Llm/j;", "cancellationBehavior", "ignoreSystemAnimatorScale", "useCompositionFrameRate", "Llm/i;", "c", "(Lhm/f;ZZZLlm/k;FILlm/j;ZZLz3/q;II)Llm/i;", "wasPlaying", "lottie-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: lm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: animateLottieCompositionAsState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3", f = "animateLottieCompositionAsState.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator, R.styleable.AppCompatTheme_listPopupWindowStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0709a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f48530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f48531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f48532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ hm.f f48533e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f48534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f48535g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f48536h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ k f48537i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ j f48538j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f48539k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f48540l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0709a(boolean z11, boolean z12, b bVar, hm.f fVar, int i11, boolean z13, float f11, k kVar, j jVar, boolean z14, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super C0709a> continuation) {
            super(2, continuation);
            this.f48530b = z11;
            this.f48531c = z12;
            this.f48532d = bVar;
            this.f48533e = fVar;
            this.f48534f = i11;
            this.f48535g = z13;
            this.f48536h = f11;
            this.f48537i = kVar;
            this.f48538j = jVar;
            this.f48539k = z14;
            this.f48540l = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0709a(this.f48530b, this.f48531c, this.f48532d, this.f48533e, this.f48534f, this.f48535g, this.f48536h, this.f48537i, this.f48538j, this.f48539k, this.f48540l, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0709a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
        
            if (lm.b.a.a(r0, r2, 0, r3, r4, r5, r6, r7, false, r9, false, r11, r16, 514, null) == r15) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r12 = r16
                java.lang.Object r15 = q30.b.f()
                int r0 = r12.f48529a
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L20
                if (r0 == r2) goto L1c
                if (r0 != r1) goto L14
                l30.v.b(r17)
                goto L70
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                l30.v.b(r17)
                goto L3e
            L20:
                l30.v.b(r17)
                boolean r0 = r12.f48530b
                if (r0 == 0) goto L3e
                z3.i2<java.lang.Boolean> r0 = r12.f48540l
                boolean r0 = lm.a.a(r0)
                if (r0 != 0) goto L3e
                boolean r0 = r12.f48531c
                if (r0 == 0) goto L3e
                lm.b r0 = r12.f48532d
                r12.f48529a = r2
                java.lang.Object r0 = lm.d.e(r0, r12)
                if (r0 != r15) goto L3e
                goto L6f
            L3e:
                z3.i2<java.lang.Boolean> r0 = r12.f48540l
                boolean r2 = r12.f48530b
                lm.a.b(r0, r2)
                boolean r0 = r12.f48530b
                if (r0 != 0) goto L4c
                l30.j0 r0 = l30.j0.f45804a
                return r0
            L4c:
                lm.b r0 = r12.f48532d
                hm.f r2 = r12.f48533e
                int r3 = r12.f48534f
                boolean r4 = r12.f48535g
                float r5 = r12.f48536h
                lm.k r6 = r12.f48537i
                float r7 = r0.K()
                lm.j r9 = r12.f48538j
                boolean r11 = r12.f48539k
                r12.f48529a = r1
                r1 = r2
                r2 = 0
                r8 = 0
                r10 = 0
                r13 = 514(0x202, float:7.2E-43)
                r14 = 0
                java.lang.Object r0 = lm.b.a.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                if (r0 != r15) goto L70
            L6f:
                return r15
            L70:
                l30.j0 r0 = l30.j0.f45804a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: lm.a.C0709a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final i c(hm.f fVar, boolean z11, boolean z12, boolean z13, k kVar, float f11, int i11, j jVar, boolean z14, boolean z15, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        interfaceC3901q.D(683659508);
        boolean z16 = (i13 & 2) != 0 ? true : z11;
        boolean z17 = (i13 & 4) != 0 ? true : z12;
        boolean z18 = (i13 & 8) != 0 ? false : z13;
        k kVar2 = (i13 & 16) != 0 ? null : kVar;
        float f12 = (i13 & 32) != 0 ? 1.0f : f11;
        int i14 = (i13 & 64) != 0 ? 1 : i11;
        j jVar2 = (i13 & 128) != 0 ? j.Immediately : jVar;
        boolean z19 = (i13 & 256) != 0 ? false : z14;
        boolean z21 = (i13 & 512) != 0 ? false : z15;
        if (C3804c0.m()) {
            C3804c0.q(683659508, i12, -1, "com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:54)");
        }
        if (i14 <= 0) {
            throw new IllegalArgumentException(("Iterations must be a positive number (" + i14 + ").").toString());
        }
        if (Float.isInfinite(f12) || Float.isNaN(f12)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + f12 + ".").toString());
        }
        b bVarD = d.d(interfaceC3901q, 0);
        interfaceC3901q.D(-180606964);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(Boolean.valueOf(z16), null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        interfaceC3901q.W();
        interfaceC3901q.D(-180606834);
        if (!z19) {
            f12 /= vm.m.f((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d()));
        }
        float f13 = f12;
        interfaceC3901q.W();
        C3833g1.g(new Object[]{fVar, Boolean.valueOf(z16), kVar2, Float.valueOf(f13), Integer.valueOf(i14)}, new C0709a(z16, z17, bVarD, fVar, i14, z18, f13, kVar2, jVar2, z21, interfaceC3848i2, null), interfaceC3901q, 72);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return bVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
