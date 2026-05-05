package kc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.GenericAuthenticatedController;
import com.ovolab.asw.consumer2.network.network.controller.GenericController;
import com.ovolab.asw.consumer2.utils.ApiExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C1432m;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l4.SnapshotStateMap;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: FormStepUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012:\b\u0002\u0010\u000b\u001a4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJt\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042:\b\u0002\u0010\u000b\u001a4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015Js\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042:\b\u0002\u0010\u000b\u001a4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00132\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u001d0\u0007¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00042\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013\u0018\u00010\"¢\u0006\u0004\b$\u0010%Je\u0010/\u001a\u00020\u0013\"\u0004\b\u0000\u0010&2\u0006\u0010(\u001a\u00020'2H\u0010.\u001aD\b\u0001\u0012\u0004\u0012\u00020)\u00120\u0012.\u0012*\u0012(\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000,\u0018\u00010+j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`-0*\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00132\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\"¢\u0006\u0004\b1\u00102JV\u00107\u001a$\u0012\u0006\b\u0001\u0012\u000206\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002060,0+j\b\u0012\u0004\u0012\u000206`-2\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u001dH\u0094@¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\b2\u0006\u0010:\u001a\u00020\u0001¢\u0006\u0004\b;\u0010<J\u001d\u0010>\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u0004\u0018\u00010\u00012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0013¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0013¢\u0006\u0004\bF\u0010EJ\r\u0010G\u001a\u00020\u0013¢\u0006\u0004\bG\u0010EJ\r\u0010H\u001a\u00020\u0013¢\u0006\u0004\bH\u0010EJ5\u0010J\u001a\u00020\u0013*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010KJ7\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010L\u001a\u00020)2\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u001d0\u0007H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0002¢\u0006\u0004\bO\u0010EJ\u001f\u0010P\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u0001H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010URH\u0010\u000b\u001a4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020)0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010YR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020)0[8\u0006¢\u0006\f\n\u0004\b7\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010dR\u001b\u0010i\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010f\u001a\u0004\bg\u0010hR(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010:\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001b\u0010q\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010f\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lkc0/a1;", "", "", "stepIndex", "", "isAuthenticated", "Lkotlin/Function2;", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "Ll4/w;", "", "customUpdater", "<init>", "(IZLz30/p;)V", "Lda0/g;", "formID", "", "default", "initHiddenFields", "Ll30/j0;", "t", "(Lda0/g;Ljava/util/Map;ZLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "r", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Ljava/util/Map;ZLz30/p;)V", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "j", "()Lcom/ovolab/asw/consumer2/forms/models/Step;", "", "stepsData", "w", "(Ljava/util/List;)V", "fetchUserThen", "Lkotlin/Function1;", "onResult", "B", "(ZLz30/l;)V", "T", "Lf70/o0;", "scope", "Lkc0/y0;", "Lkotlin/coroutines/Continuation;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "submitter", "x", "(Lf70/o0;Lz30/p;)V", m20.a.f49006c, "(Lz30/l;)V", "url", "method", "dto", "Lve0/e0;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "field", "value", "y", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Ljava/lang/Object;)V", "key", "A", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;", "type", "l", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;)Ljava/lang/Object;", "h", "()V", "d", "g", "v", "fields", "q", "(Ljava/util/Map;Ljava/util/List;Z)V", "state", "k", "(Lkc0/y0;Ljava/util/List;)Ljava/util/List;", "C", "z", "(Ljava/lang/String;Ljava/lang/Object;)V", "a", "I", "b", "Z", "c", "Lz30/p;", "Li70/b0;", "Li70/b0;", "_uiState", "Li70/p0;", "Li70/p0;", "o", "()Li70/p0;", "uiState", "Lp30/h;", "f", "Lp30/h;", "coroutineContext", "Lf70/o0;", "coroutineScope", "Ll30/m;", "n", "()Ljava/lang/String;", "formSubmitBaseUrl", "i", "Lda0/g;", "m", "()Lda0/g;", "Lnl/kruidvat/customer/app/core/c;", "p", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int stepIndex;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isAuthenticated;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> customUpdater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<FormStepUIState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<FormStepUIState> uiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p30.h coroutineContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m formSubmitBaseUrl;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private da0.g formID;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: compiled from: FormStepUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43909a;

        static {
            int[] iArr = new int[FieldType.values().length];
            try {
                iArr[FieldType.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FieldType.CHECKBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FieldType.TOGGLER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43909a = iArr;
        }
    }

    /* JADX INFO: compiled from: FormStepUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase", f = "FormStepUseCase.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated}, m = "load", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f43913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f43914e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f43916g;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f43914e = obj;
            this.f43916g |= Integer.MIN_VALUE;
            return a1.this.t(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: FormStepUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase$submitDelegate$2", f = "FormStepUseCase.kt", l = {296}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f43919c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, Object> f43921e;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: FormStepUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase$submitDelegate$2$response$1", f = "FormStepUseCase.kt", l = {297}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a(\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lf70/o0;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "<anonymous>", "(Lf70/o0;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0})
        static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f43922a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, Object> f43923b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ FormStepUIState f43924c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(z30.p<? super FormStepUIState, ? super Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, ? extends Object> pVar, FormStepUIState formStepUIState, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43923b = pVar;
                this.f43924c = formStepUIState;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43923b, this.f43924c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f43922a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                z30.p<FormStepUIState, Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, Object> pVar = this.f43923b;
                FormStepUIState formStepUIState = this.f43924c;
                this.f43922a = 1;
                Object objInvoke = pVar.invoke(formStepUIState, this);
                return objInvoke == objF ? objF : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.p<? super FormStepUIState, ? super Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, ? extends Object> pVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f43921e = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return a1.this.new c(this.f43921e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objG;
            Step step;
            Object value;
            String formattedErrorBody;
            ApiError error;
            List<FormError> formErrors;
            Object objF = q30.b.f();
            int i11 = this.f43919c;
            if (i11 == 0) {
                l30.v.b(obj);
                FormStepUIState formStepUIState = (FormStepUIState) a1.this._uiState.getValue();
                Step stepC = formStepUIState.c();
                if (stepC == null) {
                    return l30.j0.f45804a;
                }
                f70.k0 k0VarB = f70.e1.b();
                a aVar = new a(this.f43921e, formStepUIState, null);
                this.f43917a = kotlin.coroutines.jvm.internal.l.a(formStepUIState);
                this.f43918b = stepC;
                this.f43919c = 1;
                objG = f70.i.g(k0VarB, aVar, this);
                if (objG == objF) {
                    return objF;
                }
                step = stepC;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                step = (Step) this.f43918b;
                l30.v.b(obj);
                objG = obj;
            }
            ResponseApi responseApi = (ResponseApi) objG;
            i70.b0 b0Var = a1.this._uiState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, FormStepUIState.b((FormStepUIState) value, null, 0, null, null, null, null, (responseApi == null || (error = responseApi.getError()) == null || (formErrors = ApiExtKt.toFormErrors(error, step)) == null || responseApi.isSuccessful()) ? null : formErrors, (responseApi == null || (formattedErrorBody = responseApi.getFormattedErrorBody()) == null || responseApi.isSuccessful()) ? null : formattedErrorBody, false, null, responseApi != null && responseApi.isSuccessful(), false, 831, null)));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FormStepUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase$validateAndSubmitForm$4", f = "FormStepUseCase.kt", l = {233, 245, 261}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f43926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f43927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f43928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f43929e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f43930f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f43931g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Step f43932h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ SnapshotStateMap<String, Object> f43933i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Form f43934j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ a1 f43935k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f43936l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f43937m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Step step, SnapshotStateMap<String, Object> snapshotStateMap, Form form, a1 a1Var, z30.l<? super Boolean, l30.j0> lVar, boolean z11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43932h = step;
            this.f43933i = snapshotStateMap;
            this.f43934j = form;
            this.f43935k = a1Var;
            this.f43936l = lVar;
            this.f43937m = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f43932h, this.f43933i, this.f43934j, this.f43935k, this.f43936l, this.f43937m, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:58:0x01fc, code lost:
        
            if (com.ovolab.asw.consumer2.network.network.controller.UserController.getUser$default(r5, null, null, null, r4, 7, null) != r7) goto L60;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0202 A[LOOP:0: B:38:0x015d->B:62:0x0202, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x019f A[EDGE_INSN: B:63:0x019f->B:48:0x019f BREAK  A[LOOP:0: B:38:0x015d->B:62:0x0202], SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 518
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kc0.a1.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: FormStepUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase$validateStepRemotely$1$1", f = "FormStepUseCase.kt", l = {360, 373}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f43938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f43939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<String, Object> f43940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f43941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a1 f43942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Step f43943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, l30.j0> f43944g;

        /* JADX INFO: compiled from: FormStepUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormStepUseCase$validateStepRemotely$1$1$2", f = "FormStepUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f43945a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.l<Boolean, l30.j0> f43946b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ResponseApi<l30.j0, gk0.y<l30.j0>> f43947c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(z30.l<? super Boolean, l30.j0> lVar, ResponseApi<l30.j0, gk0.y<l30.j0>> responseApi, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43946b = lVar;
                this.f43947c = responseApi;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43946b, this.f43947c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f43945a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f43946b.invoke(kotlin.coroutines.jvm.internal.b.a(this.f43947c.isSuccessful()));
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Map<String, Object> map, String str, a1 a1Var, Step step, z30.l<? super Boolean, l30.j0> lVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f43940c = map;
            this.f43941d = str;
            this.f43942e = a1Var;
            this.f43943f = step;
            this.f43944g = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f43940c, this.f43941d, this.f43942e, this.f43943f, this.f43944g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
        
            if (f70.i.g(r4, r5, r23) == r1) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                r23 = this;
                r0 = r23
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f43939b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L27
                if (r2 == r4) goto L21
                if (r2 != r3) goto L19
                java.lang.Object r1 = r0.f43938a
                com.ovolab.asw.consumer2.network.network.ResponseApi r1 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r1
                l30.v.b(r24)
                goto Laa
            L19:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L21:
                l30.v.b(r24)
                r2 = r24
                goto L42
            L27:
                l30.v.b(r24)
                nl.kruidvat.customer.app.core.KVApp$a r2 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
                com.ovolab.asw.consumer2.network.network.ApiManager r2 = r2.getApis()
                com.ovolab.asw.consumer2.network.network.controller.FormController r2 = r2.getFormController()
                java.util.Map<java.lang.String, java.lang.Object> r5 = r0.f43940c
                java.lang.String r6 = r0.f43941d
                r0.f43939b = r4
                java.lang.Object r2 = r2.validateStep(r5, r6, r0)
                if (r2 != r1) goto L42
                goto La9
            L42:
                com.ovolab.asw.consumer2.network.network.ResponseApi r2 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r2
                kc0.a1 r4 = r0.f43942e
                i70.b0 r4 = kc0.a1.c(r4)
                com.ovolab.asw.consumer2.forms.models.Step r5 = r0.f43943f
            L4c:
                java.lang.Object r6 = r4.getValue()
                r7 = r6
                kc0.y0 r7 = (kc0.FormStepUIState) r7
                boolean r16 = r2.isSuccessful()
                com.ovolab.asw.consumer2.network.model.error.ApiError r8 = r2.getError()
                r9 = 0
                if (r8 == 0) goto L64
                java.util.List r8 = com.ovolab.asw.consumer2.utils.ApiExtKt.toFormErrors(r8, r5)
                r14 = r8
                goto L65
            L64:
                r14 = r9
            L65:
                r20 = 1727(0x6bf, float:2.42E-42)
                r21 = 0
                r8 = 0
                r10 = r9
                r9 = 0
                r11 = r10
                r10 = 0
                r12 = r11
                r11 = 0
                r13 = r12
                r12 = 0
                r15 = r13
                r13 = 0
                r17 = r15
                r15 = 0
                r18 = r17
                r17 = 0
                r19 = r18
                r18 = 0
                r22 = r19
                r19 = 0
                r3 = r22
                kc0.y0 r7 = kc0.FormStepUIState.b(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                boolean r6 = r4.d(r6, r7)
                if (r6 == 0) goto Lad
                f70.k2 r4 = f70.e1.c()
                kc0.a1$e$a r5 = new kc0.a1$e$a
                z30.l<java.lang.Boolean, l30.j0> r6 = r0.f43944g
                r5.<init>(r6, r2, r3)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r2)
                r0.f43938a = r2
                r3 = 2
                r0.f43939b = r3
                java.lang.Object r2 = f70.i.g(r4, r5, r0)
                if (r2 != r1) goto Laa
            La9:
                return r1
            Laa:
                l30.j0 r1 = l30.j0.f45804a
                return r1
            Lad:
                r3 = 2
                goto L4c
            */
            throw new UnsupportedOperationException("Method not decompiled: kc0.a1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a1() {
        this(0, false, null, 7, null);
    }

    private final void C() {
        FormStepUIState value;
        FormStepUIState formStepUIStateB;
        Step stepC;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        ArrayList arrayList;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            formStepUIStateB = value;
            Form form = formStepUIStateB.getForm();
            if (form != null && (stepC = formStepUIStateB.c()) != null && (snapshotStateMapK = formStepUIStateB.k()) != null) {
                List listValidateStep$default = Form.validateStep$default(form, stepC, C1432m.a(formStepUIStateB.j()), false, false, 12, null);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listValidateStep$default) {
                    if (((FormError) obj).getViolated()) {
                        arrayList2.add(obj);
                    }
                }
                boolean zIsEmpty = arrayList2.isEmpty();
                if (zIsEmpty) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (snapshotStateMapK.containsKey(((FormError) obj2).getFieldName())) {
                            arrayList.add(obj2);
                        }
                    }
                }
                formStepUIStateB = FormStepUIState.b(formStepUIStateB, null, 0, null, null, null, null, arrayList, null, zIsEmpty, null, false, false, 3775, null);
            }
        } while (!b0Var.d(value, formStepUIStateB));
    }

    static /* synthetic */ Object f(a1 a1Var, String str, String str2, Map<String, ? extends Object> map, Continuation<? super ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> continuation) {
        if (a1Var.isAuthenticated) {
            GenericAuthenticatedController genericAuthenticatedController = KVApp.INSTANCE.getApis().getGenericAuthenticatedController();
            if (kotlin.jvm.internal.s.e(str2, "POST")) {
                Object objGenericPost$default = GenericAuthenticatedController.genericPost$default(genericAuthenticatedController, str, (Map) map, (Map) null, (Continuation) continuation, 4, (Object) null);
                return objGenericPost$default == q30.b.f() ? objGenericPost$default : (ResponseApi) objGenericPost$default;
            }
            if (!kotlin.jvm.internal.s.e(str2, "GET")) {
                return new ResponseApi();
            }
            Object objGenericGet$default = GenericAuthenticatedController.genericGet$default(genericAuthenticatedController, str, null, continuation, 2, null);
            return objGenericGet$default == q30.b.f() ? objGenericGet$default : (ResponseApi) objGenericGet$default;
        }
        GenericController genericController = KVApp.INSTANCE.getApis().getGenericController();
        if (kotlin.jvm.internal.s.e(str2, "POST")) {
            Object objGenericPost$default2 = GenericController.genericPost$default(genericController, str, (Map) map, (Map) null, (Continuation) continuation, 4, (Object) null);
            return objGenericPost$default2 == q30.b.f() ? objGenericPost$default2 : (ResponseApi) objGenericPost$default2;
        }
        if (!kotlin.jvm.internal.s.e(str2, "GET")) {
            return new ResponseApi();
        }
        Object objGenericGet$default2 = GenericController.genericGet$default(genericController, str, null, continuation, 2, null);
        return objGenericGet$default2 == q30.b.f() ? objGenericGet$default2 : (ResponseApi) objGenericGet$default2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i() {
        KVApp.Companion companion = KVApp.INSTANCE;
        return "/" + ((String) companion.get().E(aa0.a.ApiVersion)) + "/" + ((String) companion.get().E(aa0.a.BaseSiteId));
    }

    private final List<Field> k(FormStepUIState state, List<? extends Map<String, ? extends Object>> stepsData) {
        ArrayList arrayList;
        List<Field> fields;
        Step stepC = state.c();
        if (stepC == null || (fields = stepC.getFields()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : fields) {
                List<String> whenDefined = ((Field) obj).getWhenDefined();
                if (whenDefined != null && !whenDefined.isEmpty()) {
                    ArrayList<Map.Entry> arrayList2 = new ArrayList();
                    Iterator<T> it = stepsData.iterator();
                    while (it.hasNext()) {
                        kotlin.collections.u.D(arrayList2, ((Map) it.next()).entrySet());
                    }
                    for (Map.Entry entry : arrayList2) {
                        if (whenDefined.contains(entry.getKey() + "." + entry.getValue())) {
                        }
                    }
                }
                arrayList.add(obj);
            }
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String n() {
        return (String) this.formSubmitBaseUrl.getValue();
    }

    private final void q(Map<String, Object> map, List<Field> list, boolean z11) {
        Object defaultValue;
        for (Field field : list) {
            if (field.getType() == FieldType.HIDDEN && z11 && (defaultValue = field.getDefaultValue()) != null) {
                map.put(field.getName(), defaultValue);
            }
            String defaultValue2 = field.getDefaultValue();
            if (defaultValue2 != null && !map.containsKey(field.getName())) {
                FieldType type = field.getType();
                int i11 = type == null ? -1 : a.f43909a[type.ordinal()];
                if (i11 == 1) {
                    map.put(field.getName(), defaultValue2);
                } else if (i11 == 2 || i11 == 3) {
                    map.put(field.getName(), Boolean.valueOf(Boolean.parseBoolean(defaultValue2)));
                } else {
                    l30.j0 j0Var = l30.j0.f45804a;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s(a1 a1Var, Form form, Map map, boolean z11, z30.p pVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initUseCase");
        }
        if ((i11 & 2) != 0) {
            map = new HashMap();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            pVar = null;
        }
        a1Var.r(form, map, z11, pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object u(a1 a1Var, da0.g gVar, Map map, boolean z11, z30.p pVar, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i11 & 2) != 0) {
            map = new HashMap();
        }
        Map map2 = map;
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            pVar = null;
        }
        return a1Var.t(gVar, map2, z12, pVar, continuation);
    }

    private final void z(String key, Object value) {
        FormStepUIState value2;
        FormStepUIState formStepUIState;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> pVar;
        SnapshotStateMap<String, Object> snapshotStateMapInvoke;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value2 = b0Var.getValue();
            formStepUIState = value2;
            snapshotStateMapK = formStepUIState.k();
            if (kotlin.jvm.internal.s.e(snapshotStateMapK.get(key), value)) {
                return;
            }
            snapshotStateMapK.put(key, value);
            pVar = this.customUpdater;
        } while (!b0Var.d(value2, FormStepUIState.b(formStepUIState, null, 0, null, (pVar == null || (snapshotStateMapInvoke = pVar.invoke(formStepUIState.d(), snapshotStateMapK)) == null) ? snapshotStateMapK : snapshotStateMapInvoke, null, null, null, null, false, Long.valueOf(System.currentTimeMillis()), false, false, 3383, null)));
        C();
    }

    public final void A(String key, String str) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(str, "default");
        SnapshotStateMap<String, Object> snapshotStateMapK = this.uiState.getValue().k();
        if (snapshotStateMapK == null || !snapshotStateMapK.containsKey(key)) {
            z(key, str);
        }
    }

    public final void B(boolean fetchUserThen, z30.l<? super Boolean, l30.j0> onResult) {
        Form form;
        Step stepC;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        FormStepUIState value;
        a1 a1Var = this;
        z30.l<? super Boolean, l30.j0> lVar = onResult;
        FormStepUIState value2 = a1Var._uiState.getValue();
        if (value2.getIsLoading() || value2.getIsSubmitted() || (form = value2.getForm()) == null || (stepC = value2.c()) == null || (snapshotStateMapK = value2.k()) == null) {
            return;
        }
        i70.b0<FormStepUIState> b0Var = a1Var._uiState;
        while (true) {
            FormStepUIState value3 = b0Var.getValue();
            if (b0Var.d(value3, FormStepUIState.b(value3, null, 0, null, null, null, null, null, null, false, null, false, true, 831, null))) {
                break;
            }
            a1Var = this;
            lVar = onResult;
        }
        List listValidateStep$default = Form.validateStep$default(form, stepC, C1432m.a(snapshotStateMapK), false, false, 12, null);
        if (listValidateStep$default == null || !listValidateStep$default.isEmpty()) {
            Iterator it = listValidateStep$default.iterator();
            while (it.hasNext()) {
                if (((FormError) it.next()).getViolated()) {
                    i70.b0<FormStepUIState> b0Var2 = a1Var._uiState;
                    do {
                        value = b0Var2.getValue();
                    } while (!b0Var2.d(value, FormStepUIState.b(value, null, 0, null, null, null, null, listValidateStep$default, null, false, null, false, false, 959, null)));
                    if (lVar != null) {
                        lVar.invoke(Boolean.FALSE);
                        return;
                    }
                    return;
                }
            }
        }
        f70.k.d(a1Var.coroutineScope, null, null, new d(stepC, snapshotStateMapK, form, a1Var, lVar, fetchUserThen, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(z30.l<? super java.lang.Boolean, l30.j0> r25) {
        /*
            r24 = this;
            r3 = r24
            r5 = r25
            java.lang.String r0 = "onResult"
            kotlin.jvm.internal.s.i(r5, r0)
            i70.b0<kc0.y0> r0 = r3._uiState
            java.lang.Object r0 = r0.getValue()
            kc0.y0 r0 = (kc0.FormStepUIState) r0
            boolean r0 = r0.getIsLoading()
            if (r0 == 0) goto L18
            goto L81
        L18:
            i70.b0<kc0.y0> r7 = r3._uiState
        L1a:
            java.lang.Object r8 = r7.getValue()
            r9 = r8
            kc0.y0 r9 = (kc0.FormStepUIState) r9
            com.ovolab.asw.consumer2.forms.models.Step r4 = r9.c()
            if (r4 != 0) goto L28
            goto L7b
        L28:
            java.lang.String r0 = r4.getSubmit()
            if (r0 == 0) goto L76
            boolean r1 = x60.r.q0(r0)
            if (r1 != 0) goto L36
        L34:
            r2 = r0
            goto L38
        L36:
            r0 = 0
            goto L34
        L38:
            if (r2 == 0) goto L76
            java.util.Map r11 = r9.j()
            java.util.List r12 = kotlin.collections.u.n()
            r14 = 4
            r15 = 0
            r13 = 0
            r10 = r4
            java.util.Map r0 = com.ovolab.asw.consumer2.forms.models.Step.mapDataToDto$default(r10, r11, r12, r13, r14, r15)
            java.util.Map r1 = kotlin.collections.r0.w(r0)
            f70.o0 r10 = r3.coroutineScope
            kc0.a1$e r0 = new kc0.a1$e
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14 = 3
            r11 = 0
            r12 = 0
            r13 = r0
            f70.i.d(r10, r11, r12, r13, r14, r15)
            r22 = 2047(0x7ff, float:2.868E-42)
            r23 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 1
            kc0.y0 r9 = kc0.FormStepUIState.b(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto L7b
        L76:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.invoke(r0)
        L7b:
            boolean r0 = r7.d(r8, r9)
            if (r0 == 0) goto L82
        L81:
            return
        L82:
            r3 = r24
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.a1.D(z30.l):void");
    }

    public final void d() {
        FormStepUIState value;
        FormStepUIState formStepUIState;
        SnapshotStateMap<String, Object> snapshotStateMapI;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            formStepUIState = value;
            snapshotStateMapI = formStepUIState.i();
            snapshotStateMapI.clear();
            snapshotStateMapI.putAll(formStepUIState.k());
            l30.j0 j0Var = l30.j0.f45804a;
        } while (!b0Var.d(value, FormStepUIState.b(formStepUIState, null, 0, null, null, snapshotStateMapI, null, null, null, false, null, false, false, 815, null)));
        C();
    }

    protected Object e(String str, String str2, Map<String, ? extends Object> map, Continuation<? super ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> continuation) {
        return f(this, str, str2, map, continuation);
    }

    public final void g() {
        FormStepUIState value;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, FormStepUIState.b(value, null, 0, null, null, null, null, null, null, false, null, false, false, 4031, null)));
        C();
    }

    public final void h() {
        FormStepUIState value;
        FormStepUIState formStepUIState;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            formStepUIState = value;
            snapshotStateMapK = formStepUIState.k();
            snapshotStateMapK.clear();
            SnapshotStateMap<String, Object> snapshotStateMapI = formStepUIState.i();
            if (snapshotStateMapI.isEmpty()) {
                snapshotStateMapI = null;
            }
            if (snapshotStateMapI != null) {
                snapshotStateMapK.putAll(snapshotStateMapI);
            }
            l30.j0 j0Var = l30.j0.f45804a;
        } while (!b0Var.d(value, FormStepUIState.b(formStepUIState, null, 0, null, snapshotStateMapK, null, null, null, null, false, null, false, false, 567, null)));
    }

    public final Step j() {
        return this._uiState.getValue().c();
    }

    public final Object l(FieldType type) {
        List<Field> fields;
        Object next;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        kotlin.jvm.internal.s.i(type, "type");
        FormStepUIState value = this.uiState.getValue();
        Step stepC = value.c();
        if (stepC != null && (fields = stepC.getFields()) != null) {
            Iterator<T> it = fields.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Field) next).getType() == type) {
                    break;
                }
            }
            Field field = (Field) next;
            if (field != null && (snapshotStateMapK = value.k()) != null) {
                return snapshotStateMapK.get(field.getName());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final da0.g getFormID() {
        return this.formID;
    }

    public final i70.p0<FormStepUIState> o() {
        return this.uiState;
    }

    public final nl.kruidvat.customer.app.core.c p() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    public final void r(Form form, Map<String, Object> map, boolean initHiddenFields, z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> customUpdater) {
        FormStepUIState value;
        FormStepUIState formStepUIState;
        List<? extends Map<String, ? extends Object>> listN;
        List<Field> listK;
        boolean zIsEmpty;
        SnapshotStateMap<String, Object> snapshotStateMapK;
        SnapshotStateMap<String, Object> snapshotStateMapI;
        kotlin.jvm.internal.s.i(map, "default");
        this.customUpdater = customUpdater;
        i70.b0<FormStepUIState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
            formStepUIState = new FormStepUIState(form, this.stepIndex, null, null, null, null, null, null, false, null, false, false, 4092, null);
            listN = kotlin.collections.u.n();
            listK = k(formStepUIState, listN);
            q(map, listK, initHiddenFields);
            zIsEmpty = map.isEmpty();
            snapshotStateMapK = formStepUIState.k();
            snapshotStateMapK.clear();
            snapshotStateMapK.putAll(map);
            l30.j0 j0Var = l30.j0.f45804a;
            snapshotStateMapI = formStepUIState.i();
            snapshotStateMapI.clear();
            snapshotStateMapI.putAll(map);
        } while (!b0Var.d(value, FormStepUIState.b(formStepUIState, null, 0, listK, snapshotStateMapK, snapshotStateMapI, listN, null, null, false, null, false, false, 1987, null)));
        if (zIsEmpty) {
            return;
        }
        C();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(da0.g r23, java.util.Map<java.lang.String, java.lang.Object> r24, boolean r25, z30.p<? super java.util.List<com.ovolab.asw.consumer2.forms.models.Field>, ? super l4.SnapshotStateMap<java.lang.String, java.lang.Object>, l4.SnapshotStateMap<java.lang.String, java.lang.Object>> r26, kotlin.coroutines.Continuation<? super l30.j0> r27) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.a1.t(da0.g, java.util.Map, boolean, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void v() {
        this._uiState.setValue(new FormStepUIState(null, 0, null, null, null, null, null, null, false, null, false, false, 4095, null));
    }

    public final void w(List<? extends Map<String, ? extends Object>> stepsData) {
        a1 a1Var = this;
        List<? extends Map<String, ? extends Object>> stepsData2 = stepsData;
        kotlin.jvm.internal.s.i(stepsData2, "stepsData");
        i70.b0<FormStepUIState> b0Var = a1Var._uiState;
        while (true) {
            FormStepUIState value = b0Var.getValue();
            i70.b0<FormStepUIState> b0Var2 = b0Var;
            FormStepUIState formStepUIState = value;
            List<Field> listK = a1Var.k(formStepUIState, stepsData2);
            SnapshotStateMap<String, Object> snapshotStateMapK = formStepUIState.k();
            a1Var.q(snapshotStateMapK, listK, true);
            if (b0Var2.d(value, FormStepUIState.b(formStepUIState, null, 0, listK, snapshotStateMapK, null, stepsData2, null, null, false, null, false, false, 4051, null))) {
                return;
            }
            stepsData2 = stepsData;
            b0Var = b0Var2;
            a1Var = this;
        }
    }

    public final <T> void x(f70.o0 scope, z30.p<? super FormStepUIState, ? super Continuation<? super ResponseApi<? extends T, ? extends gk0.y<? extends T>>>, ? extends Object> submitter) {
        f70.o0 scope2 = scope;
        kotlin.jvm.internal.s.i(scope2, "scope");
        kotlin.jvm.internal.s.i(submitter, "submitter");
        if (this._uiState.getValue().getIsLoading()) {
            return;
        }
        i70.b0<FormStepUIState> b0Var = this._uiState;
        while (true) {
            FormStepUIState value = b0Var.getValue();
            if (b0Var.d(value, FormStepUIState.b(value, null, 0, null, null, null, null, null, null, false, null, false, true, 831, null))) {
                f70.k.d(scope2, null, null, new c(submitter, null), 3, null);
                return;
            }
            scope2 = scope;
        }
    }

    public final void y(Field field, Object value) {
        kotlin.jvm.internal.s.i(value, "value");
        if (field == null) {
            return;
        }
        z(field.getName(), value);
    }

    public a1(int i11, boolean z11, z30.p<? super List<Field>, ? super SnapshotStateMap<String, Object>, SnapshotStateMap<String, Object>> pVar) {
        this.stepIndex = i11;
        this.isAuthenticated = z11;
        this.customUpdater = pVar;
        i70.b0<FormStepUIState> b0VarA = i70.r0.a(new FormStepUIState(null, 0, null, null, null, null, null, null, false, null, false, false, 4095, null));
        this._uiState = b0VarA;
        this.uiState = i70.i.b(b0VarA);
        p30.h hVarPlus = f70.w2.b(null, 1, null).plus(f70.e1.a());
        this.coroutineContext = hVarPlus;
        this.coroutineScope = f70.p0.a(hVarPlus);
        this.formSubmitBaseUrl = l30.n.b(new z30.a() { // from class: kc0.z0
            @Override // z30.a
            public final Object invoke() {
                return a1.i();
            }
        });
        this.urlManager = bk0.b.e(nl.kruidvat.customer.app.core.c.class, null, null, 6, null);
    }

    public /* synthetic */ a1(int i11, boolean z11, z30.p pVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? null : pVar);
    }
}
