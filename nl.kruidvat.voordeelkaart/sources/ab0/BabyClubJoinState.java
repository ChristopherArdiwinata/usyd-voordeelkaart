package ab0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.model.user.User;
import j$.time.LocalDate;
import kotlin.C1441v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: renamed from: ab0.i, reason: from toString */
/* JADX INFO: compiled from: BabyClubStates.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\\\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b\"\u0010*R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b+\u0010(¨\u0006-"}, d2 = {"Lab0/i;", "", "Lab0/j;", "step", "j$/time/LocalDate", "babyBirthDate", "Lab0/a;", "dateError", "", "isValidBirthDate", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "apiError", "isLoading", "hasChildren", "<init>", "(Lab0/j;Lj$/time/LocalDate;Lab0/a;ZLcom/ovolab/asw/consumer2/network/model/error/Errors;ZZ)V", "a", "(Lab0/j;Lj$/time/LocalDate;Lab0/a;ZLcom/ovolab/asw/consumer2/network/model/error/Errors;ZZ)Lab0/i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lab0/j;", "g", "()Lab0/j;", "b", "Lj$/time/LocalDate;", "d", "()Lj$/time/LocalDate;", "c", "Lab0/a;", "e", "()Lab0/a;", "Z", "i", "()Z", "Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "()Lcom/ovolab/asw/consumer2/network/model/error/Errors;", "f", "h", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BabyClubJoinState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final j step;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final LocalDate babyBirthDate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final a dateError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isValidBirthDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Errors apiError;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasChildren;

    public BabyClubJoinState() {
        this(null, null, null, false, null, false, false, 127, null);
    }

    public static /* synthetic */ BabyClubJoinState b(BabyClubJoinState babyClubJoinState, j jVar, LocalDate localDate, a aVar, boolean z11, Errors errors, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            jVar = babyClubJoinState.step;
        }
        if ((i11 & 2) != 0) {
            localDate = babyClubJoinState.babyBirthDate;
        }
        if ((i11 & 4) != 0) {
            aVar = babyClubJoinState.dateError;
        }
        if ((i11 & 8) != 0) {
            z11 = babyClubJoinState.isValidBirthDate;
        }
        if ((i11 & 16) != 0) {
            errors = babyClubJoinState.apiError;
        }
        if ((i11 & 32) != 0) {
            z12 = babyClubJoinState.isLoading;
        }
        if ((i11 & 64) != 0) {
            z13 = babyClubJoinState.hasChildren;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        Errors errors2 = errors;
        a aVar2 = aVar;
        return babyClubJoinState.a(jVar, localDate, aVar2, z11, errors2, z14, z15);
    }

    public final BabyClubJoinState a(j step, LocalDate babyBirthDate, a dateError, boolean isValidBirthDate, Errors apiError, boolean isLoading, boolean hasChildren) {
        s.i(step, "step");
        return new BabyClubJoinState(step, babyBirthDate, dateError, isValidBirthDate, apiError, isLoading, hasChildren);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Errors getApiError() {
        return this.apiError;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LocalDate getBabyBirthDate() {
        return this.babyBirthDate;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getDateError() {
        return this.dateError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyClubJoinState)) {
            return false;
        }
        BabyClubJoinState babyClubJoinState = (BabyClubJoinState) other;
        return this.step == babyClubJoinState.step && s.e(this.babyBirthDate, babyClubJoinState.babyBirthDate) && this.dateError == babyClubJoinState.dateError && this.isValidBirthDate == babyClubJoinState.isValidBirthDate && s.e(this.apiError, babyClubJoinState.apiError) && this.isLoading == babyClubJoinState.isLoading && this.hasChildren == babyClubJoinState.hasChildren;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getHasChildren() {
        return this.hasChildren;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final j getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public int hashCode() {
        int iHashCode = this.step.hashCode() * 31;
        LocalDate localDate = this.babyBirthDate;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        a aVar = this.dateError;
        int iHashCode3 = (((iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31) + Boolean.hashCode(this.isValidBirthDate)) * 31;
        Errors errors = this.apiError;
        return ((((iHashCode3 + (errors != null ? errors.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.hasChildren);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsValidBirthDate() {
        return this.isValidBirthDate;
    }

    public String toString() {
        return "BabyClubJoinState(step=" + this.step + ", babyBirthDate=" + this.babyBirthDate + ", dateError=" + this.dateError + ", isValidBirthDate=" + this.isValidBirthDate + ", apiError=" + this.apiError + ", isLoading=" + this.isLoading + ", hasChildren=" + this.hasChildren + ")";
    }

    public BabyClubJoinState(j step, LocalDate localDate, a aVar, boolean z11, Errors errors, boolean z12, boolean z13) {
        s.i(step, "step");
        this.step = step;
        this.babyBirthDate = localDate;
        this.dateError = aVar;
        this.isValidBirthDate = z11;
        this.apiError = errors;
        this.isLoading = z12;
        this.hasChildren = z13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BabyClubJoinState(j jVar, LocalDate localDate, a aVar, boolean z11, Errors errors, boolean z12, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        jVar = (i11 & 1) != 0 ? j.BIRTH_DATE : jVar;
        localDate = (i11 & 2) != 0 ? null : localDate;
        aVar = (i11 & 4) != 0 ? null : aVar;
        z11 = (i11 & 8) != 0 ? false : z11;
        errors = (i11 & 16) != 0 ? null : errors;
        z12 = (i11 & 32) != 0 ? false : z12;
        if ((i11 & 64) != 0) {
            User userE = KVApp.INSTANCE.get().getUser().e();
            z13 = userE != null && C1441v.a(userE);
        }
        this(jVar, localDate, aVar, z11, errors, z12, z13);
    }
}
