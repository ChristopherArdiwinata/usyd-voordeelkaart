package kc0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: kc0.b, reason: from toString */
/* JADX INFO: compiled from: FieldPosition.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lkc0/b;", "", "", "fieldName", "Lkc0/a;", "errorMessage", "Lkc0/h;", "fieldPosition", "<init>", "(Ljava/lang/String;Lkc0/a;Lkc0/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lkc0/a;", "()Lkc0/a;", "c", "Lkc0/h;", "()Lkc0/h;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FieldError {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String fieldName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final a errorMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final h fieldPosition;

    public FieldError(String fieldName, a errorMessage, h fieldPosition) {
        kotlin.jvm.internal.s.i(fieldName, "fieldName");
        kotlin.jvm.internal.s.i(errorMessage, "errorMessage");
        kotlin.jvm.internal.s.i(fieldPosition, "fieldPosition");
        this.fieldName = fieldName;
        this.errorMessage = errorMessage;
        this.fieldPosition = fieldPosition;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFieldName() {
        return this.fieldName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final h getFieldPosition() {
        return this.fieldPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldError)) {
            return false;
        }
        FieldError fieldError = (FieldError) other;
        return kotlin.jvm.internal.s.e(this.fieldName, fieldError.fieldName) && this.errorMessage == fieldError.errorMessage && this.fieldPosition == fieldError.fieldPosition;
    }

    public int hashCode() {
        return (((this.fieldName.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.fieldPosition.hashCode();
    }

    public String toString() {
        return "FieldError(fieldName=" + this.fieldName + ", errorMessage=" + this.errorMessage + ", fieldPosition=" + this.fieldPosition + ")";
    }
}
