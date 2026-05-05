package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.ui.platform.r;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3860k0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b!\u0010\u0019\" \u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b&\u0010\u0019\" \u0010,\u001a\b\u0012\u0004\u0012\u00020(0\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Landroidx/compose/ui/platform/r;", "owner", "Lkotlin/Function0;", "Ll30/j0;", "content", "a", "(Landroidx/compose/ui/platform/r;Lz30/p;Lz3/q;I)V", "Landroid/content/Context;", "context", "Ls5/e;", "k", "(Landroid/content/Context;Lz3/q;I)Ls5/e;", "Landroid/content/res/Configuration;", "configuration", "Ls5/c;", "j", "(Landroid/content/Context;Landroid/content/res/Configuration;Lz3/q;I)Ls5/c;", "", "name", "", "i", "(Ljava/lang/String;)Ljava/lang/Void;", "Lz3/l3;", "Lz3/l3;", "c", "()Lz3/l3;", "LocalConfiguration", "b", "d", "LocalContext", "Landroid/content/res/Resources;", "g", "LocalResources", "e", "LocalImageVectorCache", "f", "LocalResourceIdCache", "Landroid/view/View;", "h", "LocalView", "Landroidx/lifecycle/LifecycleOwner;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<Configuration> f4405a = C3881n0.h(null, a.f4411b, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<Context> f4406b = C3881n0.j(b.f4412b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC3870l3<Resources> f4407c = C3881n0.i(e.f4415b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC3870l3<s5.c> f4408d = C3881n0.j(c.f4413b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC3870l3<s5.e> f4409e = C3881n0.j(d.f4414b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AbstractC3870l3<View> f4410f = C3881n0.j(f.f4416b);

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/res/Configuration;", "a", "()Landroid/content/res/Configuration;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<Configuration> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f4411b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.i("LocalConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<Context> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4412b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.i("LocalContext");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls5/c;", "a", "()Ls5/c;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<s5.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f4413b = new c();

        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s5.c invoke() {
            AndroidCompositionLocals_androidKt.i("LocalImageVectorCache");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls5/e;", "a", "()Ls5/e;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<s5.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f4414b = new d();

        d() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s5.e invoke() {
            AndroidCompositionLocals_androidKt.i("LocalResourceIdCache");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/k0;", "Landroid/content/res/Resources;", "a", "(Lz3/k0;)Landroid/content/res/Resources;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.l<InterfaceC3860k0, Resources> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f4415b = new e();

        e() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Resources invoke(InterfaceC3860k0 interfaceC3860k0) {
            interfaceC3860k0.a(AndroidCompositionLocals_androidKt.c());
            return ((Context) interfaceC3860k0.a(AndroidCompositionLocals_androidKt.d())).getResources();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/View;", "a", "()Landroid/view/View;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.a<View> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f4416b = new f();

        f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            AndroidCompositionLocals_androidKt.i("LocalView");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g1 f4417b;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$g$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g1 f4418a;

            public a(g1 g1Var) {
                this.f4418a = g1Var;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f4418a.c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(g1 g1Var) {
            super(1);
            this.f4417b = g1Var;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            return new a(this.f4417b);
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f4419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k0 f4420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4421d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(r rVar, k0 k0Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            super(2);
            this.f4419b = rVar;
            this.f4420c = k0Var;
            this.f4421d = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1059770793, i11, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:137)");
            }
            c1.a(this.f4419b, this.f4420c, this.f4421d, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f4422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4424d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(r rVar, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, int i11) {
            super(2);
            this.f4422b = rVar;
            this.f4423c = pVar;
            this.f4424d = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            AndroidCompositionLocals_androidKt.a(this.f4422b, this.f4423c, interfaceC3901q, C3905q3.a(this.f4424d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f4425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f4426c;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$j$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f4427a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f4428b;

            public a(Context context, k kVar) {
                this.f4427a = context;
                this.f4428b = kVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f4427a.getApplicationContext().unregisterComponentCallbacks(this.f4428b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Context context, k kVar) {
            super(1);
            this.f4425b = context;
            this.f4426c = kVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f4425b.getApplicationContext().registerComponentCallbacks(this.f4426c);
            return new a(this.f4425b, this.f4426c);
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$k", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "configuration", "Ll30/j0;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Configuration f4429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s5.c f4430b;

        k(Configuration configuration, s5.c cVar) {
            this.f4429a = configuration;
            this.f4430b = cVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f4430b.c(this.f4429a.updateFrom(configuration));
            this.f4429a.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        @l30.e
        public void onLowMemory() {
            this.f4430b.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f4430b.a();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f4431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f4432c;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$l$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f4433a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f4434b;

            public a(Context context, m mVar) {
                this.f4433a = context;
                this.f4434b = mVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f4433a.getApplicationContext().unregisterComponentCallbacks(this.f4434b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Context context, m mVar) {
            super(1);
            this.f4431b = context;
            this.f4432c = mVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f4431b.getApplicationContext().registerComponentCallbacks(this.f4432c);
            return new a(this.f4431b, this.f4432c);
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/ui/platform/AndroidCompositionLocals_androidKt$m", "Landroid/content/ComponentCallbacks2;", "Landroid/content/res/Configuration;", "newConfig", "Ll30/j0;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "", "level", "onTrimMemory", "(I)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s5.e f4435a;

        m(s5.e eVar) {
            this.f4435a = eVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            this.f4435a.a();
        }

        @Override // android.content.ComponentCallbacks
        @l30.e
        public void onLowMemory() {
            this.f4435a.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            this.f4435a.a();
        }
    }

    public static final void a(r rVar, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-520299287);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(rVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-520299287, i12, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:98)");
            }
            Context context = rVar.getContext();
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new k0(context);
                interfaceC3901qJ.w(objE);
            }
            k0 k0Var = (k0) objE;
            r.c viewTreeOwners = rVar.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = i1.b(rVar, viewTreeOwners.getSavedStateRegistryOwner());
                interfaceC3901qJ.w(objE2);
            }
            g1 g1Var = (g1) objE2;
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(g1Var);
            Object objE3 = interfaceC3901qJ.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new g(g1Var);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.c(j0Var, (z30.l) objE3, interfaceC3901qJ, 6);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = t1.f4852a.a(context) ? new d1(rVar.getView()) : new l2();
                interfaceC3901qJ.w(objE4);
            }
            C3881n0.d(new C3877m3[]{f4405a.d(rVar.getConfiguration()), f4406b.d(context), v8.c.c().d(viewTreeOwners.getLifecycleOwner()), ca.b.c().d(viewTreeOwners.getSavedStateRegistryOwner()), k4.s.g().d(g1Var), f4410f.d(rVar.getView()), f4408d.d(j(context, rVar.getConfiguration(), interfaceC3901qJ, 0)), f4409e.d(k(context, interfaceC3901qJ, 0)), c1.p().d(Boolean.valueOf(((Boolean) interfaceC3901qJ.Q(c1.q())).booleanValue() | rVar.getScrollCaptureInProgress$ui())), c1.l().d((c5.a) objE4)}, h4.m.e(1059770793, true, new h(rVar, k0Var, pVar), interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new i(rVar, pVar, i11));
        }
    }

    public static final AbstractC3870l3<Configuration> c() {
        return f4405a;
    }

    public static final AbstractC3870l3<Context> d() {
        return f4406b;
    }

    public static final AbstractC3870l3<s5.c> e() {
        return f4408d;
    }

    public static final AbstractC3870l3<s5.e> f() {
        return f4409e;
    }

    public static final AbstractC3870l3<Resources> g() {
        return f4407c;
    }

    public static final AbstractC3870l3<LifecycleOwner> getLocalLifecycleOwner() {
        return v8.c.c();
    }

    public static final AbstractC3870l3<View> h() {
        return f4410f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final s5.c j(Context context, Configuration configuration, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-485908294, i11, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:174)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new s5.c();
            interfaceC3901q.w(objE);
        }
        s5.c cVar = (s5.c) objE;
        Object objE2 = interfaceC3901q.E();
        Object obj = objE2;
        if (objE2 == companion.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            interfaceC3901q.w(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new k(configuration3, cVar);
            interfaceC3901q.w(objE3);
        }
        k kVar = (k) objE3;
        boolean zG = interfaceC3901q.G(context);
        Object objE4 = interfaceC3901q.E();
        if (zG || objE4 == companion.a()) {
            objE4 = new j(context, kVar);
            interfaceC3901q.w(objE4);
        }
        C3833g1.c(cVar, (z30.l) objE4, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return cVar;
    }

    private static final s5.e k(Context context, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1348507246, i11, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:143)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new s5.e();
            interfaceC3901q.w(objE);
        }
        s5.e eVar = (s5.e) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new m(eVar);
            interfaceC3901q.w(objE2);
        }
        m mVar = (m) objE2;
        boolean zG = interfaceC3901q.G(context);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new l(context, mVar);
            interfaceC3901q.w(objE3);
        }
        C3833g1.c(eVar, (z30.l) objE3, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return eVar;
    }
}
