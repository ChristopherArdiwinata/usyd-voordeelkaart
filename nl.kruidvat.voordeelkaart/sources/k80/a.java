package k80;

import com.adyen.threeds2.R;
import ie0.CategoryLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MainMenuEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lk80/a;", "Lh80/a;", "", "level", "", "clickText", "<init>", "(ILjava/lang/String;)V", "Lie0/i;", "categoryLayer", "(Lie0/i;)V", "b", "I", "()I", "c", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int level;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clickText;

    public a(int i11, String str) {
        this.level = i11;
        this.clickText = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getClickText() {
        return this.clickText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(CategoryLayer categoryLayer) {
        this(categoryLayer.getLevel(), categoryLayer.getNavigation().getName());
        s.i(categoryLayer, "categoryLayer");
    }
}
