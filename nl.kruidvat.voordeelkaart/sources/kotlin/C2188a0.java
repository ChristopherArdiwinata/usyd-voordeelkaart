package kotlin;

import com.adyen.threeds2.R;
import i2.c4;
import i2.g2;
import i2.h0;
import i2.m1;
import i2.o3;
import i2.r2;
import i2.u2;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import o4.e;
import o4.m;
import v4.c3;
import v4.d3;
import v4.m4;
import v4.n4;
import v4.r1;

/* JADX INFO: renamed from: h2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a)\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000f\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0012\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0017\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010!\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b!\u0010\"\u001aI\u0010%\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b%\u0010&\u001aI\u0010*\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b*\u0010+\u001aI\u0010.\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010\u001d\u001a\u00020,2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b.\u0010/\u001aI\u00101\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020'2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u00100\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b1\u00102\u001aI\u00104\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010#\u001a\u00020,2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b4\u00105\u001a5\u00107\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0014\b\u0002\u00106\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b7\u0010\u0010\u001a5\u00109\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b9\u0010\u0010\u001a5\u0010;\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b;\u0010\u0013\u001a5\u0010=\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0014\b\u0002\u0010<\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\fH\u0007¢\u0006\u0004\b=\u0010\u0013\u001a\u0013\u0010>\u001a\u00020\u001c*\u00020'H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010@\u001a\u00020\u001c*\u00020,H\u0002¢\u0006\u0004\b@\u0010A\u001aA\u0010K\u001a\u00020J*\b\u0012\u0004\u0012\u00020C0B2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\b2\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001e0F2\u0006\u0010I\u001a\u00020HH\u0001¢\u0006\u0004\bK\u0010L\u001a!\u0010M\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020C0B2\u0006\u0010D\u001a\u00020\u0004H\u0001¢\u0006\u0004\bM\u0010N\u001a!\u0010O\u001a\u00020\b*\b\u0012\u0004\u0012\u00020C0B2\u0006\u0010E\u001a\u00020\bH\u0001¢\u0006\u0004\bO\u0010P\u001a1\u0010R\u001a\u00020Q*\b\u0012\u0004\u0012\u00020C0B2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\b2\u0006\u0010I\u001a\u00020HH\u0003¢\u0006\u0004\bR\u0010S\" \u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020U0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W\"\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[\"\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020]0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010[\"\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010[\"\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\r0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010[¨\u0006e²\u0006\u000e\u0010c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010d\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Li2/h0;", "", "animationSpec", "initialAlpha", "Lh2/c0;", "n", "(Li2/h0;F)Lh2/c0;", "targetAlpha", "Lh2/e0;", "p", "(Li2/h0;F)Lh2/e0;", "Ll6/o;", "Lkotlin/Function1;", "Ll6/s;", "initialOffset", "B", "(Li2/h0;Lz30/l;)Lh2/c0;", "targetOffset", "G", "(Li2/h0;Lz30/l;)Lh2/e0;", "initialScale", "Lv4/m4;", "transformOrigin", "r", "(Li2/h0;FJ)Lh2/c0;", "targetScale", "t", "(Li2/h0;FJ)Lh2/e0;", "Lo4/e;", "expandFrom", "", "clip", "initialSize", "j", "(Li2/h0;Lo4/e;ZLz30/l;)Lh2/c0;", "shrinkTowards", "targetSize", "x", "(Li2/h0;Lo4/e;ZLz30/l;)Lh2/e0;", "Lo4/e$b;", "", "initialWidth", "h", "(Li2/h0;Lo4/e$b;ZLz30/l;)Lh2/c0;", "Lo4/e$c;", "initialHeight", "l", "(Li2/h0;Lo4/e$c;ZLz30/l;)Lh2/c0;", "targetWidth", "v", "(Li2/h0;Lo4/e$b;ZLz30/l;)Lh2/e0;", "targetHeight", "z", "(Li2/h0;Lo4/e$c;ZLz30/l;)Lh2/e0;", "initialOffsetX", "C", "initialOffsetY", "E", "targetOffsetX", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "targetOffsetY", "J", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lo4/e$b;)Lo4/e;", "M", "(Lo4/e$c;)Lo4/e;", "Li2/g2;", "Lh2/x;", "enter", "exit", "Lkotlin/Function0;", "isEnabled", "", "label", "Lo4/m;", "g", "(Li2/g2;Lh2/c0;Lh2/e0;Lz30/a;Ljava/lang/String;Lz3/q;II)Lo4/m;", "N", "(Li2/g2;Lh2/c0;Lz3/q;I)Lh2/c0;", "Q", "(Li2/g2;Lh2/e0;Lz3/q;I)Lh2/e0;", "Lh2/j0;", "e", "(Li2/g2;Lh2/c0;Lh2/e0;Ljava/lang/String;Lz3/q;I)Lh2/j0;", "Li2/u2;", "Li2/p;", "a", "Li2/u2;", "TransformOriginVectorConverter", "Li2/m1;", "b", "Li2/m1;", "DefaultAlphaAndScaleSpring", "Lv4/r1;", "c", "DefaultColorAnimationSpec", "d", "DefaultOffsetAnimationSpec", "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2188a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u2<m4, i2.p> f33596a = o3.K(a.f33601b, b.f33603b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m1<Float> f33597b = i2.l.j(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m1<r1> f33598c = i2.l.j(0.0f, 400.0f, null, 5, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m1<l6.o> f33599d = i2.l.j(0.0f, 400.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final m1<l6.s> f33600e = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);

    /* JADX INFO: renamed from: h2.a0$a */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv4/m4;", "it", "Li2/p;", "a", "(J)Li2/p;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<m4, i2.p> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33601b = new a();

        a() {
            super(1);
        }

        public final i2.p a(long j11) {
            return new i2.p(m4.f(j11), m4.g(j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ i2.p invoke(m4 m4Var) {
            return a(m4Var.getPackedValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$a0, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "it", "Ll6/o;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class C0465a0 extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.o> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33602b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0465a0(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33602b = lVar;
        }

        public final long a(long j11) {
            return l6.o.d((((long) this.f33602b.invoke(Integer.valueOf((int) (j11 >> 32))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.o invoke(l6.s sVar) {
            return l6.o.c(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: renamed from: h2.a0$b */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li2/p;", "it", "Lv4/m4;", "a", "(Li2/p;)J"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<i2.p, m4> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f33603b = new b();

        b() {
            super(1);
        }

        public final long a(i2.p pVar) {
            return n4.a(pVar.getV1(), pVar.getV2());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ m4 invoke(i2.p pVar) {
            return m4.b(a(pVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$b0 */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class b0 extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b0 f33604b = new b0();

        b0() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf((-i11) / 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$c */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<g2.b<EnumC2252x>, h0<Float>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33606c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
            super(1);
            this.f33605b = abstractC2194c0;
            this.f33606c = abstractC2200e0;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(g2.b<EnumC2252x> bVar) {
            h0<Float> h0VarB;
            h0<Float> h0VarB2;
            EnumC2252x enumC2252x = EnumC2252x.PreEnter;
            EnumC2252x enumC2252x2 = EnumC2252x.Visible;
            if (bVar.g(enumC2252x, enumC2252x2)) {
                Fade fade = this.f33605b.getData().getFade();
                return (fade == null || (h0VarB2 = fade.b()) == null) ? C2188a0.f33597b : h0VarB2;
            }
            if (!bVar.g(enumC2252x2, EnumC2252x.PostExit)) {
                return C2188a0.f33597b;
            }
            Fade fade2 = this.f33606c.getData().getFade();
            return (fade2 == null || (h0VarB = fade2.b()) == null) ? C2188a0.f33597b : h0VarB;
        }
    }

    /* JADX INFO: renamed from: h2.a0$c0 */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "it", "Ll6/o;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class c0 extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.o> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33607b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c0(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33607b = lVar;
        }

        public final long a(long j11) {
            return l6.o.d((((long) this.f33607b.invoke(Integer.valueOf((int) (j11 & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.o invoke(l6.s sVar) {
            return l6.o.c(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: renamed from: h2.a0$d */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "", "a", "(Lh2/x;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<EnumC2252x, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33609c;

        /* JADX INFO: renamed from: h2.a0$d$a */
        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33610a;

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
                f33610a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
            super(1);
            this.f33608b = abstractC2194c0;
            this.f33609c = abstractC2200e0;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(EnumC2252x enumC2252x) {
            int i11 = a.f33610a[enumC2252x.ordinal()];
            float alpha = 1.0f;
            if (i11 != 1) {
                if (i11 == 2) {
                    Fade fade = this.f33608b.getData().getFade();
                    if (fade != null) {
                        alpha = fade.getAlpha();
                    }
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Fade fade2 = this.f33609c.getData().getFade();
                    if (fade2 != null) {
                        alpha = fade2.getAlpha();
                    }
                }
            }
            return Float.valueOf(alpha);
        }
    }

    /* JADX INFO: renamed from: h2.a0$e */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lv4/d3;", "Ll30/j0;", "a", "(Lv4/d3;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<d3, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f33611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f33612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<m4> f33613d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InterfaceC3928t5<Float> interfaceC3928t5, InterfaceC3928t5<Float> interfaceC3928t52, InterfaceC3928t5<m4> interfaceC3928t53) {
            super(1);
            this.f33611b = interfaceC3928t5;
            this.f33612c = interfaceC3928t52;
            this.f33613d = interfaceC3928t53;
        }

        public final void a(d3 d3Var) {
            InterfaceC3928t5<Float> interfaceC3928t5 = this.f33611b;
            d3Var.g(interfaceC3928t5 != null ? interfaceC3928t5.getValue().floatValue() : 1.0f);
            InterfaceC3928t5<Float> interfaceC3928t52 = this.f33612c;
            d3Var.n(interfaceC3928t52 != null ? interfaceC3928t52.getValue().floatValue() : 1.0f);
            InterfaceC3928t5<Float> interfaceC3928t53 = this.f33612c;
            d3Var.E(interfaceC3928t53 != null ? interfaceC3928t53.getValue().floatValue() : 1.0f);
            InterfaceC3928t5<m4> interfaceC3928t54 = this.f33613d;
            d3Var.Q0(interfaceC3928t54 != null ? interfaceC3928t54.getValue().getPackedValue() : m4.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(d3 d3Var) {
            a(d3Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.a0$f */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<g2.b<EnumC2252x>, h0<Float>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33615c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
            super(1);
            this.f33614b = abstractC2194c0;
            this.f33615c = abstractC2200e0;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<Float> invoke(g2.b<EnumC2252x> bVar) {
            h0<Float> h0VarA;
            h0<Float> h0VarA2;
            EnumC2252x enumC2252x = EnumC2252x.PreEnter;
            EnumC2252x enumC2252x2 = EnumC2252x.Visible;
            if (bVar.g(enumC2252x, enumC2252x2)) {
                Scale scale = this.f33614b.getData().getScale();
                return (scale == null || (h0VarA2 = scale.a()) == null) ? C2188a0.f33597b : h0VarA2;
            }
            if (!bVar.g(enumC2252x2, EnumC2252x.PostExit)) {
                return C2188a0.f33597b;
            }
            Scale scale2 = this.f33615c.getData().getScale();
            return (scale2 == null || (h0VarA = scale2.a()) == null) ? C2188a0.f33597b : h0VarA;
        }
    }

    /* JADX INFO: renamed from: h2.a0$g */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "", "a", "(Lh2/x;)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<EnumC2252x, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33617c;

        /* JADX INFO: renamed from: h2.a0$g$a */
        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33618a;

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
                f33618a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
            super(1);
            this.f33616b = abstractC2194c0;
            this.f33617c = abstractC2200e0;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(EnumC2252x enumC2252x) {
            int i11 = a.f33618a[enumC2252x.ordinal()];
            float scale = 1.0f;
            if (i11 != 1) {
                if (i11 == 2) {
                    Scale scale2 = this.f33616b.getData().getScale();
                    if (scale2 != null) {
                        scale = scale2.getScale();
                    }
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f33617c.getData().getScale();
                    if (scale3 != null) {
                        scale = scale3.getScale();
                    }
                }
            }
            return Float.valueOf(scale);
        }
    }

    /* JADX INFO: renamed from: h2.a0$h */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li2/g2$b;", "Lh2/x;", "Li2/h0;", "Lv4/m4;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<g2.b<EnumC2252x>, h0<m4>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f33619b = new h();

        h() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<m4> invoke(g2.b<EnumC2252x> bVar) {
            return i2.l.j(0.0f, 0.0f, null, 7, null);
        }
    }

    /* JADX INFO: renamed from: h2.a0$i */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh2/x;", "it", "Lv4/m4;", "a", "(Lh2/x;)J"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.l<EnumC2252x, m4> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m4 f33620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33622d;

        /* JADX INFO: renamed from: h2.a0$i$a */
        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33623a;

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
                f33623a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(m4 m4Var, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
            super(1);
            this.f33620b = m4Var;
            this.f33621c = abstractC2194c0;
            this.f33622d = abstractC2200e0;
        }

        public final long a(EnumC2252x enumC2252x) {
            m4 m4VarB;
            int i11 = a.f33623a[enumC2252x.ordinal()];
            if (i11 != 1) {
                m4VarB = null;
                if (i11 == 2) {
                    Scale scale = this.f33621c.getData().getScale();
                    if (scale != null || (scale = this.f33622d.getData().getScale()) != null) {
                        m4VarB = m4.b(scale.getTransformOrigin());
                    }
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale2 = this.f33622d.getData().getScale();
                    if (scale2 != null || (scale2 = this.f33621c.getData().getScale()) != null) {
                        m4VarB = m4.b(scale2.getTransformOrigin());
                    }
                }
            } else {
                m4VarB = this.f33620b;
            }
            return m4VarB != null ? m4VarB.getPackedValue() : m4.INSTANCE.a();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ m4 invoke(EnumC2252x enumC2252x) {
            return m4.b(a(enumC2252x));
        }
    }

    /* JADX INFO: renamed from: h2.a0$j */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f33624b = new j();

        j() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: h2.a0$k */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lv4/d3;", "Ll30/j0;", "a", "(Lv4/d3;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.l<d3, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f33625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<Boolean> f33626c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z11, z30.a<Boolean> aVar) {
            super(1);
            this.f33625b = z11;
            this.f33626c = aVar;
        }

        public final void a(d3 d3Var) {
            d3Var.q(!this.f33625b && this.f33626c.invoke().booleanValue());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(d3 d3Var) {
            a(d3Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$l */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class l extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f33627b = new l();

        l() {
            super(1);
        }

        public final Integer a(int i11) {
            return 0;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$m */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33628b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33628b = lVar;
        }

        public final long a(long j11) {
            int iIntValue = this.f33628b.invoke(Integer.valueOf((int) (j11 >> 32))).intValue();
            return l6.s.c((((long) ((int) (j11 & 4294967295L))) & 4294967295L) | (((long) iIntValue) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$n */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    public static final class n extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f33629b = new n();

        n() {
            super(1);
        }

        public final long a(long j11) {
            long j12 = 0;
            return l6.s.c((j12 & 4294967295L) | (j12 << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$o */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class o extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f33630b = new o();

        o() {
            super(1);
        }

        public final Integer a(int i11) {
            return 0;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$p */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class p extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33631b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33631b = lVar;
        }

        public final long a(long j11) {
            int i11 = (int) (j11 >> 32);
            return l6.s.c((((long) this.f33631b.invoke(Integer.valueOf((int) (j11 & 4294967295L))).intValue()) & 4294967295L) | (((long) i11) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$q */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class q extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f33632b = new q();

        q() {
            super(1);
        }

        public final Integer a(int i11) {
            return 0;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$r */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class r extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33633b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33633b = lVar;
        }

        public final long a(long j11) {
            int iIntValue = this.f33633b.invoke(Integer.valueOf((int) (j11 >> 32))).intValue();
            return l6.s.c((((long) ((int) (j11 & 4294967295L))) & 4294967295L) | (((long) iIntValue) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$s */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    public static final class s extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f33634b = new s();

        s() {
            super(1);
        }

        public final long a(long j11) {
            long j12 = 0;
            return l6.s.c((j12 & 4294967295L) | (j12 << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$t */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class t extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f33635b = new t();

        t() {
            super(1);
        }

        public final Integer a(int i11) {
            return 0;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$u */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/s;", "it", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class u extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33636b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        u(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33636b = lVar;
        }

        public final long a(long j11) {
            int i11 = (int) (j11 >> 32);
            return l6.s.c((((long) this.f33636b.invoke(Integer.valueOf((int) (j11 & 4294967295L))).intValue()) & 4294967295L) | (((long) i11) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.s invoke(l6.s sVar) {
            return l6.s.b(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$v */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class v extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f33637b = new v();

        v() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf((-i11) / 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$w */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "it", "Ll6/o;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class w extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.o> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33638b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33638b = lVar;
        }

        public final long a(long j11) {
            return l6.o.d((((long) this.f33638b.invoke(Integer.valueOf((int) (j11 >> 32))).intValue()) << 32) | (((long) 0) & 4294967295L));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.o invoke(l6.s sVar) {
            return l6.o.c(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$x */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class x extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f33639b = new x();

        x() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf((-i11) / 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.a0$y */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "it", "Ll6/o;", "a", "(J)J"}, k = 3, mv = {2, 0, 0})
    static final class y extends kotlin.jvm.internal.u implements z30.l<l6.s, l6.o> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Integer, Integer> f33640b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        y(z30.l<? super Integer, Integer> lVar) {
            super(1);
            this.f33640b = lVar;
        }

        public final long a(long j11) {
            return l6.o.d((((long) this.f33640b.invoke(Integer.valueOf((int) (j11 & 4294967295L))).intValue()) & 4294967295L) | (((long) 0) << 32));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l6.o invoke(l6.s sVar) {
            return l6.o.c(a(sVar.getPackedValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h2.a0$z */
    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    public static final class z extends kotlin.jvm.internal.u implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final z f33641b = new z();

        z() {
            super(1);
        }

        public final Integer a(int i11) {
            return Integer.valueOf((-i11) / 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    public static /* synthetic */ AbstractC2200e0 A(h0 h0Var, e.c cVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            cVar = o4.e.INSTANCE.a();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = t.f33635b;
        }
        return z(h0Var, cVar, z11, lVar);
    }

    public static final AbstractC2194c0 B(h0<l6.o> h0Var, z30.l<? super l6.s, l6.o> lVar) {
        return new C2197d0(new TransitionData(null, new Slide(lVar, h0Var), null, null, null, false, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null));
    }

    public static final AbstractC2194c0 C(h0<l6.o> h0Var, z30.l<? super Integer, Integer> lVar) {
        return B(h0Var, new w(lVar));
    }

    public static /* synthetic */ AbstractC2194c0 D(h0 h0Var, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            lVar = v.f33637b;
        }
        return C(h0Var, lVar);
    }

    public static final AbstractC2194c0 E(h0<l6.o> h0Var, z30.l<? super Integer, Integer> lVar) {
        return B(h0Var, new y(lVar));
    }

    public static /* synthetic */ AbstractC2194c0 F(h0 h0Var, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            lVar = x.f33639b;
        }
        return E(h0Var, lVar);
    }

    public static final AbstractC2200e0 G(h0<l6.o> h0Var, z30.l<? super l6.s, l6.o> lVar) {
        return new C2203f0(new TransitionData(null, new Slide(lVar, h0Var), null, null, null, false, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null));
    }

    public static final AbstractC2200e0 H(h0<l6.o> h0Var, z30.l<? super Integer, Integer> lVar) {
        return G(h0Var, new C0465a0(lVar));
    }

    public static /* synthetic */ AbstractC2200e0 I(h0 h0Var, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            lVar = z.f33641b;
        }
        return H(h0Var, lVar);
    }

    public static final AbstractC2200e0 J(h0<l6.o> h0Var, z30.l<? super Integer, Integer> lVar) {
        return G(h0Var, new c0(lVar));
    }

    public static /* synthetic */ AbstractC2200e0 K(h0 h0Var, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            lVar = b0.f33604b;
        }
        return J(h0Var, lVar);
    }

    private static final o4.e L(e.b bVar) {
        e.Companion companion = o4.e.INSTANCE;
        return kotlin.jvm.internal.s.e(bVar, companion.k()) ? companion.h() : kotlin.jvm.internal.s.e(bVar, companion.j()) ? companion.f() : companion.e();
    }

    private static final o4.e M(e.c cVar) {
        e.Companion companion = o4.e.INSTANCE;
        return kotlin.jvm.internal.s.e(cVar, companion.l()) ? companion.m() : kotlin.jvm.internal.s.e(cVar, companion.a()) ? companion.b() : companion.e();
    }

    public static final AbstractC2194c0 N(g2<EnumC2252x> g2Var, AbstractC2194c0 abstractC2194c0, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(21614502, i11, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:1004)");
        }
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(abstractC2194c0, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        if (g2Var.p() == g2Var.x() && g2Var.p() == EnumC2252x.Visible) {
            if (g2Var.C()) {
                P(interfaceC3848i2, abstractC2194c0);
            } else {
                P(interfaceC3848i2, AbstractC2194c0.INSTANCE.a());
            }
        } else if (g2Var.x() == EnumC2252x.Visible) {
            P(interfaceC3848i2, O(interfaceC3848i2).c(abstractC2194c0));
        }
        AbstractC2194c0 abstractC2194c0O = O(interfaceC3848i2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return abstractC2194c0O;
    }

    private static final AbstractC2194c0 O(InterfaceC3848i2<AbstractC2194c0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void P(InterfaceC3848i2<AbstractC2194c0> interfaceC3848i2, AbstractC2194c0 abstractC2194c0) {
        interfaceC3848i2.setValue(abstractC2194c0);
    }

    public static final AbstractC2200e0 Q(g2<EnumC2252x> g2Var, AbstractC2200e0 abstractC2200e0, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1363864804, i11, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:1024)");
        }
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(g2Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(abstractC2200e0, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        if (g2Var.p() == g2Var.x() && g2Var.p() == EnumC2252x.Visible) {
            if (g2Var.C()) {
                S(interfaceC3848i2, abstractC2200e0);
            } else {
                S(interfaceC3848i2, AbstractC2200e0.INSTANCE.a());
            }
        } else if (g2Var.x() != EnumC2252x.Visible) {
            S(interfaceC3848i2, R(interfaceC3848i2).c(abstractC2200e0));
        }
        AbstractC2200e0 abstractC2200e0R = R(interfaceC3848i2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return abstractC2200e0R;
    }

    private static final AbstractC2200e0 R(InterfaceC3848i2<AbstractC2200e0> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void S(InterfaceC3848i2<AbstractC2200e0> interfaceC3848i2, AbstractC2200e0 abstractC2200e0) {
        interfaceC3848i2.setValue(abstractC2200e0);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011e A[PHI: r1
      0x011e: PHI (r1v11 h2.c0) = (r1v9 h2.c0), (r1v12 h2.c0) binds: [B:42:0x011c, B:38:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0139 A[PHI: r2
      0x0139: PHI (r2v10 h2.e0) = (r2v8 h2.e0), (r2v11 h2.e0) binds: [B:52:0x0137, B:48:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final kotlin.InterfaceC2215j0 e(final i2.g2<kotlin.EnumC2252x> r19, kotlin.AbstractC2194c0 r20, kotlin.AbstractC2200e0 r21, java.lang.String r22, kotlin.InterfaceC3901q r23, int r24) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2188a0.e(i2.g2, h2.c0, h2.e0, java.lang.String, z3.q, int):h2.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final z30.l f(i2.g2.a r3, i2.g2.a r4, i2.g2 r5, kotlin.AbstractC2194c0 r6, kotlin.AbstractC2200e0 r7, i2.g2.a r8) {
        /*
            r0 = 0
            if (r3 == 0) goto L12
            h2.a0$c r1 = new h2.a0$c
            r1.<init>(r6, r7)
            h2.a0$d r2 = new h2.a0$d
            r2.<init>(r6, r7)
            z3.t5 r3 = r3.a(r1, r2)
            goto L13
        L12:
            r3 = r0
        L13:
            if (r4 == 0) goto L24
            h2.a0$f r1 = new h2.a0$f
            r1.<init>(r6, r7)
            h2.a0$g r2 = new h2.a0$g
            r2.<init>(r6, r7)
            z3.t5 r4 = r4.a(r1, r2)
            goto L25
        L24:
            r4 = r0
        L25:
            java.lang.Object r5 = r5.p()
            h2.x r1 = kotlin.EnumC2252x.PreEnter
            if (r5 != r1) goto L4d
            h2.r1 r5 = r6.getData()
            h2.p0 r5 = r5.getScale()
            if (r5 == 0) goto L40
        L37:
            long r1 = r5.getTransformOrigin()
            v4.m4 r5 = v4.m4.b(r1)
            goto L6b
        L40:
            h2.r1 r5 = r7.getData()
            h2.p0 r5 = r5.getScale()
            if (r5 == 0) goto L4b
            goto L37
        L4b:
            r5 = r0
            goto L6b
        L4d:
            h2.r1 r5 = r7.getData()
            h2.p0 r5 = r5.getScale()
            if (r5 == 0) goto L60
        L57:
            long r1 = r5.getTransformOrigin()
            v4.m4 r5 = v4.m4.b(r1)
            goto L6b
        L60:
            h2.r1 r5 = r6.getData()
            h2.p0 r5 = r5.getScale()
            if (r5 == 0) goto L4b
            goto L57
        L6b:
            if (r8 == 0) goto L78
            h2.a0$h r0 = kotlin.C2188a0.h.f33619b
            h2.a0$i r1 = new h2.a0$i
            r1.<init>(r5, r6, r7)
            z3.t5 r0 = r8.a(r0, r1)
        L78:
            h2.a0$e r5 = new h2.a0$e
            r5.<init>(r3, r4, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2188a0.f(i2.g2$a, i2.g2$a, i2.g2, h2.c0, h2.e0, i2.g2$a):z30.l");
    }

    public static final o4.m g(g2<EnumC2252x> g2Var, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, z30.a<Boolean> aVar, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        z30.a<Boolean> aVar2;
        g2.a aVar3;
        g2.a aVar4;
        ChangeSize changeSize;
        if ((i12 & 4) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = j.f33624b;
                interfaceC3901q.w(objE);
            }
            aVar2 = (z30.a) objE;
        } else {
            aVar2 = aVar;
        }
        if (C3804c0.m()) {
            C3804c0.q(28261782, i11, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:933)");
        }
        int i13 = i11 & 14;
        AbstractC2194c0 abstractC2194c0N = N(g2Var, abstractC2194c0, interfaceC3901q, i11 & R.styleable.AppCompatTheme_windowNoTitle);
        int i14 = i11 >> 3;
        AbstractC2200e0 abstractC2200e0Q = Q(g2Var, abstractC2200e0, interfaceC3901q, (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i13);
        abstractC2194c0N.getData().g();
        abstractC2200e0Q.getData().g();
        boolean z11 = true;
        boolean z12 = (abstractC2194c0N.getData().getSlide() == null && abstractC2200e0Q.getData().getSlide() == null) ? false : true;
        boolean z13 = (abstractC2194c0N.getData().getChangeSize() == null && abstractC2200e0Q.getData().getChangeSize() == null) ? false : true;
        g2.a aVarR = null;
        if (z12) {
            interfaceC3901q.Y(133792645);
            u2<l6.o, i2.p> u2VarP = o3.P(l6.o.INSTANCE);
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = str + " slide";
                interfaceC3901q.w(objE2);
            }
            g2.a aVarR2 = r2.r(g2Var, u2VarP, (String) objE2, interfaceC3901q, i13 | 384, 0);
            interfaceC3901q.R();
            aVar3 = aVarR2;
        } else {
            interfaceC3901q.Y(133898448);
            interfaceC3901q.R();
            aVar3 = null;
        }
        if (z13) {
            interfaceC3901q.Y(133990239);
            u2<l6.s, i2.p> u2VarQ = o3.Q(l6.s.INSTANCE);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = str + " shrink/expand";
                interfaceC3901q.w(objE3);
            }
            g2.a aVarR3 = r2.r(g2Var, u2VarQ, (String) objE3, interfaceC3901q, i13 | 384, 0);
            interfaceC3901q.R();
            aVar4 = aVarR3;
        } else {
            interfaceC3901q.Y(134101063);
            interfaceC3901q.R();
            aVar4 = null;
        }
        if (z13) {
            interfaceC3901q.Y(134174689);
            u2<l6.o, i2.p> u2VarP2 = o3.P(l6.o.INSTANCE);
            Object objE4 = interfaceC3901q.E();
            if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = str + " InterruptionHandlingOffset";
                interfaceC3901q.w(objE4);
            }
            aVarR = r2.r(g2Var, u2VarP2, (String) objE4, interfaceC3901q, i13 | 384, 0);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(134345095);
            interfaceC3901q.R();
        }
        ChangeSize changeSize2 = abstractC2194c0N.getData().getChangeSize();
        boolean z14 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = abstractC2200e0Q.getData().getChangeSize()) == null || changeSize.getClip()) && z13) ? false : true;
        abstractC2194c0N.getData().g();
        abstractC2194c0N.getData().g();
        abstractC2200e0Q.getData().g();
        abstractC2200e0Q.getData().g();
        w4.k.f82934a.G();
        interfaceC3901q.Y(135150476);
        interfaceC3901q.R();
        m.Companion companion = o4.m.INSTANCE;
        abstractC2194c0N.getData().g();
        abstractC2200e0Q.getData().g();
        InterfaceC2215j0 interfaceC2215j0E = e(g2Var, abstractC2194c0N, abstractC2200e0Q, str, interfaceC3901q, i13 | (i14 & 7168));
        m.Companion companion2 = o4.m.INSTANCE;
        boolean zB = interfaceC3901q.b(z14);
        if ((((i11 & 7168) ^ 3072) <= 2048 || !interfaceC3901q.X(aVar2)) && (i11 & 3072) != 2048) {
            z11 = false;
        }
        boolean z15 = zB | z11;
        Object objE5 = interfaceC3901q.E();
        if (z15 || objE5 == InterfaceC3901q.INSTANCE.a()) {
            objE5 = new k(z14, aVar2);
            interfaceC3901q.w(objE5);
        }
        o4.m mVarX = companion2.x(c3.c(companion2, (z30.l) objE5)).x(new C2254y(g2Var, aVar4, aVarR, aVar3, abstractC2194c0N, abstractC2200e0Q, aVar2, interfaceC2215j0E)).x(companion);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVarX;
    }

    public static final AbstractC2194c0 h(h0<l6.s> h0Var, e.b bVar, boolean z11, z30.l<? super Integer, Integer> lVar) {
        return j(h0Var, L(bVar), z11, new m(lVar));
    }

    public static /* synthetic */ AbstractC2194c0 i(h0 h0Var, e.b bVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            bVar = o4.e.INSTANCE.j();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = l.f33627b;
        }
        return h(h0Var, bVar, z11, lVar);
    }

    public static final AbstractC2194c0 j(h0<l6.s> h0Var, o4.e eVar, boolean z11, z30.l<? super l6.s, l6.s> lVar) {
        return new C2197d0(new TransitionData(null, null, new ChangeSize(eVar, lVar, h0Var, z11), null, null, false, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null));
    }

    public static /* synthetic */ AbstractC2194c0 k(h0 h0Var, o4.e eVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            eVar = o4.e.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = n.f33629b;
        }
        return j(h0Var, eVar, z11, lVar);
    }

    public static final AbstractC2194c0 l(h0<l6.s> h0Var, e.c cVar, boolean z11, z30.l<? super Integer, Integer> lVar) {
        return j(h0Var, M(cVar), z11, new p(lVar));
    }

    public static /* synthetic */ AbstractC2194c0 m(h0 h0Var, e.c cVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            cVar = o4.e.INSTANCE.a();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = o.f33630b;
        }
        return l(h0Var, cVar, z11, lVar);
    }

    public static final AbstractC2194c0 n(h0<Float> h0Var, float f11) {
        return new C2197d0(new TransitionData(new Fade(f11, h0Var), null, null, null, null, false, null, R.styleable.AppCompatTheme_windowNoTitle, null));
    }

    public static /* synthetic */ AbstractC2194c0 o(h0 h0Var, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        return n(h0Var, f11);
    }

    public static final AbstractC2200e0 p(h0<Float> h0Var, float f11) {
        return new C2203f0(new TransitionData(new Fade(f11, h0Var), null, null, null, null, false, null, R.styleable.AppCompatTheme_windowNoTitle, null));
    }

    public static /* synthetic */ AbstractC2200e0 q(h0 h0Var, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        return p(h0Var, f11);
    }

    public static final AbstractC2194c0 r(h0<Float> h0Var, float f11, long j11) {
        return new C2197d0(new TransitionData(null, null, null, new Scale(f11, j11, h0Var, null), null, false, null, R.styleable.AppCompatTheme_windowActionModeOverlay, null));
    }

    public static /* synthetic */ AbstractC2194c0 s(h0 h0Var, float f11, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            j11 = m4.INSTANCE.a();
        }
        return r(h0Var, f11, j11);
    }

    public static final AbstractC2200e0 t(h0<Float> h0Var, float f11, long j11) {
        return new C2203f0(new TransitionData(null, null, null, new Scale(f11, j11, h0Var, null), null, false, null, R.styleable.AppCompatTheme_windowActionModeOverlay, null));
    }

    public static /* synthetic */ AbstractC2200e0 u(h0 h0Var, float f11, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, null, 5, null);
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            j11 = m4.INSTANCE.a();
        }
        return t(h0Var, f11, j11);
    }

    public static final AbstractC2200e0 v(h0<l6.s> h0Var, e.b bVar, boolean z11, z30.l<? super Integer, Integer> lVar) {
        return x(h0Var, L(bVar), z11, new r(lVar));
    }

    public static /* synthetic */ AbstractC2200e0 w(h0 h0Var, e.b bVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            bVar = o4.e.INSTANCE.j();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = q.f33632b;
        }
        return v(h0Var, bVar, z11, lVar);
    }

    public static final AbstractC2200e0 x(h0<l6.s> h0Var, o4.e eVar, boolean z11, z30.l<? super l6.s, l6.s> lVar) {
        return new C2203f0(new TransitionData(null, null, new ChangeSize(eVar, lVar, h0Var, z11), null, null, false, null, R.styleable.AppCompatTheme_windowFixedWidthMinor, null));
    }

    public static /* synthetic */ AbstractC2200e0 y(h0 h0Var, o4.e eVar, boolean z11, z30.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            eVar = o4.e.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            lVar = s.f33634b;
        }
        return x(h0Var, eVar, z11, lVar);
    }

    public static final AbstractC2200e0 z(h0<l6.s> h0Var, e.c cVar, boolean z11, z30.l<? super Integer, Integer> lVar) {
        return x(h0Var, M(cVar), z11, new u(lVar));
    }
}
