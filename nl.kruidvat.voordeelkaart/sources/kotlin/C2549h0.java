package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.o0;
import f70.p0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import n2.b2;
import n2.c2;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p2.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScrollableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J<\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010&¨\u0006("}, d2 = {"Lp2/h0;", "Lp2/u2;", "Lkotlin/Function1;", "", "onDelta", "<init>", "(Lz30/l;)V", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/f2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "f", "(F)F", "a", "Lz30/l;", "l", "()Lz30/l;", "b", "Lp2/f2;", "scrollScope", "Ln2/c2;", "c", "Ln2/c2;", "scrollMutex", "Lz3/i2;", "", "Lz3/i2;", "isScrollingState", "e", "isLastScrollForwardState", "isLastScrollBackwardState", "()Z", "isScrollInProgress", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2549h0 implements InterfaceC2607u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<Float, Float> onDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2541f2 scrollScope = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c2 scrollMutex = new c2();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isScrollingState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isLastScrollForwardState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isLastScrollBackwardState;

    /* JADX INFO: renamed from: p2.h0$a */
    /* JADX INFO: compiled from: ScrollableState.kt */
    @f(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", f = "ScrollableState.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59618a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f59620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2541f2, Continuation<? super j0>, Object> f59621d;

        /* JADX INFO: renamed from: p2.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScrollableState.kt */
        @f(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", f = "ScrollableState.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0921a extends m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59623b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2549h0 f59624c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC2541f2, Continuation<? super j0>, Object> f59625d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0921a(C2549h0 c2549h0, p<? super InterfaceC2541f2, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super C0921a> continuation) {
                super(2, continuation);
                this.f59624c = c2549h0;
                this.f59625d = pVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
                return ((C0921a) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0921a c0921a = new C0921a(this.f59624c, this.f59625d, continuation);
                c0921a.f59623b = obj;
                return c0921a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f59622a;
                try {
                    if (i11 == 0) {
                        v.b(obj);
                        InterfaceC2541f2 interfaceC2541f2 = (InterfaceC2541f2) this.f59623b;
                        this.f59624c.isScrollingState.setValue(kotlin.coroutines.jvm.internal.b.a(true));
                        p<InterfaceC2541f2, Continuation<? super j0>, Object> pVar = this.f59625d;
                        this.f59622a = 1;
                        if (pVar.invoke(interfaceC2541f2, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    this.f59624c.isScrollingState.setValue(kotlin.coroutines.jvm.internal.b.a(false));
                    return j0.f45804a;
                } catch (Throwable th2) {
                    this.f59624c.isScrollingState.setValue(kotlin.coroutines.jvm.internal.b.a(false));
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b2 b2Var, p<? super InterfaceC2541f2, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59620c = b2Var;
            this.f59621d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2549h0.this.new a(this.f59620c, this.f59621d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59618a;
            if (i11 == 0) {
                v.b(obj);
                c2 c2Var = C2549h0.this.scrollMutex;
                InterfaceC2541f2 interfaceC2541f2 = C2549h0.this.scrollScope;
                b2 b2Var = this.f59620c;
                C0921a c0921a = new C0921a(C2549h0.this, this.f59621d, null);
                this.f59618a = 1;
                if (c2Var.f(interfaceC2541f2, b2Var, c0921a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.h0$b */
    /* JADX INFO: compiled from: ScrollableState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"p2/h0$b", "Lp2/f2;", "", "pixels", "d", "(F)F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC2541f2 {
        b() {
        }

        @Override // kotlin.InterfaceC2541f2
        public float d(float pixels) {
            if (Float.isNaN(pixels)) {
                return 0.0f;
            }
            float fFloatValue = C2549h0.this.l().invoke(Float.valueOf(pixels)).floatValue();
            C2549h0.this.isLastScrollForwardState.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            C2549h0.this.isLastScrollBackwardState.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2549h0(l<? super Float, Float> lVar) {
        this.onDelta = lVar;
        Boolean bool = Boolean.FALSE;
        this.isScrollingState = C3886n5.e(bool, null, 2, null);
        this.isLastScrollForwardState = C3886n5.e(bool, null, 2, null);
        this.isLastScrollBackwardState = C3886n5.e(bool, null, 2, null);
    }

    @Override // kotlin.InterfaceC2607u2
    public boolean b() {
        return this.isScrollingState.getValue().booleanValue();
    }

    @Override // kotlin.InterfaceC2607u2
    public Object d(b2 b2Var, p<? super InterfaceC2541f2, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(b2Var, pVar, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    @Override // kotlin.InterfaceC2607u2
    public float f(float delta) {
        return this.onDelta.invoke(Float.valueOf(delta)).floatValue();
    }

    public final l<Float, Float> l() {
        return this.onDelta;
    }
}
