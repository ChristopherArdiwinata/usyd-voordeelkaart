package d0;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.b0;
import androidx.view.e0;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b²\u0006\u0012\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, d2 = {"", "enabled", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "a", "(ZLz30/a;Lz3/q;II)V", "currentOnBack", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: BackHandler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0315d f22938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22939c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0315d c0315d, boolean z11) {
            super(0);
            this.f22938b = c0315d;
            this.f22939c = z11;
        }

        public final void a() {
            this.f22938b.setEnabled(this.f22939c);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BackHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f22940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f22941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0315d f22942d;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d0/d$b$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0315d f22943a;

            public a(C0315d c0315d) {
                this.f22943a = c0315d;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f22943a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner, C0315d c0315d) {
            super(1);
            this.f22940b = onBackPressedDispatcher;
            this.f22941c = lifecycleOwner;
            this.f22942d = c0315d;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f22940b.i(this.f22941c, this.f22942d);
            return new a(this.f22942d);
        }
    }

    /* JADX INFO: compiled from: BackHandler.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f22945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f22946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f22947e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z11, z30.a<j0> aVar, int i11, int i12) {
            super(2);
            this.f22944b = z11;
            this.f22945c = aVar;
            this.f22946d = i11;
            this.f22947e = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            d.a(this.f22944b, this.f22945c, interfaceC3901q, C3905q3.a(this.f22946d | 1), this.f22947e);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: d0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackHandler.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d0/d$d", "Landroidx/activity/b0;", "Ll30/j0;", "handleOnBackPressed", "()V", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0315d extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<z30.a<j0>> f22948a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0315d(boolean z11, InterfaceC3928t5<? extends z30.a<j0>> interfaceC3928t5) {
            super(z11);
            this.f22948a = interfaceC3928t5;
        }

        @Override // androidx.view.b0
        public void handleOnBackPressed() {
            d.b(this.f22948a).invoke();
        }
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
    public static final void a(boolean z11, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-361453782);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i13 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                z11 = true;
            }
            if (C3804c0.m()) {
                C3804c0.q(-361453782, i13, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:81)");
            }
            InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(aVar, interfaceC3901qJ, (i13 >> 3) & 14);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C0315d(z11, interfaceC3928t5P);
                interfaceC3901qJ.w(objE);
            }
            C0315d c0315d = (C0315d) objE;
            boolean z12 = (i13 & 14) == 4;
            Object objE2 = interfaceC3901qJ.E();
            if (z12 || objE2 == companion.a()) {
                objE2 = new a(c0315d, z11);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.h((z30.a) objE2, interfaceC3901qJ, 0);
            e0 e0VarA = h.f22955a.a(interfaceC3901qJ, 6);
            if (e0VarA == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            OnBackPressedDispatcher onBackPressedDispatcher = e0VarA.getOnBackPressedDispatcher();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zG = interfaceC3901qJ.G(onBackPressedDispatcher) | interfaceC3901qJ.G(lifecycleOwner);
            Object objE3 = interfaceC3901qJ.E();
            if (zG || objE3 == companion.a()) {
                objE3 = new b(onBackPressedDispatcher, lifecycleOwner, c0315d);
                interfaceC3901qJ.w(objE3);
            }
            C3833g1.b(lifecycleOwner, onBackPressedDispatcher, (z30.l) objE3, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(z11, aVar, i11, i12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z30.a<j0> b(InterfaceC3928t5<? extends z30.a<j0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }
}
