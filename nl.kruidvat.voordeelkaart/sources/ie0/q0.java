package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UserOffersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00190\u00182\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020 0$8\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b!\u0010&¨\u0006("}, d2 = {"Lie0/q0;", "", "Lna0/m;", "gandalfAccountRepository", "Lie0/v;", "fetchAllOffersUseCase", "Lba0/b;", "localStorage", "<init>", "(Lna0/m;Lie0/v;Lba0/b;)V", "", "", "b", "()Ljava/util/List;", "componentId", "", "showLoading", "a", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "offers", "Ll30/j0;", "e", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li70/g;", "", "c", "(Ljava/lang/String;)Li70/g;", "Lna0/m;", "Lie0/v;", "Lba0/b;", "Li70/b0;", "Lie0/p0;", "d", "Li70/b0;", "_uiState", "Li70/p0;", "Li70/p0;", "()Li70/p0;", "userOffersState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.m gandalfAccountRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v fetchAllOffersUseCase;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ba0.b localStorage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<UserOfferUiState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<UserOfferUiState> userOffersState;

    /* JADX INFO: compiled from: UserOffersUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.UserOffersUseCase", f = "UserOffersUseCase.kt", l = {R.styleable.AppCompatTheme_checkboxStyle, 64, R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "getAllUserOffers", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f38310e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f38311f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f38312g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f38313h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f38314i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f38315j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f38316k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f38317l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f38318m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f38319n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f38321p;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f38319n = obj;
            this.f38321p |= Integer.MIN_VALUE;
            return q0.this.a(null, false, this);
        }
    }

    public q0(na0.m gandalfAccountRepository, v fetchAllOffersUseCase, ba0.b localStorage) {
        kotlin.jvm.internal.s.i(gandalfAccountRepository, "gandalfAccountRepository");
        kotlin.jvm.internal.s.i(fetchAllOffersUseCase, "fetchAllOffersUseCase");
        kotlin.jvm.internal.s.i(localStorage, "localStorage");
        this.gandalfAccountRepository = gandalfAccountRepository;
        this.fetchAllOffersUseCase = fetchAllOffersUseCase;
        this.localStorage = localStorage;
        i70.b0<UserOfferUiState> b0VarA = r0.a(new UserOfferUiState(false, null, null, 7, null));
        this._uiState = b0VarA;
        this.userOffersState = i70.i.b(b0VarA);
    }

    private final List<String> b() {
        ArrayList arrayList;
        List<GandalfComponent> listC = this.gandalfAccountRepository.j().getValue().c();
        if (listC != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listC) {
                if (obj instanceof GandalfAccountPersonalOffersComponent) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String gandalfCategoryOffersComponentId = ((GandalfAccountPersonalOffersComponent) it.next()).getGandalfCategoryOffersComponentId();
                if (gandalfCategoryOffersComponentId != null) {
                    arrayList.add(gandalfCategoryOffersComponentId);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0122, code lost:
    
        if (r6 == r5) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x022e, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Path cross not found for [B:59:0x01e4, B:81:0x023b], limit reached: 107 */
    /* JADX WARN: Path cross not found for [B:70:0x0212, B:69:0x0210], limit reached: 107 */
    /* JADX WARN: Path cross not found for [B:81:0x023b, B:59:0x01e4], limit reached: 107 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0293  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x026e -> B:86:0x0276). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r25, boolean r26, kotlin.coroutines.Continuation<? super java.lang.Boolean> r27) {
        /*
            Method dump skipped, instruction units count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.q0.a(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i70.g<Set<String>> c(String componentId) {
        kotlin.jvm.internal.s.i(componentId, "componentId");
        return this.localStorage.j(componentId);
    }

    public final i70.p0<UserOfferUiState> d() {
        return this.userOffersState;
    }

    public final Object e(String str, List<UserOffer.Category> list, Continuation<? super l30.j0> continuation) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String offerId = ((UserOffer.Category) it.next()).getOfferId();
                if (offerId != null) {
                    arrayList.add(offerId);
                }
            }
            Object objK = this.localStorage.k(str, arrayList, continuation);
            if (objK == q30.b.f()) {
                return objK;
            }
        }
        return l30.j0.f45804a;
    }
}
