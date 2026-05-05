package kotlin;

import com.adyen.threeds2.R;
import cx.x;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: sv.q, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: EvaluateResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lsv/q;", "Lsv/n;", "Lcx/x;", "value", "<init>", "(Lcx/x;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Lcx/x;", "f", "()Lcx/x;", "h", "Z", "()Z", "isSuccess", "i", "isError", "j", "isUnset", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EvaluateResultValue extends AbstractC2949n {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final x value;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean isSuccess;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isError;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isUnset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluateResultValue(x value) {
        super(null);
        s.i(value, "value");
        this.value = value;
        this.isSuccess = true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EvaluateResultValue) && s.e(this.value, ((EvaluateResultValue) other).value);
    }

    @Override // kotlin.AbstractC2949n
    /* JADX INFO: renamed from: f, reason: from getter */
    public x getValue() {
        return this.value;
    }

    @Override // kotlin.AbstractC2949n
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIsError() {
        return this.isError;
    }

    @Override // kotlin.AbstractC2949n
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsSuccess() {
        return this.isSuccess;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @Override // kotlin.AbstractC2949n
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsUnset() {
        return this.isUnset;
    }

    public String toString() {
        return "EvaluateResultValue(value=" + this.value + ')';
    }
}
