package uc0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: uc0.a, reason: from toString */
/* JADX INFO: compiled from: MyKVState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJR\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Luc0/a;", "", "", "Luc0/k1;", "userPersonalOffers", "", "activatedOffersIds", "currentSessionOffersIds", "", "error", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;)V", "a", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;)Luc0/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "c", "d", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AccountOffersState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<MyKvUserPersonalOffer> userPersonalOffers;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> activatedOffersIds;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> currentSessionOffersIds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable error;

    public AccountOffersState() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountOffersState b(AccountOffersState accountOffersState, List list, List list2, List list3, Throwable th2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = accountOffersState.userPersonalOffers;
        }
        if ((i11 & 2) != 0) {
            list2 = accountOffersState.activatedOffersIds;
        }
        if ((i11 & 4) != 0) {
            list3 = accountOffersState.currentSessionOffersIds;
        }
        if ((i11 & 8) != 0) {
            th2 = accountOffersState.error;
        }
        return accountOffersState.a(list, list2, list3, th2);
    }

    public final AccountOffersState a(List<MyKvUserPersonalOffer> userPersonalOffers, List<String> activatedOffersIds, List<String> currentSessionOffersIds, Throwable error) {
        return new AccountOffersState(userPersonalOffers, activatedOffersIds, currentSessionOffersIds, error);
    }

    public final List<String> c() {
        return this.activatedOffersIds;
    }

    public final List<String> d() {
        return this.currentSessionOffersIds;
    }

    public final List<MyKvUserPersonalOffer> e() {
        return this.userPersonalOffers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountOffersState)) {
            return false;
        }
        AccountOffersState accountOffersState = (AccountOffersState) other;
        return kotlin.jvm.internal.s.e(this.userPersonalOffers, accountOffersState.userPersonalOffers) && kotlin.jvm.internal.s.e(this.activatedOffersIds, accountOffersState.activatedOffersIds) && kotlin.jvm.internal.s.e(this.currentSessionOffersIds, accountOffersState.currentSessionOffersIds) && kotlin.jvm.internal.s.e(this.error, accountOffersState.error);
    }

    public int hashCode() {
        List<MyKvUserPersonalOffer> list = this.userPersonalOffers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.activatedOffersIds;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.currentSessionOffersIds;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Throwable th2 = this.error;
        return iHashCode3 + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "AccountOffersState(userPersonalOffers=" + this.userPersonalOffers + ", activatedOffersIds=" + this.activatedOffersIds + ", currentSessionOffersIds=" + this.currentSessionOffersIds + ", error=" + this.error + ")";
    }

    public AccountOffersState(List<MyKvUserPersonalOffer> list, List<String> list2, List<String> list3, Throwable th2) {
        this.userPersonalOffers = list;
        this.activatedOffersIds = list2;
        this.currentSessionOffersIds = list3;
        this.error = th2;
    }

    public /* synthetic */ AccountOffersState(List list, List list2, List list3, Throwable th2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2, (i11 & 4) != 0 ? null : list3, (i11 & 8) != 0 ? null : th2);
    }
}
