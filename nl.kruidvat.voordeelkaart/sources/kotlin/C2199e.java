package kotlin;

import com.adyen.threeds2.R;
import i2.c4;
import i2.g2;
import i2.h0;
import i2.m1;
import kotlin.AbstractC2444s1;
import kotlin.C2214j;
import kotlin.C2415l0;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3905q3;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l4.SnapshotStateList;
import o4.e;
import o4.m;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: h2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0089\u0001\u0010\u0012\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\u00142 \b\u0002\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00170\u000e¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001c\u0010\u001f\u001a\u00020\u0006*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086\u0004¢\u0006\u0004\b\u001f\u0010 \u001a\u0081\u0001\u0010\"\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\"\u0010#\"\u0014\u0010%\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$¨\u0006&"}, d2 = {m20.a.f49005b, "targetState", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Lh2/i;", "Lh2/v;", "transitionSpec", "Lo4/e;", "contentAlignment", "", "label", "", "contentKey", "Lkotlin/Function2;", "Lh2/g;", "Ll30/j0;", "content", "b", "(Ljava/lang/Object;Lo4/m;Lz30/l;Lo4/e;Ljava/lang/String;Lz30/l;Lz30/r;Lz3/q;II)V", "", "clip", "Ll6/s;", "Li2/h0;", "sizeAnimationSpec", "Lh2/j1;", "c", "(ZLz30/p;)Lh2/j1;", "Lh2/c0;", "Lh2/e0;", "exit", "f", "(Lh2/c0;Lh2/e0;)Lh2/v;", "Li2/g2;", "a", "(Li2/g2;Lo4/m;Lz30/l;Lo4/e;Lz30/l;Lz30/r;Lz3/q;II)V", "J", "UnspecifiedSize", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2199e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f33719a;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: h2.e$a */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {m20.a.f49005b, "Lh2/i;", "Lh2/v;", "a", "(Lh2/i;)Lh2/v;"}, k = 3, mv = {2, 0, 0})
    static final class a<S> extends u implements l<InterfaceC2211i<S>, C2248v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33720b = new a();

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2248v invoke(InterfaceC2211i<S> interfaceC2211i) {
            return C2199e.f(C2188a0.o(i2.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(C2188a0.s(i2.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), C2188a0.q(i2.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: renamed from: h2.e$c */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f33722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f33723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<InterfaceC2211i<S>, C2248v> f33724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f33725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f33726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<S, Object> f33727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2205g, S, InterfaceC3901q, Integer, j0> f33728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33729i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f33730j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(S s11, m mVar, l<? super InterfaceC2211i<S>, C2248v> lVar, e eVar, String str, l<? super S, ? extends Object> lVar2, r<? super InterfaceC2205g, ? super S, ? super InterfaceC3901q, ? super Integer, j0> rVar, int i11, int i12) {
            super(2);
            this.f33722b = s11;
            this.f33723c = mVar;
            this.f33724d = lVar;
            this.f33725e = eVar;
            this.f33726f = str;
            this.f33727g = lVar2;
            this.f33728h = rVar;
            this.f33729i = i11;
            this.f33730j = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2199e.b(this.f33722b, this.f33723c, this.f33724d, this.f33725e, this.f33726f, this.f33727g, this.f33728h, interfaceC3901q, C3905q3.a(this.f33729i | 1), this.f33730j);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: h2.e$d */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {m20.a.f49005b, "Lh2/i;", "Lh2/v;", "a", "(Lh2/i;)Lh2/v;"}, k = 3, mv = {2, 0, 0})
    static final class d<S> extends u implements l<InterfaceC2211i<S>, C2248v> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f33731b = new d();

        d() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2248v invoke(InterfaceC2211i<S> interfaceC2211i) {
            return C2199e.f(C2188a0.o(i2.l.l(220, 90, null, 4, null), 0.0f, 2, null).c(C2188a0.s(i2.l.l(220, 90, null, 4, null), 0.92f, 0L, 4, null)), C2188a0.q(i2.l.l(90, 0, null, 6, null), 0.0f, 2, null));
        }
    }

    /* JADX INFO: renamed from: h2.e$f */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<S> f33733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f33734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<InterfaceC2211i<S>, C2248v> f33735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<S> f33737f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2205g, S, InterfaceC3901q, Integer, j0> f33738g;

        /* JADX INFO: renamed from: h2.e$f$a */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "a", "(Ll5/x0;Ll5/u0;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
        static final class a extends u implements q<InterfaceC2461x0, InterfaceC2451u0, l6.c, InterfaceC2458w0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2248v f33739b;

            /* JADX INFO: renamed from: h2.e$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnimatedContent.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0467a extends u implements l<AbstractC2444s1.a, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ AbstractC2444s1 f33740b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ C2248v f33741c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0467a(AbstractC2444s1 abstractC2444s1, C2248v c2248v) {
                    super(1);
                    this.f33740b = abstractC2444s1;
                    this.f33741c = c2248v;
                }

                public final void a(AbstractC2444s1.a aVar) {
                    aVar.v(this.f33740b, 0, 0, this.f33741c.d());
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                    a(aVar);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2248v c2248v) {
                super(3);
                this.f33739b = c2248v;
            }

            public final InterfaceC2458w0 a(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
                AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
                return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C0467a(abstractC2444s1N0, this.f33739b), 4, null);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ InterfaceC2458w0 invoke(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
                return a(interfaceC2461x0, interfaceC2451u0, cVar.getValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [S] */
        /* JADX INFO: renamed from: h2.e$f$b */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {m20.a.f49005b, "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class b<S> extends u implements l<S, Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S f33742b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(S s11) {
                super(1);
                this.f33742b = s11;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(S s11) {
                return Boolean.valueOf(s.e(s11, this.f33742b));
            }
        }

        /* JADX INFO: renamed from: h2.e$f$c */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lh2/x;", "currentState", "targetState", "", "a", "(Lh2/x;Lh2/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class c extends u implements p<EnumC2252x, EnumC2252x, Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC2200e0 f33743b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AbstractC2200e0 abstractC2200e0) {
                super(2);
                this.f33743b = abstractC2200e0;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(EnumC2252x enumC2252x, EnumC2252x enumC2252x2) {
                EnumC2252x enumC2252x3 = EnumC2252x.PostExit;
                return Boolean.valueOf(enumC2252x == enumC2252x3 && enumC2252x2 == enumC2252x3 && !this.f33743b.getData().getHold());
            }
        }

        /* JADX INFO: renamed from: h2.e$f$d */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh2/m;", "Ll30/j0;", "a", "(Lh2/m;Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
        static final class d extends u implements q<InterfaceC2223m, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<S> f33744b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ S f33745c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C2214j<S> f33746d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r<InterfaceC2205g, S, InterfaceC3901q, Integer, j0> f33747e;

            /* JADX INFO: renamed from: h2.e$f$d$a */
            /* JADX INFO: compiled from: AnimatedContent.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
            static final class a extends u implements l<C3812d1, InterfaceC3805c1> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ SnapshotStateList<S> f33748b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ S f33749c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ C2214j<S> f33750d;

                /* JADX INFO: renamed from: h2.e$f$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Effects.kt */
                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"h2/e$f$d$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0468a implements InterfaceC3805c1 {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ SnapshotStateList f33751a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ Object f33752b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ C2214j f33753c;

                    public C0468a(SnapshotStateList snapshotStateList, Object obj, C2214j c2214j) {
                        this.f33751a = snapshotStateList;
                        this.f33752b = obj;
                        this.f33753c = c2214j;
                    }

                    @Override // kotlin.InterfaceC3805c1
                    public void d() {
                        this.f33751a.remove(this.f33752b);
                        this.f33753c.q().u(this.f33752b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(SnapshotStateList<S> snapshotStateList, S s11, C2214j<S> c2214j) {
                    super(1);
                    this.f33748b = snapshotStateList;
                    this.f33749c = s11;
                    this.f33750d = c2214j;
                }

                @Override // z30.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
                    return new C0468a(this.f33748b, this.f33749c, this.f33750d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            d(SnapshotStateList<S> snapshotStateList, S s11, C2214j<S> c2214j, r<? super InterfaceC2205g, ? super S, ? super InterfaceC3901q, ? super Integer, j0> rVar) {
                super(3);
                this.f33744b = snapshotStateList;
                this.f33745c = s11;
                this.f33746d = c2214j;
                this.f33747e = rVar;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v10 boolean
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
                */
            public final void a(kotlin.InterfaceC2223m r7, kotlin.InterfaceC3901q r8, int r9) {
                /*
                    r6 = this;
                    r0 = r9 & 6
                    if (r0 != 0) goto L17
                    r0 = r9 & 8
                    if (r0 != 0) goto Ld
                    boolean r0 = r8.X(r7)
                    goto L11
                Ld:
                    boolean r0 = r8.G(r7)
                L11:
                    if (r0 == 0) goto L15
                    r0 = 4
                    goto L16
                L15:
                    r0 = 2
                L16:
                    r9 = r9 | r0
                L17:
                    r0 = r9 & 19
                    r1 = 18
                    r2 = 0
                    if (r0 == r1) goto L20
                    r0 = 1
                    goto L21
                L20:
                    r0 = r2
                L21:
                    r1 = r9 & 1
                    boolean r0 = r8.q(r0, r1)
                    if (r0 == 0) goto Lb1
                    boolean r0 = kotlin.C3804c0.m()
                    if (r0 == 0) goto L38
                    r0 = -1
                    java.lang.String r1 = "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous>.<anonymous> (AnimatedContent.kt:854)"
                    r3 = -143346359(0xfffffffff774b549, float:-4.9632708E33)
                    kotlin.C3804c0.q(r3, r9, r0, r1)
                L38:
                    l4.u<S> r0 = r6.f33744b
                    boolean r0 = r8.X(r0)
                    S r1 = r6.f33745c
                    boolean r1 = r8.G(r1)
                    r0 = r0 | r1
                    h2.j<S> r1 = r6.f33746d
                    boolean r1 = r8.G(r1)
                    r0 = r0 | r1
                    l4.u<S> r1 = r6.f33744b
                    S r3 = r6.f33745c
                    h2.j<S> r4 = r6.f33746d
                    java.lang.Object r5 = r8.E()
                    if (r0 != 0) goto L60
                    z3.q$a r0 = kotlin.InterfaceC3901q.INSTANCE
                    java.lang.Object r0 = r0.a()
                    if (r5 != r0) goto L68
                L60:
                    h2.e$f$d$a r5 = new h2.e$f$d$a
                    r5.<init>(r1, r3, r4)
                    r8.w(r5)
                L68:
                    z30.l r5 = (z30.l) r5
                    r9 = r9 & 14
                    kotlin.C3833g1.c(r7, r5, r8, r9)
                    h2.j<S> r9 = r6.f33746d
                    f2.t0 r9 = r9.q()
                    S r0 = r6.f33745c
                    java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"
                    kotlin.jvm.internal.s.g(r7, r1)
                    r1 = r7
                    h2.n r1 = (kotlin.C2226n) r1
                    z3.i2 r1 = r1.b()
                    r9.x(r0, r1)
                    java.lang.Object r9 = r8.E()
                    z3.q$a r0 = kotlin.InterfaceC3901q.INSTANCE
                    java.lang.Object r0 = r0.a()
                    if (r9 != r0) goto L9a
                    h2.h r9 = new h2.h
                    r9.<init>(r7)
                    r8.w(r9)
                L9a:
                    h2.h r9 = (kotlin.C2208h) r9
                    z30.r<h2.g, S, z3.q, java.lang.Integer, l30.j0> r7 = r6.f33747e
                    S r0 = r6.f33745c
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                    r7.f(r9, r0, r8, r1)
                    boolean r7 = kotlin.C3804c0.m()
                    if (r7 == 0) goto Lb0
                    kotlin.C3804c0.p()
                Lb0:
                    return
                Lb1:
                    r8.N()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2199e.f.d.a(h2.m, z3.q, int):void");
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC2223m, interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(g2<S> g2Var, S s11, l<? super InterfaceC2211i<S>, C2248v> lVar, C2214j<S> c2214j, SnapshotStateList<S> snapshotStateList, r<? super InterfaceC2205g, ? super S, ? super InterfaceC3901q, ? super Integer, j0> rVar) {
            super(2);
            this.f33733b = g2Var;
            this.f33734c = s11;
            this.f33735d = lVar;
            this.f33736e = c2214j;
            this.f33737f = snapshotStateList;
            this.f33738g = rVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-23915175, i11, -1, "androidx.compose.animation.AnimatedContent.<anonymous>.<anonymous> (AnimatedContent.kt:818)");
            }
            l<InterfaceC2211i<S>, C2248v> lVar = this.f33735d;
            InterfaceC2211i interfaceC2211i = this.f33736e;
            C2248v c2248vE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (c2248vE == companion.a()) {
                c2248vE = lVar.invoke(interfaceC2211i);
                interfaceC3901q.w(c2248vE);
            }
            C2248v c2248v = (C2248v) c2248vE;
            boolean zB = interfaceC3901q.b(s.e(this.f33733b.v().c(), this.f33734c));
            g2<S> g2Var = this.f33733b;
            S s11 = this.f33734c;
            l<InterfaceC2211i<S>, C2248v> lVar2 = this.f33735d;
            InterfaceC2211i interfaceC2211i2 = this.f33736e;
            Object objE = interfaceC3901q.E();
            if (zB || objE == companion.a()) {
                objE = s.e(g2Var.v().c(), s11) ? AbstractC2200e0.INSTANCE.a() : lVar2.invoke(interfaceC2211i2).getInitialContentExit();
                interfaceC3901q.w(objE);
            }
            AbstractC2200e0 abstractC2200e0 = (AbstractC2200e0) objE;
            S s12 = this.f33734c;
            g2<S> g2Var2 = this.f33733b;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2214j.a(s.e(s12, g2Var2.x()));
                interfaceC3901q.w(objE2);
            }
            C2214j.a aVar = (C2214j.a) objE2;
            AbstractC2194c0 targetContentEnter = c2248v.getTargetContentEnter();
            m.Companion companion2 = m.INSTANCE;
            boolean zG = interfaceC3901q.G(c2248v);
            Object objE3 = interfaceC3901q.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new a(c2248v);
                interfaceC3901q.w(objE3);
            }
            m mVarA = C2415l0.a(companion2, (q) objE3);
            aVar.b(s.e(this.f33734c, this.f33733b.x()));
            m mVarX = mVarA.x(aVar);
            g2<S> g2Var3 = this.f33733b;
            boolean zG2 = interfaceC3901q.G(this.f33734c);
            S s13 = this.f33734c;
            Object objE4 = interfaceC3901q.E();
            if (zG2 || objE4 == companion.a()) {
                objE4 = new b(s13);
                interfaceC3901q.w(objE4);
            }
            l lVar3 = (l) objE4;
            boolean zX = interfaceC3901q.X(abstractC2200e0);
            Object objE5 = interfaceC3901q.E();
            if (zX || objE5 == companion.a()) {
                objE5 = new c(abstractC2200e0);
                interfaceC3901q.w(objE5);
            }
            C2220l.a(g2Var3, lVar3, mVarX, targetContentEnter, abstractC2200e0, (p) objE5, null, h4.m.e(-143346359, true, new d(this.f33737f, this.f33734c, this.f33736e, this.f33738g), interfaceC3901q, 54), interfaceC3901q, 12582912, 64);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.e$g */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<S> f33754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f33755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<InterfaceC2211i<S>, C2248v> f33756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f33757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<S, Object> f33758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ r<InterfaceC2205g, S, InterfaceC3901q, Integer, j0> f33759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f33760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33761i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(g2<S> g2Var, m mVar, l<? super InterfaceC2211i<S>, C2248v> lVar, e eVar, l<? super S, ? extends Object> lVar2, r<? super InterfaceC2205g, ? super S, ? super InterfaceC3901q, ? super Integer, j0> rVar, int i11, int i12) {
            super(2);
            this.f33754b = g2Var;
            this.f33755c = mVar;
            this.f33756d = lVar;
            this.f33757e = eVar;
            this.f33758f = lVar2;
            this.f33759g = rVar;
            this.f33760h = i11;
            this.f33761i = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2199e.a(this.f33754b, this.f33755c, this.f33756d, this.f33757e, this.f33758f, this.f33759g, interfaceC3901q, C3905q3.a(this.f33760h | 1), this.f33761i);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.e$h */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "<unused var>", "Li2/m1;", "a", "(JJ)Li2/m1;"}, k = 3, mv = {2, 0, 0})
    static final class h extends u implements p<l6.s, l6.s, m1<l6.s>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f33762b = new h();

        h() {
            super(2);
        }

        public final m1<l6.s> a(long j11, long j12) {
            return i2.l.j(0.0f, 400.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 1, null);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ m1<l6.s> invoke(l6.s sVar, l6.s sVar2) {
            return a(sVar.getPackedValue(), sVar2.getPackedValue());
        }
    }

    static {
        long j11 = Integer.MIN_VALUE;
        f33719a = l6.s.c((j11 & 4294967295L) | (j11 << 32));
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S> void a(i2.g2<S> r18, o4.m r19, z30.l<? super kotlin.InterfaceC2211i<S>, kotlin.C2248v> r20, o4.e r21, z30.l<? super S, ? extends java.lang.Object> r22, z30.r<? super kotlin.InterfaceC2205g, ? super S, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r23, kotlin.InterfaceC3901q r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2199e.a(i2.g2, o4.m, z30.l, o4.e, z30.l, z30.r, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S> void b(S r19, o4.m r20, z30.l<? super kotlin.InterfaceC2211i<S>, kotlin.C2248v> r21, o4.e r22, java.lang.String r23, z30.l<? super S, ? extends java.lang.Object> r24, z30.r<? super kotlin.InterfaceC2205g, ? super S, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r25, kotlin.InterfaceC3901q r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2199e.b(java.lang.Object, o4.m, z30.l, o4.e, java.lang.String, z30.l, z30.r, z3.q, int, int):void");
    }

    public static final InterfaceC2216j1 c(boolean z11, p<? super l6.s, ? super l6.s, ? extends h0<l6.s>> pVar) {
        return new C2219k1(z11, pVar);
    }

    public static /* synthetic */ InterfaceC2216j1 d(boolean z11, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            pVar = h.f33762b;
        }
        return c(z11, pVar);
    }

    public static final C2248v f(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0) {
        return new C2248v(abstractC2194c0, abstractC2200e0, 0.0f, null, 12, null);
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: h2.e$b */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", m20.a.f49005b, "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<S> extends u implements l<S, S> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f33721b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        public final S invoke(S s11) {
            return s11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: h2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", m20.a.f49005b, "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0466e<S> extends u implements l<S, S> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0466e f33732b = new C0466e();

        C0466e() {
            super(1);
        }

        @Override // z30.l
        public final S invoke(S s11) {
            return s11;
        }
    }
}
