package aa0;

import android.app.Application;
import android.content.Context;
import androidx.datastore.core.DataStore;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.criteo.ASWCriteo;
import ed0.OrderDetailsParams;
import ed0.h4;
import ed0.w3;
import fd0.t2;
import id0.ProductListParams;
import id0.e4;
import kotlin.C1993c6;
import kotlin.C2009e6;
import kotlin.C2180d;
import kotlin.Metadata;
import lc0.a3;
import lc0.b3;
import lc0.d3;
import mj0.KoinDefinition;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.model.Shop4NopType;
import od0.g6;
import sb0.e7;
import sb0.v5;
import tj0.DefinitionParameters;
import vj0.d;

/* JADX INFO: compiled from: KoinModules.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u001b\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004¨\u0006\u001b"}, d2 = {"Lqj0/a;", "a", "Lqj0/a;", "K0", "()Lqj0/a;", "viewModelsModule", "b", "H0", "repositoryModule", "c", "I0", "useCaseModule", "d", "D0", "adyenModule", "e", "F0", "kvGandalfModule", "f", "G0", "preferencesModule", "g", "E0", "criteoModule", "h", "J0", "utilsModule", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final qj0.a f1306a = zj0.b.b(false, new z30.l() { // from class: aa0.p
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.G1((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final qj0.a f1307b = zj0.b.b(false, new z30.l() { // from class: aa0.a0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.Q0((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final qj0.a f1308c = zj0.b.b(false, new z30.l() { // from class: aa0.l0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.j1((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final qj0.a f1309d = zj0.b.b(false, new z30.l() { // from class: aa0.w0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.z0((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final qj0.a f1310e = defpackage.f.f(ga0.a.a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final qj0.a f1311f = zj0.b.b(false, new z30.l() { // from class: aa0.h1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.L0((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final qj0.a f1312g = zj0.b.b(false, new z30.l() { // from class: aa0.s1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.B0((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final qj0.a f1313h = zj0.b.b(false, new z30.l() { // from class: aa0.d2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o2.B1((qj0.a) obj);
        }
    }, 1, null);

    /* JADX INFO: compiled from: FactoryOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.p<xj0.a, DefinitionParameters, na0.c0> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final na0.c0 invoke(xj0.a factory, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(factory, "$this$factory");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = factory.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = factory.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null);
            Object objB3 = factory.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null);
            Object objB4 = factory.b(kotlin.jvm.internal.o0.c(na0.i.class), null, null);
            return new na0.c0((Application) objB, (ApiManager) objB2, (ASWCriteo) objB3, (na0.i) objB4, (le0.e) factory.b(kotlin.jvm.internal.o0.c(le0.e.class), null, null), (nl.kruidvat.customer.utils.n) factory.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.p<xj0.a, DefinitionParameters, f80.b> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f80.b invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            return new f80.b((Application) single.b(kotlin.jvm.internal.o0.c(Application.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.p<xj0.a, DefinitionParameters, na0.p> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final na0.p invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            return new na0.p((com.ovolab.aswgandalf.repository.e) single.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null));
        }
    }

    /* JADX INFO: compiled from: FactoryOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements z30.p<xj0.a, DefinitionParameters, le0.b> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final le0.b invoke(xj0.a factory, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(factory, "$this$factory");
            kotlin.jvm.internal.s.i(it, "it");
            return new le0.b((Application) factory.b(kotlin.jvm.internal.o0.c(Application.class), null, null), (ASWCriteo) factory.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements z30.p<xj0.a, DefinitionParameters, le0.e> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final le0.e invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = single.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            return new le0.e((Application) objB, (ASWCriteo) single.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null), (nl.kruidvat.customer.utils.n) single.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements z30.p<xj0.a, DefinitionParameters, ie0.z> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ie0.z invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = single.b(kotlin.jvm.internal.o0.c(Context.class), null, null);
            return new ie0.z((Context) objB, (zb0.p2) single.b(kotlin.jvm.internal.o0.c(zb0.p2.class), null, null), (na0.k) single.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.p<xj0.a, DefinitionParameters, ie0.u> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ie0.u invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            return new ie0.u((na0.f) single.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (ie0.z) single.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.p<xj0.a, DefinitionParameters, ie0.q0> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ie0.q0 invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = single.b(kotlin.jvm.internal.o0.c(na0.m.class), null, null);
            return new ie0.q0((na0.m) objB, (ie0.v) single.b(kotlin.jvm.internal.o0.c(ie0.v.class), null, null), (ba0.b) single.b(kotlin.jvm.internal.o0.c(ba0.b.class), null, null));
        }
    }

    /* JADX INFO: compiled from: SingleOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.p<xj0.a, DefinitionParameters, nl.kruidvat.customer.app.core.c> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.core.c invoke(xj0.a single, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(single, "$this$single");
            kotlin.jvm.internal.s.i(it, "it");
            return new nl.kruidvat.customer.app.core.c((na0.i) single.b(kotlin.jvm.internal.o0.c(na0.i.class), null, null), (na0.p) single.b(kotlin.jvm.internal.o0.c(na0.p.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.p<xj0.a, DefinitionParameters, kb0.u0> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kb0.u0 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(ub0.a.class), null, null);
            Object objB3 = viewModel.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null);
            Object objB4 = viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null);
            Object objB5 = viewModel.b(kotlin.jvm.internal.o0.c(na0.m.class), null, null);
            Object objB6 = viewModel.b(kotlin.jvm.internal.o0.c(na0.y.class), null, null);
            return new kb0.u0((Application) objB, (ub0.a) objB2, (ASWCriteo) objB3, (na0.f) objB4, (na0.m) objB5, (na0.y) objB6, (na0.x) viewModel.b(kotlin.jvm.internal.o0.c(na0.x.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k implements z30.p<xj0.a, DefinitionParameters, t2> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t2 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(C1993c6.class), null, null);
            Object objB3 = viewModel.b(kotlin.jvm.internal.o0.c(fd0.c.class), null, null);
            Object objB4 = viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null);
            return new t2((Application) objB, (C1993c6) objB2, (fd0.c) objB3, (na0.f) objB4, (ub0.a) viewModel.b(kotlin.jvm.internal.o0.c(ub0.a.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements z30.p<xj0.a, DefinitionParameters, qc0.r> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final qc0.r invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            return new qc0.r();
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.p<xj0.a, DefinitionParameters, pc0.z0> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final pc0.z0 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.main.b.class), null, null);
            Object objB3 = viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null);
            Object objB4 = viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null);
            Object objB5 = viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null);
            Object objB6 = viewModel.b(kotlin.jvm.internal.o0.c(le0.e.class), null, null);
            Object objB7 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null);
            Object objB8 = viewModel.b(kotlin.jvm.internal.o0.c(na0.m.class), null, null);
            Object objB9 = viewModel.b(kotlin.jvm.internal.o0.c(na0.y.class), null, null);
            Object objB10 = viewModel.b(kotlin.jvm.internal.o0.c(na0.x.class), null, null);
            Object objB11 = viewModel.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null);
            return new pc0.z0((Application) objB, (nl.kruidvat.customer.app.ui.main.b) objB2, (na0.f) objB3, (qb0.b) objB4, (nl.kruidvat.customer.utils.n) objB5, (le0.e) objB6, (ie0.z) objB7, (na0.m) objB8, (na0.y) objB9, (na0.x) objB10, (com.ovolab.aswgandalf.repository.e) objB11, (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (na0.p) viewModel.b(kotlin.jvm.internal.o0.c(na0.p.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.p<xj0.a, DefinitionParameters, xd0.x> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xd0.x invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            return new xd0.x((Application) objB, (nl.kruidvat.customer.utils.n) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null), (com.ovolab.waiting_room.manager.a) viewModel.b(kotlin.jvm.internal.o0.c(com.ovolab.waiting_room.manager.a.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.p<xj0.a, DefinitionParameters, uc0.g1> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final uc0.g1 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(na0.m.class), null, null);
            Object objB3 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.c0.class), null, null);
            Object objB4 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.l0.class), null, null);
            Object objB5 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.x.class), null, null);
            Object objB6 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.o0.class), null, null);
            Object objB7 = viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null);
            return new uc0.g1((Application) objB, (na0.m) objB2, (ie0.c0) objB3, (ie0.l0) objB4, (ie0.x) objB5, (ie0.o0) objB6, (ie0.z) objB7, (nl.kruidvat.customer.utils.n) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null), (na0.o) viewModel.b(kotlin.jvm.internal.o0.c(na0.o.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.p<xj0.a, DefinitionParameters, nl.kruidvat.customer.app.ui.mykruidvat.offers.b> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.mykruidvat.offers.b invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            return new nl.kruidvat.customer.app.ui.mykruidvat.offers.b((ie0.q0) viewModel.b(kotlin.jvm.internal.o0.c(ie0.q0.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements z30.p<xj0.a, DefinitionParameters, nl.kruidvat.customer.app.ui.account.mycard.a> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.account.mycard.a invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            return new nl.kruidvat.customer.app.ui.account.mycard.a((Application) objB, (C2180d) viewModel.b(kotlin.jvm.internal.o0.c(C2180d.class), null, null), (ie0.z) viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r implements z30.p<xj0.a, DefinitionParameters, rb0.r> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final rb0.r invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            return new rb0.r((Application) viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null), (ie0.h) viewModel.b(kotlin.jvm.internal.o0.c(ie0.h.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class s implements z30.p<xj0.a, DefinitionParameters, C2009e6> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2009e6 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null);
            Object objB3 = viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null);
            Object objB4 = viewModel.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null);
            Object objB5 = viewModel.b(kotlin.jvm.internal.o0.c(C1993c6.class), null, null);
            Object objB6 = viewModel.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null);
            Object objB7 = viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null);
            Object objB8 = viewModel.b(kotlin.jvm.internal.o0.c(na0.y.class), null, null);
            return new C2009e6((Application) objB, (na0.f) objB2, (qb0.b) objB3, (na0.j) objB4, (C1993c6) objB5, (ASWCriteo) objB6, (nl.kruidvat.customer.utils.n) objB7, (na0.y) objB8, (ie0.i0) viewModel.b(kotlin.jvm.internal.o0.c(ie0.i0.class), null, null), (ie0.z) viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null));
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class t implements z30.p<xj0.a, DefinitionParameters, nl.kruidvat.customer.app.ui.credentials.reset.a> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.credentials.reset.a invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            return new nl.kruidvat.customer.app.ui.credentials.reset.a();
        }
    }

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class u implements z30.p<xj0.a, DefinitionParameters, v5> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v5 invoke(xj0.a viewModel, DefinitionParameters it) {
            kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
            kotlin.jvm.internal.s.i(it, "it");
            Object objB = viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null);
            Object objB2 = viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null);
            return new v5((Application) objB, (na0.f) objB2, (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (ie0.z) viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fd0.c A0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new fd0.c(fj0.e.a(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.x A1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.x(fj0.e.b(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.k2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.C0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(vj0.d.INSTANCE.a(), kotlin.jvm.internal.o0.c(ASWCriteo.class), null, pVar, mj0.d.Singleton, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B1(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.f2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.C1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Factory;
        oj0.b<?> aVar = new oj0.a<>(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.e0.class), null, pVar, dVar, kotlin.collections.u.n()));
        module.f(aVar);
        new KoinDefinition(module, aVar);
        i iVar = new i();
        uj0.c cVarA2 = companion.a();
        mj0.d dVar2 = mj0.d.Singleton;
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(cVarA2, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, iVar, dVar2, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        rj0.a.b(new KoinDefinition(module, hVar), null);
        z30.p pVar2 = new z30.p() { // from class: aa0.g2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.D1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar2 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, pVar2, dVar2, kotlin.collections.u.n()));
        module.f(hVar2);
        if (module.get_createdAtStart()) {
            module.h(hVar2);
        }
        new KoinDefinition(module, hVar2);
        z30.p pVar3 = new z30.p() { // from class: aa0.h2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.E1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar3 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(aa0.d.class), null, pVar3, dVar2, kotlin.collections.u.n()));
        module.f(hVar3);
        if (module.get_createdAtStart()) {
            module.h(hVar3);
        }
        new KoinDefinition(module, hVar3);
        z30.p pVar4 = new z30.p() { // from class: aa0.i2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.F1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.c0.class), null, pVar4, dVar, kotlin.collections.u.n()));
        module.f(aVar2);
        new KoinDefinition(module, aVar2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ASWCriteo C0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ASWCriteo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.utils.e0 C1(xj0.a factory, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.utils.e0(fj0.e.a(factory));
    }

    public static final qj0.a D0() {
        return f1309d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.utils.n D1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.utils.n(fj0.e.b(single));
    }

    public static final qj0.a E0() {
        return f1312g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final aa0.d E1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new aa0.d();
    }

    public static final qj0.a F0() {
        return f1310e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.utils.c0 F1(xj0.a factory, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.utils.c0();
    }

    public static final qj0.a G0() {
        return f1311f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G1(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        m mVar = new m();
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Factory;
        oj0.a aVar = new oj0.a(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(pc0.z0.class), null, mVar, dVar, kotlin.collections.u.n()));
        module.f(aVar);
        rj0.a.b(new KoinDefinition(module, aVar), null);
        n nVar = new n();
        oj0.a aVar2 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(xd0.x.class), null, nVar, dVar, kotlin.collections.u.n()));
        module.f(aVar2);
        rj0.a.b(new KoinDefinition(module, aVar2), null);
        z30.p pVar = new z30.p() { // from class: aa0.f0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.H1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar3 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.home.d.class), null, pVar, dVar, kotlin.collections.u.n()));
        module.f(aVar3);
        new KoinDefinition(module, aVar3);
        z30.p pVar2 = new z30.p() { // from class: aa0.r0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.P1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar4 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(jc0.b1.class), null, pVar2, dVar, kotlin.collections.u.n()));
        module.f(aVar4);
        new KoinDefinition(module, aVar4);
        o oVar = new o();
        oj0.a aVar5 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(uc0.g1.class), null, oVar, dVar, kotlin.collections.u.n()));
        module.f(aVar5);
        rj0.a.b(new KoinDefinition(module, aVar5), null);
        p pVar3 = new p();
        oj0.a aVar6 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.mykruidvat.offers.b.class), null, pVar3, dVar, kotlin.collections.u.n()));
        module.f(aVar6);
        rj0.a.b(new KoinDefinition(module, aVar6), null);
        z30.p pVar4 = new z30.p() { // from class: aa0.y0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.c2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar7 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(yc0.n.class), null, pVar4, dVar, kotlin.collections.u.n()));
        module.f(aVar7);
        new KoinDefinition(module, aVar7);
        z30.p pVar5 = new z30.p() { // from class: aa0.z0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.d2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar8 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ab0.n.class), null, pVar5, dVar, kotlin.collections.u.n()));
        module.f(aVar8);
        new KoinDefinition(module, aVar8);
        z30.p pVar6 = new z30.p() { // from class: aa0.a1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.e2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar9 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(fc0.h0.class), null, pVar6, dVar, kotlin.collections.u.n()));
        module.f(aVar9);
        new KoinDefinition(module, aVar9);
        q qVar = new q();
        oj0.a aVar10 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.account.mycard.a.class), null, qVar, dVar, kotlin.collections.u.n()));
        module.f(aVar10);
        rj0.a.b(new KoinDefinition(module, aVar10), null);
        z30.p pVar7 = new z30.p() { // from class: aa0.b1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.f2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar11 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(yb0.n.class), null, pVar7, dVar, kotlin.collections.u.n()));
        module.f(aVar11);
        new KoinDefinition(module, aVar11);
        r rVar = new r();
        oj0.a aVar12 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(rb0.r.class), null, rVar, dVar, kotlin.collections.u.n()));
        module.f(aVar12);
        rj0.a.b(new KoinDefinition(module, aVar12), null);
        z30.p pVar8 = new z30.p() { // from class: aa0.c1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.I1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar13 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ra0.m1.class), null, pVar8, dVar, kotlin.collections.u.n()));
        module.f(aVar13);
        new KoinDefinition(module, aVar13);
        s sVar = new s();
        oj0.a aVar14 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(C2009e6.class), null, sVar, dVar, kotlin.collections.u.n()));
        module.f(aVar14);
        rj0.a.b(new KoinDefinition(module, aVar14), null);
        z30.p pVar9 = new z30.p() { // from class: aa0.d1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.J1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar15 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(e7.class), null, pVar9, dVar, kotlin.collections.u.n()));
        module.f(aVar15);
        new KoinDefinition(module, aVar15);
        z30.p pVar10 = new z30.p() { // from class: aa0.e1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.K1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar16 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(g6.class), null, pVar10, dVar, kotlin.collections.u.n()));
        module.f(aVar16);
        new KoinDefinition(module, aVar16);
        z30.p pVar11 = new z30.p() { // from class: aa0.f1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.L1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar17 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(e4.class), null, pVar11, dVar, kotlin.collections.u.n()));
        module.f(aVar17);
        new KoinDefinition(module, aVar17);
        z30.p pVar12 = new z30.p() { // from class: aa0.g0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.M1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar18 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(wc0.t.class), null, pVar12, dVar, kotlin.collections.u.n()));
        module.f(aVar18);
        new KoinDefinition(module, aVar18);
        t tVar = new t();
        oj0.a aVar19 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.credentials.reset.a.class), null, tVar, dVar, kotlin.collections.u.n()));
        module.f(aVar19);
        rj0.a.b(new KoinDefinition(module, aVar19), null);
        z30.p pVar13 = new z30.p() { // from class: aa0.h0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.N1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar20 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(wb0.r0.class), null, pVar13, dVar, kotlin.collections.u.n()));
        module.f(aVar20);
        new KoinDefinition(module, aVar20);
        z30.p pVar14 = new z30.p() { // from class: aa0.i0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.O1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar21 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(he0.o0.class), null, pVar14, dVar, kotlin.collections.u.n()));
        module.f(aVar21);
        new KoinDefinition(module, aVar21);
        u uVar = new u();
        oj0.a aVar22 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(v5.class), null, uVar, dVar, kotlin.collections.u.n()));
        module.f(aVar22);
        rj0.a.b(new KoinDefinition(module, aVar22), null);
        j jVar = new j();
        oj0.a aVar23 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(kb0.u0.class), null, jVar, dVar, kotlin.collections.u.n()));
        module.f(aVar23);
        rj0.a.b(new KoinDefinition(module, aVar23), null);
        k kVar = new k();
        oj0.a aVar24 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(t2.class), null, kVar, dVar, kotlin.collections.u.n()));
        module.f(aVar24);
        rj0.a.b(new KoinDefinition(module, aVar24), null);
        z30.p pVar15 = new z30.p() { // from class: aa0.j0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.Q1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar25 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(d3.class), null, pVar15, dVar, kotlin.collections.u.n()));
        module.f(aVar25);
        new KoinDefinition(module, aVar25);
        z30.p pVar16 = new z30.p() { // from class: aa0.k0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.R1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar26 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ae0.w.class), null, pVar16, dVar, kotlin.collections.u.n()));
        module.f(aVar26);
        new KoinDefinition(module, aVar26);
        z30.p pVar17 = new z30.p() { // from class: aa0.m0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.S1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar27 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ae0.g.class), null, pVar17, dVar, kotlin.collections.u.n()));
        module.f(aVar27);
        new KoinDefinition(module, aVar27);
        z30.p pVar18 = new z30.p() { // from class: aa0.n0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.T1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar28 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(wd0.j.class), null, pVar18, dVar, kotlin.collections.u.n()));
        module.f(aVar28);
        new KoinDefinition(module, aVar28);
        z30.p pVar19 = new z30.p() { // from class: aa0.o0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.U1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar29 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(td0.i.class), null, pVar19, dVar, kotlin.collections.u.n()));
        module.f(aVar29);
        new KoinDefinition(module, aVar29);
        z30.p pVar20 = new z30.p() { // from class: aa0.p0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.V1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar30 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(zd0.i1.class), null, pVar20, dVar, kotlin.collections.u.n()));
        module.f(aVar30);
        new KoinDefinition(module, aVar30);
        z30.p pVar21 = new z30.p() { // from class: aa0.q0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.W1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar31 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(h4.class), null, pVar21, dVar, kotlin.collections.u.n()));
        module.f(aVar31);
        new KoinDefinition(module, aVar31);
        z30.p pVar22 = new z30.p() { // from class: aa0.s0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.X1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar32 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ec0.r.class), null, pVar22, dVar, kotlin.collections.u.n()));
        module.f(aVar32);
        new KoinDefinition(module, aVar32);
        z30.p pVar23 = new z30.p() { // from class: aa0.t0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.Y1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar33 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(w3.class), null, pVar23, dVar, kotlin.collections.u.n()));
        module.f(aVar33);
        new KoinDefinition(module, aVar33);
        z30.p pVar24 = new z30.p() { // from class: aa0.u0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.Z1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar34 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(bd0.m0.class), null, pVar24, dVar, kotlin.collections.u.n()));
        module.f(aVar34);
        new KoinDefinition(module, aVar34);
        z30.p pVar25 = new z30.p() { // from class: aa0.v0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.a2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar35 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(zb0.n2.class), null, pVar25, dVar, kotlin.collections.u.n()));
        module.f(aVar35);
        new KoinDefinition(module, aVar35);
        l lVar = new l();
        oj0.a aVar36 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(qc0.r.class), null, lVar, dVar, kotlin.collections.u.n()));
        module.f(aVar36);
        rj0.a.b(new KoinDefinition(module, aVar36), null);
        z30.p pVar26 = new z30.p() { // from class: aa0.x0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.b2((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.a aVar37 = new oj0.a(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(kk0.b.class), null, pVar26, dVar, kotlin.collections.u.n()));
        module.f(aVar37);
        new KoinDefinition(module, aVar37);
        return l30.j0.f45804a;
    }

    public static final qj0.a H0() {
        return f1307b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.ui.home.d H1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.app.ui.home.d(fj0.e.a(viewModel), (ba0.b) viewModel.b(kotlin.jvm.internal.o0.c(ba0.b.class), null, null), (na0.o) viewModel.b(kotlin.jvm.internal.o0.c(na0.o.class), null, null), (gz.a) viewModel.b(kotlin.jvm.internal.o0.c(gz.a.class), null, null), (na0.x) viewModel.b(kotlin.jvm.internal.o0.c(na0.x.class), null, null), (na0.g0) viewModel.b(kotlin.jvm.internal.o0.c(na0.g0.class), null, null), (ASWCriteo) viewModel.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null), (ie0.i0) viewModel.b(kotlin.jvm.internal.o0.c(ie0.i0.class), null, null), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (ie0.c0) viewModel.b(kotlin.jvm.internal.o0.c(ie0.c0.class), null, null));
    }

    public static final qj0.a I0() {
        return f1308c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ra0.m1 I1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new ra0.m1(fj0.e.a(viewModel), (ra0.r1) viewModel.b(kotlin.jvm.internal.o0.c(ra0.r1.class), null, null), (nl.kruidvat.customer.utils.e0) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.e0.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null));
    }

    public static final qj0.a J0() {
        return f1313h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e7 J1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new e7(fj0.e.a(viewModel), (C1993c6) viewModel.b(kotlin.jvm.internal.o0.c(C1993c6.class), null, null));
    }

    public static final qj0.a K0() {
        return f1306a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g6 K1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new g6(fj0.e.a(viewModel), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.c0) viewModel.b(kotlin.jvm.internal.o0.c(na0.c0.class), null, null), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.u) viewModel.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.r) viewModel.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (qb0.c) viewModel.b(kotlin.jvm.internal.o0.c(qb0.c.class), null, null), (qb0.b) viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (tc0.c) viewModel.b(kotlin.jvm.internal.o0.c(tc0.c.class), null, null), (le0.e) viewModel.b(kotlin.jvm.internal.o0.c(le0.e.class), null, null), (ASWCriteo) viewModel.b(kotlin.jvm.internal.o0.c(ASWCriteo.class), null, null), (le0.b) viewModel.b(kotlin.jvm.internal.o0.c(le0.b.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.g1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.M0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Singleton;
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(DataStore.class), null, pVar, dVar, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        z30.p pVar2 = new z30.p() { // from class: aa0.i1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.N0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar2 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ba0.b.class), null, pVar2, dVar, kotlin.collections.u.n()));
        module.f(hVar2);
        if (module.get_createdAtStart()) {
            module.h(hVar2);
        }
        new KoinDefinition(module, hVar2);
        z30.p pVar3 = new z30.p() { // from class: aa0.j1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.O0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar3 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(qb0.b.class), null, pVar3, dVar, kotlin.collections.u.n()));
        module.f(hVar3);
        if (module.get_createdAtStart()) {
            module.h(hVar3);
        }
        new KoinDefinition(module, hVar3);
        z30.p pVar4 = new z30.p() { // from class: aa0.k1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.P0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar4 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(qb0.c.class), null, pVar4, dVar, kotlin.collections.u.n()));
        module.f(hVar4);
        if (module.get_createdAtStart()) {
            module.h(hVar4);
        }
        new KoinDefinition(module, hVar4);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e4 L1(xj0.a viewModel, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(params, "params");
        return new e4(fj0.e.a(viewModel), (ProductListParams) params.b(0), (na0.c0) viewModel.b(kotlin.jvm.internal.o0.c(na0.c0.class), null, null), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.u) viewModel.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.r) viewModel.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (ba0.b) viewModel.b(kotlin.jvm.internal.o0.c(ba0.b.class), null, null), (qb0.b) viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (le0.e) viewModel.b(kotlin.jvm.internal.o0.c(le0.e.class), null, null), (nl.kruidvat.customer.utils.n) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null), (qb0.b) viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (le0.b) viewModel.b(kotlin.jvm.internal.o0.c(le0.b.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataStore M0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return ba0.c.a(fj0.e.b(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wc0.t M1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new wc0.t((na0.m) viewModel.b(kotlin.jvm.internal.o0.c(na0.m.class), null, null), (na0.j) viewModel.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ba0.b N0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ba0.b((DataStore) single.b(kotlin.jvm.internal.o0.c(DataStore.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wb0.r0 N1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new wb0.r0(fj0.e.a(viewModel), (nl.kruidvat.customer.app.ui.main.b) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.main.b.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qb0.b O0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new qb0.b(fj0.e.b(single), (DataStore) single.b(kotlin.jvm.internal.o0.c(DataStore.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final he0.o0 O1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new he0.o0(fj0.e.a(viewModel), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (qb0.b) viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (na0.u) viewModel.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.r) viewModel.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qb0.c P0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new qb0.c(fj0.e.b(single), (DataStore) single.b(kotlin.jvm.internal.o0.c(DataStore.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jc0.b1 P1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new jc0.b1(fj0.e.a(viewModel), (na0.n) viewModel.b(kotlin.jvm.internal.o0.c(na0.n.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q0(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.l1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.R0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Singleton;
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(na0.o.class), null, pVar, dVar, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        z30.p pVar2 = new z30.p() { // from class: aa0.v1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.S0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar2 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.n.class), null, pVar2, dVar, kotlin.collections.u.n()));
        module.f(hVar2);
        if (module.get_createdAtStart()) {
            module.h(hVar2);
        }
        new KoinDefinition(module, hVar2);
        z30.p pVar3 = new z30.p() { // from class: aa0.w1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.b1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar3 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.m.class), null, pVar3, dVar, kotlin.collections.u.n()));
        module.f(hVar3);
        if (module.get_createdAtStart()) {
            module.h(hVar3);
        }
        new KoinDefinition(module, hVar3);
        z30.p pVar4 = new z30.p() { // from class: aa0.x1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.c1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar4 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.v.class), null, pVar4, dVar, kotlin.collections.u.n()));
        module.f(hVar4);
        if (module.get_createdAtStart()) {
            module.h(hVar4);
        }
        new KoinDefinition(module, hVar4);
        z30.p pVar5 = new z30.p() { // from class: aa0.y1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.d1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar5 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.f.class), null, pVar5, dVar, kotlin.collections.u.n()));
        module.f(hVar5);
        if (module.get_createdAtStart()) {
            module.h(hVar5);
        }
        new KoinDefinition(module, hVar5);
        z30.p pVar6 = new z30.p() { // from class: aa0.z1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.e1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar6 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.l0.class), null, pVar6, dVar, kotlin.collections.u.n()));
        module.f(hVar6);
        if (module.get_createdAtStart()) {
            module.h(hVar6);
        }
        new KoinDefinition(module, hVar6);
        z30.p pVar7 = new z30.p() { // from class: aa0.a2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.f1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar7 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.i.class), null, pVar7, dVar, kotlin.collections.u.n()));
        module.f(hVar7);
        if (module.get_createdAtStart()) {
            module.h(hVar7);
        }
        new KoinDefinition(module, hVar7);
        z30.p pVar8 = new z30.p() { // from class: aa0.b2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.g1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar8 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.u.class), null, pVar8, dVar, kotlin.collections.u.n()));
        module.f(hVar8);
        if (module.get_createdAtStart()) {
            module.h(hVar8);
        }
        new KoinDefinition(module, hVar8);
        a aVar = new a();
        uj0.c cVarA2 = companion.a();
        mj0.d dVar2 = mj0.d.Factory;
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(cVarA2, kotlin.jvm.internal.o0.c(na0.c0.class), null, aVar, dVar2, kotlin.collections.u.n()));
        module.f(aVar2);
        rj0.a.b(new KoinDefinition(module, aVar2), null);
        z30.p pVar9 = new z30.p() { // from class: aa0.c2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.h1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar9 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.g0.class), null, pVar9, dVar, kotlin.collections.u.n()));
        module.f(hVar9);
        if (module.get_createdAtStart()) {
            module.h(hVar9);
        }
        new KoinDefinition(module, hVar9);
        z30.p pVar10 = new z30.p() { // from class: aa0.e2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.i1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar10 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.x.class), null, pVar10, dVar, kotlin.collections.u.n()));
        module.f(hVar10);
        if (module.get_createdAtStart()) {
            module.h(hVar10);
        }
        new KoinDefinition(module, hVar10);
        z30.p pVar11 = new z30.p() { // from class: aa0.m1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.T0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar11 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.r.class), null, pVar11, dVar, kotlin.collections.u.n()));
        module.f(hVar11);
        if (module.get_createdAtStart()) {
            module.h(hVar11);
        }
        new KoinDefinition(module, hVar11);
        z30.p pVar12 = new z30.p() { // from class: aa0.n1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.U0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar12 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.y.class), null, pVar12, dVar, kotlin.collections.u.n()));
        module.f(hVar12);
        if (module.get_createdAtStart()) {
            module.h(hVar12);
        }
        new KoinDefinition(module, hVar12);
        z30.p pVar13 = new z30.p() { // from class: aa0.o1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.V0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar13 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(C2180d.class), null, pVar13, dVar, kotlin.collections.u.n()));
        module.f(hVar13);
        if (module.get_createdAtStart()) {
            module.h(hVar13);
        }
        new KoinDefinition(module, hVar13);
        z30.p pVar14 = new z30.p() { // from class: aa0.p1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.W0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar3 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.f0.class), null, pVar14, dVar2, kotlin.collections.u.n()));
        module.f(aVar3);
        new KoinDefinition(module, aVar3);
        z30.p pVar15 = new z30.p() { // from class: aa0.q1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.X0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar14 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.j.class), null, pVar15, dVar, kotlin.collections.u.n()));
        module.f(hVar14);
        if (module.get_createdAtStart()) {
            module.h(hVar14);
        }
        new KoinDefinition(module, hVar14);
        z30.p pVar16 = new z30.p() { // from class: aa0.r1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.Y0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar15 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(zb0.p2.class), null, pVar16, dVar, kotlin.collections.u.n()));
        module.f(hVar15);
        if (module.get_createdAtStart()) {
            module.h(hVar15);
        }
        new KoinDefinition(module, hVar15);
        z30.p pVar17 = new z30.p() { // from class: aa0.t1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.Z0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar16 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.k.class), null, pVar17, dVar, kotlin.collections.u.n()));
        module.f(hVar16);
        if (module.get_createdAtStart()) {
            module.h(hVar16);
        }
        new KoinDefinition(module, hVar16);
        c cVar = new c();
        oj0.h<?> hVar17 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(na0.p.class), null, cVar, dVar, kotlin.collections.u.n()));
        module.f(hVar17);
        if (module.get_createdAtStart()) {
            module.h(hVar17);
        }
        rj0.a.b(new KoinDefinition(module, hVar17), null);
        z30.l lVar = new z30.l() { // from class: aa0.u1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o2.a1((mj0.b) obj);
            }
        };
        b bVar = new b();
        oj0.h<?> hVar18 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(f80.b.class), null, bVar, dVar, kotlin.collections.u.n()));
        module.f(hVar18);
        if (module.get_createdAtStart()) {
            module.h(hVar18);
        }
        rj0.a.b(new KoinDefinition(module, hVar18), lVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d3 Q1(xj0.a viewModel, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(params, "params");
        return new d3(fj0.e.a(viewModel), (com.ovolab.aswgandalf.repository.e) viewModel.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null), (String) params.b(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.o R0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.o(fj0.e.b(single), (com.ovolab.aswgandalf.repository.e) single.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae0.w R1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new ae0.w(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.n S0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.n(fj0.e.b(single), (com.ovolab.aswgandalf.repository.e) single.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae0.g S1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new ae0.g(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.r T0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.r((ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wd0.j T1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new wd0.j(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.y U0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.y(fj0.e.b(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final td0.i U1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new td0.i(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2180d V0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new C2180d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zd0.i1 V1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new zd0.i1(fj0.e.a(viewModel), (zd0.h) viewModel.b(kotlin.jvm.internal.o0.c(zd0.h.class), null, null), (nl.kruidvat.customer.utils.e0) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.e0.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.f0 W0(xj0.a factory, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(params, "params");
        return new na0.f0((Shop4NopType) params.b(0), (nl.kruidvat.customer.utils.n) factory.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h4 W1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new h4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.j X0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ec0.r X1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new ec0.r((ub0.a) viewModel.b(kotlin.jvm.internal.o0.c(ub0.a.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb0.p2 Y0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new zb0.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w3 Y1(xj0.a viewModel, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(params, "params");
        return new w3(fj0.e.a(viewModel), (OrderDetailsParams) params.b(0), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (qb0.b) viewModel.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.r) viewModel.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (na0.u) viewModel.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (nl.kruidvat.customer.app.core.c) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.k Z0(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bd0.m0 Z1(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new bd0.m0(fj0.e.a(viewModel), (ie0.l0) viewModel.b(kotlin.jvm.internal.o0.c(ie0.l0.class), null, null), (na0.j) viewModel.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a1(mj0.b singleOf) {
        kotlin.jvm.internal.s.i(singleOf, "$this$singleOf");
        rj0.a.a(singleOf);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zb0.n2 a2(xj0.a viewModel, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(params, "params");
        return new zb0.n2(fj0.e.b(viewModel), (String) params.b(0), (ie0.z) viewModel.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null), (ie0.u) viewModel.b(kotlin.jvm.internal.o0.c(ie0.u.class), null, null), (com.ovolab.aswgandalf.repository.e) viewModel.b(kotlin.jvm.internal.o0.c(com.ovolab.aswgandalf.repository.e.class), null, null), (na0.f) viewModel.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.l0) viewModel.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.r) viewModel.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (na0.u) viewModel.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.k) viewModel.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) viewModel.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.m b1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.m((na0.v) single.b(kotlin.jvm.internal.o0.c(na0.v.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kk0.b b2(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new kk0.b(fj0.e.a(viewModel), (gz.a) viewModel.b(kotlin.jvm.internal.o0.c(gz.a.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.v c1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.v((na0.j) single.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yc0.n c2(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new yc0.n((na0.j) viewModel.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.f d1(xj0.a single, DefinitionParameters it) throws dj0.a {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        Application applicationA = fj0.e.a(single);
        kotlin.jvm.internal.s.g(applicationA, "null cannot be cast to non-null type nl.kruidvat.customer.app.core.KVApp");
        return new na0.f((KVApp) applicationA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ab0.n d2(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new ab0.n((Application) viewModel.b(kotlin.jvm.internal.o0.c(Application.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.l0 e1(xj0.a single, DefinitionParameters it) throws dj0.a {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        Context contextB = fj0.e.b(single);
        Application applicationA = fj0.e.a(single);
        kotlin.jvm.internal.s.g(applicationA, "null cannot be cast to non-null type nl.kruidvat.customer.app.core.KVApp");
        return new na0.l0(contextB, (KVApp) applicationA, (ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null), (na0.f) single.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc0.h0 e2(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new fc0.h0(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.i f1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.i((ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb0.n f2(xj0.a viewModel, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(viewModel, "$this$viewModel");
        kotlin.jvm.internal.s.i(it, "it");
        return new yb0.n(fj0.e.a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.u g1(xj0.a single, DefinitionParameters it) throws dj0.a {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        Context contextB = fj0.e.b(single);
        Application applicationA = fj0.e.a(single);
        kotlin.jvm.internal.s.g(applicationA, "null cannot be cast to non-null type nl.kruidvat.customer.app.core.KVApp");
        return new na0.u(contextB, (KVApp) applicationA, (ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.g0 h1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new na0.g0((ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null), (nl.kruidvat.customer.utils.n) single.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final na0.x i1(xj0.a single, DefinitionParameters it) throws dj0.a {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        Application applicationA = fj0.e.a(single);
        kotlin.jvm.internal.s.g(applicationA, "null cannot be cast to non-null type nl.kruidvat.customer.app.core.KVApp");
        return new na0.x((KVApp) applicationA, (ApiManager) single.b(kotlin.jvm.internal.o0.c(ApiManager.class), null, null), (ba0.b) single.b(kotlin.jvm.internal.o0.c(ba0.b.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j1(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.l2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.k1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = vj0.d.INSTANCE;
        uj0.c cVarA = companion.a();
        mj0.d dVar = mj0.d.Singleton;
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(cVarA, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.main.b.class), null, pVar, dVar, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        z30.p pVar2 = new z30.p() { // from class: aa0.v
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.l1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar2 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.h.class), null, pVar2, dVar, kotlin.collections.u.n()));
        module.f(hVar2);
        if (module.get_createdAtStart()) {
            module.h(hVar2);
        }
        new KoinDefinition(module, hVar2);
        z30.p pVar3 = new z30.p() { // from class: aa0.w
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.t1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar3 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ra0.r1.class), null, pVar3, dVar, kotlin.collections.u.n()));
        module.f(hVar3);
        if (module.get_createdAtStart()) {
            module.h(hVar3);
        }
        new KoinDefinition(module, hVar3);
        z30.p pVar4 = new z30.p() { // from class: aa0.x
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.u1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        uj0.c cVarA2 = companion.a();
        mj0.d dVar2 = mj0.d.Factory;
        oj0.b<?> aVar = new oj0.a<>(new mj0.b(cVarA2, kotlin.jvm.internal.o0.c(ie0.c0.class), null, pVar4, dVar2, kotlin.collections.u.n()));
        module.f(aVar);
        new KoinDefinition(module, aVar);
        z30.p pVar5 = new z30.p() { // from class: aa0.y
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.v1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar4 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.a.class), null, pVar5, dVar, kotlin.collections.u.n()));
        module.f(hVar4);
        if (module.get_createdAtStart()) {
            module.h(hVar4);
        }
        new KoinDefinition(module, hVar4);
        z30.p pVar6 = new z30.p() { // from class: aa0.z
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.w1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar5 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.w.class), null, pVar6, dVar, kotlin.collections.u.n()));
        module.f(hVar5);
        if (module.get_createdAtStart()) {
            module.h(hVar5);
        }
        new KoinDefinition(module, hVar5);
        z30.p pVar7 = new z30.p() { // from class: aa0.b0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.x1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar6 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.v.class), null, pVar7, dVar, kotlin.collections.u.n()));
        module.f(hVar6);
        if (module.get_createdAtStart()) {
            module.h(hVar6);
        }
        new KoinDefinition(module, hVar6);
        z30.p pVar8 = new z30.p() { // from class: aa0.c0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.y1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar7 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(C1993c6.class), null, pVar8, dVar, kotlin.collections.u.n()));
        module.f(hVar7);
        if (module.get_createdAtStart()) {
            module.h(hVar7);
        }
        new KoinDefinition(module, hVar7);
        z30.p pVar9 = new z30.p() { // from class: aa0.d0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.z1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar8 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.o0.class), null, pVar9, dVar, kotlin.collections.u.n()));
        module.f(hVar8);
        if (module.get_createdAtStart()) {
            module.h(hVar8);
        }
        new KoinDefinition(module, hVar8);
        z30.p pVar10 = new z30.p() { // from class: aa0.e0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.A1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar9 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.x.class), null, pVar10, dVar, kotlin.collections.u.n()));
        module.f(hVar9);
        if (module.get_createdAtStart()) {
            module.h(hVar9);
        }
        new KoinDefinition(module, hVar9);
        z30.p pVar11 = new z30.p() { // from class: aa0.m2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.m1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar10 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.notifications.a.class), null, pVar11, dVar, kotlin.collections.u.n()));
        module.f(hVar10);
        if (module.get_createdAtStart()) {
            module.h(hVar10);
        }
        new KoinDefinition(module, hVar10);
        z30.p pVar12 = new z30.p() { // from class: aa0.n2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.n1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar11 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ub0.a.class), null, pVar12, dVar, kotlin.collections.u.n()));
        module.f(hVar11);
        if (module.get_createdAtStart()) {
            module.h(hVar11);
        }
        new KoinDefinition(module, hVar11);
        z30.p pVar13 = new z30.p() { // from class: aa0.q
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.o1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar12 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(zd0.h.class), null, pVar13, dVar, kotlin.collections.u.n()));
        module.f(hVar12);
        if (module.get_createdAtStart()) {
            module.h(hVar12);
        }
        new KoinDefinition(module, hVar12);
        e eVar = new e();
        oj0.h<?> hVar13 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(le0.e.class), null, eVar, dVar, kotlin.collections.u.n()));
        module.f(hVar13);
        if (module.get_createdAtStart()) {
            module.h(hVar13);
        }
        rj0.a.b(new KoinDefinition(module, hVar13), null);
        d dVar3 = new d();
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(le0.b.class), null, dVar3, dVar2, kotlin.collections.u.n()));
        module.f(aVar2);
        rj0.a.b(new KoinDefinition(module, aVar2), null);
        z30.p pVar14 = new z30.p() { // from class: aa0.r
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.p1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar14 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.i0.class), null, pVar14, dVar, kotlin.collections.u.n()));
        module.f(hVar14);
        if (module.get_createdAtStart()) {
            module.h(hVar14);
        }
        new KoinDefinition(module, hVar14);
        z30.p pVar15 = new z30.p() { // from class: aa0.s
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.q1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar3 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(b3.class), null, pVar15, dVar2, kotlin.collections.u.n()));
        module.f(aVar3);
        new KoinDefinition(module, aVar3);
        z30.p pVar16 = new z30.p() { // from class: aa0.t
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.r1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar4 = new oj0.a<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.l0.class), null, pVar16, dVar2, kotlin.collections.u.n()));
        module.f(aVar4);
        new KoinDefinition(module, aVar4);
        z30.p pVar17 = new z30.p() { // from class: aa0.u
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.s1((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar15 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(tc0.c.class), null, pVar17, dVar, kotlin.collections.u.n()));
        module.f(hVar15);
        if (module.get_createdAtStart()) {
            module.h(hVar15);
        }
        new KoinDefinition(module, hVar15);
        f fVar = new f();
        oj0.h<?> hVar16 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.z.class), null, fVar, dVar, kotlin.collections.u.n()));
        module.f(hVar16);
        if (module.get_createdAtStart()) {
            module.h(hVar16);
        }
        rj0.a.b(new KoinDefinition(module, hVar16), null);
        g gVar = new g();
        oj0.h<?> hVar17 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.u.class), null, gVar, dVar, kotlin.collections.u.n()));
        module.f(hVar17);
        if (module.get_createdAtStart()) {
            module.h(hVar17);
        }
        rj0.a.b(new KoinDefinition(module, hVar17), null);
        h hVar18 = new h();
        oj0.h<?> hVar19 = new oj0.h<>(new mj0.b(companion.a(), kotlin.jvm.internal.o0.c(ie0.q0.class), null, hVar18, dVar, kotlin.collections.u.n()));
        module.f(hVar19);
        if (module.get_createdAtStart()) {
            module.h(hVar19);
        }
        rj0.a.b(new KoinDefinition(module, hVar19), null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.ui.main.b k1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.app.ui.main.b(fj0.e.b(single), (na0.f) single.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.h l1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.h(fj0.e.a(single), (na0.i) single.b(kotlin.jvm.internal.o0.c(na0.i.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.notifications.a m1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new nl.kruidvat.customer.app.notifications.a(fj0.e.b(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ub0.a n1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ub0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zd0.h o1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new zd0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.i0 p1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.i0(fj0.e.b(single), f70.p0.a(f70.e1.b()), (na0.f) single.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.l0) single.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.r) single.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (na0.u) single.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.k) single.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) single.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null), null, 256, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b3 q1(xj0.a factory, DefinitionParameters params) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(params, "params");
        return new b3(fj0.e.b(factory), (a3) params.b(0), (na0.a) params.b(1), (ba0.b) factory.b(kotlin.jvm.internal.o0.c(ba0.b.class), null, null), (nl.kruidvat.customer.app.notifications.a) factory.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.notifications.a.class), null, null), (na0.f) factory.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.l0) factory.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.u) factory.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.r) factory.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (qb0.b) factory.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null), (na0.y) factory.b(kotlin.jvm.internal.o0.c(na0.y.class), null, null), (ie0.z) factory.b(kotlin.jvm.internal.o0.c(ie0.z.class), null, null), (ie0.u) factory.b(kotlin.jvm.internal.o0.c(ie0.u.class), null, null), (na0.k) factory.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) factory.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.l0 r1(xj0.a factory, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.l0((na0.f) factory.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (na0.l0) factory.b(kotlin.jvm.internal.o0.c(na0.l0.class), null, null), (na0.r) factory.b(kotlin.jvm.internal.o0.c(na0.r.class), null, null), (na0.u) factory.b(kotlin.jvm.internal.o0.c(na0.u.class), null, null), (na0.k) factory.b(kotlin.jvm.internal.o0.c(na0.k.class), null, null), (nl.kruidvat.customer.app.core.c) factory.b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tc0.c s1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new tc0.c(fj0.e.b(single), (na0.j) single.b(kotlin.jvm.internal.o0.c(na0.j.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ra0.r1 t1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ra0.r1(fj0.e.b(single));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.c0 u1(xj0.a factory, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(factory, "$this$factory");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.c0((na0.v) factory.b(kotlin.jvm.internal.o0.c(na0.v.class), null, null), (ie0.a) factory.b(kotlin.jvm.internal.o0.c(ie0.a.class), null, null), (ie0.w) factory.b(kotlin.jvm.internal.o0.c(ie0.w.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.a v1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.w w1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.v x1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.v((na0.v) single.b(kotlin.jvm.internal.o0.c(na0.v.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1993c6 y1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new C1993c6((na0.f) single.b(kotlin.jvm.internal.o0.c(na0.f.class), null, null), (qb0.b) single.b(kotlin.jvm.internal.o0.c(qb0.b.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z0(qj0.a module) {
        kotlin.jvm.internal.s.i(module, "$this$module");
        z30.p pVar = new z30.p() { // from class: aa0.j2
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return o2.A0((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.h<?> hVar = new oj0.h<>(new mj0.b(vj0.d.INSTANCE.a(), kotlin.jvm.internal.o0.c(fd0.c.class), null, pVar, mj0.d.Singleton, kotlin.collections.u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ie0.o0 z1(xj0.a single, DefinitionParameters it) {
        kotlin.jvm.internal.s.i(single, "$this$single");
        kotlin.jvm.internal.s.i(it, "it");
        return new ie0.o0(fj0.e.b(single));
    }
}
