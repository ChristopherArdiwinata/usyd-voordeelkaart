package kotlin;

import com.adyen.threeds2.R;
import d8.h;
import kotlin.Metadata;
import r8.a;

/* JADX INFO: renamed from: f8.j1, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TintAndAlphaColorFilterParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lf8/j1;", "Ld8/h;", "Lr8/a;", "colorProvider", "<init>", "(Lr8/a;)V", "", "toString", "()Ljava/lang/String;", "a", "Lr8/a;", "()Lr8/a;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TintAndAlphaColorFilterParams implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final a colorProvider;

    public TintAndAlphaColorFilterParams(a aVar) {
        this.colorProvider = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getColorProvider() {
        return this.colorProvider;
    }

    public String toString() {
        return "TintAndAlphaColorFilterParams(colorProvider=" + this.colorProvider + "))";
    }
}
