package nl.kruidvat.customer.app.ui.mykruidvat.offers;

import androidx.view.d1;
import androidx.view.e1;
import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import ie0.UserOfferUiState;
import ie0.q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: UserOffersViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00108\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015¨\u0006 "}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b;", "Landroidx/lifecycle/d1;", "Lie0/q0;", "userOffersUseCase", "<init>", "(Lie0/q0;)V", "", "isClub", "", "componentId", "showLoading", "Ll30/j0;", "v", "(ZLjava/lang/String;Z)V", "b", "Lie0/q0;", "Li70/p0;", "Lie0/p0;", "c", "Li70/p0;", "y", "()Li70/p0;", "offersState", "Li70/b0;", "Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "d", "Li70/b0;", "_uiState", "e", "z", "uiState", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q0 userOffersUseCase;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<UserOfferUiState> offersState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<UiState> _uiState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p0<UiState> uiState;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.offers.b$a, reason: from toString */
    /* JADX INFO: compiled from: UserOffersViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "", "", "isClub", "isOffersListChanged", "<init>", "(ZZ)V", "a", "(ZZ)Lnl/kruidvat/customer/app/ui/mykruidvat/offers/b$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class UiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isClub;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isOffersListChanged;

        /* JADX WARN: Illegal instructions before constructor call */
        public UiState() {
            boolean z11 = false;
            this(z11, z11, 3, null);
        }

        public final UiState a(boolean isClub, boolean isOffersListChanged) {
            return new UiState(isClub, isOffersListChanged);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsClub() {
            return this.isClub;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsOffersListChanged() {
            return this.isOffersListChanged;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return this.isClub == uiState.isClub && this.isOffersListChanged == uiState.isOffersListChanged;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isClub) * 31) + Boolean.hashCode(this.isOffersListChanged);
        }

        public String toString() {
            return "UiState(isClub=" + this.isClub + ", isOffersListChanged=" + this.isOffersListChanged + ")";
        }

        public UiState(boolean z11, boolean z12) {
            this.isClub = z11;
            this.isOffersListChanged = z12;
        }

        public /* synthetic */ UiState(boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12);
        }
    }

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.mykruidvat.offers.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserOffersViewModel.kt */
    @f(c = "nl.kruidvat.customer.app.ui.mykruidvat.offers.UserOffersViewModel$getAllUserOffers$1", f = "UserOffersViewModel.kt", l = {31}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0858b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54608a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f54611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f54612e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0858b(String str, boolean z11, boolean z12, Continuation<? super C0858b> continuation) {
            super(2, continuation);
            this.f54610c = str;
            this.f54611d = z11;
            this.f54612e = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0858b(this.f54610c, this.f54611d, this.f54612e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0858b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f54608a;
            if (i11 == 0) {
                v.b(obj);
                q0 q0Var = b.this.userOffersUseCase;
                String str = this.f54610c;
                boolean z11 = this.f54611d;
                this.f54608a = 1;
                obj = q0Var.a(str, z11, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            b0 b0Var = b.this._uiState;
            boolean z12 = this.f54612e;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ((UiState) value).a(z12, zBooleanValue)));
            return j0.f45804a;
        }
    }

    public b(q0 userOffersUseCase) {
        s.i(userOffersUseCase, "userOffersUseCase");
        this.userOffersUseCase = userOffersUseCase;
        this.offersState = userOffersUseCase.d();
        boolean z11 = false;
        b0<UiState> b0VarA = r0.a(new UiState(z11, z11, 3, null));
        this._uiState = b0VarA;
        this.uiState = i.b(b0VarA);
    }

    public static /* synthetic */ void w(b bVar, boolean z11, String str, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        bVar.v(z11, str, z12);
    }

    public final void v(boolean isClub, String componentId, boolean showLoading) {
        s.i(componentId, "componentId");
        k.d(e1.a(this), f70.e1.a(), null, new C0858b(componentId, showLoading, isClub, null), 2, null);
    }

    public final p0<UserOfferUiState> y() {
        return this.offersState;
    }

    public final p0<UiState> z() {
        return this.uiState;
    }
}
