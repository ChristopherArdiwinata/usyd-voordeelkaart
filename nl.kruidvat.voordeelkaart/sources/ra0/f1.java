package ra0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.utils.AccountDeletionConfig;
import com.ovolab.asw.consumer2.utils.AccountDeletionUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;
import ra0.q1;

/* JADX INFO: compiled from: AccountUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;", "accountDeletionConfig", "Lra0/q1;", "a", "(Lcom/ovolab/asw/consumer2/utils/AccountDeletionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1 {

    /* JADX INFO: compiled from: AccountUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<Exception, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<q1> f65029a;

        /* JADX WARN: Multi-variable type inference failed */
        a(f70.n<? super q1> nVar) {
            this.f65029a = nVar;
        }

        public final void a(Exception it) {
            kotlin.jvm.internal.s.i(it, "it");
            f70.n<q1> nVar = this.f65029a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(new q1.Error(it)));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Exception exc) {
            a(exc);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AccountUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<q1> f65030a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super q1> nVar) {
            this.f65030a = nVar;
        }

        public final void a() {
            f70.n<q1> nVar = this.f65030a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(q1.b.f65161a));
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public static final Object a(AccountDeletionConfig accountDeletionConfig, Continuation<? super q1> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        AccountDeletionUtils.sendDeletionEmail$default(AccountDeletionUtils.INSTANCE, accountDeletionConfig, null, new a(pVar), new b(pVar), 2, null);
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }
}
