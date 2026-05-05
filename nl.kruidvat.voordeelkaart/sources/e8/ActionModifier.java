package e8;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: e8.c, reason: from toString */
/* JADX INFO: compiled from: Action.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Le8/c;", "Ld8/t$b;", "Le8/a;", "action", "", "rippleOverride", "<init>", "(Le8/a;I)V", "", "toString", "()Ljava/lang/String;", "b", "Le8/a;", "()Le8/a;", "c", "I", "()I", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ActionModifier implements t.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final a action;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int rippleOverride;

    public ActionModifier(a aVar, int i11) {
        this.action = aVar;
        this.rippleOverride = i11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getRippleOverride() {
        return this.rippleOverride;
    }

    public String toString() {
        return "ActionModifier(action=" + this.action + ", rippleOverride=" + this.rippleOverride + ')';
    }

    public /* synthetic */ ActionModifier(a aVar, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i12 & 2) != 0 ? 0 : i11);
    }
}
