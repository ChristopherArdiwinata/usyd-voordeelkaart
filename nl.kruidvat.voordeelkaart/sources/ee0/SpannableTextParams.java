package ee0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;

/* JADX INFO: renamed from: ee0.u0, reason: from toString */
/* JADX INFO: compiled from: SpannableText.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"Lee0/u0;", "", "Lv4/r1;", "color", "", "isUnderlined", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "<init>", "(JZLz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "c", "()Z", "Lz30/a;", "()Lz30/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SpannableTextParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long color;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isUnderlined;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.a<l30.j0> onClick;

    public /* synthetic */ SpannableTextParams(long j11, boolean z11, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, z11, aVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    public final z30.a<l30.j0> b() {
        return this.onClick;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsUnderlined() {
        return this.isUnderlined;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpannableTextParams)) {
            return false;
        }
        SpannableTextParams spannableTextParams = (SpannableTextParams) other;
        return r1.p(this.color, spannableTextParams.color) && this.isUnderlined == spannableTextParams.isUnderlined && kotlin.jvm.internal.s.e(this.onClick, spannableTextParams.onClick);
    }

    public int hashCode() {
        int iV = ((r1.v(this.color) * 31) + Boolean.hashCode(this.isUnderlined)) * 31;
        z30.a<l30.j0> aVar = this.onClick;
        return iV + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "SpannableTextParams(color=" + r1.w(this.color) + ", isUnderlined=" + this.isUnderlined + ", onClick=" + this.onClick + ")";
    }

    private SpannableTextParams(long j11, boolean z11, z30.a<l30.j0> aVar) {
        this.color = j11;
        this.isUnderlined = z11;
        this.onClick = aVar;
    }

    public /* synthetic */ SpannableTextParams(long j11, boolean z11, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? ce0.a.s0() : j11, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? null : aVar, null);
    }
}
