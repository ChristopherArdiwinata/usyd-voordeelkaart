package qc0;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import f70.o0;
import i70.b0;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: MaintenanceViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lqc0/r;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ll30/j0;", "u", "Li70/b0;", "Lqc0/q;", "b", "Li70/b0;", "_uiState", "Li70/p0;", "c", "Li70/p0;", "t", "()Li70/p0;", "uiState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<MaintenanceUiState> _uiState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<MaintenanceUiState> uiState;

    /* JADX INFO: compiled from: MaintenanceViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.maintenance.MaintenanceViewModel$1", f = "MaintenanceViewModel.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62732a;

        /* JADX INFO: renamed from: qc0.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaintenanceViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.maintenance.MaintenanceViewModel$1$1", f = "MaintenanceViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 2, 0})
        static final class C0975a extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f62735b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f62736c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0975a(r rVar, Continuation<? super C0975a> continuation) {
                super(2, continuation);
                this.f62736c = rVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0975a c0975a = new C0975a(this.f62736c, continuation);
                c0975a.f62735b = ((Boolean) obj).booleanValue();
                return c0975a;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super j0> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                boolean z11 = this.f62735b;
                q30.b.f();
                if (this.f62734a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (z11) {
                    this.f62736c.u();
                }
                return j0.f45804a;
            }

            public final Object invoke(boolean z11, Continuation<? super j0> continuation) {
                return ((C0975a) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62732a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g<Boolean> gVarO = KVApp.INSTANCE.get().O();
                C0975a c0975a = new C0975a(r.this, null);
                this.f62732a = 1;
                if (i70.i.j(gVarO, c0975a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MaintenanceViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62737a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.REGULAR_SEASON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.BLACK_FRIDAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62737a = iArr;
        }
    }

    public r() {
        b0<MaintenanceUiState> b0VarA = r0.a(new MaintenanceUiState(null, 1, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        f70.k.d(e1.a(this), null, null, new a(null), 3, null);
    }

    public final p0<MaintenanceUiState> t() {
        return this.uiState;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u() {
        /*
            r4 = this;
            nl.kruidvat.customer.app.core.KVApp$a r0 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r0 = r0.get()
            nl.kruidvat.customer.app.core.KVApp r0 = (nl.kruidvat.customer.app.core.KVApp) r0
            java.lang.String r1 = "MaintenanceType"
            java.lang.String r0 = r0.getConfigurationString(r1)
            r1 = 0
            if (r0 == 0) goto L19
            qc0.p r0 = qc0.p.valueOf(r0)     // Catch: java.lang.Exception -> L16
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 != 0) goto L1b
        L19:
            qc0.p r0 = qc0.p.REGULAR_SEASON
        L1b:
            int[] r2 = qc0.r.b.f62737a
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 1
            if (r0 == r2) goto L6a
            r2 = 2
            if (r0 != r2) goto L64
            nl.kruidvat.customer.app.core.KVApp$a r0 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.app.ConsumerApp r0 = r0.get()
            nl.kruidvat.customer.app.core.KVApp r0 = (nl.kruidvat.customer.app.core.KVApp) r0
            aa0.a r2 = aa0.a.MaintenanceBlackFriday
            java.lang.Object r0 = r0.E(r2)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L5e
            java.lang.String r2 = nl.kruidvat.customer.app.core.b.c()
            java.lang.Object r0 = r0.get(r2)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L5e
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            com.google.gson.Gson r2 = new com.google.gson.Gson
            r2.<init>()
            java.lang.String r0 = r2.toJson(r0)
            java.lang.Class<qc0.a> r2 = qc0.BlackFridayMaintenanceParams.class
            java.lang.Object r0 = r1.fromJson(r0, r2)
            r1 = r0
            qc0.a r1 = (qc0.BlackFridayMaintenanceParams) r1
        L5e:
            qc0.o$a r0 = new qc0.o$a
            r0.<init>(r1)
            goto L6c
        L64:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L6a:
            qc0.o$b r0 = qc0.o.b.f62728a
        L6c:
            i70.b0<qc0.q> r1 = r4._uiState
        L6e:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            qc0.q r3 = (qc0.MaintenanceUiState) r3
            qc0.q r3 = r3.a(r0)
            boolean r2 = r1.d(r2, r3)
            if (r2 == 0) goto L6e
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qc0.r.u():void");
    }
}
