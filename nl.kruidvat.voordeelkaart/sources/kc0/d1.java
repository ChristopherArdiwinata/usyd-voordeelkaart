package kc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.ext.MapExtKt;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController;
import com.ovolab.asw.consumer2.network.network.controller.GenericController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l4.SnapshotStateMap;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.KVUtils;

/* JADX INFO: compiled from: FormUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\\\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\b2\"\b\u0002\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012JU\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\b2\"\b\u0002\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u00020\u000f2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"JV\u0010*\u001a$\u0012\u0006\b\u0001\u0012\u00020'\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020'0(0&j\b\u0012\u0004\u0012\u00020'`)2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH\u0094@¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\f¢\u0006\u0004\b-\u0010.R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00108R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020;0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b0:8\u0006¢\u0006\f\n\u0004\b\u001f\u0010=\u001a\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010H\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lkc0/d1;", "", "Lda0/g;", "formID", "", "isAuthenticated", "<init>", "(Lda0/g;Z)V", "", "", "", "default", "", "Lkotlin/Function1;", "Lkc0/a1;", "Ll30/j0;", "onCustomizeSteps", "o", "(Lda0/g;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "m", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/util/List;Ljava/util/Map;)V", "", "updatedData", "index", "q", "(Ljava/util/Map;I)V", "key", "h", "(Ljava/lang/String;)Ljava/lang/Object;", "g", "()Ljava/util/Map;", "r", "()V", "url", "method", "dto", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lve0/e0;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stepIndex", "k", "(I)Ljava/lang/String;", "a", "Lda0/g;", "b", "Z", "Lp30/h;", "c", "Lp30/h;", "coroutineContext", "Lf70/o0;", "Lf70/o0;", "coroutineScope", "Li70/b0;", "Lkc0/b1;", "e", "Li70/b0;", "_uiState", "Li70/p0;", "f", "Li70/p0;", "l", "()Li70/p0;", "uiState", "i", "()Li70/b0;", "formStepsUseCases", "Ll30/m;", "j", "()Ljava/lang/String;", "formSubmitBaseUrl", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private da0.g formID;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isAuthenticated;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p30.h coroutineContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<FormUIState> _uiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<FormUIState> uiState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<List<a1>> formStepsUseCases;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m formSubmitBaseUrl;

    /* JADX INFO: compiled from: FormUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormUseCase", f = "FormUseCase.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "load", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f43994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f43995e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f43997g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f43995e = obj;
            this.f43997g |= Integer.MIN_VALUE;
            return d1.this.o(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: FormUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormUseCase$submit$3", f = "FormUseCase.kt", l = {141}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43998a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Form f44000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f44001d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Form form, Map<String, ? extends Object> map, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44000c = form;
            this.f44001d = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d1.this.new b(this.f44000c, this.f44001d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            FormUIState formUIState;
            boolean zIsSuccessful;
            Exception exception;
            Object objF = q30.b.f();
            int i11 = this.f43998a;
            if (i11 == 0) {
                l30.v.b(obj);
                d1 d1Var = d1.this;
                String str = d1Var.j() + this.f44000c.getSubmit();
                String submitMethod = this.f44000c.getSubmitMethod();
                Map<String, ? extends Object> map = this.f44001d;
                this.f43998a = 1;
                obj = d1Var.d(str, submitMethod, map, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            ResponseApi responseApi = (ResponseApi) obj;
            i70.b0 b0Var = d1.this._uiState;
            do {
                value = b0Var.getValue();
                formUIState = (FormUIState) value;
                zIsSuccessful = responseApi.isSuccessful();
                exception = responseApi.getException();
            } while (!b0Var.d(value, FormUIState.b(formUIState, null, null, null, zIsSuccessful, false, null, exception != null ? fa0.e.g(exception, null, null, 3, null) : null, 39, null)));
            return l30.j0.f45804a;
        }
    }

    public d1(da0.g gVar, boolean z11) {
        this.formID = gVar;
        this.isAuthenticated = z11;
        p30.h hVarPlus = f70.w2.b(null, 1, null).plus(f70.e1.a());
        this.coroutineContext = hVarPlus;
        this.coroutineScope = f70.p0.a(hVarPlus);
        i70.b0<FormUIState> b0VarA = i70.r0.a(new FormUIState(null, null, null, false, false, null, null, 127, null));
        this._uiState = b0VarA;
        this.uiState = b0VarA;
        this.formStepsUseCases = i70.r0.a(kotlin.collections.u.n());
        this.formSubmitBaseUrl = l30.n.b(new z30.a() { // from class: kc0.c1
            @Override // z30.a
            public final Object invoke() {
                return d1.f();
            }
        });
    }

    static /* synthetic */ Object e(d1 d1Var, String str, String str2, Map<String, ? extends Object> map, Continuation<? super ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> continuation) {
        if (d1Var.isAuthenticated) {
            GenericAuthenticatedController genericAuthenticatedController = KVApp.INSTANCE.getApis().getGenericAuthenticatedController();
            if (kotlin.jvm.internal.s.e(str2, "POST")) {
                Object objGenericPost = genericAuthenticatedController.genericPost(str, map, kotlin.collections.r0.l(l30.z.a("User-Agent", KVUtils.e()), l30.z.a("x-acf-sensor-data", xm.a.b())), (Continuation<? super ResponseApi<ve0.e0, gk0.y<ve0.e0>>>) continuation);
                return objGenericPost == q30.b.f() ? objGenericPost : (ResponseApi) objGenericPost;
            }
            if (!kotlin.jvm.internal.s.e(str2, "GET")) {
                return new ResponseApi();
            }
            Object objGenericGet = genericAuthenticatedController.genericGet(str, kotlin.collections.r0.l(l30.z.a("User-Agent", KVUtils.e()), l30.z.a("x-acf-sensor-data", xm.a.b())), continuation);
            return objGenericGet == q30.b.f() ? objGenericGet : (ResponseApi) objGenericGet;
        }
        GenericController genericController = KVApp.INSTANCE.getApis().getGenericController();
        if (kotlin.jvm.internal.s.e(str2, "POST")) {
            Object objGenericPost2 = genericController.genericPost(str, map, kotlin.collections.r0.l(l30.z.a("User-Agent", KVUtils.e()), l30.z.a("x-acf-sensor-data", xm.a.b())), (Continuation<? super ResponseApi<ve0.e0, gk0.y<ve0.e0>>>) continuation);
            return objGenericPost2 == q30.b.f() ? objGenericPost2 : (ResponseApi) objGenericPost2;
        }
        if (!kotlin.jvm.internal.s.e(str2, "GET")) {
            return new ResponseApi();
        }
        Object objGenericGet2 = genericController.genericGet(str, kotlin.collections.r0.l(l30.z.a("User-Agent", KVUtils.e()), l30.z.a("x-acf-sensor-data", xm.a.b())), continuation);
        return objGenericGet2 == q30.b.f() ? objGenericGet2 : (ResponseApi) objGenericGet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f() {
        KVApp.Companion companion = KVApp.INSTANCE;
        return "/" + ((String) companion.get().E(aa0.a.ApiVersion)) + "/" + ((String) companion.get().E(aa0.a.BaseSiteId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String j() {
        return (String) this.formSubmitBaseUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(d1 d1Var, Form form, List list, Map map, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initFormUseCase");
        }
        if ((i11 & 4) != 0) {
            map = null;
        }
        d1Var.m(form, list, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object p(d1 d1Var, da0.g gVar, List list, Map map, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i11 & 1) != 0) {
            gVar = d1Var.formID;
        }
        if ((i11 & 2) != 0) {
            list = kotlin.collections.u.n();
        }
        if ((i11 & 4) != 0) {
            map = null;
        }
        return d1Var.o(gVar, list, map, continuation);
    }

    protected Object d(String str, String str2, Map<String, ? extends Object> map, Continuation<? super ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> continuation) {
        return e(this, str, str2, map, continuation);
    }

    public final Map<String, Object> g() {
        List<a1> value = this.formStepsUseCases.getValue();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            FormStepUIState value2 = ((a1) it.next()).o().getValue();
            Map<String, Object> mapJ = value2.j();
            Step stepC = value2.c();
            Map mapMapDataToDto$default = stepC != null ? Step.mapDataToDto$default(stepC, mapJ, null, false, 6, null) : null;
            if (mapMapDataToDto$default == null) {
                mapMapDataToDto$default = kotlin.collections.r0.i();
            }
            arrayList.add(mapMapDataToDto$default);
        }
        Map[] mapArr = (Map[]) arrayList.toArray(new Map[0]);
        return MapExtKt.mergeMultipleMaps((Map[]) Arrays.copyOf(mapArr, mapArr.length));
    }

    public final Object h(String key) {
        Object next;
        i70.p0<FormStepUIState> p0VarO;
        FormStepUIState value;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        kotlin.jvm.internal.s.i(key, "key");
        Iterator<T> it = this.formStepsUseCases.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SnapshotStateMap<String, Object> snapshotStateMapK2 = ((a1) next).o().getValue().k();
            if ((snapshotStateMapK2 != null ? snapshotStateMapK2.get(key) : null) != null) {
                break;
            }
        }
        a1 a1Var = (a1) next;
        if (a1Var == null || (p0VarO = a1Var.o()) == null || (value = p0VarO.getValue()) == null || (snapshotStateMapK = value.k()) == null) {
            return null;
        }
        return snapshotStateMapK.get(key);
    }

    public final i70.b0<List<a1>> i() {
        return this.formStepsUseCases;
    }

    public final String k(int stepIndex) {
        String formID;
        da0.g gVar = this.formID;
        if (gVar == null || (formID = gVar.getFormID()) == null) {
            formID = "mobileAppForm";
        }
        return formID + "_step_" + stepIndex;
    }

    public final i70.p0<FormUIState> l() {
        return this.uiState;
    }

    public final void m(Form form, List<? extends Map<String, ? extends Object>> list, Map<Integer, ? extends z30.l<? super a1, l30.j0>> onCustomizeSteps) {
        List<a1> value;
        List<a1> arrayList;
        FormUIState value2;
        List<Step> steps;
        z30.l<? super a1, l30.j0> lVar;
        kotlin.jvm.internal.s.i(list, "default");
        i70.b0<List<a1>> b0Var = this.formStepsUseCases;
        do {
            value = b0Var.getValue();
            arrayList = value;
            if (form != null && (steps = form.getSteps()) != null) {
                arrayList = new ArrayList<>(kotlin.collections.u.y(steps, 10));
                int i11 = 0;
                for (Object obj : steps) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.u.x();
                    }
                    a1 a1Var = new a1(i11, this.isAuthenticated, null, 4, null);
                    Map mapI = (Map) kotlin.collections.u.v0(list, i11);
                    if (mapI == null) {
                        mapI = kotlin.collections.r0.i();
                    }
                    a1.s(a1Var, form, kotlin.collections.r0.w(mapI), false, null, 12, null);
                    if (onCustomizeSteps != null && (lVar = onCustomizeSteps.get(Integer.valueOf(i11))) != null) {
                        lVar.invoke(a1Var);
                    }
                    arrayList.add(a1Var);
                    i11 = i12;
                }
            }
        } while (!b0Var.d(value, arrayList));
        i70.b0<FormUIState> b0Var2 = this._uiState;
        do {
            value2 = b0Var2.getValue();
        } while (!b0Var2.d(value2, FormUIState.b(value2, form, null, null, false, false, null, null, 110, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(da0.g r19, java.util.List<? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r20, java.util.Map<java.lang.Integer, ? extends z30.l<? super kc0.a1, l30.j0>> r21, kotlin.coroutines.Continuation<? super l30.j0> r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r22
            boolean r3 = r2 instanceof kc0.d1.a
            if (r3 == 0) goto L1a
            r3 = r2
            kc0.d1$a r3 = (kc0.d1.a) r3
            int r4 = r3.f43997g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.f43997g = r4
        L18:
            r7 = r3
            goto L20
        L1a:
            kc0.d1$a r3 = new kc0.d1$a
            r3.<init>(r2)
            goto L18
        L20:
            java.lang.Object r2 = r7.f43995e
            java.lang.Object r3 = q30.b.f()
            int r4 = r7.f43997g
            r5 = 1
            if (r4 == 0) goto L4b
            if (r4 != r5) goto L43
            java.lang.Object r1 = r7.f43994d
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r7.f43993c
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r3 = r7.f43992b
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r7.f43991a
            da0.g r4 = (da0.g) r4
            l30.v.b(r2)
            r10 = r1
            r1 = r3
            goto L98
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L4b:
            l30.v.b(r2)
            r0.formID = r1
            if (r1 == 0) goto Lc4
            java.lang.String r2 = r1.getFormID()
            if (r2 != 0) goto L59
            goto Lc4
        L59:
            i70.b0<kc0.b1> r4 = r0._uiState
            kc0.b1 r8 = new kc0.b1
            r16 = 111(0x6f, float:1.56E-43)
            r17 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 1
            r14 = 0
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r4.setValue(r8)
            nl.kruidvat.customer.app.core.KVApp$a r4 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.network.ApiManager r4 = r4.getApis()
            com.ovolab.asw.consumer2.network.network.controller.FormController r4 = r4.getFormController()
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r1)
            r7.f43991a = r1
            r1 = r20
            r7.f43992b = r1
            r10 = r21
            r7.f43993c = r10
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r2)
            r7.f43994d = r6
            r7.f43997g = r5
            r6 = 0
            r8 = 2
            r5 = r2
            java.lang.Object r2 = com.ovolab.asw.consumer2.network.network.controller.FormController.getFormById$default(r4, r5, r6, r7, r8, r9)
            if (r2 != r3) goto L98
            return r3
        L98:
            r3 = r2
            com.ovolab.asw.consumer2.network.network.ResponseApi r3 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r3
            boolean r3 = r3.isSuccessful()
            r4 = 0
            if (r3 == 0) goto La3
            goto La4
        La3:
            r2 = r4
        La4:
            com.ovolab.asw.consumer2.network.network.ResponseApi r2 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r2
            if (r2 == 0) goto Lbe
            java.lang.Object r2 = r2.getBody()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lbe
            com.google.gson.Gson r3 = new com.google.gson.Gson
            r3.<init>()
            java.lang.Class<com.ovolab.asw.consumer2.forms.models.Form> r4 = com.ovolab.asw.consumer2.forms.models.Form.class
            java.lang.Object r2 = r3.fromJson(r2, r4)
            r4 = r2
            com.ovolab.asw.consumer2.forms.models.Form r4 = (com.ovolab.asw.consumer2.forms.models.Form) r4
        Lbe:
            r0.m(r4, r1, r10)
            l30.j0 r1 = l30.j0.f45804a
            return r1
        Lc4:
            l30.j0 r1 = l30.j0.f45804a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.d1.o(da0.g, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void q(Map<String, Object> updatedData, int index) {
        FormUIState value;
        FormUIState formUIState;
        List listN1;
        if (updatedData != null) {
            i70.b0<FormUIState> b0Var = this._uiState;
            do {
                value = b0Var.getValue();
                formUIState = value;
                listN1 = kotlin.collections.u.n1(formUIState.d());
                if (index < listN1.size()) {
                    listN1.set(index, updatedData);
                } else {
                    listN1.add(updatedData);
                }
                l30.j0 j0Var = l30.j0.f45804a;
            } while (!b0Var.d(value, FormUIState.b(formUIState, null, listN1, null, false, false, null, null, R.styleable.AppCompatTheme_windowMinWidthMinor, null)));
        }
    }

    public final void r() {
        FormUIState value;
        Form form;
        FormUIState value2;
        i70.b0<FormUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, FormUIState.b(value, null, null, null, false, false, null, null, 63, null)));
        FormUIState value3 = this._uiState.getValue();
        if (value3.getIsLoading() || value3.getIsSubmitted() || (form = value3.getForm()) == null) {
            return;
        }
        i70.b0<FormUIState> b0Var2 = this._uiState;
        do {
            value2 = b0Var2.getValue();
        } while (!b0Var2.d(value2, FormUIState.b(value2, null, null, null, false, true, null, null, 111, null)));
        f70.k.d(this.coroutineScope, null, null, new b(form, g(), null), 3, null);
    }

    public /* synthetic */ d1(da0.g gVar, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gVar, (i11 & 2) != 0 ? false : z11);
    }
}
