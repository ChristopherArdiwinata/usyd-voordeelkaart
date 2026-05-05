package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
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

/* JADX INFO: renamed from: p2.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lp2/e0;", "Lp2/h1;", "Lkotlin/Function1;", "", "Ll30/j0;", "onDelta", "<init>", "(Lz30/l;)V", "Ln2/b2;", "dragPriority", "Lkotlin/Function2;", "Lp2/y0;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz30/l;", "d", "()Lz30/l;", "b", "Lp2/y0;", "dragScope", "Ln2/c2;", "c", "Ln2/c2;", "scrollMutex", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2534e0 implements InterfaceC2550h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<Float, j0> onDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2621y0 dragScope = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c2 scrollMutex = new c2();

    /* JADX INFO: renamed from: p2.e0$a */
    /* JADX INFO: compiled from: Draggable.kt */
    @f(c = "androidx.compose.foundation.gestures.DefaultDraggableState$drag$2", f = "Draggable.kt", l = {1090}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59554a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f59556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2621y0, Continuation<? super j0>, Object> f59557d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b2 b2Var, p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59556c = b2Var;
            this.f59557d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2534e0.this.new a(this.f59556c, this.f59557d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59554a;
            if (i11 == 0) {
                v.b(obj);
                c2 c2Var = C2534e0.this.scrollMutex;
                InterfaceC2621y0 interfaceC2621y0 = C2534e0.this.dragScope;
                b2 b2Var = this.f59556c;
                p<InterfaceC2621y0, Continuation<? super j0>, Object> pVar = this.f59557d;
                this.f59554a = 1;
                if (c2Var.f(interfaceC2621y0, b2Var, pVar, this) == objF) {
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

    /* JADX INFO: renamed from: p2.e0$b */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"p2/e0$b", "Lp2/y0;", "", "pixels", "Ll30/j0;", "a", "(F)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC2621y0 {
        b() {
        }

        @Override // kotlin.InterfaceC2621y0
        public void a(float pixels) {
            C2534e0.this.d().invoke(Float.valueOf(pixels));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2534e0(l<? super Float, j0> lVar) {
        this.onDelta = lVar;
    }

    @Override // kotlin.InterfaceC2550h1
    public Object a(b2 b2Var, p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(b2Var, pVar, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final l<Float, j0> d() {
        return this.onDelta;
    }
}
