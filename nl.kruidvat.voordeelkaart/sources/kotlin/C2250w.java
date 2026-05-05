package kotlin;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import i2.g2;
import i2.h0;
import i2.o;
import i2.o3;
import i2.r2;
import i2.u2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.g;
import o4.k;
import o4.m;
import t2.y;
import v4.c3;
import v4.d3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: h2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Crossfade.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aU\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0011\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\f\u0010\u0013\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"T", "targetState", "Lo4/m;", "modifier", "Li2/h0;", "", "animationSpec", "", "label", "Lkotlin/Function1;", "Ll30/j0;", "content", "b", "(Ljava/lang/Object;Lo4/m;Li2/h0;Ljava/lang/String;Lz30/q;Lz3/q;II)V", "Li2/g2;", "", "contentKey", "a", "(Li2/g2;Lo4/m;Li2/h0;Lz30/l;Lz30/q;Lz3/q;II)V", "alpha", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2250w {

    /* JADX INFO: renamed from: h2.w$a */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T f34009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f34010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<Float> f34011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f34012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ q<T, InterfaceC3901q, Integer, j0> f34013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f34014g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f34015h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(T t11, m mVar, h0<Float> h0Var, String str, q<? super T, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f34009b = t11;
            this.f34010c = mVar;
            this.f34011d = h0Var;
            this.f34012e = str;
            this.f34013f = qVar;
            this.f34014g = i11;
            this.f34015h = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2250w.b(this.f34009b, this.f34010c, this.f34011d, this.f34012e, this.f34013f, interfaceC3901q, C3905q3.a(this.f34014g | 1), this.f34015h);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: h2.w$c */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends u implements l<T, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<T> f34017b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g2<T> g2Var) {
            super(1);
            this.f34017b = g2Var;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t11) {
            return Boolean.valueOf(!s.e(t11, this.f34017b.x()));
        }
    }

    /* JADX INFO: renamed from: h2.w$d */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "b", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<T> f34018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0<Float> f34019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ T f34020d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<T, InterfaceC3901q, Integer, j0> f34021e;

        /* JADX INFO: renamed from: h2.w$d$a */
        /* JADX INFO: compiled from: Crossfade.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lv4/d3;", "Ll30/j0;", "a", "(Lv4/d3;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends u implements l<d3, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<Float> f34022b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(InterfaceC3928t5<Float> interfaceC3928t5) {
                super(1);
                this.f34022b = interfaceC3928t5;
            }

            public final void a(d3 d3Var) {
                d3Var.g(d.c(this.f34022b));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(d3 d3Var) {
                a(d3Var);
                return j0.f45804a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: h2.w$d$b */
        /* JADX INFO: compiled from: Crossfade.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Li2/g2$b;", "Li2/h0;", "", "a", "(Li2/g2$b;Lz3/q;I)Li2/h0;"}, k = 3, mv = {2, 0, 0})
        static final class b<T> extends u implements q<g2.b<T>, InterfaceC3901q, Integer, h0<Float>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0<Float> f34023b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0<Float> h0Var) {
                super(3);
                this.f34023b = h0Var;
            }

            public final h0<Float> a(g2.b<T> bVar, InterfaceC3901q interfaceC3901q, int i11) {
                interfaceC3901q.Y(955869654);
                if (C3804c0.m()) {
                    C3804c0.q(955869654, i11, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:126)");
                }
                h0<Float> h0Var = this.f34023b;
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3901q.R();
                return h0Var;
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ h0<Float> invoke(Object obj, InterfaceC3901q interfaceC3901q, Integer num) {
                return a((g2.b) obj, interfaceC3901q, num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: h2.w$d$c */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c<T> implements z30.a<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g2 f34024a;

            public c(g2 g2Var) {
                this.f34024a = g2Var;
            }

            @Override // z30.a
            public final T invoke() {
                return (T) this.f34024a.x();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: h2.w$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0476d<T> implements z30.a<g2.b<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g2 f34025a;

            public C0476d(g2 g2Var) {
                this.f34025a = g2Var;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g2.b<T> invoke() {
                return this.f34025a.v();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(g2<T> g2Var, h0<Float> h0Var, T t11, q<? super T, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            super(2);
            this.f34018b = g2Var;
            this.f34019c = h0Var;
            this.f34020d = t11;
            this.f34021e = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float c(InterfaceC3928t5<Float> interfaceC3928t5) {
            return interfaceC3928t5.getValue().floatValue();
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
        public final void b(InterfaceC3901q interfaceC3901q, int i11) throws Throwable {
            Object objP;
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-934471669, i11, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:125)");
            }
            g2<T> g2Var = this.f34018b;
            b bVar = new b(this.f34019c);
            T t11 = this.f34020d;
            u2<Float, o> u2VarL = o3.L(kotlin.jvm.internal.l.f45120a);
            if (g2Var.C()) {
                interfaceC3901q.Y(1666827533);
                interfaceC3901q.R();
                objP = g2Var.p();
            } else {
                interfaceC3901q.Y(1666573488);
                boolean zX = interfaceC3901q.X(g2Var);
                objP = interfaceC3901q.E();
                if (zX || objP == InterfaceC3901q.INSTANCE.a()) {
                    g.Companion companion = g.INSTANCE;
                    g gVarD = companion.d();
                    l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
                    g gVarE = companion.e(gVarD);
                    try {
                        Object objP2 = g2Var.p();
                        companion.l(gVarD, gVarE, lVarG);
                        interfaceC3901q.w(objP2);
                        objP = objP2;
                    } catch (Throwable th2) {
                        companion.l(gVarD, gVarE, lVarG);
                        throw th2;
                    }
                }
                interfaceC3901q.R();
            }
            interfaceC3901q.Y(1378811975);
            if (C3804c0.m()) {
                C3804c0.q(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f11 = s.e(objP, t11) ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            Float fValueOf = Float.valueOf(f11);
            boolean zX2 = interfaceC3901q.X(g2Var);
            Object objE = interfaceC3901q.E();
            if (zX2 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3837g5.e(new c(g2Var));
                interfaceC3901q.w(objE);
            }
            Object value = ((InterfaceC3928t5) objE).getValue();
            interfaceC3901q.Y(1378811975);
            if (C3804c0.m()) {
                C3804c0.q(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            float f12 = s.e(value, t11) ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            Float fValueOf2 = Float.valueOf(f12);
            boolean zX3 = interfaceC3901q.X(g2Var);
            Object objE2 = interfaceC3901q.E();
            if (zX3 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = C3837g5.e(new C0476d(g2Var));
                interfaceC3901q.w(objE2);
            }
            InterfaceC3928t5 interfaceC3928t5T = r2.t(g2Var, fValueOf, fValueOf2, bVar.invoke(((InterfaceC3928t5) objE2).getValue(), interfaceC3901q, 0), u2VarL, "FloatAnimation", interfaceC3901q, 0);
            m.Companion companion2 = m.INSTANCE;
            boolean zX4 = interfaceC3901q.X(interfaceC3928t5T);
            Object objE3 = interfaceC3901q.E();
            if (zX4 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new a(interfaceC3928t5T);
                interfaceC3901q.w(objE3);
            }
            m mVarC = c3.c(companion2, (l) objE3);
            q<T, InterfaceC3901q, Integer, j0> qVar = this.f34021e;
            T t12 = this.f34020d;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            qVar.invoke(t12, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) throws Throwable {
            b(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: h2.w$e */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<T> f34026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f34027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<Float> f34028d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<T, Object> f34029e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ q<T, InterfaceC3901q, Integer, j0> f34030f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f34031g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f34032h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(g2<T> g2Var, m mVar, h0<Float> h0Var, l<? super T, ? extends Object> lVar, q<? super T, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11, int i12) {
            super(2);
            this.f34026b = g2Var;
            this.f34027c = mVar;
            this.f34028d = h0Var;
            this.f34029e = lVar;
            this.f34030f = qVar;
            this.f34031g = i11;
            this.f34032h = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2250w.a(this.f34026b, this.f34027c, this.f34028d, this.f34029e, this.f34030f, interfaceC3901q, C3905q3.a(this.f34031g | 1), this.f34032h);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void a(i2.g2<T> r17, o4.m r18, i2.h0<java.lang.Float> r19, z30.l<? super T, ? extends java.lang.Object> r20, z30.q<? super T, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r21, kotlin.InterfaceC3901q r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2250w.a(i2.g2, o4.m, i2.h0, z30.l, z30.q, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void b(T r16, o4.m r17, i2.h0<java.lang.Float> r18, java.lang.String r19, z30.q<? super T, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r20, kotlin.InterfaceC3901q r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2250w.b(java.lang.Object, o4.m, i2.h0, java.lang.String, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: h2.w$b */
    /* JADX INFO: compiled from: Crossfade.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends u implements l<T, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f34016b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        public final T invoke(T t11) {
            return t11;
        }
    }
}
