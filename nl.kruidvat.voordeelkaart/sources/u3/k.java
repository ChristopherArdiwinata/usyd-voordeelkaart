package u3;

import com.adyen.threeds2.R;
import f2.q0;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import n5.d0;
import n5.t;
import n5.u;
import o4.m;
import r2.o;
import v4.u1;
import z30.p;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H&¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H&¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010,\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bF\u00108\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010P\u001a\u00020*2\u0006\u0010K\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00104R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010TR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bW\u0010O¨\u0006Y"}, d2 = {"Lu3/k;", "Lo4/m$c;", "Ln5/h;", "Ln5/t;", "Ln5/d0;", "Lr2/k;", "interactionSource", "", "bounded", "Ll6/i;", "radius", "Lv4/u1;", "color", "Lkotlin/Function0;", "Lu3/c;", "rippleAlpha", "<init>", "(Lr2/k;ZFLv4/u1;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lr2/o;", "pressInteraction", "Ll30/j0;", "l3", "(Lr2/o;)V", "Lr2/j;", "interaction", "Lf70/o0;", "scope", "n3", "(Lr2/j;Lf70/o0;)V", "Ll6/s;", "size", "h", "(J)V", "I2", "()V", "Lx4/c;", "l", "(Lx4/c;)V", "Lx4/f;", "f3", "(Lx4/f;)V", "Lr2/o$b;", "Lu4/k;", "", "targetRadius", "e3", "(Lr2/o$b;JF)V", "m3", "(Lr2/o$b;)V", "p", "Lr2/k;", "q", "Z", "g3", "()Z", "r", "F", "x", "Lv4/u1;", "y", "Lz30/a;", "h3", "()Lz30/a;", "A", "D2", "shouldAutoInvalidate", "Lu3/m;", "B", "Lu3/m;", "stateLayer", "C", "k3", "()F", "setTargetRadius", "(F)V", "value", m20.a.f49006c, "J", "j3", "()J", "rippleSize", "E", "hasValidSize", "Lf2/q0;", "Lf2/q0;", "pendingInteractions", "Lv4/r1;", "i3", "rippleColor", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k extends m.c implements n5.h, t, d0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private m stateLayer;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private float targetRadius;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long rippleSize;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean hasValidSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final q0<o> pendingInteractions;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final r2.k interactionSource;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final u1 color;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final z30.a<RippleAlpha> rippleAlpha;

    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.ripple.RippleNode$onAttach$1", f = "Ripple.kt", l = {364}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f75026b;

        /* JADX INFO: renamed from: u3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ripple.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1122a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k f75028a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f75029b;

            C1122a(k kVar, o0 o0Var) {
                this.f75028a = kVar;
                this.f75029b = o0Var;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(r2.j jVar, Continuation<? super j0> continuation) {
                if (!(jVar instanceof o)) {
                    this.f75028a.n3(jVar, this.f75029b);
                } else if (this.f75028a.hasValidSize) {
                    this.f75028a.l3((o) jVar);
                } else {
                    this.f75028a.pendingInteractions.n(jVar);
                }
                return j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = k.this.new a(continuation);
            aVar.f75026b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75025a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f75026b;
                i70.g<r2.j> gVarC = k.this.interactionSource.c();
                C1122a c1122a = new C1122a(k.this, o0Var);
                this.f75025a = 1;
                if (gVarC.collect(c1122a, this) == objF) {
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

    public /* synthetic */ k(r2.k kVar, boolean z11, float f11, u1 u1Var, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z11, f11, u1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l3(o pressInteraction) {
        if (pressInteraction instanceof o.b) {
            e3((o.b) pressInteraction, this.rippleSize, this.targetRadius);
        } else if (pressInteraction instanceof o.c) {
            m3(((o.c) pressInteraction).getPress());
        } else if (pressInteraction instanceof o.a) {
            m3(((o.a) pressInteraction).getPress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n3(r2.j interaction, o0 scope) {
        m mVar = this.stateLayer;
        if (mVar == null) {
            mVar = new m(this.bounded, this.rippleAlpha);
            u.a(this);
            this.stateLayer = mVar;
        }
        mVar.c(interaction, scope);
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // o4.m.c
    public void I2() {
        f70.k.d(y2(), null, null, new a(null), 3, null);
    }

    public abstract void e3(o.b interaction, long size, float targetRadius);

    public abstract void f3(x4.f fVar);

    /* JADX INFO: renamed from: g3, reason: from getter */
    protected final boolean getBounded() {
        return this.bounded;
    }

    @Override // n5.d0
    public void h(long size) {
        this.hasValidSize = true;
        l6.e eVarM = n5.k.m(this);
        this.rippleSize = l6.t.e(size);
        this.targetRadius = Float.isNaN(this.radius) ? d.a(eVarM, this.bounded, this.rippleSize) : eVarM.O1(this.radius);
        q0<o> q0Var = this.pendingInteractions;
        Object[] objArr = q0Var.content;
        int i11 = q0Var._size;
        for (int i12 = 0; i12 < i11; i12++) {
            l3((o) objArr[i12]);
        }
        this.pendingInteractions.u();
    }

    protected final z30.a<RippleAlpha> h3() {
        return this.rippleAlpha;
    }

    public final long i3() {
        return this.color.a();
    }

    /* JADX INFO: renamed from: j3, reason: from getter */
    protected final long getRippleSize() {
        return this.rippleSize;
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    protected final float getTargetRadius() {
        return this.targetRadius;
    }

    @Override // n5.t
    public void l(x4.c cVar) throws Throwable {
        cVar.q2();
        m mVar = this.stateLayer;
        if (mVar != null) {
            mVar.b(cVar, this.targetRadius, i3());
        }
        f3(cVar);
    }

    public abstract void m3(o.b interaction);

    private k(r2.k kVar, boolean z11, float f11, u1 u1Var, z30.a<RippleAlpha> aVar) {
        this.interactionSource = kVar;
        this.bounded = z11;
        this.radius = f11;
        this.color = u1Var;
        this.rippleAlpha = aVar;
        this.rippleSize = u4.k.INSTANCE.b();
        this.pendingInteractions = new q0<>(0, 1, null);
    }
}
