package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.g2;
import i2.r2;
import kotlin.AbstractC2444s1;
import kotlin.C2415l0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3856j3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import l6.s;
import n5.g;
import o4.m;
import t2.i0;
import t2.t3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: h2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aS\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aW\u0010\u0011\u001a\u00020\f*\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aW\u0010\u0014\u001a\u00020\f*\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ac\u0010\u0019\u001a\u00020\f\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0089\u0001\u0010 \u001a\u00020\f\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00000\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b \u0010!\u001a;\u0010#\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\"\u001a\u00028\u0000H\u0003¢\u0006\u0004\b#\u0010$\"\u001e\u0010'\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u001c0\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*²\u0006\u001e\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00000\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "visible", "Lo4/m;", "modifier", "Lh2/c0;", "enter", "Lh2/e0;", "exit", "", "label", "Lkotlin/Function1;", "Lh2/m;", "Ll30/j0;", "content", "f", "(ZLo4/m;Lh2/c0;Lh2/e0;Ljava/lang/String;Lz30/q;Lz3/q;II)V", "Lt2/t3;", "e", "(Lt2/t3;ZLo4/m;Lh2/c0;Lh2/e0;Ljava/lang/String;Lz30/q;Lz3/q;II)V", "Lt2/i0;", "d", "(Lt2/i0;ZLo4/m;Lh2/c0;Lh2/e0;Ljava/lang/String;Lz30/q;Lz3/q;II)V", "T", "Li2/g2;", "transition", "g", "(Li2/g2;Lz30/l;Lo4/m;Lh2/c0;Lh2/e0;Lz30/q;Lz3/q;I)V", "Lkotlin/Function2;", "Lh2/x;", "shouldDisposeBlock", "Lh2/o0;", "onLookaheadMeasured", "a", "(Li2/g2;Lz30/l;Lo4/m;Lh2/c0;Lh2/e0;Lz30/p;Lh2/o0;Lz30/q;Lz3/q;II)V", "targetState", "k", "(Li2/g2;Lz30/l;Ljava/lang/Object;Lz3/q;I)Lh2/x;", "j", "(Li2/g2;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2220l {

    /* JADX INFO: renamed from: h2.l$a */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "a", "(Ll5/x0;Ll5/u0;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements q<InterfaceC2461x0, InterfaceC2451u0, l6.c, InterfaceC2458w0> {

        /* JADX INFO: renamed from: h2.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0472a extends u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC2444s1 f33862b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0472a(AbstractC2444s1 abstractC2444s1) {
                super(1);
                this.f33862b = abstractC2444s1;
            }

            public final void a(AbstractC2444s1.a aVar) {
                AbstractC2444s1.a.C(aVar, this.f33862b, 0, 0, 0.0f, 4, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        a(InterfaceC2230o0 interfaceC2230o0) {
            super(3);
        }

        public final InterfaceC2458w0 a(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
            AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
            if (!interfaceC2461x0.C0()) {
                return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C0472a(abstractC2444s1N0), 4, null);
            }
            s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32));
            throw null;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ InterfaceC2458w0 invoke(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
            return a(interfaceC2461x0, interfaceC2451u0, cVar.getValue());
        }
    }

    /* JADX INFO: renamed from: h2.l$b */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<T> f33863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T, Boolean> f33864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f33865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33866e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33867f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p<EnumC2252x, EnumC2252x, Boolean> f33868g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f33869h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33870i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f33871j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(g2<T> g2Var, l<? super T, Boolean> lVar, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, p<? super EnumC2252x, ? super EnumC2252x, Boolean> pVar, InterfaceC2230o0 interfaceC2230o0, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f33863b = g2Var;
            this.f33864c = lVar;
            this.f33865d = mVar;
            this.f33866e = abstractC2194c0;
            this.f33867f = abstractC2200e0;
            this.f33868g = pVar;
            this.f33869h = qVar;
            this.f33870i = i11;
            this.f33871j = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2220l.a(this.f33863b, this.f33864c, this.f33865d, this.f33866e, this.f33867f, this.f33868g, null, this.f33869h, interfaceC3901q, C3905q3.a(this.f33870i | 1), this.f33871j);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.l$c */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", l = {736}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz3/j3;", "", "Ll30/j0;", "<anonymous>", "(Lz3/j3;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<InterfaceC3856j3<Boolean>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f33872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f33873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g2<EnumC2252x> f33874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<p<EnumC2252x, EnumC2252x, Boolean>> f33875d;

        /* JADX INFO: renamed from: h2.l$c$a */
        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
        static final class a extends u implements z30.a<Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2<EnumC2252x> f33876b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g2<EnumC2252x> g2Var) {
                super(0);
                this.f33876b = g2Var;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(C2220l.j(this.f33876b));
            }
        }

        /* JADX INFO: renamed from: h2.l$c$b */
        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3856j3<Boolean> f33877a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g2<EnumC2252x> f33878b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<p<EnumC2252x, EnumC2252x, Boolean>> f33879c;

            /* JADX WARN: Multi-variable type inference failed */
            b(InterfaceC3856j3<Boolean> interfaceC3856j3, g2<EnumC2252x> g2Var, InterfaceC3928t5<? extends p<? super EnumC2252x, ? super EnumC2252x, Boolean>> interfaceC3928t5) {
                this.f33877a = interfaceC3856j3;
                this.f33878b = g2Var;
                this.f33879c = interfaceC3928t5;
            }

            public final Object c(boolean z11, Continuation<? super j0> continuation) {
                this.f33877a.setValue(kotlin.coroutines.jvm.internal.b.a(z11 ? ((Boolean) C2220l.b(this.f33879c).invoke(this.f33878b.p(), this.f33878b.x())).booleanValue() : false));
                return j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(g2<EnumC2252x> g2Var, InterfaceC3928t5<? extends p<? super EnumC2252x, ? super EnumC2252x, Boolean>> interfaceC3928t5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f33874c = g2Var;
            this.f33875d = interfaceC3928t5;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3856j3<Boolean> interfaceC3856j3, Continuation<? super j0> continuation) {
            return ((c) create(interfaceC3856j3, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f33874c, this.f33875d, continuation);
            cVar.f33873b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f33872a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3856j3 interfaceC3856j3 = (InterfaceC3856j3) this.f33873b;
                i70.g gVarQ = C3837g5.q(new a(this.f33874c));
                b bVar = new b(interfaceC3856j3, this.f33874c, this.f33875d);
                this.f33872a = 1;
                if (gVarQ.collect(bVar, this) == objF) {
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

    /* JADX INFO: renamed from: h2.l$d */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements l<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f33880b = new d();

        d() {
            super(1);
        }

        public final Boolean a(boolean z11) {
            return Boolean.valueOf(z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: h2.l$e */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f33881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f33882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f33885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f33886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f33887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33888i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(boolean z11, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, String str, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f33881b = z11;
            this.f33882c = mVar;
            this.f33883d = abstractC2194c0;
            this.f33884e = abstractC2200e0;
            this.f33885f = str;
            this.f33886g = qVar;
            this.f33887h = i11;
            this.f33888i = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2220l.f(this.f33881b, this.f33882c, this.f33883d, this.f33884e, this.f33885f, this.f33886g, interfaceC3901q, C3905q3.a(this.f33887h | 1), this.f33888i);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.l$f */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends u implements l<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f33889b = new f();

        f() {
            super(1);
        }

        public final Boolean a(boolean z11) {
            return Boolean.valueOf(z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: h2.l$g */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t3 f33890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f33891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f33892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f33895g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f33896h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33897i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f33898j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(t3 t3Var, boolean z11, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, String str, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f33890b = t3Var;
            this.f33891c = z11;
            this.f33892d = mVar;
            this.f33893e = abstractC2194c0;
            this.f33894f = abstractC2200e0;
            this.f33895g = str;
            this.f33896h = qVar;
            this.f33897i = i11;
            this.f33898j = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2220l.e(this.f33890b, this.f33891c, this.f33892d, this.f33893e, this.f33894f, this.f33895g, this.f33896h, interfaceC3901q, C3905q3.a(this.f33897i | 1), this.f33898j);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.l$h */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class h extends u implements l<Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f33899b = new h();

        h() {
            super(1);
        }

        public final Boolean a(boolean z11) {
            return Boolean.valueOf(z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: h2.l$i */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0 f33900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f33901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f33902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33903e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33904f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f33905g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f33906h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f33907i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f33908j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(i0 i0Var, boolean z11, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, String str, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f33900b = i0Var;
            this.f33901c = z11;
            this.f33902d = mVar;
            this.f33903e = abstractC2194c0;
            this.f33904f = abstractC2200e0;
            this.f33905g = str;
            this.f33906h = qVar;
            this.f33907i = i11;
            this.f33908j = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2220l.d(this.f33900b, this.f33901c, this.f33902d, this.f33903e, this.f33904f, this.f33905g, this.f33906h, interfaceC3901q, C3905q3.a(this.f33907i | 1), this.f33908j);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.l$j */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "a", "(Ll5/x0;Ll5/u0;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
    static final class j extends u implements q<InterfaceC2461x0, InterfaceC2451u0, l6.c, InterfaceC2458w0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<T, Boolean> f33909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g2<T> f33910c;

        /* JADX INFO: renamed from: h2.l$j$a */
        /* JADX INFO: compiled from: AnimatedVisibility.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC2444s1 f33911b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(AbstractC2444s1 abstractC2444s1) {
                super(1);
                this.f33911b = abstractC2444s1;
            }

            public final void a(AbstractC2444s1.a aVar) {
                AbstractC2444s1.a.C(aVar, this.f33911b, 0, 0, 0.0f, 4, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(l<? super T, Boolean> lVar, g2<T> g2Var) {
            super(3);
            this.f33909b = lVar;
            this.f33910c = g2Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final InterfaceC2458w0 a(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
            long jC;
            AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
            if (!interfaceC2461x0.C0() || this.f33909b.invoke((T) this.f33910c.x()).booleanValue()) {
                jC = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
            } else {
                jC = s.INSTANCE.a();
            }
            return InterfaceC2461x0.U1(interfaceC2461x0, (int) (jC >> 32), (int) (jC & 4294967295L), null, new a(abstractC2444s1N0), 4, null);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ InterfaceC2458w0 invoke(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
            return a(interfaceC2461x0, interfaceC2451u0, cVar.getValue());
        }
    }

    /* JADX INFO: renamed from: h2.l$k */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lh2/x;", "current", "target", "", "a", "(Lh2/x;Lh2/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class k extends u implements p<EnumC2252x, EnumC2252x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f33912b = new k();

        k() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(EnumC2252x enumC2252x, EnumC2252x enumC2252x2) {
            return Boolean.valueOf(enumC2252x == enumC2252x2 && enumC2252x2 == EnumC2252x.PostExit);
        }
    }

    /* JADX INFO: renamed from: h2.l$l, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0473l extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<T> f33913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T, Boolean> f33914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m f33915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC2194c0 f33916e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractC2200e0 f33917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f33918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f33919h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0473l(g2<T> g2Var, l<? super T, Boolean> lVar, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11) {
            super(2);
            this.f33913b = g2Var;
            this.f33914c = lVar;
            this.f33915d = mVar;
            this.f33916e = abstractC2194c0;
            this.f33917f = abstractC2200e0;
            this.f33918g = qVar;
            this.f33919h = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2220l.g(this.f33913b, this.f33914c, this.f33915d, this.f33916e, this.f33917f, this.f33918g, interfaceC3901q, C3905q3.a(this.f33919h | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final <T> void a(g2<T> g2Var, l<? super T, Boolean> lVar, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, p<? super EnumC2252x, ? super EnumC2252x, Boolean> pVar, InterfaceC2230o0 interfaceC2230o0, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC2230o0 interfaceC2230o02;
        int i14;
        m mVarA;
        InterfaceC2230o0 interfaceC2230o03 = interfaceC2230o0;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1912839215);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(g2Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(abstractC2194c0) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(abstractC2200e0) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        int i15 = i12 & 64;
        int i16 = 1572864;
        if (i15 != 0) {
            i13 |= i16;
        } else if ((1572864 & i11) == 0) {
            i16 = (i11 & 2097152) == 0 ? interfaceC3901qJ.X(interfaceC2230o03) : interfaceC3901qJ.G(interfaceC2230o03) ? 1048576 : 524288;
            i13 |= i16;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 8388608 : 4194304;
        }
        int i17 = i13;
        boolean z11 = true;
        if (interfaceC3901qJ.q((4793491 & i17) != 4793490, i17 & 1)) {
            if (i15 != 0) {
                interfaceC2230o03 = null;
            }
            if (C3804c0.m()) {
                C3804c0.q(1912839215, i17, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:715)");
            }
            if (lVar.invoke(g2Var.x()).booleanValue() || lVar.invoke(g2Var.p()).booleanValue() || g2Var.C() || g2Var.q()) {
                interfaceC3901qJ.Y(-232413539);
                int i18 = i17 & 14;
                int i19 = i18 | 48;
                int i21 = i19 & 14;
                boolean z12 = ((i21 ^ 6) > 4 && interfaceC3901qJ.X(g2Var)) || (i19 & 6) == 4;
                Object objE = interfaceC3901qJ.E();
                if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = g2Var.p();
                    interfaceC3901qJ.w(objE);
                }
                if (g2Var.C()) {
                    objE = g2Var.p();
                }
                interfaceC3901qJ.Y(1844425648);
                InterfaceC2230o0 interfaceC2230o04 = interfaceC2230o03;
                if (C3804c0.m()) {
                    i14 = i18;
                    C3804c0.q(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                } else {
                    i14 = i18;
                }
                int i22 = i17 & R.styleable.AppCompatTheme_windowNoTitle;
                EnumC2252x enumC2252xK = k(g2Var, lVar, objE, interfaceC3901qJ, i22);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901qJ.R();
                T tX = g2Var.x();
                interfaceC3901qJ.Y(1844425648);
                if (C3804c0.m()) {
                    C3804c0.q(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
                }
                EnumC2252x enumC2252xK2 = k(g2Var, lVar, tX, interfaceC3901qJ, i22);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901qJ.R();
                int i23 = i14;
                interfaceC2230o02 = interfaceC2230o04;
                g2 g2VarP = r2.p(g2Var, enumC2252xK, enumC2252xK2, "EnterExitTransition", interfaceC3901qJ, i21 | 3072);
                InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(pVar, interfaceC3901qJ, (i17 >> 15) & 14);
                Boolean boolInvoke = pVar.invoke(g2VarP.p(), g2VarP.x());
                boolean zX = interfaceC3901qJ.X(g2VarP) | interfaceC3901qJ.X(interfaceC3928t5P);
                Object objE2 = interfaceC3901qJ.E();
                if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new c(g2VarP, interfaceC3928t5P, null);
                    interfaceC3901qJ.w(objE2);
                }
                InterfaceC3928t5 interfaceC3928t5M = C3837g5.m(boolInvoke, (p) objE2, interfaceC3901qJ, 0);
                if (j(g2VarP) && c(interfaceC3928t5M)) {
                    interfaceC3901qJ.Y(-272333293);
                    interfaceC3901qJ.R();
                    interfaceC3901q2 = interfaceC3901qJ;
                } else {
                    interfaceC3901qJ.Y(-231383533);
                    boolean z13 = i23 == 4;
                    Object objE3 = interfaceC3901qJ.E();
                    if (z13 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = new C2226n(g2VarP);
                        interfaceC3901qJ.w(objE3);
                    }
                    C2226n c2226n = (C2226n) objE3;
                    int i24 = i17 >> 6;
                    m mVarG = C2188a0.g(g2VarP, abstractC2194c0, abstractC2200e0, null, "Built-in", interfaceC3901qJ, (i24 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 24576 | (i24 & 896), 4);
                    interfaceC3901q2 = interfaceC3901qJ;
                    if (interfaceC2230o02 != null) {
                        interfaceC3901q2.Y(-230964196);
                        m.Companion companion = m.INSTANCE;
                        if ((3670016 & i17) != 1048576 && ((i17 & 2097152) == 0 || !interfaceC3901q2.G(interfaceC2230o02))) {
                            z11 = false;
                        }
                        Object objE4 = interfaceC3901q2.E();
                        if (z11 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                            objE4 = new a(interfaceC2230o02);
                            interfaceC3901q2.w(objE4);
                        }
                        mVarA = C2415l0.a(companion, (q) objE4);
                        interfaceC3901q2.R();
                    } else {
                        interfaceC3901q2.Y(-7432681);
                        interfaceC3901q2.R();
                        mVarA = m.INSTANCE;
                    }
                    m mVarX = mVar.x(mVarG.x(mVarA));
                    Object objE5 = interfaceC3901q2.E();
                    if (objE5 == InterfaceC3901q.INSTANCE.a()) {
                        objE5 = new C2217k(c2226n);
                        interfaceC3901q2.w(objE5);
                    }
                    C2217k c2217k = (C2217k) objE5;
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                    m mVarE = o4.k.e(interfaceC3901q2, mVarX);
                    g.Companion companion2 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB = companion2.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC, c2217k, companion2.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                    C3970z5.g(interfaceC3901qC, companion2.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                    qVar.invoke(c2226n, interfaceC3901q2, Integer.valueOf((i17 >> 18) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                    interfaceC3901q2.y();
                    interfaceC3901q2.R();
                }
                interfaceC3901q2.R();
            } else {
                interfaceC3901qJ.Y(-272333293);
                interfaceC3901qJ.R();
                interfaceC2230o02 = interfaceC2230o03;
                interfaceC3901q2 = interfaceC3901qJ;
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            interfaceC2230o02 = interfaceC2230o03;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new b(g2Var, lVar, mVar, abstractC2194c0, abstractC2200e0, pVar, interfaceC2230o02, qVar, i11, i12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p<EnumC2252x, EnumC2252x, Boolean> b(InterfaceC3928t5<? extends p<? super EnumC2252x, ? super EnumC2252x, Boolean>> interfaceC3928t5) {
        return (p) interfaceC3928t5.getValue();
    }

    private static final boolean c(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(t2.i0 r23, boolean r24, o4.m r25, kotlin.AbstractC2194c0 r26, kotlin.AbstractC2200e0 r27, java.lang.String r28, z30.q<? super kotlin.InterfaceC2223m, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, kotlin.InterfaceC3901q r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2220l.d(t2.i0, boolean, o4.m, h2.c0, h2.e0, java.lang.String, z30.q, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(t2.t3 r23, boolean r24, o4.m r25, kotlin.AbstractC2194c0 r26, kotlin.AbstractC2200e0 r27, java.lang.String r28, z30.q<? super kotlin.InterfaceC2223m, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, kotlin.InterfaceC3901q r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2220l.e(t2.t3, boolean, o4.m, h2.c0, h2.e0, java.lang.String, z30.q, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(boolean r23, o4.m r24, kotlin.AbstractC2194c0 r25, kotlin.AbstractC2200e0 r26, java.lang.String r27, z30.q<? super kotlin.InterfaceC2223m, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, kotlin.InterfaceC3901q r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2220l.f(boolean, o4.m, h2.c0, h2.e0, java.lang.String, z30.q, z3.q, int, int):void");
    }

    public static final <T> void g(g2<T> g2Var, l<? super T, Boolean> lVar, m mVar, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, q<? super InterfaceC2223m, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        AbstractC2200e0 abstractC2200e02;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1706321816);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(abstractC2194c0) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            abstractC2200e02 = abstractC2200e0;
            i12 |= interfaceC3901qJ.X(abstractC2200e02) ? 16384 : 8192;
        } else {
            abstractC2200e02 = abstractC2200e0;
        }
        if ((i11 & 196608) == 0) {
            i12 |= interfaceC3901qJ.G(qVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1706321816, i12, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:677)");
            }
            int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            int i14 = i12 & 14;
            boolean z11 = (i13 == 32) | (i14 == 4);
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new j(lVar, g2Var);
                interfaceC3901qJ.w(objE);
            }
            m mVarA = C2415l0.a(mVar, (q) objE);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = k.f33912b;
                interfaceC3901qJ.w(objE2);
            }
            a(g2Var, lVar, mVarA, abstractC2194c0, abstractC2200e02, (p) objE2, null, qVar, interfaceC3901qJ, i13 | 196608 | i14 | (i12 & 7168) | (57344 & i12) | ((i12 << 6) & 29360128), 64);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new C0473l(g2Var, lVar, mVar, abstractC2194c0, abstractC2200e0, qVar, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(g2<EnumC2252x> g2Var) {
        EnumC2252x enumC2252xP = g2Var.p();
        EnumC2252x enumC2252x = EnumC2252x.PostExit;
        return enumC2252xP == enumC2252x && g2Var.x() == enumC2252x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> EnumC2252x k(g2<T> g2Var, l<? super T, Boolean> lVar, T t11, InterfaceC3901q interfaceC3901q, int i11) {
        EnumC2252x enumC2252x;
        if (C3804c0.m()) {
            C3804c0.q(361571134, i11, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:833)");
        }
        interfaceC3901q.I(-422486745, g2Var);
        if (g2Var.C()) {
            interfaceC3901q.Y(-212166497);
            interfaceC3901q.R();
            enumC2252x = lVar.invoke(t11).booleanValue() ? EnumC2252x.Visible : lVar.invoke(g2Var.p()).booleanValue() ? EnumC2252x.PostExit : EnumC2252x.PreEnter;
        } else {
            interfaceC3901q.Y(-211892364);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            if (lVar.invoke(g2Var.p()).booleanValue()) {
                interfaceC3848i2.setValue(Boolean.TRUE);
            }
            enumC2252x = lVar.invoke(t11).booleanValue() ? EnumC2252x.Visible : ((Boolean) interfaceC3848i2.getValue()).booleanValue() ? EnumC2252x.PostExit : EnumC2252x.PreEnter;
            interfaceC3901q.R();
        }
        interfaceC3901q.V();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return enumC2252x;
    }
}
