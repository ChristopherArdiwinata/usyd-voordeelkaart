package d0;

import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.contract.ActivityResultContract;
import com.adyen.threeds2.R;
import d0.c;
import java.util.UUID;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"I", "O", "Landroidx/activity/result/contract/ActivityResultContract;", "contract", "Lkotlin/Function1;", "Ll30/j0;", "onResult", "Ld0/i;", "a", "(Landroidx/activity/result/contract/ActivityResultContract;Lz30/l;Lz3/q;I)Ld0/i;", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"I", "O", "Lz3/d1;", "Lz3/c1;", "b", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0.a<I> f22931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ActivityResultRegistry f22932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f22933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ActivityResultContract<I, O> f22934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<z30.l<O, j0>> f22935f;

        /* JADX INFO: renamed from: d0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d0/c$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0314a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d0.a f22936a;

            public C0314a(d0.a aVar) {
                this.f22936a = aVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f22936a.c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d0.a<I> aVar, ActivityResultRegistry activityResultRegistry, String str, ActivityResultContract<I, O> activityResultContract, InterfaceC3928t5<? extends z30.l<? super O, j0>> interfaceC3928t5) {
            super(1);
            this.f22931b = aVar;
            this.f22932c = activityResultRegistry;
            this.f22933d = str;
            this.f22934e = activityResultContract;
            this.f22935f = interfaceC3928t5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(InterfaceC3928t5 interfaceC3928t5, Object obj) {
            ((z30.l) interfaceC3928t5.getValue()).invoke(obj);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // z30.l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            d0.a<I> aVar = this.f22931b;
            ActivityResultRegistry activityResultRegistry = this.f22932c;
            String str = this.f22933d;
            ActivityResultContract<I, O> activityResultContract = this.f22934e;
            final InterfaceC3928t5<z30.l<O, j0>> interfaceC3928t5 = this.f22935f;
            aVar.b((ActivityResultLauncher<I>) activityResultRegistry.l(str, activityResultContract, new ActivityResultCallback() { // from class: d0.b
                @Override // androidx.view.result.ActivityResultCallback
                public final void a(Object obj) {
                    c.a.c(interfaceC3928t5, obj);
                }
            }));
            return new C0314a(this.f22931b);
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"I", "O", "", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f22937b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return UUID.randomUUID().toString();
        }
    }

    public static final <I, O> i<I, O> a(ActivityResultContract<I, O> activityResultContract, z30.l<? super O, j0> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        ActivityResultRegistry activityResultRegistry;
        String str;
        if (C3804c0.m()) {
            C3804c0.q(-1408504823, i11, -1, "androidx.activity.compose.rememberLauncherForActivityResult (ActivityResultRegistry.kt:82)");
        }
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(activityResultContract, interfaceC3901q, i11 & 14);
        InterfaceC3928t5 interfaceC3928t5P2 = C3837g5.p(lVar, interfaceC3901q, (i11 >> 3) & 14);
        String str2 = (String) k4.d.d(new Object[0], null, null, b.f22937b, interfaceC3901q, 3072, 6);
        f0.d dVarA = g.f22952a.a(interfaceC3901q, 6);
        if (dVarA == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        ActivityResultRegistry activityResultRegistry2 = dVarA.getActivityResultRegistry();
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new d0.a();
            interfaceC3901q.w(objE);
        }
        d0.a aVar = (d0.a) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new i(aVar, interfaceC3928t5P);
            interfaceC3901q.w(objE2);
        }
        i<I, O> iVar = (i) objE2;
        boolean zG = interfaceC3901q.G(aVar) | interfaceC3901q.G(activityResultRegistry2) | interfaceC3901q.X(str2) | interfaceC3901q.G(activityResultContract) | interfaceC3901q.X(interfaceC3928t5P2);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            activityResultRegistry = activityResultRegistry2;
            Object aVar2 = new a(aVar, activityResultRegistry, str2, activityResultContract, interfaceC3928t5P2);
            str = str2;
            interfaceC3901q.w(aVar2);
            objE3 = aVar2;
        } else {
            str = str2;
            activityResultRegistry = activityResultRegistry2;
        }
        ActivityResultRegistry activityResultRegistry3 = activityResultRegistry;
        C3833g1.a(activityResultRegistry3, str, activityResultContract, (z30.l) objE3, interfaceC3901q, (i11 << 6) & 896);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return iVar;
    }
}
