package p4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContentDataType.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Lp4/i;", "Lp4/v;", "", "androidAutofillType", "b", "(I)I", "", "e", "(I)Ljava/lang/String;", "d", "", "other", "", "c", "(ILjava/lang/Object;)Z", "I", "getAndroidAutofillType", "()I", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
final class i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int androidAutofillType;

    private /* synthetic */ i(int i11) {
        this.androidAutofillType = i11;
    }

    public static final /* synthetic */ i a(int i11) {
        return new i(i11);
    }

    public static boolean c(int i11, Object obj) {
        return (obj instanceof i) && i11 == ((i) obj).getAndroidAutofillType();
    }

    public static int d(int i11) {
        return Integer.hashCode(i11);
    }

    public static String e(int i11) {
        return "AndroidContentDataType(androidAutofillType=" + i11 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.androidAutofillType, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ int getAndroidAutofillType() {
        return this.androidAutofillType;
    }

    public int hashCode() {
        return d(this.androidAutofillType);
    }

    public String toString() {
        return e(this.androidAutofillType);
    }

    public static int b(int i11) {
        return i11;
    }
}
