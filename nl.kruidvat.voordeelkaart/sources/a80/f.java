package a80;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.o0;
import f70.p0;
import i2.a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.z;
import u4.k;

/* JADX INFO: compiled from: ZoomState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J0\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0086@¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100R\"\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\"\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u0016\u0010A\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00104R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00104R\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010ER\u0011\u0010H\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bG\u00102R\u0011\u0010J\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bI\u00102R\u0011\u0010L\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bK\u00102¨\u0006M"}, d2 = {"La80/f;", "", "", "maxScale", "Lu4/k;", "contentSize", "Li2/a0;", "velocityDecay", "initialScale", "<init>", "(FJLi2/a0;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll30/j0;", "v", "()V", "newScale", "Lu4/e;", "position", "pan", "l", "(FJJ)J", "Lu4/g;", "k", "(F)Lu4/g;", "size", "s", "(J)V", "u", "", "w", "(J)Z", "zoom", "", "timeMillis", "enableBounce", "h", "(JFJJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/o0;", "coroutineScope", "j", "(JLf70/o0;)J", "targetScale", "Li2/k;", "animationSpec", "m", "(FJLi2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "F", "o", "()F", "b", "J", "c", "Li2/a0;", "d", "Li2/b;", "Li2/o;", "e", "Li2/b;", "_scale", "f", "_offsetX", "g", "_offsetY", "layoutSize", "i", "fitContentSize", "Li5/g;", "Li5/g;", "velocityTracker", "r", "scale", "p", "offsetX", "q", "offsetY", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float maxScale;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long contentSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a0<Float> velocityDecay;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float initialScale;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private i2.b<Float, i2.o> _scale;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private i2.b<Float, i2.o> _offsetX;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private i2.b<Float, i2.o> _offsetY;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long layoutSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long fitContentSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i5.g velocityTracker;

    /* JADX INFO: compiled from: ZoomState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyGesture$2", f = "ZoomState.kt", l = {}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f1112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f1114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f1115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f1116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f1117g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f1118h;

        /* JADX INFO: renamed from: a80.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyGesture$2$1", f = "ZoomState.kt", l = {193}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class C0007a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1120b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f1121c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0007a(f fVar, long j11, Continuation<? super C0007a> continuation) {
                super(2, continuation);
                this.f1120b = fVar;
                this.f1121c = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0007a(this.f1120b, this.f1121c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0007a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1119a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1120b._offsetX;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(Float.intBitsToFloat((int) (this.f1121c >> 32)));
                    this.f1119a = 1;
                    if (bVar.x(fC, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyGesture$2$2", f = "ZoomState.kt", l = {198}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1122a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1123b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f1124c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f fVar, long j11, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f1123b = fVar;
                this.f1124c = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f1123b, this.f1124c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1122a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1123b._offsetY;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(Float.intBitsToFloat((int) (this.f1124c & 4294967295L)));
                    this.f1122a = 1;
                    if (bVar.x(fC, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyGesture$2$3", f = "ZoomState.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1125a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1126b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f1127c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(f fVar, float f11, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f1126b = fVar;
                this.f1127c = f11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new c(this.f1126b, this.f1127c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1125a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1126b._scale;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1127c);
                    this.f1125a = 1;
                    if (bVar.x(fC, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, f fVar, float f11, long j11, long j12, long j13, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1113c = z11;
            this.f1114d = fVar;
            this.f1115e = f11;
            this.f1116f = j11;
            this.f1117g = j12;
            this.f1118h = j13;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f1113c, this.f1114d, this.f1115e, this.f1116f, this.f1117g, this.f1118h, continuation);
            aVar.f1112b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f1112b;
            q30.b.f();
            if (this.f1111a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            float fM = f40.k.m(this.f1114d.r() * this.f1115e, this.f1113c ? 0.9f : 1.0f, this.f1114d.getMaxScale());
            long jL = this.f1114d.l(fM, this.f1116f, this.f1117g);
            u4.g gVarK = this.f1114d.k(fM);
            this.f1114d._offsetX.z(kotlin.coroutines.jvm.internal.b.c(gVarK.getLeft()), kotlin.coroutines.jvm.internal.b.c(gVarK.getRight()));
            f70.k.d(o0Var, null, null, new C0007a(this.f1114d, jL, null), 3, null);
            this.f1114d._offsetY.z(kotlin.coroutines.jvm.internal.b.c(gVarK.getTop()), kotlin.coroutines.jvm.internal.b.c(gVarK.getBottom()));
            f70.k.d(o0Var, null, null, new b(this.f1114d, jL, null), 3, null);
            f70.k.d(o0Var, null, null, new c(this.f1114d, fM, null), 3, null);
            if (this.f1115e == 1.0f) {
                this.f1114d.velocityTracker.a(this.f1118h, this.f1116f);
            } else {
                this.f1114d.velocityTracker.e();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ZoomState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyPan$1", f = "ZoomState.kt", l = {219}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1128a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f1130c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1130c = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new b(this.f1130c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1128a;
            if (i11 == 0) {
                l30.v.b(obj);
                i2.b bVar = f.this._offsetX;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1130c);
                this.f1128a = 1;
                if (bVar.x(fC, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ZoomState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$applyPan$2", f = "ZoomState.kt", l = {222}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1131a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f1133c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f1133c = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new c(this.f1133c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1131a;
            if (i11 == 0) {
                l30.v.b(obj);
                i2.b bVar = f.this._offsetY;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1133c);
                this.f1131a = 1;
                if (bVar.x(fC, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ZoomState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$changeScale$2", f = "ZoomState.kt", l = {}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f1135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f1136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f1137d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f1138e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i2.k<Float> f1139f;

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$changeScale$2$1", f = "ZoomState.kt", l = {248}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1140a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1141b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f1142c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i2.k<Float> f1143d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ u4.g f1144e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, float f11, i2.k<Float> kVar, u4.g gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f1141b = fVar;
                this.f1142c = f11;
                this.f1143d = kVar;
                this.f1144e = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f1141b, this.f1142c, this.f1143d, this.f1144e, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                a aVar;
                Object objF = q30.b.f();
                int i11 = this.f1140a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f1141b._offsetX.z(null, null);
                    i2.b bVar = this.f1141b._offsetX;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1142c);
                    i2.k<Float> kVar = this.f1143d;
                    this.f1140a = 1;
                    aVar = this;
                    if (i2.b.h(bVar, fC, kVar, null, null, aVar, 12, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    aVar = this;
                }
                aVar.f1141b._offsetX.z(kotlin.coroutines.jvm.internal.b.c(aVar.f1144e.getLeft()), kotlin.coroutines.jvm.internal.b.c(aVar.f1144e.getRight()));
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$changeScale$2$2", f = "ZoomState.kt", l = {255}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1145a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1146b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f1147c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i2.k<Float> f1148d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ u4.g f1149e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f fVar, float f11, i2.k<Float> kVar, u4.g gVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f1146b = fVar;
                this.f1147c = f11;
                this.f1148d = kVar;
                this.f1149e = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f1146b, this.f1147c, this.f1148d, this.f1149e, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                b bVar;
                Object objF = q30.b.f();
                int i11 = this.f1145a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    this.f1146b._offsetY.z(null, null);
                    i2.b bVar2 = this.f1146b._offsetY;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1147c);
                    i2.k<Float> kVar = this.f1148d;
                    this.f1145a = 1;
                    bVar = this;
                    if (i2.b.h(bVar2, fC, kVar, null, null, bVar, 12, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    bVar = this;
                }
                bVar.f1146b._offsetY.z(kotlin.coroutines.jvm.internal.b.c(bVar.f1149e.getTop()), kotlin.coroutines.jvm.internal.b.c(bVar.f1149e.getBottom()));
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$changeScale$2$3", f = "ZoomState.kt", l = {260}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1150a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1151b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f1152c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ i2.k<Float> f1153d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(f fVar, float f11, i2.k<Float> kVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f1151b = fVar;
                this.f1152c = f11;
                this.f1153d = kVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new c(this.f1151b, this.f1152c, this.f1153d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1150a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1151b._scale;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f1152c);
                    i2.k<Float> kVar = this.f1153d;
                    this.f1150a = 1;
                    if (i2.b.h(bVar, fC, kVar, null, null, this, 12, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(float f11, f fVar, long j11, i2.k<Float> kVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f1136c = f11;
            this.f1137d = fVar;
            this.f1138e = j11;
            this.f1139f = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f1136c, this.f1137d, this.f1138e, this.f1139f, continuation);
            dVar.f1135b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f1135b;
            q30.b.f();
            if (this.f1134a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            float fM = f40.k.m(this.f1136c, 1.0f, this.f1137d.getMaxScale());
            long jL = this.f1137d.l(fM, this.f1138e, u4.e.INSTANCE.c());
            u4.g gVarK = this.f1137d.k(fM);
            f70.k.d(o0Var, null, null, new a(this.f1137d, f40.k.m(Float.intBitsToFloat((int) (jL >> 32)), gVarK.getLeft(), gVarK.getRight()), this.f1139f, gVarK, null), 3, null);
            f70.k.d(o0Var, null, null, new b(this.f1137d, f40.k.m(Float.intBitsToFloat((int) (4294967295L & jL)), gVarK.getTop(), gVarK.getBottom()), this.f1139f, gVarK, null), 3, null);
            f70.k.d(o0Var, null, null, new c(this.f1137d, fM, this.f1139f, null), 3, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ZoomState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$startFling$2", f = "ZoomState.kt", l = {}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f1155b;

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$startFling$2$1", f = "ZoomState.kt", l = {294}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1157a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1158b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f1159c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, long j11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f1158b = fVar;
                this.f1159c = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f1158b, this.f1159c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1157a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1158b._offsetX;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(z.h(this.f1159c));
                    a0 a0Var = this.f1158b.velocityDecay;
                    this.f1157a = 1;
                    if (i2.b.f(bVar, fC, a0Var, null, this, 4, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ZoomState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomState$startFling$2$2", f = "ZoomState.kt", l = {299}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f1161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f1162c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(f fVar, long j11, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f1161b = fVar;
                this.f1162c = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f1161b, this.f1162c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1160a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i2.b bVar = this.f1161b._offsetY;
                    Float fC = kotlin.coroutines.jvm.internal.b.c(z.i(this.f1162c));
                    a0 a0Var = this.f1161b.velocityDecay;
                    this.f1160a = 1;
                    if (i2.b.f(bVar, fC, a0Var, null, this, 4, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = f.this.new e(continuation);
            eVar.f1155b = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f1155b;
            q30.b.f();
            if (this.f1154a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            long jB = f.this.velocityTracker.b();
            if (z.h(jB) != 0.0f) {
                f70.k.d(o0Var, null, null, new a(f.this, jB, null), 3, null);
            }
            if (z.i(jB) != 0.0f) {
                f70.k.d(o0Var, null, null, new b(f.this, jB, null), 3, null);
            }
            return j0.f45804a;
        }
    }

    public /* synthetic */ f(float f11, long j11, a0 a0Var, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, j11, a0Var, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u4.g k(float newScale) {
        long jL = u4.k.l(this.fitContentSize, newScale);
        float fMax = Math.max(Float.intBitsToFloat((int) (jL >> 32)) - Float.intBitsToFloat((int) (this.layoutSize >> 32)), 0.0f) * 0.5f;
        float fMax2 = Math.max(Float.intBitsToFloat((int) (jL & 4294967295L)) - Float.intBitsToFloat((int) (4294967295L & this.layoutSize)), 0.0f) * 0.5f;
        return new u4.g(-fMax, -fMax2, fMax, fMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long l(float newScale, long position, long pan) {
        long jL = u4.k.l(this.fitContentSize, r());
        long jL2 = u4.k.l(this.fitContentSize, newScale);
        int i11 = (int) (jL >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL2 >> 32)) - Float.intBitsToFloat(i11);
        int i12 = (int) (jL & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL2 & 4294967295L)) - Float.intBitsToFloat(i12);
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (position >> 32)) - p()) + ((Float.intBitsToFloat(i11) - Float.intBitsToFloat((int) (this.layoutSize >> 32))) * 0.5f);
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (position & 4294967295L)) - q()) + ((Float.intBitsToFloat(i12) - Float.intBitsToFloat((int) (this.layoutSize & 4294967295L))) * 0.5f);
        float fIntBitsToFloat5 = (fIntBitsToFloat * 0.5f) - ((fIntBitsToFloat * fIntBitsToFloat3) / Float.intBitsToFloat(i11));
        float fIntBitsToFloat6 = (0.5f * fIntBitsToFloat2) - ((fIntBitsToFloat2 * fIntBitsToFloat4) / Float.intBitsToFloat(i12));
        float fP = p() + Float.intBitsToFloat((int) (pan >> 32)) + fIntBitsToFloat5;
        return u4.e.e((((long) Float.floatToRawIntBits(q() + Float.intBitsToFloat((int) (pan & 4294967295L)) + fIntBitsToFloat6)) & 4294967295L) | (Float.floatToRawIntBits(fP) << 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object n(f fVar, float f11, long j11, i2.k kVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            kVar = i2.l.j(0.0f, 0.0f, null, 7, null);
        }
        return fVar.m(f11, j11, kVar, continuation);
    }

    private final void v() {
        long j11 = this.layoutSize;
        k.Companion companion = u4.k.INSTANCE;
        if (u4.k.f(j11, companion.b())) {
            this.fitContentSize = companion.b();
        } else if (u4.k.f(this.contentSize, companion.b())) {
            this.fitContentSize = this.layoutSize;
        } else {
            this.fitContentSize = Float.intBitsToFloat((int) (this.contentSize >> 32)) / Float.intBitsToFloat((int) (this.contentSize & 4294967295L)) > Float.intBitsToFloat((int) (this.layoutSize >> 32)) / Float.intBitsToFloat((int) (this.layoutSize & 4294967295L)) ? u4.k.l(this.contentSize, Float.intBitsToFloat((int) (this.layoutSize >> 32)) / Float.intBitsToFloat((int) (this.contentSize >> 32))) : u4.k.l(this.contentSize, Float.intBitsToFloat((int) (this.layoutSize & 4294967295L)) / Float.intBitsToFloat((int) (this.contentSize & 4294967295L)));
        }
    }

    public final Object h(long j11, float f11, long j12, long j13, boolean z11, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(z11, this, f11, j12, j11, j13, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final long j(long pan, o0 coroutineScope) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        u4.g gVarK = k(r());
        float fM = f40.k.m(this._offsetX.q().floatValue() + Float.intBitsToFloat((int) (pan >> 32)), gVarK.getLeft(), gVarK.getRight());
        float fM2 = f40.k.m(this._offsetY.q().floatValue() + Float.intBitsToFloat((int) (pan & 4294967295L)), gVarK.getTop(), gVarK.getBottom());
        float fFloatValue = fM - this._offsetX.q().floatValue();
        float fFloatValue2 = fM2 - this._offsetY.q().floatValue();
        f70.k.d(coroutineScope, null, null, new b(fM, null), 3, null);
        f70.k.d(coroutineScope, null, null, new c(fM2, null), 3, null);
        return u4.e.e((((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L));
    }

    public final Object m(float f11, long j11, i2.k<Float> kVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new d(f11, this, j11, kVar, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final float getMaxScale() {
        return this.maxScale;
    }

    public final float p() {
        return this._offsetX.q().floatValue();
    }

    public final float q() {
        return this._offsetY.q().floatValue();
    }

    public final float r() {
        return this._scale.q().floatValue();
    }

    public final void s(long size) {
        if (size == 9205357640488583168L) {
            size = u4.k.INSTANCE.b();
        }
        this.layoutSize = size;
        v();
    }

    public final Object t(Continuation<? super j0> continuation) {
        Object objF = p0.f(new e(null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final void u() {
        this.velocityTracker.e();
    }

    public final boolean w(long pan) {
        int i11 = (int) (pan >> 32);
        int i12 = (int) (pan & 4294967295L);
        float fAbs = Math.abs(Float.intBitsToFloat(i11)) / Math.abs(Float.intBitsToFloat(i12));
        boolean z11 = true;
        if (fAbs > 3.0f) {
            if (Float.intBitsToFloat(i11) < 0.0f && kotlin.jvm.internal.s.a(this._offsetX.q().floatValue(), this._offsetX.m())) {
                z11 = false;
            }
            if (Float.intBitsToFloat(i11) <= 0.0f || !kotlin.jvm.internal.s.a(this._offsetX.q().floatValue(), this._offsetX.p())) {
                return z11;
            }
            return false;
        }
        if (fAbs < 0.33d) {
            if (Float.intBitsToFloat(i12) < 0.0f && kotlin.jvm.internal.s.a(this._offsetY.q().floatValue(), this._offsetY.m())) {
                z11 = false;
            }
            if (Float.intBitsToFloat(i12) > 0.0f && kotlin.jvm.internal.s.a(this._offsetY.q().floatValue(), this._offsetY.p())) {
                return false;
            }
        }
        return z11;
    }

    private f(float f11, long j11, a0<Float> velocityDecay, float f12) {
        kotlin.jvm.internal.s.i(velocityDecay, "velocityDecay");
        this.maxScale = f11;
        this.contentSize = j11;
        this.velocityDecay = velocityDecay;
        this.initialScale = f12;
        if (f11 < 1.0f) {
            throw new IllegalArgumentException("maxScale must be at least 1.0.");
        }
        if (f12 < 1.0f) {
            throw new IllegalArgumentException("initialScale must be at least 1.0.");
        }
        if (j11 == 9205357640488583168L) {
            this.contentSize = u4.k.INSTANCE.b();
        }
        i2.b<Float, i2.o> bVarB = i2.c.b(f12, 0.0f, 2, null);
        bVarB.z(Float.valueOf(0.9f), Float.valueOf(f11));
        this._scale = bVarB;
        this._offsetX = i2.c.b(0.0f, 0.0f, 2, null);
        this._offsetY = i2.c.b(0.0f, 0.0f, 2, null);
        k.Companion companion = u4.k.INSTANCE;
        this.layoutSize = companion.b();
        this.fitContentSize = companion.b();
        this.velocityTracker = new i5.g();
    }
}
