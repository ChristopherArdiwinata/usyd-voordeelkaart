package kotlin;

import com.adyen.threeds2.R;
import f2.g1;
import f2.t0;
import i2.g2;
import i2.h0;
import i2.o3;
import i2.p;
import i2.r2;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2432p1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import l6.o;
import l6.s;
import l6.u;
import n5.z0;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: h2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u001d\u0019,B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00109\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R,\u0010@\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R*\u0010G\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010K\u001a\u00020H*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u00020H*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010\r\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u00106R\u0014\u0010P\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010OR\u0014\u0010Q\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010O¨\u0006S²\u0006\u000e\u0010R\u001a\u00020H8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lh2/j;", m20.a.f49005b, "Lh2/i;", "Li2/g2;", "transition", "Lo4/e;", "contentAlignment", "Ll6/u;", "layoutDirection", "<init>", "(Li2/g2;Lo4/e;Ll6/u;)V", "Ll6/s;", "fullSize", "currentSize", "Ll6/o;", "j", "(JJ)J", "Lh2/i$a;", "towards", "Li2/h0;", "animationSpec", "Lkotlin/Function1;", "", "initialOffset", "Lh2/c0;", "b", "(ILi2/h0;Lz30/l;)Lh2/c0;", "targetOffset", "Lh2/e0;", "a", "(ILi2/h0;Lz30/l;)Lh2/e0;", "Lh2/v;", "contentTransform", "Lo4/m;", "k", "(Lh2/v;Lz3/q;I)Lo4/m;", "Li2/g2;", "r", "()Li2/g2;", "Lo4/e;", "n", "()Lo4/e;", "v", "(Lo4/e;)V", "c", "Ll6/u;", "getLayoutDirection$animation", "()Ll6/u;", "w", "(Ll6/u;)V", "<set-?>", "d", "Lz3/i2;", "p", "()J", "x", "(J)V", "measuredSize", "Lf2/t0;", "Lz3/t5;", "e", "Lf2/t0;", "q", "()Lf2/t0;", "targetSizeMap", "f", "Lz3/t5;", "getAnimatedSize$animation", "()Lz3/t5;", "u", "(Lz3/t5;)V", "animatedSize", "", "s", "(I)Z", "isLeft", "t", "isRight", "o", "()Ljava/lang/Object;", "initialState", "targetState", "shouldAnimateSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2214j<S> implements InterfaceC2211i<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g2<S> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private o4.e contentAlignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 measuredSize = C3886n5.e(s.b(s.INSTANCE.a()), null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t0<S, InterfaceC3928t5<s>> targetSizeMap = g1.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3928t5<s> animatedSize;

    /* JADX INFO: renamed from: h2.j$b */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002BE\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR/\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lh2/j$b;", m20.a.f49005b, "Ln5/z0;", "Lh2/j$c;", "Li2/g2$a;", "Ll6/s;", "Li2/p;", "Li2/g2;", "sizeAnimation", "Lz3/t5;", "Lh2/j1;", "sizeTransform", "Lh2/j;", "scope", "<init>", "(Li2/g2$a;Lz3/t5;Lh2/j;)V", "c", "()Lh2/j$c;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "Ll30/j0;", "g", "(Lh2/j$c;)V", "d", "Li2/g2$a;", "getSizeAnimation", "()Li2/g2$a;", "e", "Lz3/t5;", "getSizeTransform", "()Lz3/t5;", "f", "Lh2/j;", "getScope", "()Lh2/j;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b<S> extends z0<c<S>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final g2<S>.a<s, p> sizeAnimation;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3928t5<InterfaceC2216j1> sizeTransform;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final C2214j<S> scope;

        /* JADX WARN: Multi-variable type inference failed */
        public b(g2<S>.a<s, p> aVar, InterfaceC3928t5<? extends InterfaceC2216j1> interfaceC3928t5, C2214j<S> c2214j) {
            this.sizeAnimation = aVar;
            this.sizeTransform = interfaceC3928t5;
            this.scope = c2214j;
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c<S> a() {
            return new c<>(this.sizeAnimation, this.sizeTransform, this.scope);
        }

        public boolean equals(Object other) {
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return kotlin.jvm.internal.s.e(bVar.sizeAnimation, this.sizeAnimation) && kotlin.jvm.internal.s.e(bVar.sizeTransform, this.sizeTransform);
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(c<S> node) {
            node.e3(this.sizeAnimation);
            node.f3(this.sizeTransform);
            node.d3(this.scope);
        }

        public int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            g2<S>.a<s, p> aVar = this.sizeAnimation;
            return ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.sizeTransform.hashCode();
        }
    }

    /* JADX INFO: renamed from: h2.j$c */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002BE\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR:\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\b\u0012\u0004\u0012\u00028\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lh2/j$c;", m20.a.f49005b, "Lh2/l0;", "Li2/g2$a;", "Ll6/s;", "Li2/p;", "Li2/g2;", "sizeAnimation", "Lz3/t5;", "Lh2/j1;", "sizeTransform", "Lh2/j;", "scope", "<init>", "(Li2/g2$a;Lz3/t5;Lh2/j;)V", "default", "c3", "(J)J", "Ll30/j0;", "K2", "()V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "q", "Li2/g2$a;", "getSizeAnimation", "()Li2/g2$a;", "e3", "(Li2/g2$a;)V", "r", "Lz3/t5;", "b3", "()Lz3/t5;", "f3", "(Lz3/t5;)V", "x", "Lh2/j;", "a3", "()Lh2/j;", "d3", "(Lh2/j;)V", "y", "J", "lastSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c<S> extends AbstractC2221l0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private g2<S>.a<s, p> sizeAnimation;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private InterfaceC3928t5<? extends InterfaceC2216j1> sizeTransform;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private C2214j<S> scope;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private long lastSize = C2199e.f33719a;

        /* JADX INFO: renamed from: h2.j$c$a */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f33834b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AbstractC2444s1 f33835c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f33836d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c<S> cVar, AbstractC2444s1 abstractC2444s1, long j11) {
                super(1);
                this.f33834b = cVar;
                this.f33835c = abstractC2444s1;
                this.f33836d = j11;
            }

            public final void a(AbstractC2444s1.a aVar) {
                AbstractC2444s1.a.G(aVar, this.f33835c, this.f33834b.a3().getContentAlignment().a(s.c((((long) this.f33835c.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) this.f33835c.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L)), this.f33836d, u.Ltr), 0.0f, 2, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: h2.j$c$b */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {m20.a.f49005b, "Li2/g2$b;", "Li2/h0;", "Ll6/s;", "a", "(Li2/g2$b;)Li2/h0;"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.jvm.internal.u implements l<g2.b<S>, h0<s>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f33837b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f33838c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c<S> cVar, long j11) {
                super(1);
                this.f33837b = cVar;
                this.f33838c = j11;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h0<s> invoke(g2.b<S> bVar) {
                long packedValue;
                h0<s> h0VarA;
                if (kotlin.jvm.internal.s.e(bVar.e(), this.f33837b.a3().e())) {
                    packedValue = this.f33837b.c3(this.f33838c);
                } else {
                    InterfaceC3928t5<s> interfaceC3928t5E = this.f33837b.a3().q().e(bVar.e());
                    packedValue = interfaceC3928t5E != null ? interfaceC3928t5E.getValue().getPackedValue() : s.INSTANCE.a();
                }
                InterfaceC3928t5<s> interfaceC3928t5E2 = this.f33837b.a3().q().e(bVar.c());
                long packedValue2 = interfaceC3928t5E2 != null ? interfaceC3928t5E2.getValue().getPackedValue() : s.INSTANCE.a();
                InterfaceC2216j1 value = this.f33837b.b3().getValue();
                return (value == null || (h0VarA = value.a(packedValue, packedValue2)) == null) ? i2.l.j(0.0f, 400.0f, null, 5, null) : h0VarA;
            }
        }

        /* JADX INFO: renamed from: h2.j$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {m20.a.f49005b, "it", "Ll6/s;", "a", "(Ljava/lang/Object;)J"}, k = 3, mv = {2, 0, 0})
        static final class C0470c extends kotlin.jvm.internal.u implements l<S, s> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c<S> f33839b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f33840c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0470c(c<S> cVar, long j11) {
                super(1);
                this.f33839b = cVar;
                this.f33840c = j11;
            }

            public final long a(S s11) {
                if (kotlin.jvm.internal.s.e(s11, this.f33839b.a3().e())) {
                    return this.f33839b.c3(this.f33840c);
                }
                InterfaceC3928t5<s> interfaceC3928t5E = this.f33839b.a3().q().e(s11);
                return interfaceC3928t5E != null ? interfaceC3928t5E.getValue().getPackedValue() : s.INSTANCE.a();
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ s invoke(Object obj) {
                return s.b(a(obj));
            }
        }

        public c(g2<S>.a<s, p> aVar, InterfaceC3928t5<? extends InterfaceC2216j1> interfaceC3928t5, C2214j<S> c2214j) {
            this.sizeAnimation = aVar;
            this.sizeTransform = interfaceC3928t5;
            this.scope = c2214j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long c3(long j11) {
            return s.e(this.lastSize, C2199e.f33719a) ? j11 : this.lastSize;
        }

        @Override // o4.m.c
        public void K2() {
            super.K2();
            this.lastSize = C2199e.f33719a;
        }

        public final C2214j<S> a3() {
            return this.scope;
        }

        public final InterfaceC3928t5<InterfaceC2216j1> b3() {
            return this.sizeTransform;
        }

        @Override // n5.e0
        public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
            long packedValue;
            AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
            if (interfaceC2461x0.C0()) {
                packedValue = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
            } else if (this.sizeAnimation == null) {
                packedValue = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
                this.lastSize = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
            } else {
                long jC = s.c((((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) << 32) | (((long) abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) & 4294967295L));
                g2<S>.a<s, p> aVar = this.sizeAnimation;
                kotlin.jvm.internal.s.f(aVar);
                InterfaceC3928t5<s> interfaceC3928t5A = aVar.a(new b(this, jC), new C0470c(this, jC));
                this.scope.u(interfaceC3928t5A);
                packedValue = interfaceC3928t5A.getValue().getPackedValue();
                this.lastSize = interfaceC3928t5A.getValue().getPackedValue();
            }
            return InterfaceC2461x0.U1(interfaceC2461x0, (int) (packedValue >> 32), (int) (packedValue & 4294967295L), null, new a(this, abstractC2444s1N0, packedValue), 4, null);
        }

        public final void d3(C2214j<S> c2214j) {
            this.scope = c2214j;
        }

        public final void e3(g2<S>.a<s, p> aVar) {
            this.sizeAnimation = aVar;
        }

        public final void f3(InterfaceC3928t5<? extends InterfaceC2216j1> interfaceC3928t5) {
            this.sizeTransform = interfaceC3928t5;
        }
    }

    /* JADX INFO: renamed from: h2.j$d */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33842c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(l<? super Integer, Integer> lVar, C2214j<S> c2214j) {
            super(1);
            this.f33841b = lVar;
            this.f33842c = c2214j;
        }

        public final Integer a(int i11) {
            long j11 = i11;
            return this.f33841b.invoke(Integer.valueOf(((int) (this.f33842c.o() >> 32)) - o.i(this.f33842c.j(s.c((j11 & 4294967295L) | (j11 << 32)), this.f33842c.o()))));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$e */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33844c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(l<? super Integer, Integer> lVar, C2214j<S> c2214j) {
            super(1);
            this.f33843b = lVar;
            this.f33844c = c2214j;
        }

        public final Integer a(int i11) {
            long j11 = i11;
            return this.f33843b.invoke(Integer.valueOf((-o.i(this.f33844c.j(s.c((j11 & 4294967295L) | (j11 << 32)), this.f33844c.o()))) - i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$f */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33846c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(l<? super Integer, Integer> lVar, C2214j<S> c2214j) {
            super(1);
            this.f33845b = lVar;
            this.f33846c = c2214j;
        }

        public final Integer a(int i11) {
            long j11 = i11;
            return this.f33845b.invoke(Integer.valueOf(((int) (this.f33846c.o() & 4294967295L)) - o.j(this.f33846c.j(s.c((4294967295L & j11) | (j11 << 32)), this.f33846c.o()))));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$g */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33848c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(l<? super Integer, Integer> lVar, C2214j<S> c2214j) {
            super(1);
            this.f33847b = lVar;
            this.f33848c = c2214j;
        }

        public final Integer a(int i11) {
            long j11 = i11;
            return this.f33847b.invoke(Integer.valueOf((-o.j(this.f33848c.j(s.c((j11 & 4294967295L) | (j11 << 32)), this.f33848c.o()))) - i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$h */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33850c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(C2214j<S> c2214j, l<? super Integer, Integer> lVar) {
            super(1);
            this.f33849b = c2214j;
            this.f33850c = lVar;
        }

        public final Integer a(int i11) {
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) this.f33849b.q().e(this.f33849b.r().x());
            long j11 = i11;
            return this.f33850c.invoke(Integer.valueOf((-o.i(this.f33849b.j(s.c((j11 & 4294967295L) | (j11 << 32)), interfaceC3928t5 != null ? ((s) interfaceC3928t5.getValue()).getPackedValue() : s.INSTANCE.a()))) - i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$i */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33852c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(C2214j<S> c2214j, l<? super Integer, Integer> lVar) {
            super(1);
            this.f33851b = c2214j;
            this.f33852c = lVar;
        }

        public final Integer a(int i11) {
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) this.f33851b.q().e(this.f33851b.r().x());
            long packedValue = interfaceC3928t5 != null ? ((s) interfaceC3928t5.getValue()).getPackedValue() : s.INSTANCE.a();
            long j11 = i11;
            return this.f33852c.invoke(Integer.valueOf((-o.i(this.f33851b.j(s.c((j11 & 4294967295L) | (j11 << 32)), packedValue))) + ((int) (packedValue >> 32))));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class C0471j extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33854c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0471j(C2214j<S> c2214j, l<? super Integer, Integer> lVar) {
            super(1);
            this.f33853b = c2214j;
            this.f33854c = lVar;
        }

        public final Integer a(int i11) {
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) this.f33853b.q().e(this.f33853b.r().x());
            long j11 = i11;
            return this.f33854c.invoke(Integer.valueOf((-o.j(this.f33853b.j(s.c((j11 & 4294967295L) | (j11 << 32)), interfaceC3928t5 != null ? ((s) interfaceC3928t5.getValue()).getPackedValue() : s.INSTANCE.a()))) - i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: h2.j$k */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements l<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2214j<S> f33855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Integer, Integer> f33856c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(C2214j<S> c2214j, l<? super Integer, Integer> lVar) {
            super(1);
            this.f33855b = c2214j;
            this.f33856c = lVar;
        }

        public final Integer a(int i11) {
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) this.f33855b.q().e(this.f33855b.r().x());
            long packedValue = interfaceC3928t5 != null ? ((s) interfaceC3928t5.getValue()).getPackedValue() : s.INSTANCE.a();
            long j11 = i11;
            return this.f33856c.invoke(Integer.valueOf((-o.j(this.f33855b.j(s.c((j11 & 4294967295L) | (j11 << 32)), packedValue))) + ((int) (packedValue & 4294967295L))));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    public C2214j(g2<S> g2Var, o4.e eVar, u uVar) {
        this.transition = g2Var;
        this.contentAlignment = eVar;
        this.layoutDirection = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long j(long fullSize, long currentSize) {
        return getContentAlignment().a(fullSize, currentSize, u.Ltr);
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void m(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long o() {
        InterfaceC3928t5<s> interfaceC3928t5 = this.animatedSize;
        return interfaceC3928t5 != null ? interfaceC3928t5.getValue().getPackedValue() : p();
    }

    private final boolean s(int i11) {
        InterfaceC2211i.a.Companion companion = InterfaceC2211i.a.INSTANCE;
        if (InterfaceC2211i.a.h(i11, companion.c())) {
            return true;
        }
        if (InterfaceC2211i.a.h(i11, companion.e()) && this.layoutDirection == u.Ltr) {
            return true;
        }
        return InterfaceC2211i.a.h(i11, companion.b()) && this.layoutDirection == u.Rtl;
    }

    private final boolean t(int i11) {
        InterfaceC2211i.a.Companion companion = InterfaceC2211i.a.INSTANCE;
        if (InterfaceC2211i.a.h(i11, companion.d())) {
            return true;
        }
        if (InterfaceC2211i.a.h(i11, companion.e()) && this.layoutDirection == u.Rtl) {
            return true;
        }
        return InterfaceC2211i.a.h(i11, companion.b()) && this.layoutDirection == u.Ltr;
    }

    @Override // kotlin.InterfaceC2211i
    public AbstractC2200e0 a(int towards, h0<o> animationSpec, l<? super Integer, Integer> targetOffset) {
        if (s(towards)) {
            return C2188a0.H(animationSpec, new h(this, targetOffset));
        }
        if (t(towards)) {
            return C2188a0.H(animationSpec, new i(this, targetOffset));
        }
        InterfaceC2211i.a.Companion companion = InterfaceC2211i.a.INSTANCE;
        return InterfaceC2211i.a.h(towards, companion.f()) ? C2188a0.J(animationSpec, new C0471j(this, targetOffset)) : InterfaceC2211i.a.h(towards, companion.a()) ? C2188a0.J(animationSpec, new k(this, targetOffset)) : AbstractC2200e0.INSTANCE.a();
    }

    @Override // kotlin.InterfaceC2211i
    public AbstractC2194c0 b(int towards, h0<o> animationSpec, l<? super Integer, Integer> initialOffset) {
        if (s(towards)) {
            return C2188a0.C(animationSpec, new d(initialOffset, this));
        }
        if (t(towards)) {
            return C2188a0.C(animationSpec, new e(initialOffset, this));
        }
        InterfaceC2211i.a.Companion companion = InterfaceC2211i.a.INSTANCE;
        return InterfaceC2211i.a.h(towards, companion.f()) ? C2188a0.E(animationSpec, new f(initialOffset, this)) : InterfaceC2211i.a.h(towards, companion.a()) ? C2188a0.E(animationSpec, new g(initialOffset, this)) : AbstractC2194c0.INSTANCE.a();
    }

    @Override // i2.g2.b
    public S c() {
        return this.transition.v().c();
    }

    @Override // i2.g2.b
    public S e() {
        return this.transition.v().e();
    }

    public final m k(C2248v c2248v, InterfaceC3901q interfaceC3901q, int i11) {
        m mVar;
        if (C3804c0.m()) {
            C3804c0.q(93755870, i11, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)");
        }
        boolean zX = interfaceC3901q.X(this);
        Object objE = interfaceC3901q.E();
        g2.a aVarR = null;
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(c2248v.getSizeTransform(), interfaceC3901q, 0);
        if (kotlin.jvm.internal.s.e(this.transition.p(), this.transition.x())) {
            m(interfaceC3848i2, false);
        } else if (interfaceC3928t5P.getValue() != null) {
            m(interfaceC3848i2, true);
        }
        if (l(interfaceC3848i2)) {
            interfaceC3901q.Y(1353077497);
            aVarR = r2.r(this.transition, o3.Q(s.INSTANCE), null, interfaceC3901q, 0, 2);
            boolean zX2 = interfaceC3901q.X(aVarR);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                InterfaceC2216j1 interfaceC2216j1 = (InterfaceC2216j1) interfaceC3928t5P.getValue();
                objE2 = (interfaceC2216j1 == null || interfaceC2216j1.getClip()) ? s4.f.b(m.INSTANCE) : m.INSTANCE;
                interfaceC3901q.w(objE2);
            }
            mVar = (m) objE2;
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1353343539);
            interfaceC3901q.R();
            this.animatedSize = null;
            mVar = m.INSTANCE;
        }
        m mVarX = mVar.x(new b(aVarR, interfaceC3928t5P, this));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVarX;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public o4.e getContentAlignment() {
        return this.contentAlignment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long p() {
        return ((s) this.measuredSize.getValue()).getPackedValue();
    }

    public final t0<S, InterfaceC3928t5<s>> q() {
        return this.targetSizeMap;
    }

    public final g2<S> r() {
        return this.transition;
    }

    public final void u(InterfaceC3928t5<s> interfaceC3928t5) {
        this.animatedSize = interfaceC3928t5;
    }

    public void v(o4.e eVar) {
        this.contentAlignment = eVar;
    }

    public final void w(u uVar) {
        this.layoutDirection = uVar;
    }

    public final void x(long j11) {
        this.measuredSize.setValue(s.b(j11));
    }

    /* JADX INFO: renamed from: h2.j$a */
    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0011"}, d2 = {"Lh2/j$a;", "Ll5/p1;", "", "isTarget", "<init>", "(Z)V", "Ll6/e;", "", "parentData", "u", "(Ll6/e;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "d", "Lz3/i2;", "a", "()Z", "b", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2432p1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 isTarget;

        public a(boolean z11) {
            this.isTarget = C3886n5.e(Boolean.valueOf(z11), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean a() {
            return ((Boolean) this.isTarget.getValue()).booleanValue();
        }

        public final void b(boolean z11) {
            this.isTarget.setValue(Boolean.valueOf(z11));
        }

        @Override // kotlin.InterfaceC2432p1
        public Object u(l6.e eVar, Object obj) {
            return this;
        }
    }
}
