package tc0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.modiface.ModiFaceProduct;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import na0.j;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaComponent;
import oe0.d;

/* JADX INFO: compiled from: ModifaceUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ltc0/c;", "", "Landroid/content/Context;", "context", "Lna0/j;", "componentsRepository", "<init>", "(Landroid/content/Context;Lna0/j;)V", "", "", "modelsIds", "Ll30/j0;", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;", "product", "b", "(Lcom/ovolab/asw/consumer2/network/model/modiface/ModiFaceProduct;)V", "a", "Lna0/j;", "Li70/b0;", "Ltc0/a;", "Li70/b0;", "_uiState", "Li70/p0;", "Li70/p0;", "g", "()Li70/p0;", "uiState", "Loe0/d;", "d", "Loe0/d;", "e", "()Loe0/d;", "modiFaceManager", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j componentsRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<ModifaceUiState> _uiState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<ModifaceUiState> uiState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d modiFaceManager;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((ModiFaceMediaComponent) t11).getUid(), ((ModiFaceMediaComponent) t12).getUid());
        }
    }

    /* JADX INFO: compiled from: ModifaceUseCase.kt */
    @f(c = "nl.kruidvat.customer.app.ui.modiface.ModifaceUseCase", f = "ModifaceUseCase.kt", l = {49}, m = "fetchModels", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73512b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f73514d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f73512b = obj;
            this.f73514d |= Integer.MIN_VALUE;
            return c.this.c(null, this);
        }
    }

    /* JADX INFO: renamed from: tc0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModifaceUseCase.kt */
    @f(c = "nl.kruidvat.customer.app.ui.modiface.ModifaceUseCase", f = "ModifaceUseCase.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "getProducts", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1094c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73516b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f73518d;

        C1094c(Continuation<? super C1094c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f73516b = obj;
            this.f73518d |= Integer.MIN_VALUE;
            return c.this.f(null, this);
        }
    }

    public c(final Context context, j componentsRepository) {
        s.i(context, "context");
        s.i(componentsRepository, "componentsRepository");
        this.componentsRepository = componentsRepository;
        b0<ModifaceUiState> b0VarA = r0.a(new ModifaceUiState(false, null, null, null, 15, null));
        this._uiState = b0VarA;
        this.uiState = i.b(b0VarA);
        this.modiFaceManager = new d(true, new z30.a() { // from class: tc0.b
            @Override // z30.a
            public final Object invoke() {
                return c.h(context);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object d(c cVar, List list, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = u.q("model1", "model2", "model3", "model4", "model5", "model6");
        }
        return cVar.c(list, continuation);
    }

    public final void b(ModiFaceProduct product) {
        ModifaceUiState value;
        b0<ModifaceUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ModifaceUiState.b(value, false, product != null ? product.getCode() : null, null, null, 13, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.util.List<java.lang.String> r18, kotlin.coroutines.Continuation<? super l30.j0> r19) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tc0.c.c(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final d getModiFaceManager() {
        return this.modiFaceManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r12, kotlin.coroutines.Continuation<? super l30.j0> r13) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tc0.c.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final p0<ModifaceUiState> g() {
        return this.uiState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context h(Context context) {
        return context;
    }
}
