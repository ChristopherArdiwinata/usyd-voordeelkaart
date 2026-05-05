package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l6.a0;
import l6.z;
import u4.e;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: p2.e1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a¥\u0001\u0010\u001a\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2*\b\u0002\u0010\u0017\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00122*\b\u0002\u0010\u0018\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00122\b\b\u0002\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001f\u001a\u00020\u0001*\u00020\u001e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001e*\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\"6\u0010$\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"6\u0010%\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006&"}, d2 = {"Lkotlin/Function1;", "", "Ll30/j0;", "onDelta", "Lp2/h1;", "b", "(Lz30/l;)Lp2/h1;", "h", "(Lz30/l;Lz3/q;I)Lp2/h1;", "Lo4/m;", "state", "Lp2/y1;", "orientation", "", "enabled", "Lr2/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lf70/o0;", "Lu4/e;", "Lkotlin/coroutines/Continuation;", "", "onDragStarted", "onDragStopped", "reverseDirection", "f", "(Lo4/m;Lp2/h1;Lp2/y1;ZLr2/m;ZLz30/q;Lz30/q;Z)Lo4/m;", "j", "(JLp2/y1;)F", "Ll6/z;", "k", "l", "(J)J", "a", "Lz30/q;", "NoOpOnDragStarted", "NoOpOnDragStopped", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2535e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<o0, e, Continuation<? super j0>, Object> f59559a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q<o0, Float, Continuation<? super j0>, Object> f59560b = new b(null);

    /* JADX INFO: renamed from: p2.e1$a */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "Lu4/e;", "it", "Ll30/j0;", "<anonymous>", "(Lf70/o0;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements q<o0, e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59561a;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object c(o0 o0Var, long j11, Continuation<? super j0> continuation) {
            return new a(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, e eVar, Continuation<? super j0> continuation) {
            return c(o0Var, eVar.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59561a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.e1$b */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "it", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59562a;

        b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            return new b(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59562a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    public static final InterfaceC2550h1 b(l<? super Float, j0> lVar) {
        return new C2534e0(lVar);
    }

    public static final o4.m f(o4.m mVar, InterfaceC2550h1 interfaceC2550h1, EnumC2622y1 enumC2622y1, boolean z11, r2.m mVar2, boolean z12, q<? super o0, ? super e, ? super Continuation<? super j0>, ? extends Object> qVar, q<? super o0, ? super Float, ? super Continuation<? super j0>, ? extends Object> qVar2, boolean z13) {
        return mVar.x(new C2525c1(interfaceC2550h1, enumC2622y1, z11, mVar2, z12, qVar, qVar2, z13));
    }

    public static /* synthetic */ o4.m g(o4.m mVar, InterfaceC2550h1 interfaceC2550h1, EnumC2622y1 enumC2622y1, boolean z11, r2.m mVar2, boolean z12, q qVar, q qVar2, boolean z13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z14 = z11;
        if ((i11 & 8) != 0) {
            mVar2 = null;
        }
        return f(mVar, interfaceC2550h1, enumC2622y1, z14, mVar2, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? f59559a : qVar, (i11 & 64) != 0 ? f59560b : qVar2, (i11 & 128) != 0 ? false : z13);
    }

    public static final InterfaceC2550h1 h(l<? super Float, j0> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-183245213, i11, -1, "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:144)");
        }
        final InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(lVar, interfaceC3901q, i11 & 14);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = b(new l() { // from class: p2.d1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2535e1.i(interfaceC3928t5P, ((Float) obj).floatValue());
                }
            });
            interfaceC3901q.w(objE);
        }
        InterfaceC2550h1 interfaceC2550h1 = (InterfaceC2550h1) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2550h1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(InterfaceC3928t5 interfaceC3928t5, float f11) {
        ((l) interfaceC3928t5.getValue()).invoke(Float.valueOf(f11));
        return j0.f45804a;
    }

    public static final float j(long j11, EnumC2622y1 enumC2622y1) {
        return Float.intBitsToFloat((int) (enumC2622y1 == EnumC2622y1.Vertical ? j11 & 4294967295L : j11 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(long j11, EnumC2622y1 enumC2622y1) {
        return enumC2622y1 == EnumC2622y1.Vertical ? z.i(j11) : z.h(j11);
    }

    public static final long l(long j11) {
        return a0.a(Float.isNaN(z.h(j11)) ? 0.0f : z.h(j11), Float.isNaN(z.i(j11)) ? 0.0f : z.i(j11));
    }
}
