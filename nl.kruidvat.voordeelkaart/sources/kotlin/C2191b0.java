package kotlin;

import com.adyen.threeds2.R;
import i2.g2;
import i2.h0;
import i2.p;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.o;
import l6.s;
import v4.d3;
import z30.l;

/* JADX INFO: renamed from: h2.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001aJ#\u0010%\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\b\u0012\u0010H\"\u0004\bI\u0010JR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010[\u001a\u00020\"2\u0006\u0010W\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bX\u0010U\"\u0004\bY\u0010ZR$\u0010c\u001a\u0004\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR/\u0010k\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060f0d8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR/\u0010n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0f0d8\u0006¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010jR\u0013\u0010p\u001a\u0004\u0018\u00010\\8F¢\u0006\u0006\u001a\u0004\bo\u0010`¨\u0006q"}, d2 = {"Lh2/b0;", "Lh2/l0;", "Li2/g2;", "Lh2/x;", "transition", "Li2/g2$a;", "Ll6/s;", "Li2/p;", "sizeAnimation", "Ll6/o;", "offsetAnimation", "slideAnimation", "Lh2/c0;", "enter", "Lh2/e0;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Lh2/j0;", "graphicsLayerBlock", "<init>", "(Li2/g2;Li2/g2$a;Li2/g2$a;Li2/g2$a;Lh2/c0;Lh2/e0;Lz30/a;Lh2/j0;)V", "targetState", "fullSize", "l3", "(Lh2/x;J)J", "Ll30/j0;", "I2", "()V", "n3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "m3", "q", "Li2/g2;", "getTransition", "()Li2/g2;", "k3", "(Li2/g2;)V", "r", "Li2/g2$a;", "getSizeAnimation", "()Li2/g2$a;", "i3", "(Li2/g2$a;)V", "x", "getOffsetAnimation", "h3", "y", "getSlideAnimation", "j3", "A", "Lh2/c0;", "a3", "()Lh2/c0;", "d3", "(Lh2/c0;)V", "B", "Lh2/e0;", "b3", "()Lh2/e0;", "e3", "(Lh2/e0;)V", "C", "Lz30/a;", "()Lz30/a;", "c3", "(Lz30/a;)V", m20.a.f49006c, "Lh2/j0;", "getGraphicsLayerBlock", "()Lh2/j0;", "f3", "(Lh2/j0;)V", "E", "Z", "lookaheadConstraintsAvailable", "F", "J", "lookaheadSize", "value", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "g3", "(J)V", "lookaheadConstraints", "Lo4/e;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lo4/e;", "getCurrentAlignment", "()Lo4/e;", "setCurrentAlignment", "(Lo4/e;)V", "currentAlignment", "Lkotlin/Function1;", "Li2/g2$b;", "Li2/h0;", "M", "Lz30/l;", "getSizeTransitionSpec", "()Lz30/l;", "sizeTransitionSpec", "N", "getSlideSpec", "slideSpec", "Z2", "alignment", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2191b0 extends AbstractC2221l0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private AbstractC2194c0 enter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private AbstractC2200e0 exit;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private z30.a<Boolean> isEnabled;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private InterfaceC2215j0 graphicsLayerBlock;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private o4.e currentAlignment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x> transition;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<s, p> sizeAnimation;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<o, p> offsetAnimation;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<o, p> slideAnimation;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private long lookaheadSize = C2229o.c();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private long lookaheadConstraints = l6.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final l<g2.b<EnumC2252x>, h0<s>> sizeTransitionSpec = new i();

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final l<g2.b<EnumC2252x>, h0<o>> slideSpec = new j();

    /* JADX INFO: renamed from: h2.b0$a */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33674a;

        static {
            int[] iArr = new int[EnumC2252x.values().length];
            try {
                iArr[EnumC2252x.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2252x.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2252x.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33674a = iArr;
        }
    }

    /* JADX INFO: renamed from: h2.b0$b */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33675b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f33675b = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.C(aVar, this.f33675b, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b0$c */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f33678d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<d3, j0> f33679e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(AbstractC2444s1 abstractC2444s1, long j11, long j12, l<? super d3, j0> lVar) {
            super(1);
            this.f33676b = abstractC2444s1;
            this.f33677c = j11;
            this.f33678d = j12;
            this.f33679e = lVar;
        }

        public final void a(AbstractC2444s1.a aVar) {
            aVar.Z(this.f33676b, o.i(this.f33678d) + o.i(this.f33677c), o.j(this.f33678d) + o.j(this.f33677c), 0.0f, this.f33679e);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b0$d */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f33680b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f33680b = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.C(aVar, this.f33680b, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.b0$e */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "Ll6/s;", "a", "(Lh2/x;)J"}, k = 3, mv = {2, 0, 0})
    static final class e extends u implements l<EnumC2252x, s> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33682c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j11) {
            super(1);
            this.f33682c = j11;
        }

        public final long a(EnumC2252x enumC2252x) {
            return C2191b0.this.l3(enumC2252x, this.f33682c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ s invoke(EnumC2252x enumC2252x) {
            return s.b(a(enumC2252x));
        }
    }

    /* JADX INFO: renamed from: h2.b0$f */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "Ll6/o;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class f extends u implements l<g2.b<EnumC2252x>, h0<o>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f33683b = new f();

        f() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<o> invoke(g2.b<EnumC2252x> bVar) {
            return C2188a0.f33599d;
        }
    }

    /* JADX INFO: renamed from: h2.b0$g */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "Ll6/o;", "a", "(Lh2/x;)J"}, k = 3, mv = {2, 0, 0})
    static final class g extends u implements l<EnumC2252x, o> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33685c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j11) {
            super(1);
            this.f33685c = j11;
        }

        public final long a(EnumC2252x enumC2252x) {
            return C2191b0.this.n3(enumC2252x, this.f33685c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ o invoke(EnumC2252x enumC2252x) {
            return o.c(a(enumC2252x));
        }
    }

    /* JADX INFO: renamed from: h2.b0$h */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "Ll6/o;", "a", "(Lh2/x;)J"}, k = 3, mv = {2, 0, 0})
    static final class h extends u implements l<EnumC2252x, o> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f33687c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j11) {
            super(1);
            this.f33687c = j11;
        }

        public final long a(EnumC2252x enumC2252x) {
            return C2191b0.this.m3(enumC2252x, this.f33687c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ o invoke(EnumC2252x enumC2252x) {
            return o.c(a(enumC2252x));
        }
    }

    /* JADX INFO: renamed from: h2.b0$i */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "Ll6/s;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends u implements l<g2.b<EnumC2252x>, h0<s>> {
        i() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<s> invoke(g2.b<EnumC2252x> bVar) {
            EnumC2252x enumC2252x = EnumC2252x.PreEnter;
            EnumC2252x enumC2252x2 = EnumC2252x.Visible;
            h0<s> h0VarB = null;
            if (bVar.g(enumC2252x, enumC2252x2)) {
                ChangeSize changeSize = C2191b0.this.getEnter().getData().getChangeSize();
                if (changeSize != null) {
                    h0VarB = changeSize.b();
                }
            } else if (bVar.g(enumC2252x2, EnumC2252x.PostExit)) {
                ChangeSize changeSize2 = C2191b0.this.getExit().getData().getChangeSize();
                if (changeSize2 != null) {
                    h0VarB = changeSize2.b();
                }
            } else {
                h0VarB = C2188a0.f33600e;
            }
            return h0VarB == null ? C2188a0.f33600e : h0VarB;
        }
    }

    /* JADX INFO: renamed from: h2.b0$j */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "Ll6/o;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class j extends u implements l<g2.b<EnumC2252x>, h0<o>> {
        j() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<o> invoke(g2.b<EnumC2252x> bVar) {
            h0<o> h0VarA;
            h0<o> h0VarA2;
            EnumC2252x enumC2252x = EnumC2252x.PreEnter;
            EnumC2252x enumC2252x2 = EnumC2252x.Visible;
            if (bVar.g(enumC2252x, enumC2252x2)) {
                Slide slide = C2191b0.this.getEnter().getData().getSlide();
                return (slide == null || (h0VarA2 = slide.a()) == null) ? C2188a0.f33599d : h0VarA2;
            }
            if (!bVar.g(enumC2252x2, EnumC2252x.PostExit)) {
                return C2188a0.f33599d;
            }
            Slide slide2 = C2191b0.this.getExit().getData().getSlide();
            return (slide2 == null || (h0VarA = slide2.a()) == null) ? C2188a0.f33599d : h0VarA;
        }
    }

    public C2191b0(g2<EnumC2252x> g2Var, g2<EnumC2252x>.a<s, p> aVar, g2<EnumC2252x>.a<o, p> aVar2, g2<EnumC2252x>.a<o, p> aVar3, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, z30.a<Boolean> aVar4, InterfaceC2215j0 interfaceC2215j0) {
        this.transition = g2Var;
        this.sizeAnimation = aVar;
        this.offsetAnimation = aVar2;
        this.slideAnimation = aVar3;
        this.enter = abstractC2194c0;
        this.exit = abstractC2200e0;
        this.isEnabled = aVar4;
        this.graphicsLayerBlock = interfaceC2215j0;
    }

    private final void g3(long j11) {
        this.lookaheadConstraintsAvailable = true;
        this.lookaheadConstraints = j11;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = C2229o.c();
    }

    public final o4.e Z2() {
        o4.e alignment;
        o4.e alignment2;
        if (this.transition.v().g(EnumC2252x.PreEnter, EnumC2252x.Visible)) {
            ChangeSize changeSize = this.enter.getData().getChangeSize();
            if (changeSize != null && (alignment2 = changeSize.getAlignment()) != null) {
                return alignment2;
            }
            ChangeSize changeSize2 = this.exit.getData().getChangeSize();
            if (changeSize2 != null) {
                return changeSize2.getAlignment();
            }
            return null;
        }
        ChangeSize changeSize3 = this.exit.getData().getChangeSize();
        if (changeSize3 != null && (alignment = changeSize3.getAlignment()) != null) {
            return alignment;
        }
        ChangeSize changeSize4 = this.enter.getData().getChangeSize();
        if (changeSize4 != null) {
            return changeSize4.getAlignment();
        }
        return null;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public final AbstractC2194c0 getEnter() {
        return this.enter;
    }

    /* JADX INFO: renamed from: b3, reason: from getter */
    public final AbstractC2200e0 getExit() {
        return this.exit;
    }

    public final void c3(z30.a<Boolean> aVar) {
        this.isEnabled = aVar;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        InterfaceC3928t5<o> interfaceC3928t5A;
        InterfaceC3928t5<o> interfaceC3928t5A2;
        if (this.transition.p() == this.transition.x()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            o4.e eVarZ2 = Z2();
            if (eVarZ2 == null) {
                eVarZ2 = o4.e.INSTANCE.o();
            }
            this.currentAlignment = eVarZ2;
        }
        if (interfaceC2461x0.C0()) {
            AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
            long jC = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
            this.lookaheadSize = jC;
            g3(j11);
            return InterfaceC2461x0.U1(interfaceC2461x0, (int) (jC >> 32), (int) (jC & 4294967295L), null, new b(abstractC2444s1N0), 4, null);
        }
        if (!this.isEnabled.invoke().booleanValue()) {
            AbstractC2444s1 abstractC2444s1N02 = interfaceC2451u0.n0(j11);
            return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new d(abstractC2444s1N02), 4, null);
        }
        l<d3, j0> lVarA = this.graphicsLayerBlock.a();
        AbstractC2444s1 abstractC2444s1N03 = interfaceC2451u0.n0(j11);
        long jC2 = s.c((((long) abstractC2444s1N03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
        long j12 = C2229o.d(this.lookaheadSize) ? this.lookaheadSize : jC2;
        g2<EnumC2252x>.a<s, p> aVar = this.sizeAnimation;
        InterfaceC3928t5<s> interfaceC3928t5A3 = aVar != null ? aVar.a(this.sizeTransitionSpec, new e(j12)) : null;
        if (interfaceC3928t5A3 != null) {
            jC2 = interfaceC3928t5A3.getValue().getPackedValue();
        }
        long jD = l6.d.d(j11, jC2);
        g2<EnumC2252x>.a<o, p> aVar2 = this.offsetAnimation;
        long jB = (aVar2 == null || (interfaceC3928t5A2 = aVar2.a(f.f33683b, new g(j12))) == null) ? o.INSTANCE.b() : interfaceC3928t5A2.getValue().getPackedValue();
        g2<EnumC2252x>.a<o, p> aVar3 = this.slideAnimation;
        long jB2 = (aVar3 == null || (interfaceC3928t5A = aVar3.a(this.slideSpec, new h(j12))) == null) ? o.INSTANCE.b() : interfaceC3928t5A.getValue().getPackedValue();
        o4.e eVar = this.currentAlignment;
        return InterfaceC2461x0.U1(interfaceC2461x0, (int) (jD >> 32), (int) (jD & 4294967295L), null, new c(abstractC2444s1N03, o.m(eVar != null ? eVar.a(j12, jD, l6.u.Ltr) : o.INSTANCE.b(), jB2), jB, lVarA), 4, null);
    }

    public final void d3(AbstractC2194c0 abstractC2194c0) {
        this.enter = abstractC2194c0;
    }

    public final void e3(AbstractC2200e0 abstractC2200e0) {
        this.exit = abstractC2200e0;
    }

    public final void f3(InterfaceC2215j0 interfaceC2215j0) {
        this.graphicsLayerBlock = interfaceC2215j0;
    }

    public final void h3(g2<EnumC2252x>.a<o, p> aVar) {
        this.offsetAnimation = aVar;
    }

    public final void i3(g2<EnumC2252x>.a<s, p> aVar) {
        this.sizeAnimation = aVar;
    }

    public final void j3(g2<EnumC2252x>.a<o, p> aVar) {
        this.slideAnimation = aVar;
    }

    public final void k3(g2<EnumC2252x> g2Var) {
        this.transition = g2Var;
    }

    public final long l3(EnumC2252x targetState, long fullSize) {
        l<s, s> lVarD;
        l<s, s> lVarD2;
        int i11 = a.f33674a[targetState.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                ChangeSize changeSize = this.enter.getData().getChangeSize();
                if (changeSize != null && (lVarD = changeSize.d()) != null) {
                    return lVarD.invoke(s.b(fullSize)).getPackedValue();
                }
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ChangeSize changeSize2 = this.exit.getData().getChangeSize();
                if (changeSize2 != null && (lVarD2 = changeSize2.d()) != null) {
                    return lVarD2.invoke(s.b(fullSize)).getPackedValue();
                }
            }
        }
        return fullSize;
    }

    public final long m3(EnumC2252x targetState, long fullSize) {
        l<s, o> lVarB;
        l<s, o> lVarB2;
        Slide slide = this.enter.getData().getSlide();
        long jB = (slide == null || (lVarB2 = slide.b()) == null) ? o.INSTANCE.b() : lVarB2.invoke(s.b(fullSize)).getPackedValue();
        Slide slide2 = this.exit.getData().getSlide();
        long jB2 = (slide2 == null || (lVarB = slide2.b()) == null) ? o.INSTANCE.b() : lVarB.invoke(s.b(fullSize)).getPackedValue();
        int i11 = a.f33674a[targetState.ordinal()];
        if (i11 == 1) {
            return o.INSTANCE.b();
        }
        if (i11 == 2) {
            return jB;
        }
        if (i11 == 3) {
            return jB2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long n3(EnumC2252x targetState, long fullSize) {
        if (this.currentAlignment == null) {
            return o.INSTANCE.b();
        }
        if (Z2() == null) {
            return o.INSTANCE.b();
        }
        if (kotlin.jvm.internal.s.e(this.currentAlignment, Z2())) {
            return o.INSTANCE.b();
        }
        int i11 = a.f33674a[targetState.ordinal()];
        if (i11 == 1) {
            return o.INSTANCE.b();
        }
        if (i11 == 2) {
            return o.INSTANCE.b();
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ChangeSize changeSize = this.exit.getData().getChangeSize();
        if (changeSize == null) {
            return o.INSTANCE.b();
        }
        long packedValue = changeSize.d().invoke(s.b(fullSize)).getPackedValue();
        o4.e eVarZ2 = Z2();
        kotlin.jvm.internal.s.f(eVarZ2);
        l6.u uVar = l6.u.Ltr;
        long jA = eVarZ2.a(fullSize, packedValue, uVar);
        o4.e eVar = this.currentAlignment;
        kotlin.jvm.internal.s.f(eVar);
        return o.l(jA, eVar.a(fullSize, packedValue, uVar));
    }
}
