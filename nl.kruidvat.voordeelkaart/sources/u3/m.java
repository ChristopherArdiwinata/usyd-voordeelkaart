package u3;

import com.adyen.threeds2.R;
import f70.o0;
import i2.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import v4.q1;
import v4.r1;
import z30.p;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lu3/m;", "", "", "bounded", "Lkotlin/Function0;", "Lu3/c;", "rippleAlpha", "<init>", "(ZLz30/a;)V", "Lr2/j;", "interaction", "Lf70/o0;", "scope", "Ll30/j0;", "c", "(Lr2/j;Lf70/o0;)V", "Lx4/f;", "", "radius", "Lv4/r1;", "color", "b", "(Lx4/f;FJ)V", "a", "Z", "Lz30/a;", "Li2/b;", "Li2/o;", "Li2/b;", "animatedAlpha", "", "d", "Ljava/util/List;", "interactions", "e", "Lr2/j;", "currentInteraction", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<RippleAlpha> rippleAlpha;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i2.b<Float, o> animatedAlpha = i2.c.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<r2.j> interactions = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private r2.j currentInteraction;

    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", l = {480}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75035a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f75037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i2.k<Float> f75038d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f11, i2.k<Float> kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f75037c = f11;
            this.f75038d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return m.this.new a(this.f75037c, this.f75038d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75035a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = m.this.animatedAlpha;
                Float fC = kotlin.coroutines.jvm.internal.b.c(this.f75037c);
                i2.k<Float> kVar = this.f75038d;
                this.f75035a = 1;
                if (i2.b.h(bVar, fC, kVar, null, null, this, 12, null) == objF) {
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

    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", f = "Ripple.kt", l = {484}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75039a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i2.k<Float> f75041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i2.k<Float> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f75041c = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return m.this.new b(this.f75041c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75039a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = m.this.animatedAlpha;
                Float fC = kotlin.coroutines.jvm.internal.b.c(0.0f);
                i2.k<Float> kVar = this.f75041c;
                this.f75039a = 1;
                if (i2.b.h(bVar, fC, kVar, null, null, this, 12, null) == objF) {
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

    public m(boolean z11, z30.a<RippleAlpha> aVar) {
        this.bounded = z11;
        this.rippleAlpha = aVar;
    }

    public final void b(x4.f fVar, float f11, long j11) throws Throwable {
        long j12;
        float fFloatValue = this.animatedAlpha.q().floatValue();
        if (fFloatValue <= 0.0f) {
            return;
        }
        long jN = r1.n(j11, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.bounded) {
            x4.f.Z0(fVar, jN, f11, 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
            return;
        }
        float fI = u4.k.i(fVar.a());
        float fG = u4.k.g(fVar.a());
        int iB = q1.INSTANCE.b();
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().c(0.0f, 0.0f, fI, fG, iB);
            j12 = jA;
            try {
                x4.f.Z0(fVar, jN, f11, 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
                drawContext.e().n();
                drawContext.g(j12);
            } catch (Throwable th2) {
                th = th2;
                drawContext.e().n();
                drawContext.g(j12);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j12 = jA;
        }
    }

    public final void c(r2.j interaction, o0 scope) {
        if (interaction instanceof r2.h) {
            this.interactions.add(interaction);
        } else if (interaction instanceof r2.i) {
            this.interactions.remove(((r2.i) interaction).getEnter());
        } else if (interaction instanceof r2.e) {
            this.interactions.add(interaction);
        } else if (interaction instanceof r2.f) {
            this.interactions.remove(((r2.f) interaction).getFocus());
        } else if (interaction instanceof r2.b) {
            this.interactions.add(interaction);
        } else if (interaction instanceof r2.c) {
            this.interactions.remove(((r2.c) interaction).getStart());
        } else if (!(interaction instanceof r2.a)) {
            return;
        } else {
            this.interactions.remove(((r2.a) interaction).getStart());
        }
        r2.j jVar = (r2.j) u.G0(this.interactions);
        if (s.e(this.currentInteraction, jVar)) {
            return;
        }
        if (jVar != null) {
            RippleAlpha rippleAlphaInvoke = this.rippleAlpha.invoke();
            f70.k.d(scope, null, null, new a(jVar instanceof r2.h ? rippleAlphaInvoke.getHoveredAlpha() : jVar instanceof r2.e ? rippleAlphaInvoke.getFocusedAlpha() : jVar instanceof r2.b ? rippleAlphaInvoke.getDraggedAlpha() : 0.0f, j.d(jVar), null), 3, null);
        } else {
            f70.k.d(scope, null, null, new b(j.e(this.currentInteraction), null), 3, null);
        }
        this.currentInteraction = jVar;
    }
}
