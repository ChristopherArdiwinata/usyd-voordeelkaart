package ie0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;

/* JADX INFO: renamed from: ie0.j, reason: from toString */
/* JADX INFO: compiled from: CatalogUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Lie0/j;", "", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "buttonTextColor", "buttonColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryMedicalState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long textColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long buttonTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long buttonColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long backgroundColor;

    public /* synthetic */ CategoryMedicalState(long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getButtonColor() {
        return this.buttonColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getButtonTextColor() {
        return this.buttonTextColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryMedicalState)) {
            return false;
        }
        CategoryMedicalState categoryMedicalState = (CategoryMedicalState) other;
        return r1.p(this.textColor, categoryMedicalState.textColor) && r1.p(this.buttonTextColor, categoryMedicalState.buttonTextColor) && r1.p(this.buttonColor, categoryMedicalState.buttonColor) && r1.p(this.backgroundColor, categoryMedicalState.backgroundColor);
    }

    public int hashCode() {
        return (((((r1.v(this.textColor) * 31) + r1.v(this.buttonTextColor)) * 31) + r1.v(this.buttonColor)) * 31) + r1.v(this.backgroundColor);
    }

    public String toString() {
        return "CategoryMedicalState(textColor=" + r1.w(this.textColor) + ", buttonTextColor=" + r1.w(this.buttonTextColor) + ", buttonColor=" + r1.w(this.buttonColor) + ", backgroundColor=" + r1.w(this.backgroundColor) + ")";
    }

    private CategoryMedicalState(long j11, long j12, long j13, long j14) {
        this.textColor = j11;
        this.buttonTextColor = j12;
        this.buttonColor = j13;
        this.backgroundColor = j14;
    }
}
