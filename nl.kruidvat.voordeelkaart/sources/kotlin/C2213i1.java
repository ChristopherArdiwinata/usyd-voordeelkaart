package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import i2.AnimationResult;
import i2.g;
import i2.k;
import i2.o3;
import kotlin.AbstractC2444s1;
import kotlin.C3886n5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import l6.d;
import l6.s;
import o4.e;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: h2.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001:\u0001CB=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u000fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R6\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00105\u001a\u00020\f2\u0006\u00101\u001a\u00020\f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u0010/\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R/\u0010B\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lh2/i1;", "Lh2/l0;", "Li2/k;", "Ll6/s;", "animationSpec", "Lo4/e;", "alignment", "Lkotlin/Function2;", "Ll30/j0;", "listener", "<init>", "(Li2/k;Lo4/e;Lz30/p;)V", "Ll6/c;", "default", "j3", "(J)J", "K2", "()V", "I2", "Ll5/x0;", "Ll5/u0;", "measurable", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "targetSize", "Z2", "q", "Li2/k;", "c3", "()Li2/k;", "g3", "(Li2/k;)V", "r", "Lo4/e;", "a3", "()Lo4/e;", "e3", "(Lo4/e;)V", "x", "Lz30/p;", "d3", "()Lz30/p;", "h3", "(Lz30/p;)V", "y", "J", "lookaheadSize", "value", "A", "i3", "(J)V", "lookaheadConstraints", "", "B", "Z", "lookaheadConstraintsAvailable", "Lh2/i1$a;", "<set-?>", "C", "Lz3/i2;", "b3", "()Lh2/i1$a;", "f3", "(Lh2/i1$a;)V", "animData", "a", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2213i1 extends AbstractC2221l0 {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private k<s> animationSpec;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private e alignment;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private p<? super s, ? super s, j0> listener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long lookaheadSize = C2229o.c();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private long lookaheadConstraints = d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final InterfaceC3848i2 animData = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: h2.i1$a, reason: from toString */
    /* JADX INFO: compiled from: AnimationModifier.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lh2/i1$a;", "", "Li2/b;", "Ll6/s;", "Li2/p;", "anim", "startSize", "<init>", "(Li2/b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li2/b;", "()Li2/b;", "b", "J", "()J", "c", "(J)V", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class AnimData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final i2.b<s, i2.p> anim;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private long startSize;

        public /* synthetic */ AnimData(i2.b bVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, j11);
        }

        public final i2.b<s, i2.p> a() {
            return this.anim;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getStartSize() {
            return this.startSize;
        }

        public final void c(long j11) {
            this.startSize = j11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) other;
            return kotlin.jvm.internal.s.e(this.anim, animData.anim) && s.e(this.startSize, animData.startSize);
        }

        public int hashCode() {
            return (this.anim.hashCode() * 31) + s.h(this.startSize);
        }

        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) s.i(this.startSize)) + ')';
        }

        private AnimData(i2.b<s, i2.p> bVar, long j11) {
            this.anim = bVar;
            this.startSize = j11;
        }
    }

    /* JADX INFO: renamed from: h2.i1$b */
    /* JADX INFO: compiled from: AnimationModifier.kt */
    @f(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", l = {242}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f33810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AnimData f33811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2213i1 f33813d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AnimData animData, long j11, C2213i1 c2213i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f33811b = animData;
            this.f33812c = j11;
            this.f33813d = c2213i1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f33811b, this.f33812c, this.f33813d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            p<s, s, j0> pVarD3;
            Object objF = q30.b.f();
            int i11 = this.f33810a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<s, i2.p> bVarA = this.f33811b.a();
                s sVarB = s.b(this.f33812c);
                k<s> kVarC3 = this.f33813d.c3();
                this.f33810a = 1;
                bVar = this;
                obj = i2.b.h(bVarA, sVarB, kVarC3, null, null, bVar, 12, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                bVar = this;
            }
            AnimationResult animationResult = (AnimationResult) obj;
            if (animationResult.getEndReason() == g.Finished && (pVarD3 = bVar.f33813d.d3()) != 0) {
                pVarD3.invoke(s.b(bVar.f33811b.getStartSize()), animationResult.b().getValue());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.i1$c */
    /* JADX INFO: compiled from: AnimationModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f33816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f33817e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2461x0 f33818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33819g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j11, int i11, int i12, InterfaceC2461x0 interfaceC2461x0, AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f33815c = j11;
            this.f33816d = i11;
            this.f33817e = i12;
            this.f33818f = interfaceC2461x0;
            this.f33819g = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.G(aVar, this.f33819g, C2213i1.this.getAlignment().a(this.f33815c, s.c((((long) this.f33816d) << 32) | (((long) this.f33817e) & 4294967295L)), this.f33818f.getLayoutDirection()), 0.0f, 2, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public C2213i1(k<s> kVar, e eVar, p<? super s, ? super s, j0> pVar) {
        this.animationSpec = kVar;
        this.alignment = eVar;
        this.listener = pVar;
    }

    private final void i3(long j11) {
        this.lookaheadConstraints = j11;
        this.lookaheadConstraintsAvailable = true;
    }

    private final long j3(long j11) {
        return this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j11;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        this.lookaheadSize = C2229o.c();
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // o4.m.c
    public void K2() {
        super.K2();
        f3(null);
    }

    public final long Z2(long targetSize) {
        AnimData animDataB3 = b3();
        if (animDataB3 != null) {
            boolean z11 = (s.e(targetSize, animDataB3.a().q().getPackedValue()) || animDataB3.a().t()) ? false : true;
            if (!s.e(targetSize, animDataB3.a().n().getPackedValue()) || z11) {
                animDataB3.c(animDataB3.a().q().getPackedValue());
                f70.k.d(y2(), null, null, new b(animDataB3, targetSize, this, null), 3, null);
            }
        } else {
            long j11 = 1;
            animDataB3 = new AnimData(new i2.b(s.b(targetSize), o3.Q(s.INSTANCE), s.b(s.c((j11 & 4294967295L) | (j11 << 32))), null, 8, null), targetSize, null);
        }
        f3(animDataB3);
        return animDataB3.a().q().getPackedValue();
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final e getAlignment() {
        return this.alignment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnimData b3() {
        return (AnimData) this.animData.getValue();
    }

    public final k<s> c3() {
        return this.animationSpec;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0;
        long jD;
        if (interfaceC2461x0.C0()) {
            i3(j11);
            abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        } else {
            abstractC2444s1N0 = interfaceC2451u0.n0(j3(j11));
        }
        AbstractC2444s1 abstractC2444s1 = abstractC2444s1N0;
        long jC = s.c((((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
        if (interfaceC2461x0.C0()) {
            this.lookaheadSize = jC;
            jD = jC;
        } else {
            jD = d.d(j11, Z2(C2229o.d(this.lookaheadSize) ? this.lookaheadSize : jC));
        }
        int i11 = (int) (jD >> 32);
        int i12 = (int) (jD & 4294967295L);
        return InterfaceC2461x0.U1(interfaceC2461x0, i11, i12, null, new c(jC, i11, i12, interfaceC2461x0, abstractC2444s1), 4, null);
    }

    public final p<s, s, j0> d3() {
        return this.listener;
    }

    public final void e3(e eVar) {
        this.alignment = eVar;
    }

    public final void f3(AnimData animData) {
        this.animData.setValue(animData);
    }

    public final void g3(k<s> kVar) {
        this.animationSpec = kVar;
    }

    public final void h3(p<? super s, ? super s, j0> pVar) {
        this.listener = pVar;
    }
}
