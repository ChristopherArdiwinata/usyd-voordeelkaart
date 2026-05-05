package ub0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.controller.ConsentController;
import f70.e1;
import f70.o0;
import f70.p0;
import f70.w2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: ConsentsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lub0/a;", "", "<init>", "()V", "", "Lcom/ovolab/asw/consumer2/network/model/consent/ConsentGrouped;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "Lcom/ovolab/asw/consumer2/network/network/controller/ConsentController;", "consentsController", "Lf70/o0;", "b", "Lf70/o0;", "getCoroutineScope", "()Lf70/o0;", "coroutineScope", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ConsentController consentsController = KVApp.INSTANCE.getApis().getConsentController();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope = p0.a(e1.b().plus(w2.b(null, 1, null)));

    /* JADX INFO: renamed from: ub0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConsentsUseCase.kt */
    @f(c = "nl.kruidvat.customer.app.ui.consents.ConsentsUseCase", f = "ConsentsUseCase.kt", l = {18, 24}, m = "getUserPreferences", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1132a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f75641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f75642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f75643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f75644e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f75646g;

        C1132a(Continuation<? super C1132a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75644e = obj;
            this.f75646g |= Integer.MIN_VALUE;
            return a.this.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.consent.ConsentGrouped>> r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ub0.a.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
