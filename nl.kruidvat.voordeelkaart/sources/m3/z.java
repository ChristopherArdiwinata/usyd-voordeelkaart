package m3;

import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C3835g3;
import kotlin.InterfaceC3827f2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CursorAnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR*\u0010\u0012\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lm3/z;", "", "", "animate", "<init>", "(Z)V", "Ll30/j0;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "c", "()Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Lf70/b2;", "Landroidx/compose/foundation/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "animationJob", "", "<set-?>", "Lz3/f2;", "d", "()F", "e", "(F)V", "cursorAlpha", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean animate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AtomicReference<b2> animationJob = new AtomicReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 cursorAlpha = C3835g3.a(0.0f);

    /* JADX INFO: compiled from: CursorAnimationState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)Z"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f49136b;

        /* JADX INFO: renamed from: m3.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CursorAnimationState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", l = {R.styleable.AppCompatTheme_imageButtonStyle, R.styleable.AppCompatTheme_listMenuViewStyle, R.styleable.AppCompatTheme_listPreferredItemHeight, R.styleable.AppCompatTheme_listPreferredItemHeightSmall}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0723a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f49138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2 f49139b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z f49140c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0723a(b2 b2Var, z zVar, Continuation<? super C0723a> continuation) {
                super(2, continuation);
                this.f49139b = b2Var;
                this.f49140c = zVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0723a(this.f49139b, this.f49140c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0723a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
            
                if (f70.y0.b(500, r10) != r0) goto L36;
             */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0068 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:8:0x0019, B:36:0x0076, B:30:0x005f, B:33:0x0068, B:14:0x0027, B:15:0x002b, B:28:0x0059, B:29:0x005e, B:23:0x0043, B:25:0x0050), top: B:40:0x000f }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0073 -> B:36:0x0076). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r10.f49138a
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 1065353216(0x3f800000, float:1.0)
                    r6 = 4
                    r7 = 3
                    r8 = 2
                    r9 = 1
                    if (r1 == 0) goto L33
                    if (r1 == r9) goto L2f
                    if (r1 == r8) goto L2b
                    if (r1 == r7) goto L27
                    if (r1 != r6) goto L1f
                    l30.v.b(r11)     // Catch: java.lang.Throwable -> L1d
                    goto L76
                L1d:
                    r11 = move-exception
                    goto L7c
                L1f:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L27:
                    l30.v.b(r11)     // Catch: java.lang.Throwable -> L1d
                    goto L68
                L2b:
                    l30.v.b(r11)     // Catch: java.lang.Throwable -> L1d
                    goto L59
                L2f:
                    l30.v.b(r11)
                    goto L43
                L33:
                    l30.v.b(r11)
                    f70.b2 r11 = r10.f49139b
                    if (r11 == 0) goto L43
                    r10.f49138a = r9
                    java.lang.Object r11 = f70.d2.g(r11, r10)
                    if (r11 != r0) goto L43
                    goto L75
                L43:
                    m3.z r11 = r10.f49140c     // Catch: java.lang.Throwable -> L1d
                    m3.z.b(r11, r5)     // Catch: java.lang.Throwable -> L1d
                    m3.z r11 = r10.f49140c     // Catch: java.lang.Throwable -> L1d
                    boolean r11 = r11.getAnimate()     // Catch: java.lang.Throwable -> L1d
                    if (r11 != 0) goto L5f
                    r10.f49138a = r8     // Catch: java.lang.Throwable -> L1d
                    java.lang.Object r11 = f70.y0.a(r10)     // Catch: java.lang.Throwable -> L1d
                    if (r11 != r0) goto L59
                    goto L75
                L59:
                    kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1d
                    r11.<init>()     // Catch: java.lang.Throwable -> L1d
                    throw r11     // Catch: java.lang.Throwable -> L1d
                L5f:
                    r10.f49138a = r7     // Catch: java.lang.Throwable -> L1d
                    java.lang.Object r11 = f70.y0.b(r3, r10)     // Catch: java.lang.Throwable -> L1d
                    if (r11 != r0) goto L68
                    goto L75
                L68:
                    m3.z r11 = r10.f49140c     // Catch: java.lang.Throwable -> L1d
                    m3.z.b(r11, r2)     // Catch: java.lang.Throwable -> L1d
                    r10.f49138a = r6     // Catch: java.lang.Throwable -> L1d
                    java.lang.Object r11 = f70.y0.b(r3, r10)     // Catch: java.lang.Throwable -> L1d
                    if (r11 != r0) goto L76
                L75:
                    return r0
                L76:
                    m3.z r11 = r10.f49140c     // Catch: java.lang.Throwable -> L1d
                    m3.z.b(r11, r5)     // Catch: java.lang.Throwable -> L1d
                    goto L5f
                L7c:
                    m3.z r0 = r10.f49140c
                    m3.z.b(r0, r2)
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: m3.z.a.C0723a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = z.this.new a(continuation);
            aVar.f49136b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super Boolean> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f49135a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(androidx.camera.view.i.a(z.this.animationJob, null, f70.k.d((f70.o0) this.f49136b, null, null, new C0723a((b2) z.this.animationJob.getAndSet(null), z.this, null), 3, null)));
        }
    }

    public z(boolean z11) {
        this.animate = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(float f11) {
        this.cursorAlpha.J(f11);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAnimate() {
        return this.animate;
    }

    public final float d() {
        return this.cursorAlpha.a();
    }

    public final Object f(Continuation<? super l30.j0> continuation) {
        Object objF = f70.p0.f(new a(null), continuation);
        return objF == q30.b.f() ? objF : l30.j0.f45804a;
    }
}
